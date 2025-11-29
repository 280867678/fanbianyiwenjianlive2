package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.ShapeEntity;
import kotlin.AbstractC19741t;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3})
/* renamed from: com.opensource.svgaplayer.entities.d */
/* loaded from: classes4.dex */
public final /* synthetic */ class C11171d {

    /* renamed from: a */
    public static final /* synthetic */ int[] f38193a = new int[ShapeEntity.ShapeType.values().length];

    /* renamed from: b */
    public static final /* synthetic */ int[] f38194b = new int[ShapeEntity.ShapeStyle.LineCap.values().length];

    /* renamed from: c */
    public static final /* synthetic */ int[] f38195c = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];

    static {
        f38193a[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;
        f38193a[ShapeEntity.ShapeType.RECT.ordinal()] = 2;
        f38193a[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;
        f38193a[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;
        f38194b[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;
        f38194b[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;
        f38194b[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;
        f38195c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;
        f38195c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;
        f38195c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;
    }
}
