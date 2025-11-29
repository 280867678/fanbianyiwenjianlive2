package com.tencent.beacon.base.net.p032b;

import com.tencent.beacon.base.net.p032b.Converter;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p034c.StrategyHolder;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.PacketUtil;
import com.tencent.beacon.pack.RequestPackage;
import com.tencent.beacon.pack.ResponsePackage;

/* renamed from: com.tencent.beacon.base.net.b.a */
/* loaded from: classes2.dex */
public final class ByteConverterFactory extends Converter.AbstractC3290a<byte[], JceStruct> {

    /* renamed from: a */
    public final C3286a f9953a = new C3286a();

    /* renamed from: b */
    public final C3287b f9954b = new C3287b();

    /* compiled from: ByteConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C3286a implements Converter<RequestPackage, byte[]> {
        /* renamed from: b */
        public final byte[] m12816b(RequestPackage requestPackage) {
            PacketUtil cVar = new PacketUtil();
            cVar.m12546a(1);
            cVar.m12539b("test");
            cVar.m12545a("test");
            cVar.m12538b("detail", requestPackage);
            return cVar.m12547a();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public byte[] mo12671a(RequestPackage requestPackage) {
            if (requestPackage == null) {
                return null;
            }
            ELog.m12910a("[BeaconNet]", "RequestPackage: " + requestPackage.toString(), new Object[0]);
            byte[] a = m12817a(m12816b(requestPackage));
            if (a != null) {
                ELog.m12910a("[BeaconNet]", "request package after processing size: " + a.length, new Object[0]);
            }
            return a;
        }

        /* renamed from: a */
        public final byte[] m12817a(byte[] bArr) {
            StrategyHolder b = StrategyHolder.m12715b();
            return b != null ? CoreUtils.m12918b(bArr, 2, 3, b.m12722a()) : bArr;
        }
    }

    /* compiled from: ByteConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C3287b implements Converter<byte[], ResponsePackage> {
        /* renamed from: b */
        public final ResponsePackage m12814b(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            try {
                if (bArr.length <= 0) {
                    return null;
                }
                PacketUtil cVar = new PacketUtil();
                cVar.m12542a(bArr);
                return (ResponsePackage) cVar.m12544a("detail", (String) new ResponsePackage());
            } catch (Throwable unused) {
                return null;
            }
        }

        /* renamed from: c */
        public final byte[] m12813c(byte[] bArr) {
            return CoreUtils.m12925a(bArr, 2, 3, StrategyHolder.m12715b().m12722a());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ResponsePackage mo12671a(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            return m12814b(m12813c(bArr));
        }
    }

    /* renamed from: a */
    public static ByteConverterFactory m12821a() {
        return new ByteConverterFactory();
    }

    /* renamed from: b */
    public Converter<byte[], ResponsePackage> m12820b() {
        return this.f9954b;
    }

    /* renamed from: c */
    public Converter<RequestPackage, byte[]> m12819c() {
        return this.f9953a;
    }
}
