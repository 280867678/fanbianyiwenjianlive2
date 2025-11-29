package e.j.a.a.s0;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import e.j.a.a.w0.i0;

/* compiled from: CaptionStyleCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g  reason: collision with root package name */
    public static final a f10376g = new a(-1, -16777216, 0, 0, -1, null);

    /* renamed from: a  reason: collision with root package name */
    public final int f10377a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10378b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10379c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10380d;

    /* renamed from: e  reason: collision with root package name */
    public final int f10381e;

    /* renamed from: f  reason: collision with root package name */
    public final Typeface f10382f;

    public a(int i2, int i3, int i4, int i5, int i6, Typeface typeface) {
        this.f10377a = i2;
        this.f10378b = i3;
        this.f10379c = i4;
        this.f10380d = i5;
        this.f10381e = i6;
        this.f10382f = typeface;
    }

    @TargetApi(19)
    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        if (i0.f10860a >= 21) {
            return c(captionStyle);
        }
        return b(captionStyle);
    }

    @TargetApi(19)
    public static a b(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    public static a c(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f10376g.f10377a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f10376g.f10378b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f10376g.f10379c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f10376g.f10380d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f10376g.f10381e, captionStyle.getTypeface());
    }
}
