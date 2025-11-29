package com.limit.cache.p346h;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.Hashtable;
import p063c.p120j.p197d.C2973s;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2960f;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p217z.C3087b;

/* renamed from: com.limit.cache.h.z */
/* loaded from: classes.dex */
public class C5690z {
    /* renamed from: a */
    public static Bitmap m7598a(String str, int i, int i2) {
        return m7597b(str, i, i2, "UTF-8", "H", "2", -16777216, -1);
    }

    /* renamed from: b */
    public static Bitmap m7597b(String str, int i, int i2, String str2, String str3, String str4, int i3, int i4) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 0) {
            try {
                Hashtable hashtable = new Hashtable();
                if (!TextUtils.isEmpty(str2)) {
                    hashtable.put(EnumC2960f.CHARACTER_SET, str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    hashtable.put(EnumC2960f.ERROR_CORRECTION, str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    hashtable.put(EnumC2960f.MARGIN, str4);
                }
                C2982b m16222a = new C3087b().m16222a(str, EnumC2955a.QR_CODE, i, i2, hashtable);
                int[] iArr = new int[i * i2];
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i; i6++) {
                        if (m16222a.m16682d(i6, i5)) {
                            iArr[(i5 * i) + i6] = i3;
                        } else {
                            iArr[(i5 * i) + i6] = i4;
                        }
                    }
                }
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                return createBitmap;
            } catch (C2973s e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
