package mtopsdk.network.domain;

import android.text.TextUtils;
import f.d.h.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f12933a;

    /* renamed from: b  reason: collision with root package name */
    public final String f12934b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f12935c;

    /* renamed from: d  reason: collision with root package name */
    public final f f12936d;

    /* renamed from: e  reason: collision with root package name */
    public final String f12937e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12938f;

    /* renamed from: g  reason: collision with root package name */
    public final int f12939g;

    /* renamed from: h  reason: collision with root package name */
    public final int f12940h;
    @Deprecated

    /* renamed from: i  reason: collision with root package name */
    public final int f12941i;

    /* renamed from: j  reason: collision with root package name */
    public final String f12942j;

    /* renamed from: k  reason: collision with root package name */
    public final String f12943k;
    public final String l;
    public final int m;
    public final Object n;
    public final String o;
    public String p;

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f12944a;

        /* renamed from: b  reason: collision with root package name */
        String f12945b;

        /* renamed from: c  reason: collision with root package name */
        Map<String, String> f12946c;

        /* renamed from: d  reason: collision with root package name */
        f f12947d;

        /* renamed from: e  reason: collision with root package name */
        String f12948e;

        /* renamed from: f  reason: collision with root package name */
        int f12949f;

        /* renamed from: g  reason: collision with root package name */
        int f12950g;

        /* renamed from: h  reason: collision with root package name */
        int f12951h;
        @Deprecated

        /* renamed from: i  reason: collision with root package name */
        int f12952i;

        /* renamed from: j  reason: collision with root package name */
        String f12953j;

        /* renamed from: k  reason: collision with root package name */
        String f12954k;
        String l;
        int m;
        Object n;
        String o;

        public a a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.f12946c.put(str, str2);
            }
            return this;
        }

        public a b(int i2) {
            if (i2 > 0) {
                this.f12949f = i2;
            }
            return this;
        }

        public a c(String str) {
            this.l = str;
            return this;
        }

        public a d(int i2) {
            if (i2 > 0) {
                this.f12950g = i2;
            }
            return this;
        }

        public a e(String str) {
            this.f12946c.remove(str);
            return this;
        }

        public a f(String str) {
            this.f12948e = str;
            return this;
        }

        public a g(String str) {
            if (str != null) {
                this.f12944a = str;
                return this;
            }
            throw new IllegalArgumentException("url == null");
        }

        public a() {
            this.f12949f = 15000;
            this.f12950g = 15000;
            this.f12945b = "GET";
            this.f12946c = new HashMap();
        }

        public a b(String str) {
            this.f12954k = str;
            return this;
        }

        public a c(int i2) {
            this.m = i2;
            return this;
        }

        public a d(String str) {
            this.f12953j = str;
            return this;
        }

        public a e(int i2) {
            this.f12951h = i2;
            return this;
        }

        public a a(Map<String, String> map) {
            if (map != null) {
                this.f12946c = map;
            }
            return this;
        }

        @Deprecated
        public a a(int i2) {
            this.f12952i = i2;
            return this;
        }

        public a a(Object obj) {
            this.n = obj;
            return this;
        }

        public a a(String str) {
            this.o = str;
            return this;
        }

        private a(d dVar) {
            this.f12949f = 15000;
            this.f12950g = 15000;
            this.f12944a = dVar.f12933a;
            this.f12945b = dVar.f12934b;
            this.f12947d = dVar.f12936d;
            this.f12946c = dVar.f12935c;
            this.f12948e = dVar.f12937e;
            this.f12949f = dVar.f12938f;
            this.f12950g = dVar.f12939g;
            this.f12951h = dVar.f12940h;
            this.f12952i = dVar.f12941i;
            this.f12953j = dVar.f12942j;
            this.f12954k = dVar.f12943k;
            this.l = dVar.l;
            this.n = dVar.n;
            this.o = dVar.o;
        }

        public a a(f fVar) {
            return a(a.b.POST, fVar);
        }

        public a a(String str, f fVar) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            } else if (fVar != null || !f.d.h.b.a(str)) {
                this.f12945b = str;
                this.f12947d = fVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        public d a() {
            if (this.f12944a != null) {
                return new d(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public interface b {
        public static final int DAILY = 2;
        public static final int ONLINE = 0;
        public static final int PRE = 1;

        /* compiled from: Request.java */
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface a {
        }
    }

    public final String a(String str) {
        return this.f12935c.get(str);
    }

    public final a b() {
        return new a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("Request{ url=");
        sb.append(this.f12933a);
        sb.append(", method=");
        sb.append(this.f12934b);
        sb.append(", appKey=");
        sb.append(this.f12943k);
        sb.append(", authCode=");
        sb.append(this.l);
        sb.append(", headers=");
        sb.append(this.f12935c);
        sb.append(", body=");
        sb.append(this.f12936d);
        sb.append(", seqNo=");
        sb.append(this.f12937e);
        sb.append(", connectTimeoutMills=");
        sb.append(this.f12938f);
        sb.append(", readTimeoutMills=");
        sb.append(this.f12939g);
        sb.append(", retryTimes=");
        sb.append(this.f12940h);
        sb.append(", bizId=");
        sb.append(!TextUtils.isEmpty(this.f12942j) ? this.f12942j : String.valueOf(this.f12941i));
        sb.append(", env=");
        sb.append(this.m);
        sb.append(", reqContext=");
        sb.append(this.n);
        sb.append(", api=");
        sb.append(this.o);
        sb.append("}");
        return sb.toString();
    }

    private d(a aVar) {
        this.f12933a = aVar.f12944a;
        this.f12934b = aVar.f12945b;
        this.f12935c = aVar.f12946c;
        this.f12936d = aVar.f12947d;
        this.f12937e = aVar.f12948e;
        this.f12938f = aVar.f12949f;
        this.f12939g = aVar.f12950g;
        this.f12940h = aVar.f12951h;
        this.f12941i = aVar.f12952i;
        this.f12942j = aVar.f12953j;
        this.f12943k = aVar.f12954k;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.n;
        this.o = aVar.o;
    }

    public final void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f12935c.put(str, str2);
        }
    }

    public final boolean a() {
        String str = this.f12933a;
        if (str != null) {
            return str.startsWith(e.a.a.d.c.b.SCHEME_HTTPS_TAG);
        }
        return false;
    }
}
