package com.slzhibo.library.p018ui.view.widget.pop.util.animation;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.Direction */
/* loaded from: classes2.dex */
public enum Direction {
    IDLE(0),
    LEFT(3),
    TOP(48),
    RIGHT(5),
    BOTTOM(80),
    CENTER(17),
    CENTER_HORIZONTAL(1),
    CENTER_VERTICAL(16);
    
    public final int flag;

    Direction(int i) {
        this.flag = i;
    }

    public static boolean isDirectionFlag(Direction direction, int i) {
        int i2 = i & 7;
        int i3 = direction.flag;
        return i2 == i3 || (i & 112) == i3;
    }
}
