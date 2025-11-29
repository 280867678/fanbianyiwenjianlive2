package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.FloatProperty;

class Sprite$6 extends FloatProperty<Sprite> {
    Sprite$6(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, float f) {
        sprite.setTranslateXPercentage(f);
    }

    public Float get(Sprite sprite) {
        return Float.valueOf(sprite.getTranslateXPercentage());
    }
}
