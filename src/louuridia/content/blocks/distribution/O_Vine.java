package louuridia.content.blocks.distribution;

import mindustry.content.Items;
import mindustry.type.Category;
import static mindustry.type.ItemStack.with;
import mindustry.world.Block;
import mindustry.world.blocks.liquid.Conduit;

public class O_Vine{
    public static Block
        vine;
    public static void load(){
        {
            {
                vine = new Conduit("vine"){
                    {
                        requirements(Category.liquid, with(Items.copper,2,Items.graphite,2));
                        unlocked = true;
                    }
                };
            }
        }
    }
}