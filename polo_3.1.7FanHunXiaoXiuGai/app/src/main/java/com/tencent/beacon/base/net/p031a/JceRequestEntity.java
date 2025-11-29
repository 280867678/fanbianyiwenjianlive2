package com.tencent.beacon.base.net.p031a;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.RequestPackageV2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.tencent.beacon.base.net.a.k */
/* loaded from: classes2.dex */
public class JceRequestEntity {

    /* renamed from: a */
    public final RequestType f9928a;

    /* renamed from: b */
    public final String f9929b;

    /* renamed from: c */
    public final String f9930c;

    /* renamed from: d */
    public final int f9931d;

    /* renamed from: e */
    public final String f9932e;

    /* renamed from: f */
    public final byte[] f9933f;

    /* renamed from: g */
    public final Map<String, String> f9934g;

    /* renamed from: h */
    public final int f9935h;

    /* renamed from: i */
    public final int f9936i;

    /* compiled from: JceRequestEntity.java */
    /* renamed from: com.tencent.beacon.base.net.a.k$a */
    /* loaded from: classes2.dex */
    public static final class C3280a {

        /* renamed from: a */
        public String f9937a;

        /* renamed from: b */
        public int f9938b;

        /* renamed from: c */
        public String f9939c;

        /* renamed from: d */
        public int f9940d;

        /* renamed from: e */
        public int f9941e;

        /* renamed from: f */
        public RequestType f9942f;

        /* renamed from: g */
        public String f9943g;

        /* renamed from: h */
        public Map<String, String> f9944h = new ConcurrentHashMap(5);

        /* renamed from: i */
        public Map<String, String> f9945i = new LinkedHashMap(10);

        /* renamed from: j */
        public byte[] f9946j;

        /* renamed from: k */
        public JceStruct f9947k;

        /* renamed from: a */
        public C3280a m12844a(RequestType requestType) {
            this.f9942f = requestType;
            return this;
        }

        /* renamed from: b */
        public C3280a m12837b(String str) {
            this.f9937a = str;
            return this;
        }

        /* renamed from: a */
        public C3280a m12841a(String str, int i) {
            this.f9943g = str;
            this.f9938b = i;
            return this;
        }

        /* renamed from: b */
        public C3280a m12838b(int i) {
            this.f9941e = i;
            return this;
        }

        /* renamed from: b */
        public C3280a m12836b(String str, String str2) {
            if (str2 == null) {
                str2 = "";
            }
            this.f9945i.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public C3280a m12840a(@NonNull String str, String str2) {
            this.f9944h.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public C3280a m12845a(int i) {
            this.f9940d = i;
            return this;
        }

        /* renamed from: a */
        public C3280a m12839a(Map<String, String> map) {
            if (map != null) {
                this.f9945i.putAll(map);
            }
            return this;
        }

        /* renamed from: a */
        public C3280a m12842a(String str) {
            this.f9939c = str;
            return this;
        }

        /* renamed from: a */
        public C3280a m12843a(JceStruct jceStruct) {
            this.f9947k = jceStruct;
            return this;
        }

        /* renamed from: a */
        public JceRequestEntity m12846a() {
            if (TextUtils.isEmpty(this.f9937a) && TextUtils.isEmpty(this.f9943g)) {
                throw new IllegalArgumentException("url || domain == null");
            } else if (!TextUtils.isEmpty(this.f9939c)) {
                BeaconNet c = BeaconNet.m12758c();
                this.f9944h.putAll(NetUtils.m12783a());
                if (this.f9942f == RequestType.EVENT) {
                    this.f9946j = c.f9971e.m12810c().mo12671a((RequestPackageV2) this.f9947k);
                } else {
                    JceStruct jceStruct = this.f9947k;
                    this.f9946j = c.f9970d.m12819c().mo12671a(NetUtils.m12782a(this.f9940d, jceStruct == null ? "".getBytes() : jceStruct.toByteArray(), this.f9945i, this.f9939c));
                }
                return new JceRequestEntity(this.f9942f, this.f9937a, this.f9943g, this.f9938b, this.f9939c, this.f9946j, this.f9944h, this.f9940d, this.f9941e);
            } else {
                throw new IllegalArgumentException("appKey == null");
            }
        }
    }

    /* renamed from: a */
    public static C3280a m12854a() {
        return new C3280a();
    }

    /* renamed from: b */
    public byte[] m12853b() {
        return this.f9933f;
    }

    /* renamed from: c */
    public String m12852c() {
        return this.f9930c;
    }

    /* renamed from: d */
    public Map<String, String> m12851d() {
        return this.f9934g;
    }

    /* renamed from: e */
    public int m12850e() {
        return this.f9931d;
    }

    /* renamed from: f */
    public int m12849f() {
        return this.f9936i;
    }

    /* renamed from: g */
    public RequestType m12848g() {
        return this.f9928a;
    }

    /* renamed from: h */
    public String m12847h() {
        return this.f9929b;
    }

    public String toString() {
        return "JceRequestEntity{type=" + this.f9928a + ", url='" + this.f9929b + "', domain='" + this.f9930c + "', port=" + this.f9931d + ", appKey='" + this.f9932e + "', content.length=" + this.f9933f.length + ", header=" + this.f9934g + ", requestCmd=" + this.f9935h + ", responseCmd=" + this.f9936i + '}';
    }

    public JceRequestEntity(RequestType requestType, String str, String str2, int i, String str3, byte[] bArr, Map<String, String> map, int i2, int i3) {
        this.f9928a = requestType;
        this.f9929b = str;
        this.f9930c = str2;
        this.f9931d = i;
        this.f9932e = str3;
        this.f9933f = bArr;
        this.f9934g = map;
        this.f9935h = i2;
        this.f9936i = i3;
    }
}
