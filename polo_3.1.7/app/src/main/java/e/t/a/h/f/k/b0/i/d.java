package e.t.a.h.f.k.b0.i;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;

/* loaded from: classes2.dex */
public final /* synthetic */ class d {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f13197a = new int[ShapeEntity.ShapeType.values().length];

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int[] f13198b = new int[ShapeEntity.ShapeStyle.LineCap.values().length];

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int[] f13199c = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];

    static {
        f13197a[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;
        f13197a[ShapeEntity.ShapeType.RECT.ordinal()] = 2;
        f13197a[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;
        f13197a[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;
        f13198b[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;
        f13198b[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;
        f13198b[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;
        f13199c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;
        f13199c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;
        f13199c[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;
    }
}
