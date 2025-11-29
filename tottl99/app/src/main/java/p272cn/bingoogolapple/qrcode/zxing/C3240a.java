package p272cn.bingoogolapple.qrcode.zxing;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2921i;
import p063c.p118i.p195d.C2924l;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2946h;
import p063c.p118i.p195d.p199u.C2948j;

/* renamed from: cn.bingoogolapple.qrcode.zxing.a */
/* loaded from: classes.dex */
public class C3240a {

    /* renamed from: a */
    static final Map<EnumC2917e, Object> f13427a;

    /* renamed from: b */
    static final Map<EnumC2917e, Object> f13428b;

    /* renamed from: c */
    static final Map<EnumC2917e, Object> f13429c;

    /* renamed from: d */
    static final Map<EnumC2917e, Object> f13430d;

    /* renamed from: e */
    static final Map<EnumC2917e, Object> f13431e;

    /* renamed from: f */
    static final Map<EnumC2917e, Object> f13432f;

    /* renamed from: g */
    static final Map<EnumC2917e, Object> f13433g;

    static {
        EnumMap enumMap = new EnumMap(EnumC2917e.class);
        f13427a = enumMap;
        ArrayList arrayList = new ArrayList();
        EnumC2913a enumC2913a = EnumC2913a.AZTEC;
        arrayList.add(enumC2913a);
        EnumC2913a enumC2913a2 = EnumC2913a.CODABAR;
        arrayList.add(enumC2913a2);
        EnumC2913a enumC2913a3 = EnumC2913a.CODE_39;
        arrayList.add(enumC2913a3);
        EnumC2913a enumC2913a4 = EnumC2913a.CODE_93;
        arrayList.add(enumC2913a4);
        EnumC2913a enumC2913a5 = EnumC2913a.CODE_128;
        arrayList.add(enumC2913a5);
        EnumC2913a enumC2913a6 = EnumC2913a.DATA_MATRIX;
        arrayList.add(enumC2913a6);
        EnumC2913a enumC2913a7 = EnumC2913a.EAN_8;
        arrayList.add(enumC2913a7);
        EnumC2913a enumC2913a8 = EnumC2913a.EAN_13;
        arrayList.add(enumC2913a8);
        EnumC2913a enumC2913a9 = EnumC2913a.ITF;
        arrayList.add(enumC2913a9);
        EnumC2913a enumC2913a10 = EnumC2913a.MAXICODE;
        arrayList.add(enumC2913a10);
        EnumC2913a enumC2913a11 = EnumC2913a.PDF_417;
        arrayList.add(enumC2913a11);
        EnumC2913a enumC2913a12 = EnumC2913a.QR_CODE;
        arrayList.add(enumC2913a12);
        EnumC2913a enumC2913a13 = EnumC2913a.RSS_14;
        arrayList.add(enumC2913a13);
        EnumC2913a enumC2913a14 = EnumC2913a.RSS_EXPANDED;
        arrayList.add(enumC2913a14);
        EnumC2913a enumC2913a15 = EnumC2913a.UPC_A;
        arrayList.add(enumC2913a15);
        EnumC2913a enumC2913a16 = EnumC2913a.UPC_E;
        arrayList.add(enumC2913a16);
        EnumC2913a enumC2913a17 = EnumC2913a.UPC_EAN_EXTENSION;
        arrayList.add(enumC2913a17);
        EnumC2917e enumC2917e = EnumC2917e.POSSIBLE_FORMATS;
        enumMap.put((EnumMap) enumC2917e, (EnumC2917e) arrayList);
        EnumC2917e enumC2917e2 = EnumC2917e.TRY_HARDER;
        Boolean bool = Boolean.TRUE;
        enumMap.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        EnumC2917e enumC2917e3 = EnumC2917e.CHARACTER_SET;
        enumMap.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap2 = new EnumMap(EnumC2917e.class);
        f13428b = enumMap2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(enumC2913a2);
        arrayList2.add(enumC2913a3);
        arrayList2.add(enumC2913a4);
        arrayList2.add(enumC2913a5);
        arrayList2.add(enumC2913a7);
        arrayList2.add(enumC2913a8);
        arrayList2.add(enumC2913a9);
        arrayList2.add(enumC2913a11);
        arrayList2.add(enumC2913a13);
        arrayList2.add(enumC2913a14);
        arrayList2.add(enumC2913a15);
        arrayList2.add(enumC2913a16);
        arrayList2.add(enumC2913a17);
        enumMap2.put((EnumMap) enumC2917e, (EnumC2917e) arrayList2);
        enumMap2.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap2.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap3 = new EnumMap(EnumC2917e.class);
        f13429c = enumMap3;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(enumC2913a);
        arrayList3.add(enumC2913a6);
        arrayList3.add(enumC2913a10);
        arrayList3.add(enumC2913a12);
        enumMap3.put((EnumMap) enumC2917e, (EnumC2917e) arrayList3);
        enumMap3.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap3.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap4 = new EnumMap(EnumC2917e.class);
        f13430d = enumMap4;
        enumMap4.put((EnumMap) enumC2917e, (EnumC2917e) Collections.singletonList(enumC2913a12));
        enumMap4.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap4.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap5 = new EnumMap(EnumC2917e.class);
        f13431e = enumMap5;
        enumMap5.put((EnumMap) enumC2917e, (EnumC2917e) Collections.singletonList(enumC2913a5));
        enumMap5.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap5.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap6 = new EnumMap(EnumC2917e.class);
        f13432f = enumMap6;
        enumMap6.put((EnumMap) enumC2917e, (EnumC2917e) Collections.singletonList(enumC2913a8));
        enumMap6.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap6.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
        EnumMap enumMap7 = new EnumMap(EnumC2917e.class);
        f13433g = enumMap7;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(enumC2913a12);
        arrayList4.add(enumC2913a15);
        arrayList4.add(enumC2913a8);
        arrayList4.add(enumC2913a5);
        enumMap7.put((EnumMap) enumC2917e, (EnumC2917e) arrayList4);
        enumMap7.put((EnumMap) enumC2917e2, (EnumC2917e) bool);
        enumMap7.put((EnumMap) enumC2917e3, (EnumC2917e) "utf-8");
    }

    /* renamed from: a */
    public static String m15152a(Bitmap bitmap) {
        C2924l c2924l;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            c2924l = new C2924l(width, height, iArr);
        } catch (Exception e) {
            e = e;
            c2924l = null;
        }
        try {
            return new C2921i().mo10136a(new C2915c(new C2948j(c2924l)), f13427a).mo10146f();
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            if (c2924l != null) {
                try {
                    return new C2921i().mo10136a(new C2915c(new C2946h(c2924l)), f13427a).mo10146f();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
