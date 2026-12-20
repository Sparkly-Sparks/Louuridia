package louuridia.content.blocks.storage;

import louuridia.world.blocks.storage.C_CoreBulb;
import mindustry.content.Items;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import mindustry.world.Block;

public class O_CoreBulb{
    public static Block
        corebulb;
    public static void load(){
        {
            {
                corebulb = new C_CoreBulb("corebulb"){
                    {
                        requirements(Category.distribution, with(Items.copper,2,Items.graphite,2));
                        unlocked = true;
                    }
                };
            }
        }
    }
}