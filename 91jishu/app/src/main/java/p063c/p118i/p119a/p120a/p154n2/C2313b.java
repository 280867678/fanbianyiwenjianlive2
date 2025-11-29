package p063c.p118i.p119a.p120a.p154n2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.b */
/* loaded from: classes.dex */
public final class C2313b {

    /* renamed from: a */
    public static final C2313b f9807a = new C2313b(-1, -16777216, 0, 0, -1, null);

    /* renamed from: b */
    public final int f9808b;

    /* renamed from: c */
    public final int f9809c;

    /* renamed from: d */
    public final int f9810d;

    /* renamed from: e */
    public final int f9811e;

    /* renamed from: f */
    public final int f9812f;

    /* renamed from: g */
    public final Typeface f9813g;

    public C2313b(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f9808b = i;
        this.f9809c = i2;
        this.f9810d = i3;
        this.f9811e = i4;
        this.f9812f = i5;
        this.f9813g = typeface;
    }

    /* renamed from: a */
    public static C2313b m18145a(CaptioningManager.CaptionStyle captionStyle) {
        return C2476p0.f10472a >= 21 ? m18143c(captionStyle) : m18144b(captionStyle);
    }

    /* renamed from: b */
    private static C2313b m18144b(CaptioningManager.CaptionStyle captionStyle) {
        return new C2313b(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    private static C2313b m18143c(CaptioningManager.CaptionStyle captionStyle) {
        return new C2313b(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f9807a.f9808b, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f9807a.f9809c, captionStyle.hasWindowColor() ? captionStyle.windowColor : f9807a.f9810d, captionStyle.hasEdgeType() ? captionStyle.edgeType : f9807a.f9811e, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f9807a.f9812f, captionStyle.getTypeface());
    }
}
