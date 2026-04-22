package net.mazzok.robotgodapoptosis.Item;

import net.mazzok.robotgodapoptosis.RobotGodApoptosis;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RobotGodApoptosis.MODID);

    public static final DeferredItem<Item> MEDEISTEEL = ITEMS.register("medeisteel",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
