package com.amicbeam.beyondcraftlines.compat;

import com.amicbeam.beyondcraftlines.client.bd08.CraftlinesPages;
import com.wintercogs.beyonddimensions.api.ui.page.BdPages;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

final class Bd09ForgeLinkageTest
{
    @Test void registersStatusPageOnBd09()
    {
        CraftlinesPages.register();
        assertTrue(BdPages.INSTANCE.ids().stream()
                .anyMatch(id -> id.toString().equals("beyond_craftlines:status")));
    }
}
