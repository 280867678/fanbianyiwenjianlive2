package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.text.b */
/* loaded from: classes4.dex */
public class C6610b {

    /* renamed from: a */
    public static final float f21332a = Float.MIN_VALUE;

    /* renamed from: b */
    public static final int f21333b = Integer.MIN_VALUE;

    /* renamed from: c */
    public static final int f21334c = 0;

    /* renamed from: d */
    public static final int f21335d = 1;

    /* renamed from: e */
    public static final int f21336e = 2;

    /* renamed from: f */
    public static final int f21337f = 0;

    /* renamed from: g */
    public static final int f21338g = 1;

    /* renamed from: h */
    public static final int f21339h = 0;

    /* renamed from: i */
    public static final int f21340i = 1;

    /* renamed from: j */
    public static final int f21341j = 2;

    /* renamed from: k */
    public final CharSequence f21342k;

    /* renamed from: l */
    public final Layout.Alignment f21343l;

    /* renamed from: m */
    public final Bitmap f21344m;

    /* renamed from: n */
    public final float f21345n;

    /* renamed from: o */
    public final int f21346o;

    /* renamed from: p */
    public final int f21347p;

    /* renamed from: q */
    public final float f21348q;

    /* renamed from: r */
    public final int f21349r;

    /* renamed from: s */
    public final float f21350s;

    /* renamed from: t */
    public final float f21351t;

    /* renamed from: u */
    public final boolean f21352u;

    /* renamed from: v */
    public final int f21353v;

    /* renamed from: w */
    public final int f21354w;

    /* renamed from: x */
    public final float f21355x;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.b$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6611a {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.b$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6612b {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.b$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC6613c {
    }

    public C6610b(Bitmap bitmap, float f, int i, float f2, int i2, float f3, float f4) {
        this(null, null, bitmap, f2, 0, i2, f, i, Integer.MIN_VALUE, Float.MIN_VALUE, f3, f4, false, -16777216);
    }

    public C6610b(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public C6610b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        this(charSequence, alignment, f, i, i2, f2, i3, f3, false, -16777216);
    }

    public C6610b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, int i4, float f4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, i4, f4, f3, Float.MIN_VALUE, false, -16777216);
    }

    public C6610b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, Integer.MIN_VALUE, Float.MIN_VALUE, f3, Float.MIN_VALUE, z, i4);
    }

    private C6610b(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5) {
        this.f21342k = charSequence;
        this.f21343l = alignment;
        this.f21344m = bitmap;
        this.f21345n = f;
        this.f21346o = i;
        this.f21347p = i2;
        this.f21348q = f2;
        this.f21349r = i3;
        this.f21350s = f4;
        this.f21351t = f5;
        this.f21352u = z;
        this.f21353v = i5;
        this.f21354w = i4;
        this.f21355x = f3;
    }
}
