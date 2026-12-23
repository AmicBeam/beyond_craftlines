package com.amicbeam.beyondcraftlines.common.crafting;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;

/** Prevents a successful compilation from publishing a JAR that accepts the wrong BD ABI family. */
final class BdArtifactSelectionTest
{
    @Test void dependencyRangeAndUiAdapterAgree() throws Exception
    {
        String metadata;
        var module = getClass().getModule();
        var source = module.getResourceAsStream("META-INF/neoforge.mods.toml");
        if (source == null) source = module.getResourceAsStream("META-INF/mods.toml");
        try (var stream = source)
        { metadata = new String(java.util.Objects.requireNonNull(stream).readAllBytes(), StandardCharsets.UTF_8); }
        var dependency = Pattern.compile("modId=\\\"beyonddimensions\\\".*?versionRange=\\\"([^\\\"]+)\\\"", Pattern.DOTALL).matcher(metadata);
        assertTrue(dependency.find());
        boolean bd08 = metadata.contains("(for BD 0.8)");
        boolean bd09 = metadata.contains("(for BD 0.9)");
        boolean modern = bd08 || bd09;
        if (bd09) assertEquals("[0.9.1,0.10)", dependency.group(1));
        else if (bd08) assertEquals("[0.8.11,0.9)", dependency.group(1));
        else assertTrue(dependency.group(1).endsWith(",0.8)"));
        assertEquals(!modern, hasOwnResource("com/amicbeam/beyondcraftlines/mixin/bd/DimensionsNetGuiMixin.class"));
        assertEquals(modern, hasOwnResource("com/amicbeam/beyondcraftlines/client/bd08/CraftlinesPages.class"));
        if (modern)
        {
            var page = Class.forName("com.amicbeam.beyondcraftlines.client.bd08.CraftlinesPages$StatusPage",
                    false, getClass().getClassLoader());
            assertTrue(java.util.Arrays.stream(page.getDeclaredMethods())
                    .anyMatch(method -> method.getName().equals(bd09 ? "Icon" : "getIcon")));
        }
    }

    private boolean hasOwnResource(String path) throws Exception
    {
        try (var stream = getClass().getModule().getResourceAsStream(path)) { return stream != null; }
    }
}
