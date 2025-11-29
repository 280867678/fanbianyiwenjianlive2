package com.tencent.beacon.base.net.b;

import com.tencent.beacon.base.net.b.c;
import com.tencent.beacon.c.g;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.RequestPackageV2;
import com.tencent.beacon.pack.ResponsePackageV2;

/* compiled from: ByteV2ConverterFactory.java */
/* loaded from: classes2.dex */
public class b extends c.a<byte[], JceStruct> {

    /* renamed from: a  reason: collision with root package name */
    public final a f6045a = new a();

    /* renamed from: b  reason: collision with root package name */
    public final C0041b f6046b = new C0041b();

    /* compiled from: ByteV2ConverterFactory.java */
    /* loaded from: classes2.dex */
    public static final class a implements c<RequestPackageV2, byte[]> {
        public byte[] a(RequestPackageV2 requestPackageV2) {
            if (requestPackageV2 == null) {
                return null;
            }
            com.tencent.beacon.a.e.c.a("[BeaconNet]", "RequestPackageV2: " + requestPackageV2.toString(), new Object[0]);
            com.tencent.beacon.pack.b bVar = new com.tencent.beacon.pack.b();
            requestPackageV2.writeTo(bVar);
            byte[] a2 = a(bVar.b());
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

    /* compiled from: ByteV2ConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0041b implements c<byte[], ResponsePackageV2> {
        public final byte[] b(byte[] bArr) {
            return com.tencent.beacon.a.e.b.a(bArr, 2, 3, g.b().a());
        }

        public ResponsePackageV2 a(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            byte[] b2 = b(bArr);
            ResponsePackageV2 responsePackageV2 = new ResponsePackageV2();
            responsePackageV2.readFrom(new com.tencent.beacon.pack.a(b2));
            return responsePackageV2;
        }
    }

    public static b a() {
        return new b();
    }

    public c<byte[], ResponsePackageV2> b() {
        return this.f6046b;
    }

    public c<RequestPackageV2, byte[]> c() {
        return this.f6045a;
    }
}
