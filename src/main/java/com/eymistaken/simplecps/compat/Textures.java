package com.eymistaken.simplecps.compat;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
//? if >=26.4 {
/*import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
*///?} else
import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * Textures the mod paints itself at run time and registers under its own id: the armor
 * HUD's ghost icons and the Keystrokes designer's checker tiles.
 *
 * <p>Before 26.4 a {@code DynamicTexture} takes the image, and the texture manager owns both
 * and closes them on release. 26.4 replaced it with texture providers: the image is copied
 * to the GPU once and can be closed straight away, and the {@code TextureResources} holding
 * the copy belong to whoever made them -- releasing the id no longer frees them. So on 26.4
 * this class keeps those resources and closes them itself, as vanilla's world and server
 * icons do. Callers only ever say "register" and "release".
 */
public final class Textures {

    //? if >=26.4
    /*private static final Map<Identifier, TextureResources> OWNED = new HashMap<>();*/

    private Textures() {}

    /**
     * Registers {@code image} under {@code id}, nearest-filtered and repeating, replacing
     * whatever was registered there. The image is taken over: the caller must not use or
     * close it afterwards.
     */
    public static void register(Identifier id, NativeImage image) {
        Minecraft client = Minecraft.getInstance();
        //? if >=26.4 {
        /*TextureResources resources;
        try {
            resources = TextureResources.from2dImage(() -> "simplecps " + id, image);
        } finally {
            image.close();
        }
        client.getTextureManager().registerProvider(id, new ExternalTextureProvider(resources));
        TextureResources replaced = OWNED.put(id, resources);
        if (replaced != null) replaced.close();
        *///?} else
        client.getTextureManager().register(id, new DynamicTexture(() -> "simplecps " + id, image));
    }

    /** Releases the texture registered under {@code id}, if there is one. */
    public static void release(Identifier id) {
        Minecraft.getInstance().getTextureManager().release(id);
        //? if >=26.4 {
        /*TextureResources resources = OWNED.remove(id);
        if (resources != null) resources.close();
        *///?}
    }
}
