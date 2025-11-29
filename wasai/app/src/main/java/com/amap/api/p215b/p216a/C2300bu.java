package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayOutputStream;

/* compiled from: StatisticsEntity.java */
/* renamed from: com.amap.api.b.a.bu */
/* loaded from: classes.dex */
public class C2300bu {

    /* renamed from: a */
    private Context f11192a;

    /* renamed from: b */
    private String f11193b;

    /* renamed from: c */
    private String f11194c;

    /* renamed from: d */
    private String f11195d;

    /* renamed from: e */
    private String f11196e;

    public C2300bu(Context context, String str, String str2, String str3) throws C2343i {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new C2343i(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f11192a = context.getApplicationContext();
        this.f11194c = str;
        this.f11195d = str2;
        this.f11193b = str3;
    }

    /* renamed from: a */
    public void m13362a(String str) throws C2343i {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new C2343i(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f11196e = str;
    }

    /* renamed from: a */
    public byte[] m13363a(int i) {
        return new byte[]{(byte) ((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)};
    }

    /* renamed from: b */
    public byte[] m13361b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        int length = str.length();
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    /* renamed from: a */
    public byte[] m13364a() {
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
            C2369s.m13087a(byteArrayOutputStream, this.f11194c);
            C2369s.m13087a(byteArrayOutputStream, this.f11195d);
            C2369s.m13087a(byteArrayOutputStream, this.f11193b);
            C2369s.m13087a(byteArrayOutputStream, String.valueOf(C2357m.m13169r(this.f11192a)));
            try {
                i = (int) (System.currentTimeMillis() / 1000);
            } catch (Throwable unused) {
            }
            byteArrayOutputStream.write(m13363a(i));
            byteArrayOutputStream.write(m13361b(this.f11196e));
            byteArrayOutputStream.write(C2369s.m13085a(this.f11196e));
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream2 = byteArrayOutputStream;
            try {
                C2226ae.m13664c(th, "se", "tds");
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
