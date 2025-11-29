package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$4 extends IntProperty<Sprite> {
    Sprite$4(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setTranslateX(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getTranslateX());
    }
}
