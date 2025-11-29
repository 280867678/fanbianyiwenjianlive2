package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireEnum;

public enum ShapeEntity$ShapeStyle$LineCap implements WireEnum {
    LineCap_BUTT(0),
    LineCap_ROUND(1),
    LineCap_SQUARE(2);
    
    public static final ProtoAdapter<ShapeEntity$ShapeStyle$LineCap> ADAPTER = null;
    private final int value;

    static {
        ADAPTER = ProtoAdapter.newEnumAdapter(ShapeEntity$ShapeStyle$LineCap.class);
    }

    private ShapeEntity$ShapeStyle$LineCap(int i) {
        this.value = i;
    }

    public static ShapeEntity$ShapeStyle$LineCap fromValue(int i) {
        if (i == 0) {
            return LineCap_BUTT;
        }
        if (i != 1) {
            return i != 2 ? 0 : LineCap_SQUARE;
        } else {
            return LineCap_ROUND;
        }
    }

    public int getValue() {
        return this.value;
    }
}
