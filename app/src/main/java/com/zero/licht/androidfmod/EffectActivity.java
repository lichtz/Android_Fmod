package com.zero.licht.androidfmod;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import org.fmod.FMOD;

public class EffectActivity extends Activity {

    private EffectBean normal;
    private EffectBean luoli;
    private EffectBean dashu;
    private EffectBean fun;
    private EffectBean echo;
    private EffectBean tremolo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_effect);
        FMOD.init(this);
        initEffectBeans();
    }

    private void initEffectBeans() {
        normal = EffectUtils.create(EffectUtils.TYPE_NORMAL, "原声");
        luoli = EffectUtils.create(EffectUtils.TYPE_LUOLI, "萝莉");
        dashu = EffectUtils.create(EffectUtils.TYPE_DASHU, "大叔");
        fun = EffectUtils.create(EffectUtils.TYPE_FUN, "搞怪");
        echo = EffectUtils.create(EffectUtils.TYPE_ECHO, "空灵");
        tremolo = EffectUtils.create(EffectUtils.TYPE_TREMOLO, "惊悚");
    }

    static {
        // Try logging libraries...
        try {
            System.loadLibrary("fmodL");
        } catch (UnsatisfiedLinkError e) { }
        // Try release libraries...
        try {
            System.loadLibrary("fmod");
        } catch (UnsatisfiedLinkError e) { }

        System.loadLibrary("w-voice");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FMOD.close();
    }

    public void mFix(View view) {
        normal.play();
    }

    public void mL(View view) {
        luoli.play();
    }

    public void ds(View view) {
        dashu.play();
    }

    public void fun(View view) {
        fun.play();
    }

    public void ECHO(View view) {
        echo.play();
    }

    public void sc(View view) {
        tremolo.play();
    }
}
