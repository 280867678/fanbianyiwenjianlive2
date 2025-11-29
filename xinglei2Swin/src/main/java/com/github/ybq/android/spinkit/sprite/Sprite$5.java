package com.github.ybq.android.spinkit.sprite;

import com.github.ybq.android.spinkit.animation.IntProperty;

class Sprite$5 extends IntProperty<Sprite> {
    Sprite$5(String str) {
        super(str);
    }

    public void setValue(Sprite sprite, int i) {
        sprite.setTranslateY(i);
    }

    public Integer get(Sprite sprite) {
        return Integer.valueOf(sprite.getTranslateY());
    }
}
