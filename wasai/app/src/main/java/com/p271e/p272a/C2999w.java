package com.p271e.p272a;

import android.graphics.Bitmap;
import android.net.Uri;
import com.p271e.p272a.Picasso;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: Request.java */
/* renamed from: com.e.a.w */
/* loaded from: classes.dex */
public final class C2999w {

    /* renamed from: s */
    private static final long f14764s = TimeUnit.SECONDS.toNanos(5);

    /* renamed from: a */
    int f14765a;

    /* renamed from: b */
    long f14766b;

    /* renamed from: c */
    int f14767c;

    /* renamed from: d */
    public final Uri f14768d;

    /* renamed from: e */
    public final int f14769e;

    /* renamed from: f */
    public final String f14770f;

    /* renamed from: g */
    public final List<AbstractC2959ac> f14771g;

    /* renamed from: h */
    public final int f14772h;

    /* renamed from: i */
    public final int f14773i;

    /* renamed from: j */
    public final boolean f14774j;

    /* renamed from: k */
    public final boolean f14775k;

    /* renamed from: l */
    public final boolean f14776l;

    /* renamed from: m */
    public final float f14777m;

    /* renamed from: n */
    public final float f14778n;

    /* renamed from: o */
    public final float f14779o;

    /* renamed from: p */
    public final boolean f14780p;

    /* renamed from: q */
    public final Bitmap.Config f14781q;

    /* renamed from: r */
    public final Picasso.EnumC2995e f14782r;

    private C2999w(Uri uri, int i, String str, List<AbstractC2959ac> list, int i2, int i3, boolean z, boolean z2, boolean z3, float f, float f2, float f3, boolean z4, Bitmap.Config config, Picasso.EnumC2995e eVar) {
        this.f14768d = uri;
        this.f14769e = i;
        this.f14770f = str;
        if (list == null) {
            this.f14771g = null;
        } else {
            this.f14771g = Collections.unmodifiableList(list);
        }
        this.f14772h = i2;
        this.f14773i = i3;
        this.f14774j = z;
        this.f14775k = z2;
        this.f14776l = z3;
        this.f14777m = f;
        this.f14778n = f2;
        this.f14779o = f3;
        this.f14780p = z4;
        this.f14781q = config;
        this.f14782r = eVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i = this.f14769e;
        if (i > 0) {
            sb.append(i);
        } else {
            sb.append(this.f14768d);
        }
        List<AbstractC2959ac> list = this.f14771g;
        if (list != null && !list.isEmpty()) {
            for (AbstractC2959ac acVar : this.f14771g) {
                sb.append(' ');
                sb.append(acVar.m10215a());
            }
        }
        if (this.f14770f != null) {
            sb.append(" stableKey(");
            sb.append(this.f14770f);
            sb.append(')');
        }
        if (this.f14772h > 0) {
            sb.append(" resize(");
            sb.append(this.f14772h);
            sb.append(',');
            sb.append(this.f14773i);
            sb.append(')');
        }
        if (this.f14774j) {
            sb.append(" centerCrop");
        }
        if (this.f14775k) {
            sb.append(" centerInside");
        }
        if (this.f14777m != 0.0f) {
            sb.append(" rotation(");
            sb.append(this.f14777m);
            if (this.f14780p) {
                sb.append(" @ ");
                sb.append(this.f14778n);
                sb.append(',');
                sb.append(this.f14779o);
            }
            sb.append(')');
        }
        if (this.f14781q != null) {
            sb.append(' ');
            sb.append(this.f14781q);
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m10077a() {
        long nanoTime = System.nanoTime() - this.f14766b;
        if (nanoTime > f14764s) {
            return m10076b() + '+' + TimeUnit.NANOSECONDS.toSeconds(nanoTime) + 's';
        }
        return m10076b() + '+' + TimeUnit.NANOSECONDS.toMillis(nanoTime) + "ms";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m10076b() {
        return "[R" + this.f14765a + ']';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m10075c() {
        Uri uri = this.f14768d;
        if (uri != null) {
            return String.valueOf(uri.getPath());
        }
        return Integer.toHexString(this.f14769e);
    }

    /* renamed from: d */
    public boolean m10074d() {
        return (this.f14772h == 0 && this.f14773i == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m10073e() {
        return m10072f() || m10071g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m10072f() {
        return m10074d() || this.f14777m != 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m10071g() {
        return this.f14771g != null;
    }

    /* compiled from: Request.java */
    /* renamed from: com.e.a.w$a */
    /* loaded from: classes.dex */
    public static final class C3001a {

        /* renamed from: a */
        private Uri f14783a;

        /* renamed from: b */
        private int f14784b;

        /* renamed from: c */
        private String f14785c;

        /* renamed from: d */
        private int f14786d;

        /* renamed from: e */
        private int f14787e;

        /* renamed from: f */
        private boolean f14788f;

        /* renamed from: g */
        private boolean f14789g;

        /* renamed from: h */
        private boolean f14790h;

        /* renamed from: i */
        private float f14791i;

        /* renamed from: j */
        private float f14792j;

        /* renamed from: k */
        private float f14793k;

        /* renamed from: l */
        private boolean f14794l;

        /* renamed from: m */
        private List<AbstractC2959ac> f14795m;

        /* renamed from: n */
        private Bitmap.Config f14796n;

        /* renamed from: o */
        private Picasso.EnumC2995e f14797o;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3001a(Uri uri, int i, Bitmap.Config config) {
            this.f14783a = uri;
            this.f14784b = i;
            this.f14796n = config;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m10070a() {
            return (this.f14783a == null && this.f14784b == 0) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public boolean m10067b() {
            return (this.f14786d == 0 && this.f14787e == 0) ? false : true;
        }

        /* renamed from: a */
        public C3001a m10069a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            } else if (i2 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            } else if (i2 == 0 && i == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            } else {
                this.f14786d = i;
                this.f14787e = i2;
                return this;
            }
        }

        /* renamed from: c */
        public C3001a m10066c() {
            if (!this.f14789g) {
                this.f14788f = true;
                return this;
            }
            throw new IllegalStateException("Center crop can not be used after calling centerInside");
        }

        /* renamed from: d */
        public C3001a m10065d() {
            if (!this.f14788f) {
                this.f14789g = true;
                return this;
            }
            throw new IllegalStateException("Center inside can not be used after calling centerCrop");
        }

        /* renamed from: a */
        public C3001a m10068a(Picasso.EnumC2995e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("Priority invalid.");
            } else if (this.f14797o == null) {
                this.f14797o = eVar;
                return this;
            } else {
                throw new IllegalStateException("Priority already set.");
            }
        }

        /* renamed from: e */
        public C2999w m10064e() {
            if (this.f14789g && this.f14788f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            } else if (this.f14788f && this.f14786d == 0 && this.f14787e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            } else if (this.f14789g && this.f14786d == 0 && this.f14787e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            } else {
                if (this.f14797o == null) {
                    this.f14797o = Picasso.EnumC2995e.NORMAL;
                }
                return new C2999w(this.f14783a, this.f14784b, this.f14785c, this.f14795m, this.f14786d, this.f14787e, this.f14788f, this.f14789g, this.f14790h, this.f14791i, this.f14792j, this.f14793k, this.f14794l, this.f14796n, this.f14797o);
            }
        }
    }
}
