package com.umeng.commonsdk.stateless;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;

/* renamed from: com.umeng.commonsdk.stateless.c */
/* loaded from: classes2.dex */
public class UMSLEnvelopeManager {

    /* renamed from: e */
    public String f34698e;

    /* renamed from: j */
    public int f34703j;

    /* renamed from: k */
    public int f34704k;

    /* renamed from: l */
    public byte[] f34705l;

    /* renamed from: m */
    public byte[] f34706m;

    /* renamed from: a */
    public final byte[] f34694a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    public final int f34695b = 1;

    /* renamed from: c */
    public final int f34696c = 0;

    /* renamed from: d */
    public String f34697d = "1.0";

    /* renamed from: f */
    public byte[] f34699f = null;

    /* renamed from: g */
    public byte[] f34700g = null;

    /* renamed from: h */
    public byte[] f34701h = null;

    /* renamed from: i */
    public int f34702i = 0;

    /* renamed from: n */
    public boolean f34707n = false;

    public UMSLEnvelopeManager(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.f34698e = null;
        this.f34703j = 0;
        this.f34704k = 0;
        this.f34705l = null;
        this.f34706m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f34698e = str;
        this.f34704k = bArr.length;
        this.f34705l = UMSLUtils.m6718a(bArr);
        this.f34703j = (int) (System.currentTimeMillis() / 1000);
        this.f34706m = bArr2;
    }

    /* renamed from: a */
    public static UMSLEnvelopeManager m6742a(Context context, String str, byte[] bArr) {
        try {
            String t = DeviceConfig.m6651t(context);
            String i = DeviceConfig.m6662i(context);
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            sb.append("[stateless] build envelope, raw is  ");
            sb.append(bArr == null);
            sb.append("m app key is ");
            sb.append(str);
            sb.append("device id is ");
            sb.append(i);
            sb.append(", mac is ");
            sb.append(t);
            objArr[0] = sb.toString();
            ULog.m6601b("walle", objArr);
            UMSLEnvelopeManager cVar = new UMSLEnvelopeManager(bArr, str, (i + t).getBytes());
            cVar.m6743a();
            return cVar;
        } catch (Exception e) {
            ULog.m6601b("walle", "[stateless] build envelope, e is " + e.getMessage());
            UMCrashManager.m7016a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static UMSLEnvelopeManager m6738b(Context context, String str, byte[] bArr) {
        try {
            String t = DeviceConfig.m6651t(context);
            String i = DeviceConfig.m6662i(context);
            UMSLEnvelopeManager cVar = new UMSLEnvelopeManager(bArr, str, (i + t).getBytes());
            cVar.m6741a(true);
            cVar.m6743a();
            return cVar;
        } catch (Exception e) {
            UMCrashManager.m7016a(context, e);
            return null;
        }
    }

    /* renamed from: c */
    public final byte[] m6737c() {
        return m6740a(this.f34694a, (int) (System.currentTimeMillis() / 1000));
    }

    /* renamed from: d */
    public final byte[] m6736d() {
        return UMSLUtils.m6716b((UMSLUtils.m6715c(this.f34699f) + this.f34702i + this.f34703j + this.f34704k + UMSLUtils.m6715c(this.f34700g)).getBytes());
    }

    /* renamed from: b */
    public byte[] m6739b() {
        UMSLEnvelope bVar = new UMSLEnvelope();
        bVar.m6786a(this.f34697d);
        bVar.m6782b(this.f34698e);
        bVar.m6777c(UMSLUtils.m6715c(this.f34699f));
        bVar.m6787a(this.f34702i);
        bVar.m6783b(this.f34703j);
        bVar.m6778c(this.f34704k);
        bVar.m6780b(this.f34705l);
        bVar.m6774d(this.f34707n ? 1 : 0);
        bVar.m6773d(UMSLUtils.m6715c(this.f34700g));
        bVar.m6770e(UMSLUtils.m6715c(this.f34701h));
        try {
            return new TSerializer().m6814a(bVar);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m6741a(boolean z) {
        this.f34707n = z;
    }

    /* renamed from: a */
    public void m6743a() {
        if (this.f34699f == null) {
            this.f34699f = m6737c();
        }
        if (this.f34707n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f34699f, 1, bArr, 0, 16);
                this.f34705l = UMSLUtils.m6717a(this.f34705l, bArr);
            } catch (Exception unused) {
            }
        }
        this.f34700g = m6740a(this.f34699f, this.f34703j);
        this.f34701h = m6736d();
    }

    /* renamed from: a */
    public final byte[] m6740a(byte[] bArr, int i) {
        byte[] b = UMSLUtils.m6716b(this.f34706m);
        byte[] b2 = UMSLUtils.m6716b(this.f34705l);
        int length = b.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr2[i3] = b2[i2];
            bArr2[i3 + 1] = b[i2];
        }
        for (int i4 = 0; i4 < 2; i4++) {
            bArr2[i4] = bArr[i4];
            bArr2[(bArr2.length - i4) - 1] = bArr[(bArr.length - i4) - 1];
        }
        byte[] bArr3 = {(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) (i >>> 24)};
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            bArr2[i5] = (byte) (bArr2[i5] ^ bArr3[i5 % 4]);
        }
        return bArr2;
    }
}
