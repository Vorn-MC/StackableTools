package dev.vornmc.stackabletools.mixin

import net.minecraft.inventory.Inventory
import net.minecraft.item.ItemStack
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
import dev.vornmc.stackabletools.StackableToolsUtils
import dev.vornmc.stackabletools.config.ConfigManager

/**
 * Lets containers keep the custom stack size when they clamp a stack in setStack.
 * Vanilla caps by ItemStack.maxCount, which would truncate a stack of tools.
 */
@Mixin(Inventory::class)
interface InventoryMaxCountMixin {

    @Inject(method = ["getMaxCount(Lnet/minecraft/item/ItemStack;)I"], at = [At("HEAD")], cancellable = true)
    private fun onGetMaxCount(stack: ItemStack, cir: CallbackInfoReturnable<Int>) {
        if (stack.isEmpty || !StackableToolsUtils.isStackableItem(stack)) return

        val cfg = ConfigManager.getConfig().stacking
        cir.returnValue = StackableToolsUtils.maxStackFor(stack, cfg)
        cir.cancel()
    }
}
