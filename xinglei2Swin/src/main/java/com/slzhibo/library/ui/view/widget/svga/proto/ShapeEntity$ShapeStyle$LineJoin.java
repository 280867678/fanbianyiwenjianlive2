package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireEnum;

public enum ShapeEntity$ShapeStyle$LineJoin implements WireEnum {
    LineJoin_MITER(0),
    LineJoin_ROUND(1),
    LineJoin_BEVEL(2);
    
    public static final ProtoAdapter<ShapeEntity$ShapeStyle$LineJoin> ADAPTER = null;
    private final int value;

    static {
        ADAPTER = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeStyle$LineJoin.class);
    }

    private ShapeEntity$ShapeStyle$LineJoin(int i) {
        this.value = i;
    }

    public static ShapeEntity$ShapeStyle$LineJoin fromValue(int i) {
        if (i == 0) {
            return LineJoin_MITER;
        }
        if (i != 1) {
            return i != 2 ? 0 : LineJoin_BEVEL;
        } else {
            return LineJoin_ROUND;
        }
    }

    public int getValue() {
        return this.value;
    }
}
