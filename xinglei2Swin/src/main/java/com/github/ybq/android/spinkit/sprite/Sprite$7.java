package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.FloatProperty;

class Sprite$7 extends FloatProperty<Sprite> {
    Sprite$7(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, float f) {
        sprite.setTranslateYPercentage(f);
    }

    public Float get(Sprite sprite) {
        return Float.valueOf(sprite.getTranslateYPercentage());
    }
}
