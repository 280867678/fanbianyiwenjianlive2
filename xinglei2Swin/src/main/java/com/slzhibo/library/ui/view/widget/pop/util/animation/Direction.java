package com.slzhibo.library.ui.view.widget.pop.util.animation;

public enum Direction {
    IDLE(0),
    LEFT(3),
    TOP(48),
    RIGHT(5),
    BOTTOM(80),
    CENTER(17),
    CENTER_HORIZONTAL(1),
    CENTER_VERTICAL(16);
    
    final int flag;

    private Direction(int i) {
        this.flag = i;
    }

    public static boolean isDirectionFlag(Direction direction, int i) {
        int i2 = i & 7;
        direction = direction.flag;
        if (i2 != direction) {
            if ((i & 112) != direction) {
                return null;
            }
        }
        return true;
    }
}
