package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.FloatProperty;

class Sprite$8 extends FloatProperty<Sprite> {
    Sprite$8(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, float f) {
        sprite.setScaleX(f);
    }

    public Float get(Sprite sprite) {
        return Float.valueOf(sprite.getScaleX());
    }
}
