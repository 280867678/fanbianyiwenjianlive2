package com.tencent.beacon.base.net.p032b;

import com.tencent.beacon.base.net.p032b.Converter;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p034c.StrategyHolder;
import com.tencent.beacon.pack.JceInputStream;
import com.tencent.beacon.pack.JceOutputStream;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.beacon.pack.RequestPackageV2;
import com.tencent.beacon.pack.ResponsePackageV2;

/* renamed from: com.tencent.beacon.base.net.b.b */
/* loaded from: classes2.dex */
public class ByteV2ConverterFactory extends Converter.AbstractC3290a<byte[], JceStruct> {

    /* renamed from: a */
    public final C3288a f9955a = new C3288a();

    /* renamed from: b */
    public final C3289b f9956b = new C3289b();

    /* compiled from: ByteV2ConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.b$a */
    /* loaded from: classes2.dex */
    public static final class C3288a implements Converter<RequestPackageV2, byte[]> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public byte[] mo12671a(RequestPackageV2 requestPackageV2) {
            if (requestPackageV2 == null) {
                return null;
            }
            ELog.m12910a("[BeaconNet]", "RequestPackageV2: " + requestPackageV2.toString(), new Object[0]);
            JceOutputStream bVar = new JceOutputStream();
            requestPackageV2.writeTo(bVar);
            byte[] a = m12808a(bVar.m12549b());
            if (a != null) {
                ELog.m12910a("[BeaconNet]", "request package after processing size: " + a.length, new Object[0]);
            }
            return a;
        }

        /* renamed from: a */
        public final byte[] m12808a(byte[] bArr) {
            StrategyHolder b = StrategyHolder.m12715b();
            return b != null ? CoreUtils.m12918b(bArr, 2, 3, b.m12722a()) : bArr;
        }
    }

    /* compiled from: ByteV2ConverterFactory.java */
    /* renamed from: com.tencent.beacon.base.net.b.b$b */
    /* loaded from: classes2.dex */
    public static final class C3289b implements Converter<byte[], ResponsePackageV2> {
        /* renamed from: b */
        public final byte[] m12806b(byte[] bArr) {
            return CoreUtils.m12925a(bArr, 2, 3, StrategyHolder.m12715b().m12722a());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ResponsePackageV2 mo12671a(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            byte[] b = m12806b(bArr);
            ResponsePackageV2 responsePackageV2 = new ResponsePackageV2();
            responsePackageV2.readFrom(new JceInputStream(b));
            return responsePackageV2;
        }
    }

    /* renamed from: a */
    public static ByteV2ConverterFactory m12812a() {
        return new ByteV2ConverterFactory();
    }

    /* renamed from: b */
    public Converter<byte[], ResponsePackageV2> m12811b() {
        return this.f9956b;
    }

    /* renamed from: c */
    public Converter<RequestPackageV2, byte[]> m12810c() {
        return this.f9955a;
    }
}
