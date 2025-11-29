package p067e.p170j.p171a.p172a.p205s0;

import android.graphics.Bitmap;
import android.text.Layout;

/* renamed from: e.j.a.a.s0.b */
/* loaded from: classes.dex */
public class Cue {

    /* renamed from: b */
    public final CharSequence f15732b;

    /* renamed from: c */
    public final Layout.Alignment f15733c;

    /* renamed from: d */
    public final Bitmap f15734d;

    /* renamed from: e */
    public final float f15735e;

    /* renamed from: f */
    public final int f15736f;

    /* renamed from: g */
    public final int f15737g;

    /* renamed from: h */
    public final float f15738h;

    /* renamed from: i */
    public final int f15739i;

    /* renamed from: j */
    public final float f15740j;

    /* renamed from: k */
    public final float f15741k;

    /* renamed from: l */
    public final boolean f15742l;

    /* renamed from: m */
    public final int f15743m;

    /* renamed from: n */
    public final int f15744n;

    /* renamed from: o */
    public final float f15745o;

    public Cue(Bitmap bitmap, float f, int i, float f2, int i2, float f3, float f4) {
        this(null, null, bitmap, f2, 0, i2, f, i, Integer.MIN_VALUE, Float.MIN_VALUE, f3, f4, false, -16777216);
    }

    public Cue(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        this(charSequence, alignment, f, i, i2, f2, i3, f3, false, -16777216);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, int i4, float f4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, i4, f4, f3, Float.MIN_VALUE, false, -16777216);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, Integer.MIN_VALUE, Float.MIN_VALUE, f3, Float.MIN_VALUE, z, i4);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5) {
        this.f15732b = charSequence;
        this.f15733c = alignment;
        this.f15734d = bitmap;
        this.f15735e = f;
        this.f15736f = i;
        this.f15737g = i2;
        this.f15738h = f2;
        this.f15739i = i3;
        this.f15740j = f4;
        this.f15741k = f5;
        this.f15742l = z;
        this.f15743m = i5;
        this.f15744n = i4;
        this.f15745o = f3;
    }
}
