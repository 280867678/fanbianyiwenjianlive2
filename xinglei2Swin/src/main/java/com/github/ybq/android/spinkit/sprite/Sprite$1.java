package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$1 extends IntProperty<Sprite> {
    Sprite$1(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setRotateX(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getRotateX());
    }
}
