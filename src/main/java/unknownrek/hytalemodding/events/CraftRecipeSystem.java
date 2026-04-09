package unknownrek.hytalemodding.events;

import com.hypixel.hytale.builtin.crafting.component.CraftingManager;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Dependency;
import com.hypixel.hytale.component.dependency.RootDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.event.events.ecs.CraftRecipeEvent;
import com.hypixel.hytale.server.core.inventory.InventoryComponent;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Set;

import static unknownrek.hytalemodding.SplitInstantCraftEvents.LOGGER;

public class CraftRecipeSystem extends EntityEventSystem<EntityStore, CraftRecipeEvent.Pre> {

    public CraftRecipeSystem() {
        super(CraftRecipeEvent.Pre.class);
    }

    @Override
    public void handle(int i, @Nonnull ArchetypeChunk<EntityStore> archetypeChunk,
                       @Nonnull Store<EntityStore> store, @Nonnull CommandBuffer<EntityStore> commandBuffer,
                       @Nonnull CraftRecipeEvent.Pre craftRecipeEvent) {
        if(craftRecipeEvent.getCraftedRecipe().getTimeSeconds() != 0F
                || craftRecipeEvent.getQuantity() <= 1
                || craftRecipeEvent.isCancelled()) {
            return;
        }
        var playerRef = archetypeChunk.getReferenceTo(i);
        var inventory = InventoryComponent.getCombined(store, playerRef, InventoryComponent.EVERYTHING);

        var craftingManager = store.getComponent(playerRef, CraftingManager.getComponentType());

        LOGGER.atInfo().log("Splitting %d into separate events", craftRecipeEvent.getQuantity());
        craftRecipeEvent.setCancelled(true);
        for (int j = 0; j < craftRecipeEvent.getQuantity(); j++) {
            craftingManager.craftItem(playerRef, commandBuffer, craftRecipeEvent.getCraftedRecipe(), 1, inventory);
        }
    }

    @Nullable
    @Override
    public Query<EntityStore> getQuery() {
        return Query.any();
    }

    @Nonnull
    @Override
    public Set<Dependency<EntityStore>> getDependencies() {
        return RootDependency.firstSet();
    }
}
