package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayOutputStream;

/* compiled from: StatisticsEntity.java */
/* renamed from: com.b.az */
/* loaded from: classes.dex */
public final class C2557az {

    /* renamed from: a */
    private Context f12540a;

    /* renamed from: b */
    private String f12541b;

    /* renamed from: c */
    private String f12542c;

    /* renamed from: d */
    private String f12543d;

    /* renamed from: e */
    private String f12544e;

    public C2557az(Context context, String str, String str2, String str3) throws C2626dc {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new C2626dc(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f12540a = context.getApplicationContext();
        this.f12542c = str;
        this.f12543d = str2;
        this.f12541b = str3;
    }

    /* renamed from: a */
    public final void m12426a(String str) throws C2626dc {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new C2626dc(AMapException.ERROR_INVALID_PARAMETER);
        }
        this.f12544e = str;
    }

    /* renamed from: a */
    public final byte[] m12427a() {
        Throwable th;
        int i;
        byte[] bArr;
        byte[] bArr2 = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    C2653do.m11726a(byteArrayOutputStream2, this.f12542c);
                    C2653do.m11726a(byteArrayOutputStream2, this.f12543d);
                    C2653do.m11726a(byteArrayOutputStream2, this.f12541b);
                    C2653do.m11726a(byteArrayOutputStream2, String.valueOf(C2641dh.m11803r(this.f12540a)));
                    try {
                        i = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                        i = 0;
                    }
                    byteArrayOutputStream2.write(new byte[]{(byte) ((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)});
                    String str = this.f12544e;
                    if (TextUtils.isEmpty(str)) {
                        bArr = new byte[]{0, 0};
                    } else {
                        int length = str.length();
                        bArr = new byte[]{(byte) (length / 256), (byte) (length % 256)};
                    }
                    byteArrayOutputStream2.write(bArr);
                    byteArrayOutputStream2.write(C2653do.m11724a(this.f12544e));
                    bArr2 = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        C2664k.m11672b(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return bArr2;
                    } catch (Throwable th3) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        return bArr2;
    }
}
