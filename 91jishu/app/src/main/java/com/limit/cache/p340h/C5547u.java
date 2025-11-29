package com.limit.cache.p340h;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.Hashtable;
import p063c.p118i.p195d.C2949s;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2936f;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p215z.C3063b;

/* renamed from: com.limit.cache.h.u */
/* loaded from: classes.dex */
public class C5547u {
    /* renamed from: a */
    public static Bitmap m6943a(String str, int i, int i2) {
        return m6942b(str, i, i2, "UTF-8", "H", "2", -16777216, -1);
    }

    /* renamed from: b */
    public static Bitmap m6942b(String str, int i, int i2, String str2, String str3, String str4, int i3, int i4) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 0) {
            try {
                Hashtable hashtable = new Hashtable();
                if (!TextUtils.isEmpty(str2)) {
                    hashtable.put(EnumC2936f.CHARACTER_SET, str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    hashtable.put(EnumC2936f.ERROR_CORRECTION, str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    hashtable.put(EnumC2936f.MARGIN, str4);
                }
                C2958b m15215a = new C3063b().m15215a(str, EnumC2931a.QR_CODE, i, i2, hashtable);
                int[] iArr = new int[i * i2];
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i; i6++) {
                        if (m15215a.m15675d(i6, i5)) {
                            iArr[(i5 * i) + i6] = i3;
                        } else {
                            iArr[(i5 * i) + i6] = i4;
                        }
                    }
                }
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                return createBitmap;
            } catch (C2949s e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
