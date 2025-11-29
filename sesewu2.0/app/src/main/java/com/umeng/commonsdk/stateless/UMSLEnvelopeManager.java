package com.umeng.commonsdk.stateless;

import android.content.Context;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.stateless.c */
/* loaded from: classes.dex */
public class UMSLEnvelopeManager {

    /* renamed from: e */
    private String f4542e;

    /* renamed from: j */
    private int f4547j;

    /* renamed from: k */
    private int f4548k;

    /* renamed from: l */
    private byte[] f4549l;

    /* renamed from: m */
    private byte[] f4550m;

    /* renamed from: a */
    private final byte[] f4538a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    private final int f4539b = 1;

    /* renamed from: c */
    private final int f4540c = 0;

    /* renamed from: d */
    private String f4541d = "1.0";

    /* renamed from: f */
    private byte[] f4543f = null;

    /* renamed from: g */
    private byte[] f4544g = null;

    /* renamed from: h */
    private byte[] f4545h = null;

    /* renamed from: i */
    private int f4546i = 0;

    /* renamed from: n */
    private boolean f4551n = false;

    private UMSLEnvelopeManager(byte[] bArr, String str, byte[] bArr2) {
        this.f4542e = null;
        this.f4547j = 0;
        this.f4548k = 0;
        this.f4549l = null;
        this.f4550m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f4542e = str;
        this.f4548k = bArr.length;
        this.f4549l = UMSLUtils.m10389a(bArr);
        this.f4547j = (int) (System.currentTimeMillis() / 1000);
        this.f4550m = bArr2;
    }

    /* renamed from: a */
    public static UMSLEnvelopeManager m10416a(Context context, String str, byte[] bArr) {
        try {
            String mac = DeviceConfig.getMac(context);
            String deviceId = DeviceConfig.getDeviceId(context);
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            sb.append("[stateless] build envelope, raw is  ");
            sb.append(bArr == null);
            sb.append("m app key is ");
            sb.append(str);
            sb.append("device id is ");
            sb.append(deviceId);
            sb.append(", mac is ");
            sb.append(mac);
            objArr[0] = sb.toString();
            ULog.m10325i("walle", objArr);
            UMSLEnvelopeManager cVar = new UMSLEnvelopeManager(bArr, str, (deviceId + mac).getBytes());
            cVar.m10417a();
            return cVar;
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("[stateless] build envelope, e is ");
            T.append(e.getMessage());
            ULog.m10325i("walle", T.toString());
            UMCrashManager.reportCrash(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static UMSLEnvelopeManager m10412b(Context context, String str, byte[] bArr) {
        try {
            String mac = DeviceConfig.getMac(context);
            String deviceId = DeviceConfig.getDeviceId(context);
            UMSLEnvelopeManager cVar = new UMSLEnvelopeManager(bArr, str, (deviceId + mac).getBytes());
            cVar.m10415a(true);
            cVar.m10417a();
            return cVar;
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            return null;
        }
    }

    /* renamed from: c */
    private byte[] m10411c() {
        return m10414a(this.f4538a, (int) (System.currentTimeMillis() / 1000));
    }

    /* renamed from: d */
    private byte[] m10410d() {
        return UMSLUtils.m10387b((UMSLUtils.m10386c(this.f4543f) + this.f4546i + this.f4547j + this.f4548k + UMSLUtils.m10386c(this.f4544g)).getBytes());
    }

    /* renamed from: b */
    public byte[] m10413b() {
        UMSLEnvelope bVar = new UMSLEnvelope();
        bVar.m10472a(this.f4541d);
        bVar.m10466b(this.f4542e);
        bVar.m10462c(UMSLUtils.m10386c(this.f4543f));
        bVar.m10475a(this.f4546i);
        bVar.m10467b(this.f4547j);
        bVar.m10463c(this.f4548k);
        bVar.m10469a(this.f4549l);
        bVar.m10459d(this.f4551n ? 1 : 0);
        bVar.m10458d(UMSLUtils.m10386c(this.f4544g));
        bVar.m10454e(UMSLUtils.m10386c(this.f4545h));
        try {
            return new TSerializer().m10532a(bVar);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m10415a(boolean z) {
        this.f4551n = z;
    }

    /* renamed from: a */
    public void m10417a() {
        if (this.f4543f == null) {
            this.f4543f = m10411c();
        }
        if (this.f4551n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f4543f, 1, bArr, 0, 16);
                this.f4549l = UMSLUtils.m10388a(this.f4549l, bArr);
            } catch (Exception unused) {
            }
        }
        this.f4544g = m10414a(this.f4543f, this.f4547j);
        this.f4545h = m10410d();
    }

    /* renamed from: a */
    private byte[] m10414a(byte[] bArr, int i) {
        byte[] b = UMSLUtils.m10387b(this.f4550m);
        byte[] b2 = UMSLUtils.m10387b(this.f4549l);
        int length = b.length;
        int i2 = length * 2;
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            bArr2[i4] = b2[i3];
            bArr2[i4 + 1] = b[i3];
        }
        for (int i5 = 0; i5 < 2; i5++) {
            bArr2[i5] = bArr[i5];
            bArr2[(i2 - i5) - 1] = bArr[(bArr.length - i5) - 1];
        }
        byte[] bArr3 = {(byte) (i & NeuQuant.maxnetpos), (byte) ((i >> 8) & NeuQuant.maxnetpos), (byte) ((i >> 16) & NeuQuant.maxnetpos), (byte) (i >>> 24)};
        for (int i6 = 0; i6 < i2; i6++) {
            bArr2[i6] = (byte) (bArr2[i6] ^ bArr3[i6 % 4]);
        }
        return bArr2;
    }
}
