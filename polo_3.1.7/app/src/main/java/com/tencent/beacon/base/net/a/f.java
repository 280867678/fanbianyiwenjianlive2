package com.tencent.beacon.base.net.a;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.HttpMethod;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpRequestEntity.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final String f5998a;

    /* renamed from: b  reason: collision with root package name */
    public final HttpMethod f5999b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f6000c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, String> f6001d;

    /* renamed from: e  reason: collision with root package name */
    public BodyType f6002e;

    /* renamed from: f  reason: collision with root package name */
    public String f6003f;

    /* renamed from: g  reason: collision with root package name */
    public byte[] f6004g;

    /* renamed from: h  reason: collision with root package name */
    public final String f6005h;

    /* compiled from: HttpRequestEntity.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6014a = new int[BodyType.values().length];

        static {
            try {
                f6014a[BodyType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6014a[BodyType.FORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6014a[BodyType.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public /* synthetic */ f(HttpMethod httpMethod, String str, Map map, BodyType bodyType, String str2, Map map2, byte[] bArr, String str3, b bVar) {
        this(httpMethod, str, map, bodyType, str2, map2, bArr, str3);
    }

    public static a b() {
        return new a();
    }

    public BodyType a() {
        return this.f6002e;
    }

    public byte[] c() {
        return this.f6004g;
    }

    public Map<String, String> d() {
        return this.f6001d;
    }

    public Map<String, String> e() {
        return this.f6000c;
    }

    public String f() {
        return this.f6003f;
    }

    public HttpMethod g() {
        return this.f5999b;
    }

    public String h() {
        return this.f6005h;
    }

    public String i() {
        return this.f5998a;
    }

    public String toString() {
        return "HttpRequestEntity{url='" + this.f5998a + "', method=" + this.f5999b + ", headers=" + this.f6000c + ", formParams=" + this.f6001d + ", bodyType=" + this.f6002e + ", json='" + this.f6003f + "', tag='" + this.f6005h + "'}";
    }

    public f(HttpMethod httpMethod, String str, Map<String, String> map, BodyType bodyType, String str2, Map<String, String> map2, byte[] bArr, String str3) {
        this.f5999b = httpMethod;
        this.f5998a = str;
        this.f6000c = map;
        this.f6002e = bodyType;
        this.f6003f = str2;
        this.f6001d = map2;
        this.f6004g = bArr;
        this.f6005h = str3;
    }

    /* compiled from: HttpRequestEntity.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public HttpMethod f6006a;

        /* renamed from: b  reason: collision with root package name */
        public String f6007b;

        /* renamed from: c  reason: collision with root package name */
        public String f6008c;

        /* renamed from: d  reason: collision with root package name */
        public Map<String, String> f6009d = new HashMap(3);

        /* renamed from: e  reason: collision with root package name */
        public Map<String, String> f6010e = new HashMap(3);

        /* renamed from: f  reason: collision with root package name */
        public String f6011f;

        /* renamed from: g  reason: collision with root package name */
        public BodyType f6012g;

        /* renamed from: h  reason: collision with root package name */
        public byte[] f6013h;

        private void a(BodyType bodyType) {
            if (this.f6012g == null) {
                this.f6012g = bodyType;
            }
            if (this.f6012g != bodyType) {
                throw new IllegalStateException("bodyType already set!");
            }
        }

        public a b(@NonNull String str) {
            this.f6007b = str;
            return this;
        }

        public a a(HttpMethod httpMethod) {
            this.f6006a = httpMethod;
            return this;
        }

        public a a(@NonNull Map<String, String> map) {
            a(BodyType.FORM);
            this.f6009d.putAll(map);
            return this;
        }

        public a a(String str) {
            this.f6008c = str;
            return this;
        }

        public f a() {
            if (this.f6006a == null) {
                throw new NullPointerException("request method == null");
            } else if (!TextUtils.isEmpty(this.f6007b)) {
                BodyType bodyType = this.f6012g;
                if (bodyType != null) {
                    int i2 = b.f6014a[bodyType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3 && this.f6013h == null) {
                                throw new NullPointerException("data request body == null");
                            }
                        } else if (this.f6009d.isEmpty()) {
                            throw new NullPointerException("form request body == null");
                        }
                    } else if (TextUtils.isEmpty(this.f6011f)) {
                        throw new NullPointerException("json request body == null");
                    }
                    return new f(this.f6006a, this.f6007b, this.f6010e, this.f6012g, this.f6011f, this.f6009d, this.f6013h, this.f6008c, null);
                }
                throw new NullPointerException("bodyType == null");
            } else {
                throw new NullPointerException("request url == null!");
            }
        }
    }
}
