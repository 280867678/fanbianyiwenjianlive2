package com.tencent.beacon.base.net.p031a;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.HttpMethod;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.beacon.base.net.a.f */
/* loaded from: classes2.dex */
public class HttpRequestEntity {

    /* renamed from: a */
    public final String f9906a;

    /* renamed from: b */
    public final HttpMethod f9907b;

    /* renamed from: c */
    public final Map<String, String> f9908c;

    /* renamed from: d */
    public final Map<String, String> f9909d;

    /* renamed from: e */
    public BodyType f9910e;

    /* renamed from: f */
    public String f9911f;

    /* renamed from: g */
    public byte[] f9912g;

    /* renamed from: h */
    public final String f9913h;

    /* compiled from: HttpRequestEntity.java */
    /* renamed from: com.tencent.beacon.base.net.a.f$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3277b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9922a = new int[BodyType.values().length];

        static {
            try {
                f9922a[BodyType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9922a[BodyType.FORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9922a[BodyType.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public /* synthetic */ HttpRequestEntity(HttpMethod httpMethod, String str, Map map, BodyType bodyType, String str2, Map map2, byte[] bArr, String str3, C3277b bVar) {
        this(httpMethod, str, map, bodyType, str2, map2, bArr, str3);
    }

    /* renamed from: b */
    public static C3276a m12872b() {
        return new C3276a();
    }

    /* renamed from: a */
    public BodyType m12873a() {
        return this.f9910e;
    }

    /* renamed from: c */
    public byte[] m12871c() {
        return this.f9912g;
    }

    /* renamed from: d */
    public Map<String, String> m12870d() {
        return this.f9909d;
    }

    /* renamed from: e */
    public Map<String, String> m12869e() {
        return this.f9908c;
    }

    /* renamed from: f */
    public String m12868f() {
        return this.f9911f;
    }

    /* renamed from: g */
    public HttpMethod m12867g() {
        return this.f9907b;
    }

    /* renamed from: h */
    public String m12866h() {
        return this.f9913h;
    }

    /* renamed from: i */
    public String m12865i() {
        return this.f9906a;
    }

    public String toString() {
        return "HttpRequestEntity{url='" + this.f9906a + "', method=" + this.f9907b + ", headers=" + this.f9908c + ", formParams=" + this.f9909d + ", bodyType=" + this.f9910e + ", json='" + this.f9911f + "', tag='" + this.f9913h + "'}";
    }

    public HttpRequestEntity(HttpMethod httpMethod, String str, Map<String, String> map, BodyType bodyType, String str2, Map<String, String> map2, byte[] bArr, String str3) {
        this.f9907b = httpMethod;
        this.f9906a = str;
        this.f9908c = map;
        this.f9910e = bodyType;
        this.f9911f = str2;
        this.f9909d = map2;
        this.f9912g = bArr;
        this.f9913h = str3;
    }

    /* compiled from: HttpRequestEntity.java */
    /* renamed from: com.tencent.beacon.base.net.a.f$a */
    /* loaded from: classes2.dex */
    public static class C3276a {

        /* renamed from: a */
        public HttpMethod f9914a;

        /* renamed from: b */
        public String f9915b;

        /* renamed from: c */
        public String f9916c;

        /* renamed from: d */
        public Map<String, String> f9917d = new HashMap(3);

        /* renamed from: e */
        public Map<String, String> f9918e = new HashMap(3);

        /* renamed from: f */
        public String f9919f;

        /* renamed from: g */
        public BodyType f9920g;

        /* renamed from: h */
        public byte[] f9921h;

        /* renamed from: a */
        private void m12863a(BodyType bodyType) {
            if (this.f9920g == null) {
                this.f9920g = bodyType;
            }
            if (this.f9920g != bodyType) {
                throw new IllegalStateException("bodyType already set!");
            }
        }

        /* renamed from: b */
        public C3276a m12859b(@NonNull String str) {
            this.f9915b = str;
            return this;
        }

        /* renamed from: a */
        public C3276a m12862a(HttpMethod httpMethod) {
            this.f9914a = httpMethod;
            return this;
        }

        /* renamed from: a */
        public C3276a m12860a(@NonNull Map<String, String> map) {
            m12863a(BodyType.FORM);
            this.f9917d.putAll(map);
            return this;
        }

        /* renamed from: a */
        public C3276a m12861a(String str) {
            this.f9916c = str;
            return this;
        }

        /* renamed from: a */
        public HttpRequestEntity m12864a() {
            if (this.f9914a == null) {
                throw new NullPointerException("request method == null");
            } else if (!TextUtils.isEmpty(this.f9915b)) {
                BodyType bodyType = this.f9920g;
                if (bodyType != null) {
                    int i = C3277b.f9922a[bodyType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && this.f9921h == null) {
                                throw new NullPointerException("data request body == null");
                            }
                        } else if (this.f9917d.isEmpty()) {
                            throw new NullPointerException("form request body == null");
                        }
                    } else if (TextUtils.isEmpty(this.f9919f)) {
                        throw new NullPointerException("json request body == null");
                    }
                    return new HttpRequestEntity(this.f9914a, this.f9915b, this.f9918e, this.f9920g, this.f9919f, this.f9917d, this.f9921h, this.f9916c, null);
                }
                throw new NullPointerException("bodyType == null");
            } else {
                throw new NullPointerException("request url == null!");
            }
        }
    }
}
