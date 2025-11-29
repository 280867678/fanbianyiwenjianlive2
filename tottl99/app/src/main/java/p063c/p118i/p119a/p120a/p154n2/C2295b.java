package p063c.p118i.p119a.p120a.p154n2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.b */
/* loaded from: classes.dex */
public final class C2295b {

    /* renamed from: a */
    public static final C2295b f9801a = new C2295b(-1, -16777216, 0, 0, -1, null);

    /* renamed from: b */
    public final int f9802b;

    /* renamed from: c */
    public final int f9803c;

    /* renamed from: d */
    public final int f9804d;

    /* renamed from: e */
    public final int f9805e;

    /* renamed from: f */
    public final int f9806f;

    /* renamed from: g */
    public final Typeface f9807g;

    public C2295b(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f9802b = i;
        this.f9803c = i2;
        this.f9804d = i3;
        this.f9805e = i4;
        this.f9806f = i5;
        this.f9807g = typeface;
    }

    /* renamed from: a */
    public static C2295b m11062a(CaptioningManager.CaptionStyle captionStyle) {
        return C2458p0.f10466a >= 21 ? m11064c(captionStyle) : m11063b(captionStyle);
    }

    /* renamed from: b */
    private static C2295b m11063b(CaptioningManager.CaptionStyle captionStyle) {
        return new C2295b(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    private static C2295b m11064c(CaptioningManager.CaptionStyle captionStyle) {
        return new C2295b(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f9801a.f9802b, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f9801a.f9803c, captionStyle.hasWindowColor() ? captionStyle.windowColor : f9801a.f9804d, captionStyle.hasEdgeType() ? captionStyle.edgeType : f9801a.f9805e, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f9801a.f9806f, captionStyle.getTypeface());
    }
}
