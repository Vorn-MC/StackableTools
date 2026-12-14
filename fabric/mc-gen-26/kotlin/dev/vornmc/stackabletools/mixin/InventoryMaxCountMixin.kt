package dev.vornmc.stackabletools.mixin

import net.minecraft.world.Container
import net.minecraft.world.item.ItemStack
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
import dev.vornmc.stackabletools.StackableToolsUtils
import dev.vornmc.stackabletools.config.ConfigManager

/**
 * Lets containers keep the custom stack size when they clamp a stack in setItem.
 * Vanilla caps by ItemStack.maxStackSize, which would truncate a stack of tools.
 */
@Mixin(Container::class)
interface InventoryMaxCountMixin {

    @Inject(method = ["getMaxStackSize(Lnet/minecraft/world/item/ItemStack;)I"], at = [At("HEAD")], cancellable = true)
    private fun onGetMaxStackSize(stack: ItemStack, cir: CallbackInfoReturnable<Int>) {
        if (stack.isEmpty || !StackableToolsUtils.isStackableItem(stack)) return

        val cfg = ConfigManager.getConfig().stacking
        cir.returnValue = StackableToolsUtils.maxStackFor(stack, cfg)
        cir.cancel()
    }
}
