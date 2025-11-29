package p063c.p120j.p121a.p122a.p156n2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.b */
/* loaded from: classes.dex */
public final class C2337b {

    /* renamed from: a */
    public static final C2337b f9835a = new C2337b(-1, -16777216, 0, 0, -1, null);

    /* renamed from: b */
    public final int f9836b;

    /* renamed from: c */
    public final int f9837c;

    /* renamed from: d */
    public final int f9838d;

    /* renamed from: e */
    public final int f9839e;

    /* renamed from: f */
    public final int f9840f;

    /* renamed from: g */
    public final Typeface f9841g;

    public C2337b(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f9836b = i;
        this.f9837c = i2;
        this.f9838d = i3;
        this.f9839e = i4;
        this.f9840f = i5;
        this.f9841g = typeface;
    }

    /* renamed from: a */
    public static C2337b m19152a(CaptioningManager.CaptionStyle captionStyle) {
        return C2500p0.f10500a >= 21 ? m19150c(captionStyle) : m19151b(captionStyle);
    }

    /* renamed from: b */
    private static C2337b m19151b(CaptioningManager.CaptionStyle captionStyle) {
        return new C2337b(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    private static C2337b m19150c(CaptioningManager.CaptionStyle captionStyle) {
        return new C2337b(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f9835a.f9836b, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f9835a.f9837c, captionStyle.hasWindowColor() ? captionStyle.windowColor : f9835a.f9838d, captionStyle.hasEdgeType() ? captionStyle.edgeType : f9835a.f9839e, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f9835a.f9840f, captionStyle.getTypeface());
    }
}
