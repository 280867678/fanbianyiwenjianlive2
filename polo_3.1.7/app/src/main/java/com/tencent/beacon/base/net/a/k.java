package com.tencent.beacon.base.net.a;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.d;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.RequestPackageV2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: JceRequestEntity.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final RequestType f6020a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6021b;

    /* renamed from: c  reason: collision with root package name */
    public final String f6022c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6023d;

    /* renamed from: e  reason: collision with root package name */
    public final String f6024e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f6025f;

    /* renamed from: g  reason: collision with root package name */
    public final Map<String, String> f6026g;

    /* renamed from: h  reason: collision with root package name */
    public final int f6027h;

    /* renamed from: i  reason: collision with root package name */
    public final int f6028i;

    /* compiled from: JceRequestEntity.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f6029a;

        /* renamed from: b  reason: collision with root package name */
        public int f6030b;

        /* renamed from: c  reason: collision with root package name */
        public String f6031c;

        /* renamed from: d  reason: collision with root package name */
        public int f6032d;

        /* renamed from: e  reason: collision with root package name */
        public int f6033e;

        /* renamed from: f  reason: collision with root package name */
        public RequestType f6034f;

        /* renamed from: g  reason: collision with root package name */
        public String f6035g;

        /* renamed from: h  reason: collision with root package name */
        public Map<String, String> f6036h = new ConcurrentHashMap(5);

        /* renamed from: i  reason: collision with root package name */
        public Map<String, String> f6037i = new LinkedHashMap(10);
        public byte[] j;
        public JceStruct k;

        public a a(RequestType requestType) {
            this.f6034f = requestType;
            return this;
        }

        public a b(String str) {
            this.f6029a = str;
            return this;
        }

        public a a(String str, int i2) {
            this.f6035g = str;
            this.f6030b = i2;
            return this;
        }

        public a b(int i2) {
            this.f6033e = i2;
            return this;
        }

        public a b(String str, String str2) {
            if (str2 == null) {
                str2 = "";
            }
            this.f6037i.put(str, str2);
            return this;
        }

        public a a(@NonNull String str, String str2) {
            this.f6036h.put(str, str2);
            return this;
        }

        public a a(int i2) {
            this.f6032d = i2;
            return this;
        }

        public a a(Map<String, String> map) {
            if (map != null) {
                this.f6037i.putAll(map);
            }
            return this;
        }

        public a a(String str) {
            this.f6031c = str;
            return this;
        }

        public a a(JceStruct jceStruct) {
            this.k = jceStruct;
            return this;
        }

        public k a() {
            if (TextUtils.isEmpty(this.f6029a) && TextUtils.isEmpty(this.f6035g)) {
                throw new IllegalArgumentException("url || domain == null");
            } else if (!TextUtils.isEmpty(this.f6031c)) {
                d c2 = d.c();
                this.f6036h.putAll(com.tencent.beacon.base.net.c.d.a());
                if (this.f6034f == RequestType.EVENT) {
                    this.j = c2.f6061e.c().a((RequestPackageV2) this.k);
                } else {
                    JceStruct jceStruct = this.k;
                    this.j = c2.f6060d.c().a(com.tencent.beacon.base.net.c.d.a(this.f6032d, jceStruct == null ? "".getBytes() : jceStruct.toByteArray(), this.f6037i, this.f6031c));
                }
                return new k(this.f6034f, this.f6029a, this.f6035g, this.f6030b, this.f6031c, this.j, this.f6036h, this.f6032d, this.f6033e);
            } else {
                throw new IllegalArgumentException("appKey == null");
            }
        }
    }

    public static a a() {
        return new a();
    }

    public byte[] b() {
        return this.f6025f;
    }

    public String c() {
        return this.f6022c;
    }

    public Map<String, String> d() {
        return this.f6026g;
    }

    public int e() {
        return this.f6023d;
    }

    public int f() {
        return this.f6028i;
    }

    public RequestType g() {
        return this.f6020a;
    }

    public String h() {
        return this.f6021b;
    }

    public String toString() {
        return "JceRequestEntity{type=" + this.f6020a + ", url='" + this.f6021b + "', domain='" + this.f6022c + "', port=" + this.f6023d + ", appKey='" + this.f6024e + "', content.length=" + this.f6025f.length + ", header=" + this.f6026g + ", requestCmd=" + this.f6027h + ", responseCmd=" + this.f6028i + '}';
    }

    public k(RequestType requestType, String str, String str2, int i2, String str3, byte[] bArr, Map<String, String> map, int i3, int i4) {
        this.f6020a = requestType;
        this.f6021b = str;
        this.f6022c = str2;
        this.f6023d = i2;
        this.f6024e = str3;
        this.f6025f = bArr;
        this.f6026g = map;
        this.f6027h = i3;
        this.f6028i = i4;
    }
}
