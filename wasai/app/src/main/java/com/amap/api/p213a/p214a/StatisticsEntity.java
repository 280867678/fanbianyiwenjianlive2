package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayOutputStream;

/* renamed from: com.amap.api.a.a.jl */
/* loaded from: classes.dex */
public class StatisticsEntity {

    /* renamed from: a */
    private Context f10357a;

    /* renamed from: b */
    private String f10358b;

    /* renamed from: c */
    private String f10359c;

    /* renamed from: d */
    private String f10360d;

    /* renamed from: e */
    private String f10361e;

    public StatisticsEntity(Context context, String str, String str2, String str3) throws AMapCoreException {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new AMapCoreException(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f10357a = context.getApplicationContext();
        this.f10359c = str;
        this.f10360d = str2;
        this.f10358b = str3;
    }

    /* renamed from: a */
    public void m14348a(String str) throws AMapCoreException {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new AMapCoreException(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f10361e = str;
    }

    /* renamed from: a */
    public byte[] m14349a(int i) {
        return new byte[]{(byte) ((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)};
    }

    /* renamed from: b */
    public byte[] m14347b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        int length = str.length();
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    /* renamed from: a */
    public byte[] m14350a() {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        int i = 0;
        byte[] bArr = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            C2109gm.m14884a(byteArrayOutputStream, this.f10359c);
            C2109gm.m14884a(byteArrayOutputStream, this.f10360d);
            C2109gm.m14884a(byteArrayOutputStream, this.f10358b);
            C2109gm.m14884a(byteArrayOutputStream, String.valueOf(DeviceInfo.m14985r(this.f10357a)));
            try {
                i = (int) (System.currentTimeMillis() / 1000);
            } catch (Throwable unused) {
            }
            byteArrayOutputStream.write(m14349a(i));
            byteArrayOutputStream.write(m14347b(this.f10361e));
            byteArrayOutputStream.write(C2109gm.m14882a(this.f10361e));
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream2 = byteArrayOutputStream;
            try {
                SDKLogHandler.m14807c(th, "se", "tds");
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                return bArr;
            } catch (Throwable th5) {
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
                throw th5;
            }
        }
        return bArr;
    }
}
