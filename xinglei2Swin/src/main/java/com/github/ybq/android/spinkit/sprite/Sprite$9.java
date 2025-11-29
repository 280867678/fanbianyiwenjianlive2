package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.FloatProperty;

class Sprite$9 extends FloatProperty<Sprite> {
    Sprite$9(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, float f) {
        sprite.setScaleY(f);
    }

    public Float get(Sprite sprite) {
        return Float.valueOf(sprite.getScaleY());
    }
}
