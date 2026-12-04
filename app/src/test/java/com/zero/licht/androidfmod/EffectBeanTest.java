package com.zero.licht.androidfmod;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit tests for {@link EffectBean} data bean.
 */
public class EffectBeanTest {

    @Test
    public void constructorAndGetters_holdValues() {
        EffectBean bean = new EffectBean(EffectUtils.TYPE_LUOLI, "萝莉", "file:///android_asset/wave.mp3");

        assertEquals(EffectUtils.TYPE_LUOLI, bean.getType());
        assertEquals("萝莉", bean.getName());
        assertEquals("file:///android_asset/wave.mp3", bean.getPath());
    }

    @Test
    public void setters_updateFields() {
        EffectBean bean = new EffectBean();
        bean.setType(EffectUtils.TYPE_ECHO);
        bean.setName("空灵");
        bean.setPath("file:///android_asset/wave.mp3");

        assertEquals(EffectUtils.TYPE_ECHO, bean.getType());
        assertEquals("空灵", bean.getName());
        assertEquals("file:///android_asset/wave.mp3", bean.getPath());
    }

    @Test
    public void createHelper_usesDefaultAsset() {
        EffectBean bean = EffectUtils.create(EffectUtils.TYPE_DASHU, "大叔");

        assertEquals(EffectUtils.TYPE_DASHU, bean.getType());
        assertEquals("大叔", bean.getName());
        assertEquals("file:///android_asset/wave.mp3", bean.getPath());
    }
}
