package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireEnum;

public enum ShapeEntity$ShapeType implements WireEnum {
    SHAPE(0),
    RECT(1),
    ELLIPSE(2),
    KEEP(3);
    
    public static final ProtoAdapter<ShapeEntity$ShapeType> ADAPTER = null;
    private final int value;

    static {
        ADAPTER = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeType.class);
    }

    private ShapeEntity$ShapeType(int i) {
        this.value = i;
    }

    public static ShapeEntity$ShapeType fromValue(int i) {
        if (i == 0) {
            return SHAPE;
        }
        if (i == 1) {
            return RECT;
        }
        if (i != 2) {
            return i != 3 ? 0 : KEEP;
        } else {
            return ELLIPSE;
        }
    }

    public int getValue() {
        return this.value;
    }
}
