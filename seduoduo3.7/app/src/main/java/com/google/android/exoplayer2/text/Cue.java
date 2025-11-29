package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Cue {

    /* renamed from: a */
    public static final Cue f18010a = new Builder().m26970a("").m26976a();
    @Nullable

    /* renamed from: b */
    public final CharSequence f18011b;
    @Nullable

    /* renamed from: c */
    public final Layout.Alignment f18012c;
    @Nullable

    /* renamed from: d */
    public final Layout.Alignment f18013d;
    @Nullable

    /* renamed from: e */
    public final Bitmap f18014e;

    /* renamed from: f */
    public final float f18015f;

    /* renamed from: g */
    public final int f18016g;

    /* renamed from: h */
    public final int f18017h;

    /* renamed from: i */
    public final float f18018i;

    /* renamed from: j */
    public final int f18019j;

    /* renamed from: k */
    public final float f18020k;

    /* renamed from: l */
    public final float f18021l;

    /* renamed from: m */
    public final boolean f18022m;

    /* renamed from: n */
    public final int f18023n;

    /* renamed from: o */
    public final int f18024o;

    /* renamed from: p */
    public final float f18025p;

    /* renamed from: q */
    public final int f18026q;

    /* renamed from: r */
    public final float f18027r;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AnchorType {
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        @Nullable

        /* renamed from: a */
        public CharSequence f18028a;
        @Nullable

        /* renamed from: b */
        public Bitmap f18029b;
        @Nullable

        /* renamed from: c */
        public Layout.Alignment f18030c;
        @Nullable

        /* renamed from: d */
        public Layout.Alignment f18031d;

        /* renamed from: e */
        public float f18032e;

        /* renamed from: f */
        public int f18033f;

        /* renamed from: g */
        public int f18034g;

        /* renamed from: h */
        public float f18035h;

        /* renamed from: i */
        public int f18036i;

        /* renamed from: j */
        public int f18037j;

        /* renamed from: k */
        public float f18038k;

        /* renamed from: l */
        public float f18039l;

        /* renamed from: m */
        public float f18040m;

        /* renamed from: n */
        public boolean f18041n;
        @ColorInt

        /* renamed from: o */
        public int f18042o;

        /* renamed from: p */
        public int f18043p;

        /* renamed from: q */
        public float f18044q;

        /* renamed from: a */
        public Builder m26970a(CharSequence charSequence) {
            this.f18028a = charSequence;
            return this;
        }

        /* renamed from: b */
        public Builder m26965b(@Nullable Layout.Alignment alignment) {
            this.f18030c = alignment;
            return this;
        }

        /* renamed from: c */
        public int m26964c() {
            return this.f18034g;
        }

        /* renamed from: d */
        public int m26961d() {
            return this.f18036i;
        }

        @Nullable
        /* renamed from: e */
        public CharSequence m26958e() {
            return this.f18028a;
        }

        public Builder() {
            this.f18028a = null;
            this.f18029b = null;
            this.f18030c = null;
            this.f18031d = null;
            this.f18032e = -3.4028235E38f;
            this.f18033f = Integer.MIN_VALUE;
            this.f18034g = Integer.MIN_VALUE;
            this.f18035h = -3.4028235E38f;
            this.f18036i = Integer.MIN_VALUE;
            this.f18037j = Integer.MIN_VALUE;
            this.f18038k = -3.4028235E38f;
            this.f18039l = -3.4028235E38f;
            this.f18040m = -3.4028235E38f;
            this.f18041n = false;
            this.f18042o = WebView.NIGHT_MODE_COLOR;
            this.f18043p = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        public Builder m26972a(Bitmap bitmap) {
            this.f18029b = bitmap;
            return this;
        }

        /* renamed from: b */
        public Builder m26968b(float f) {
            this.f18035h = f;
            return this;
        }

        /* renamed from: c */
        public Builder m26962c(int i) {
            this.f18043p = i;
            return this;
        }

        /* renamed from: d */
        public Builder m26960d(float f) {
            this.f18039l = f;
            return this;
        }

        /* renamed from: a */
        public Builder m26971a(@Nullable Layout.Alignment alignment) {
            this.f18031d = alignment;
            return this;
        }

        /* renamed from: b */
        public Builder m26966b(int i) {
            this.f18036i = i;
            return this;
        }

        /* renamed from: c */
        public Builder m26963c(float f) {
            this.f18044q = f;
            return this;
        }

        /* renamed from: d */
        public Builder m26959d(@ColorInt int i) {
            this.f18042o = i;
            this.f18041n = true;
            return this;
        }

        /* renamed from: a */
        public Builder m26974a(float f, int i) {
            this.f18032e = f;
            this.f18033f = i;
            return this;
        }

        /* renamed from: b */
        public Builder m26967b(float f, int i) {
            this.f18038k = f;
            this.f18037j = i;
            return this;
        }

        /* renamed from: a */
        public Builder m26973a(int i) {
            this.f18034g = i;
            return this;
        }

        /* renamed from: b */
        public Builder m26969b() {
            this.f18041n = false;
            return this;
        }

        /* renamed from: a */
        public Builder m26975a(float f) {
            this.f18040m = f;
            return this;
        }

        /* renamed from: a */
        public Cue m26976a() {
            return new Cue(this.f18028a, this.f18030c, this.f18031d, this.f18029b, this.f18032e, this.f18033f, this.f18034g, this.f18035h, this.f18036i, this.f18037j, this.f18038k, this.f18039l, this.f18040m, this.f18041n, this.f18042o, this.f18043p, this.f18044q);
        }

        public Builder(Cue cue) {
            this.f18028a = cue.f18011b;
            this.f18029b = cue.f18014e;
            this.f18030c = cue.f18012c;
            this.f18031d = cue.f18013d;
            this.f18032e = cue.f18015f;
            this.f18033f = cue.f18016g;
            this.f18034g = cue.f18017h;
            this.f18035h = cue.f18018i;
            this.f18036i = cue.f18019j;
            this.f18037j = cue.f18024o;
            this.f18038k = cue.f18025p;
            this.f18039l = cue.f18020k;
            this.f18040m = cue.f18021l;
            this.f18041n = cue.f18022m;
            this.f18042o = cue.f18023n;
            this.f18043p = cue.f18026q;
            this.f18044q = cue.f18027r;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LineType {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TextSizeType {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface VerticalType {
    }

    /* renamed from: a */
    public Builder m26977a() {
        return new Builder();
    }

    public Cue(@Nullable CharSequence charSequence, @Nullable Layout.Alignment alignment, @Nullable Layout.Alignment alignment2, @Nullable Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        if (charSequence == null) {
            Assertions.m25717a(bitmap);
        } else {
            Assertions.m25714a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f18011b = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f18011b = charSequence.toString();
        } else {
            this.f18011b = null;
        }
        this.f18012c = alignment;
        this.f18013d = alignment2;
        this.f18014e = bitmap;
        this.f18015f = f;
        this.f18016g = i;
        this.f18017h = i2;
        this.f18018i = f2;
        this.f18019j = i3;
        this.f18020k = f4;
        this.f18021l = f5;
        this.f18022m = z;
        this.f18023n = i5;
        this.f18024o = i4;
        this.f18025p = f3;
        this.f18026q = i6;
        this.f18027r = f6;
    }
}
