package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.ShapeEntity;

/* loaded from: classes2.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a = new int[ShapeEntity.ShapeType.values().length];
    public static final /* synthetic */ int[] b = new int[ShapeEntity.ShapeStyle.LineCap.values().length];
    public static final /* synthetic */ int[] c = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];

    static {
        a[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;
        a[ShapeEntity.ShapeType.RECT.ordinal()] = 2;
        a[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;
        a[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;
        b[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;
        b[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;
        b[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;
        c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;
        c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;
        c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;
    }
}
