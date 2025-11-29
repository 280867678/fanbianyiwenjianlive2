package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$11 extends IntProperty<Sprite> {
    Sprite$11(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setAlpha(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getAlpha());
    }
}
