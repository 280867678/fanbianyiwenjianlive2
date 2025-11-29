package com.limit.cache.p341h;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.Hashtable;
import p063c.p118i.p195d.C2931s;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2918f;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p215z.C3045b;

/* renamed from: com.limit.cache.h.u */
/* loaded from: classes.dex */
public class C5521u {
    /* renamed from: a */
    public static Bitmap m24501a(String str, int i, int i2) {
        return m24502b(str, i, i2, "UTF-8", "H", "2", -16777216, -1);
    }

    /* renamed from: b */
    public static Bitmap m24502b(String str, int i, int i2, String str2, String str3, String str4, int i3, int i4) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 0) {
            try {
                Hashtable hashtable = new Hashtable();
                if (!TextUtils.isEmpty(str2)) {
                    hashtable.put(EnumC2918f.CHARACTER_SET, str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    hashtable.put(EnumC2918f.ERROR_CORRECTION, str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    hashtable.put(EnumC2918f.MARGIN, str4);
                }
                C2940b mo10438a = new C3045b().mo10438a(str, EnumC2913a.QR_CODE, i, i2, hashtable);
                int[] iArr = new int[i * i2];
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i; i6++) {
                        if (mo10438a.mo10189d(i6, i5)) {
                            iArr[(i5 * i) + i6] = i3;
                        } else {
                            iArr[(i5 * i) + i6] = i4;
                        }
                    }
                }
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                return createBitmap;
            } catch (C2931s e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
