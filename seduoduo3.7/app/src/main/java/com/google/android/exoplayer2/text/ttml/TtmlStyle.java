package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class TtmlStyle {
    @Nullable

    /* renamed from: a */
    public String f18330a;

    /* renamed from: b */
    public int f18331b;

    /* renamed from: c */
    public boolean f18332c;

    /* renamed from: d */
    public int f18333d;

    /* renamed from: e */
    public boolean f18334e;

    /* renamed from: k */
    public float f18340k;
    @Nullable

    /* renamed from: l */
    public String f18341l;
    @Nullable

    /* renamed from: o */
    public Layout.Alignment f18344o;
    @Nullable

    /* renamed from: p */
    public Layout.Alignment f18345p;
    @Nullable

    /* renamed from: r */
    public TextEmphasis f18347r;

    /* renamed from: f */
    public int f18335f = -1;

    /* renamed from: g */
    public int f18336g = -1;

    /* renamed from: h */
    public int f18337h = -1;

    /* renamed from: i */
    public int f18338i = -1;

    /* renamed from: j */
    public int f18339j = -1;

    /* renamed from: m */
    public int f18342m = -1;

    /* renamed from: n */
    public int f18343n = -1;

    /* renamed from: q */
    public int f18346q = -1;

    /* renamed from: s */
    public float f18348s = Float.MAX_VALUE;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FontSizeUnit {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RubyType {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StyleFlags {
    }

    /* renamed from: a */
    public TtmlStyle m26736a(boolean z) {
        this.f18337h = z ? 1 : 0;
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m26730b(boolean z) {
        this.f18338i = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m26727c(boolean z) {
        this.f18335f = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public TtmlStyle m26725d(int i) {
        this.f18343n = i;
        return this;
    }

    /* renamed from: e */
    public TtmlStyle m26721e(boolean z) {
        this.f18336g = z ? 1 : 0;
        return this;
    }

    @Nullable
    /* renamed from: f */
    public String m26720f() {
        return this.f18341l;
    }

    @Nullable
    /* renamed from: g */
    public Layout.Alignment m26719g() {
        return this.f18345p;
    }

    /* renamed from: h */
    public int m26718h() {
        return this.f18343n;
    }

    /* renamed from: i */
    public int m26717i() {
        return this.f18342m;
    }

    /* renamed from: j */
    public float m26716j() {
        return this.f18348s;
    }

    /* renamed from: k */
    public int m26715k() {
        if (this.f18337h == -1 && this.f18338i == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f18337h == 1 ? 1 : 0;
        if (this.f18338i == 1) {
            i = 2;
        }
        return i2 | i;
    }

    @Nullable
    /* renamed from: l */
    public Layout.Alignment m26714l() {
        return this.f18344o;
    }

    /* renamed from: m */
    public boolean m26713m() {
        return this.f18346q == 1;
    }

    @Nullable
    /* renamed from: n */
    public TextEmphasis m26712n() {
        return this.f18347r;
    }

    /* renamed from: o */
    public boolean m26711o() {
        return this.f18334e;
    }

    /* renamed from: p */
    public boolean m26710p() {
        return this.f18332c;
    }

    /* renamed from: q */
    public boolean m26709q() {
        return this.f18335f == 1;
    }

    /* renamed from: r */
    public boolean m26708r() {
        return this.f18336g == 1;
    }

    /* renamed from: a */
    public TtmlStyle m26737a(@Nullable String str) {
        this.f18330a = str;
        return this;
    }

    /* renamed from: b */
    public int m26735b() {
        if (this.f18332c) {
            return this.f18331b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    /* renamed from: c */
    public String m26729c() {
        return this.f18330a;
    }

    /* renamed from: d */
    public TtmlStyle m26724d(boolean z) {
        this.f18346q = z ? 1 : 0;
        return this;
    }

    /* renamed from: e */
    public TtmlStyle m26722e(int i) {
        this.f18342m = i;
        return this;
    }

    /* renamed from: a */
    public int m26744a() {
        if (this.f18334e) {
            return this.f18333d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: c */
    public TtmlStyle m26728c(int i) {
        this.f18339j = i;
        return this;
    }

    /* renamed from: d */
    public float m26726d() {
        return this.f18340k;
    }

    /* renamed from: e */
    public int m26723e() {
        return this.f18339j;
    }

    /* renamed from: b */
    public TtmlStyle m26733b(int i) {
        this.f18331b = i;
        this.f18332c = true;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m26742a(int i) {
        this.f18333d = i;
        this.f18334e = true;
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m26734b(float f) {
        this.f18348s = f;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m26739a(@Nullable TtmlStyle ttmlStyle) {
        m26738a(ttmlStyle, true);
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m26731b(@Nullable String str) {
        this.f18341l = str;
        return this;
    }

    /* renamed from: a */
    public final TtmlStyle m26738a(@Nullable TtmlStyle ttmlStyle, boolean z) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ttmlStyle != null) {
            if (!this.f18332c && ttmlStyle.f18332c) {
                m26733b(ttmlStyle.f18331b);
            }
            if (this.f18337h == -1) {
                this.f18337h = ttmlStyle.f18337h;
            }
            if (this.f18338i == -1) {
                this.f18338i = ttmlStyle.f18338i;
            }
            if (this.f18330a == null && (str = ttmlStyle.f18330a) != null) {
                this.f18330a = str;
            }
            if (this.f18335f == -1) {
                this.f18335f = ttmlStyle.f18335f;
            }
            if (this.f18336g == -1) {
                this.f18336g = ttmlStyle.f18336g;
            }
            if (this.f18343n == -1) {
                this.f18343n = ttmlStyle.f18343n;
            }
            if (this.f18344o == null && (alignment2 = ttmlStyle.f18344o) != null) {
                this.f18344o = alignment2;
            }
            if (this.f18345p == null && (alignment = ttmlStyle.f18345p) != null) {
                this.f18345p = alignment;
            }
            if (this.f18346q == -1) {
                this.f18346q = ttmlStyle.f18346q;
            }
            if (this.f18339j == -1) {
                this.f18339j = ttmlStyle.f18339j;
                this.f18340k = ttmlStyle.f18340k;
            }
            if (this.f18347r == null) {
                this.f18347r = ttmlStyle.f18347r;
            }
            if (this.f18348s == Float.MAX_VALUE) {
                this.f18348s = ttmlStyle.f18348s;
            }
            if (z && !this.f18334e && ttmlStyle.f18334e) {
                m26742a(ttmlStyle.f18333d);
            }
            if (z && this.f18342m == -1 && (i = ttmlStyle.f18342m) != -1) {
                this.f18342m = i;
            }
        }
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m26732b(@Nullable Layout.Alignment alignment) {
        this.f18344o = alignment;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m26741a(@Nullable Layout.Alignment alignment) {
        this.f18345p = alignment;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m26740a(@Nullable TextEmphasis textEmphasis) {
        this.f18347r = textEmphasis;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m26743a(float f) {
        this.f18340k = f;
        return this;
    }
}
