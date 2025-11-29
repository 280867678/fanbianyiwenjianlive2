package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$2 extends IntProperty<Sprite> {
    Sprite$2(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setRotate(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getRotate());
    }
}
