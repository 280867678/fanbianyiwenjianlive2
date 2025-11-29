package com.tencent.beacon.base.net.b;

import com.tencent.beacon.base.net.b.c;
import com.tencent.beacon.c.g;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.RequestPackage;
import com.tencent.beacon.pack.ResponsePackage;

/* compiled from: ByteConverterFactory.java */
/* loaded from: classes2.dex */
public final class a extends c.a<byte[], JceStruct> {

    /* renamed from: a  reason: collision with root package name */
    public final C0040a f6043a = new C0040a();

    /* renamed from: b  reason: collision with root package name */
    public final b f6044b = new b();

    /* compiled from: ByteConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0040a implements c<RequestPackage, byte[]> {
        public final byte[] b(RequestPackage requestPackage) {
            com.tencent.beacon.pack.c cVar = new com.tencent.beacon.pack.c();
            cVar.a(1);
            cVar.b("test");
            cVar.a("test");
            cVar.b("detail", requestPackage);
            return cVar.a();
        }

        public byte[] a(RequestPackage requestPackage) {
            if (requestPackage == null) {
                return null;
            }
            com.tencent.beacon.a.e.c.a("[BeaconNet]", "RequestPackage: " + requestPackage.toString(), new Object[0]);
            byte[] a2 = a(b(requestPackage));
            if (a2 != null) {
                com.tencent.beacon.a.e.c.a("[BeaconNet]", "request package after processing size: " + a2.length, new Object[0]);
            }
            return a2;
        }

        public final byte[] a(byte[] bArr) {
            g b2 = g.b();
            return b2 != null ? com.tencent.beacon.a.e.b.b(bArr, 2, 3, b2.a()) : bArr;
        }
    }

    /* compiled from: ByteConverterFactory.java */
    /* loaded from: classes2.dex */
    public static final class b implements c<byte[], ResponsePackage> {
        public final ResponsePackage b(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            try {
                if (bArr.length <= 0) {
                    return null;
                }
                com.tencent.beacon.pack.c cVar = new com.tencent.beacon.pack.c();
                cVar.a(bArr);
                return (ResponsePackage) cVar.a("detail", (String) new ResponsePackage());
            } catch (Throwable unused) {
                return null;
            }
        }

        public final byte[] c(byte[] bArr) {
            return com.tencent.beacon.a.e.b.a(bArr, 2, 3, g.b().a());
        }

        public ResponsePackage a(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            return b(c(bArr));
        }
    }

    public static a a() {
        return new a();
    }

    public c<byte[], ResponsePackage> b() {
        return this.f6044b;
    }

    public c<RequestPackage, byte[]> c() {
        return this.f6043a;
    }
}
