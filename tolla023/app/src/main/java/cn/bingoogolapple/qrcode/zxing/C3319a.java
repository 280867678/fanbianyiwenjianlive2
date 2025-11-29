package cn.bingoogolapple.qrcode.zxing;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2963i;
import p063c.p120j.p197d.C2966l;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2988h;
import p063c.p120j.p197d.p201u.C2990j;

/* renamed from: cn.bingoogolapple.qrcode.zxing.a */
/* loaded from: classes.dex */
public class C3319a {

    /* renamed from: a */
    static final Map<EnumC2959e, Object> f13575a;

    /* renamed from: b */
    static final Map<EnumC2959e, Object> f13576b;

    /* renamed from: c */
    static final Map<EnumC2959e, Object> f13577c;

    /* renamed from: d */
    static final Map<EnumC2959e, Object> f13578d;

    /* renamed from: e */
    static final Map<EnumC2959e, Object> f13579e;

    /* renamed from: f */
    static final Map<EnumC2959e, Object> f13580f;

    /* renamed from: g */
    static final Map<EnumC2959e, Object> f13581g;

    static {
        EnumMap enumMap = new EnumMap(EnumC2959e.class);
        f13575a = enumMap;
        ArrayList arrayList = new ArrayList();
        EnumC2955a enumC2955a = EnumC2955a.AZTEC;
        arrayList.add(enumC2955a);
        EnumC2955a enumC2955a2 = EnumC2955a.CODABAR;
        arrayList.add(enumC2955a2);
        EnumC2955a enumC2955a3 = EnumC2955a.CODE_39;
        arrayList.add(enumC2955a3);
        EnumC2955a enumC2955a4 = EnumC2955a.CODE_93;
        arrayList.add(enumC2955a4);
        EnumC2955a enumC2955a5 = EnumC2955a.CODE_128;
        arrayList.add(enumC2955a5);
        EnumC2955a enumC2955a6 = EnumC2955a.DATA_MATRIX;
        arrayList.add(enumC2955a6);
        EnumC2955a enumC2955a7 = EnumC2955a.EAN_8;
        arrayList.add(enumC2955a7);
        EnumC2955a enumC2955a8 = EnumC2955a.EAN_13;
        arrayList.add(enumC2955a8);
        EnumC2955a enumC2955a9 = EnumC2955a.ITF;
        arrayList.add(enumC2955a9);
        EnumC2955a enumC2955a10 = EnumC2955a.MAXICODE;
        arrayList.add(enumC2955a10);
        EnumC2955a enumC2955a11 = EnumC2955a.PDF_417;
        arrayList.add(enumC2955a11);
        EnumC2955a enumC2955a12 = EnumC2955a.QR_CODE;
        arrayList.add(enumC2955a12);
        EnumC2955a enumC2955a13 = EnumC2955a.RSS_14;
        arrayList.add(enumC2955a13);
        EnumC2955a enumC2955a14 = EnumC2955a.RSS_EXPANDED;
        arrayList.add(enumC2955a14);
        EnumC2955a enumC2955a15 = EnumC2955a.UPC_A;
        arrayList.add(enumC2955a15);
        EnumC2955a enumC2955a16 = EnumC2955a.UPC_E;
        arrayList.add(enumC2955a16);
        EnumC2955a enumC2955a17 = EnumC2955a.UPC_EAN_EXTENSION;
        arrayList.add(enumC2955a17);
        EnumC2959e enumC2959e = EnumC2959e.POSSIBLE_FORMATS;
        enumMap.put((EnumMap) enumC2959e, (EnumC2959e) arrayList);
        EnumC2959e enumC2959e2 = EnumC2959e.TRY_HARDER;
        Boolean bool = Boolean.TRUE;
        enumMap.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        EnumC2959e enumC2959e3 = EnumC2959e.CHARACTER_SET;
        enumMap.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap2 = new EnumMap(EnumC2959e.class);
        f13576b = enumMap2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(enumC2955a2);
        arrayList2.add(enumC2955a3);
        arrayList2.add(enumC2955a4);
        arrayList2.add(enumC2955a5);
        arrayList2.add(enumC2955a7);
        arrayList2.add(enumC2955a8);
        arrayList2.add(enumC2955a9);
        arrayList2.add(enumC2955a11);
        arrayList2.add(enumC2955a13);
        arrayList2.add(enumC2955a14);
        arrayList2.add(enumC2955a15);
        arrayList2.add(enumC2955a16);
        arrayList2.add(enumC2955a17);
        enumMap2.put((EnumMap) enumC2959e, (EnumC2959e) arrayList2);
        enumMap2.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap2.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap3 = new EnumMap(EnumC2959e.class);
        f13577c = enumMap3;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(enumC2955a);
        arrayList3.add(enumC2955a6);
        arrayList3.add(enumC2955a10);
        arrayList3.add(enumC2955a12);
        enumMap3.put((EnumMap) enumC2959e, (EnumC2959e) arrayList3);
        enumMap3.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap3.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap4 = new EnumMap(EnumC2959e.class);
        f13578d = enumMap4;
        enumMap4.put((EnumMap) enumC2959e, (EnumC2959e) Collections.singletonList(enumC2955a12));
        enumMap4.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap4.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap5 = new EnumMap(EnumC2959e.class);
        f13579e = enumMap5;
        enumMap5.put((EnumMap) enumC2959e, (EnumC2959e) Collections.singletonList(enumC2955a5));
        enumMap5.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap5.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap6 = new EnumMap(EnumC2959e.class);
        f13580f = enumMap6;
        enumMap6.put((EnumMap) enumC2959e, (EnumC2959e) Collections.singletonList(enumC2955a8));
        enumMap6.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap6.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
        EnumMap enumMap7 = new EnumMap(EnumC2959e.class);
        f13581g = enumMap7;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(enumC2955a12);
        arrayList4.add(enumC2955a15);
        arrayList4.add(enumC2955a8);
        arrayList4.add(enumC2955a5);
        enumMap7.put((EnumMap) enumC2959e, (EnumC2959e) arrayList4);
        enumMap7.put((EnumMap) enumC2959e2, (EnumC2959e) bool);
        enumMap7.put((EnumMap) enumC2959e3, (EnumC2959e) "utf-8");
    }

    /* renamed from: a */
    public static String m15579a(Bitmap bitmap) {
        C2966l c2966l;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            c2966l = new C2966l(width, height, iArr);
        } catch (Exception e) {
            e = e;
            c2966l = null;
        }
        try {
            return new C2963i().mo16225a(new C2957c(new C2990j(c2966l)), f13575a).m16747f();
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            if (c2966l != null) {
                try {
                    return new C2963i().mo16225a(new C2957c(new C2988h(c2966l)), f13575a).m16747f();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
