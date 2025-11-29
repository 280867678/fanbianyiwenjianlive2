package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.FloatProperty;

class Sprite$10 extends FloatProperty<Sprite> {
    Sprite$10(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, float f) {
        sprite.setScale(f);
    }

    public Float get(Sprite sprite) {
        return Float.valueOf(sprite.getScale());
    }
}
