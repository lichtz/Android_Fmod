package com.zero.licht.androidfmod;

/**
 * Created by licht on 2018/3/11.
 * Voice-effect type constants and native entry for FMOD processing.
 */
public class EffectUtils {
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_LUOLI = 1;
    public static final int TYPE_DASHU = 2;
    public static final int TYPE_FUN = 3;
    public static final int TYPE_ECHO = 4;
    public static final int TYPE_TREMOLO = 5;

    private static final String DEFAULT_ASSET = "file:///android_asset/wave.mp3";

    /**
     * Build a data bean for a known effect type using the default demo asset.
     */
    public static EffectBean create(int type, String name) {
        return new EffectBean(type, name, DEFAULT_ASSET);
    }

    /**
     * 音效处理
     * @param path audio path (e.g. asset URI)
     * @param type one of TYPE_* constants
     */
    public native static void fix(String path, int type);

    static {
        System.loadLibrary("w-voice");
    }
}
