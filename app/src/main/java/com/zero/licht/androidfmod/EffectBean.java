package com.zero.licht.androidfmod;

/**
 * Voice-effect data bean: type id, display name, and audio asset path.
 */
public class EffectBean {

    private int type;
    private String name;
    private String path;

    public EffectBean() {
    }

    public EffectBean(int type, String name, String path) {
        this.type = type;
        this.name = name;
        this.path = path;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    /** Apply this bean's path and type through {@link EffectUtils}. */
    public void play() {
        EffectUtils.fix(path, type);
    }

    @Override
    public String toString() {
        return "EffectBean{type=" + type + ", name='" + name + "', path='" + path + "'}";
    }
}
