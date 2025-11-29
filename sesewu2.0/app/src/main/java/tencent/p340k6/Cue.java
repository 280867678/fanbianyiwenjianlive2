package tencent.p340k6;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import java.util.Objects;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.k6.b */
/* loaded from: classes.dex */
public final class Cue {

    /* renamed from: r */
    public static final Cue f12563r;

    /* renamed from: a */
    public final CharSequence f12564a;

    /* renamed from: b */
    public final Layout.Alignment f12565b;

    /* renamed from: c */
    public final Layout.Alignment f12566c;

    /* renamed from: d */
    public final Bitmap f12567d;

    /* renamed from: e */
    public final float f12568e;

    /* renamed from: f */
    public final int f12569f;

    /* renamed from: g */
    public final int f12570g;

    /* renamed from: h */
    public final float f12571h;

    /* renamed from: i */
    public final int f12572i;

    /* renamed from: j */
    public final float f12573j;

    /* renamed from: k */
    public final float f12574k;

    /* renamed from: l */
    public final boolean f12575l;

    /* renamed from: m */
    public final int f12576m;

    /* renamed from: n */
    public final int f12577n;

    /* renamed from: o */
    public final float f12578o;

    /* renamed from: p */
    public final int f12579p;

    /* renamed from: q */
    public final float f12580q;

    static {
        C2844b bVar = new C2844b();
        bVar.f12581a = "";
        f12563r = bVar.m7456a();
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6, C2843a aVar) {
        if (charSequence == null) {
            Objects.requireNonNull(bitmap);
        } else {
            C5817h0.m2460f(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f12564a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f12564a = charSequence.toString();
        } else {
            this.f12564a = null;
        }
        this.f12565b = alignment;
        this.f12566c = alignment2;
        this.f12567d = bitmap;
        this.f12568e = f;
        this.f12569f = i;
        this.f12570g = i2;
        this.f12571h = f2;
        this.f12572i = i3;
        this.f12573j = f4;
        this.f12574k = f5;
        this.f12575l = z;
        this.f12576m = i5;
        this.f12577n = i4;
        this.f12578o = f3;
        this.f12579p = i6;
        this.f12580q = f6;
    }

    /* renamed from: a */
    public C2844b m7457a() {
        return new C2844b(this, null);
    }

    /* compiled from: Cue.java */
    /* renamed from: tencent.k6.b$b */
    /* loaded from: classes.dex */
    public static final class C2844b {

        /* renamed from: a */
        public CharSequence f12581a;

        /* renamed from: b */
        public Bitmap f12582b;

        /* renamed from: c */
        public Layout.Alignment f12583c;

        /* renamed from: d */
        public Layout.Alignment f12584d;

        /* renamed from: e */
        public float f12585e;

        /* renamed from: f */
        public int f12586f;

        /* renamed from: g */
        public int f12587g;

        /* renamed from: h */
        public float f12588h;

        /* renamed from: i */
        public int f12589i;

        /* renamed from: j */
        public int f12590j;

        /* renamed from: k */
        public float f12591k;

        /* renamed from: l */
        public float f12592l;

        /* renamed from: m */
        public float f12593m;

        /* renamed from: n */
        public boolean f12594n;

        /* renamed from: o */
        public int f12595o;

        /* renamed from: p */
        public int f12596p;

        /* renamed from: q */
        public float f12597q;

        public C2844b() {
            this.f12581a = null;
            this.f12582b = null;
            this.f12583c = null;
            this.f12584d = null;
            this.f12585e = -3.4028235E38f;
            this.f12586f = Integer.MIN_VALUE;
            this.f12587g = Integer.MIN_VALUE;
            this.f12588h = -3.4028235E38f;
            this.f12589i = Integer.MIN_VALUE;
            this.f12590j = Integer.MIN_VALUE;
            this.f12591k = -3.4028235E38f;
            this.f12592l = -3.4028235E38f;
            this.f12593m = -3.4028235E38f;
            this.f12594n = false;
            this.f12595o = -16777216;
            this.f12596p = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        public Cue m7456a() {
            return new Cue(this.f12581a, this.f12583c, this.f12584d, this.f12582b, this.f12585e, this.f12586f, this.f12587g, this.f12588h, this.f12589i, this.f12590j, this.f12591k, this.f12592l, this.f12593m, this.f12594n, this.f12595o, this.f12596p, this.f12597q, null);
        }

        public C2844b(Cue bVar, C2843a aVar) {
            this.f12581a = bVar.f12564a;
            this.f12582b = bVar.f12567d;
            this.f12583c = bVar.f12565b;
            this.f12584d = bVar.f12566c;
            this.f12585e = bVar.f12568e;
            this.f12586f = bVar.f12569f;
            this.f12587g = bVar.f12570g;
            this.f12588h = bVar.f12571h;
            this.f12589i = bVar.f12572i;
            this.f12590j = bVar.f12577n;
            this.f12591k = bVar.f12578o;
            this.f12592l = bVar.f12573j;
            this.f12593m = bVar.f12574k;
            this.f12594n = bVar.f12575l;
            this.f12595o = bVar.f12576m;
            this.f12596p = bVar.f12579p;
            this.f12597q = bVar.f12580q;
        }
    }
}
