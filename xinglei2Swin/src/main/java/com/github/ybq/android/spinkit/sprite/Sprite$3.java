package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$3 extends IntProperty<Sprite> {
    Sprite$3(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setRotateY(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getRotateY());
    }
}
