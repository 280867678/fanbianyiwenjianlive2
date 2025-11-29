package cn.bingoogolapple.qrcode.zxing;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2939i;
import p063c.p118i.p195d.C2942l;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2964h;
import p063c.p118i.p195d.p199u.C2966j;

/* renamed from: cn.bingoogolapple.qrcode.zxing.a */
/* loaded from: classes.dex */
public class C3258a {

    /* renamed from: a */
    static final Map<EnumC2935e, Object> f13433a;

    /* renamed from: b */
    static final Map<EnumC2935e, Object> f13434b;

    /* renamed from: c */
    static final Map<EnumC2935e, Object> f13435c;

    /* renamed from: d */
    static final Map<EnumC2935e, Object> f13436d;

    /* renamed from: e */
    static final Map<EnumC2935e, Object> f13437e;

    /* renamed from: f */
    static final Map<EnumC2935e, Object> f13438f;

    /* renamed from: g */
    static final Map<EnumC2935e, Object> f13439g;

    static {
        EnumMap enumMap = new EnumMap(EnumC2935e.class);
        f13433a = enumMap;
        ArrayList arrayList = new ArrayList();
        EnumC2931a enumC2931a = EnumC2931a.AZTEC;
        arrayList.add(enumC2931a);
        EnumC2931a enumC2931a2 = EnumC2931a.CODABAR;
        arrayList.add(enumC2931a2);
        EnumC2931a enumC2931a3 = EnumC2931a.CODE_39;
        arrayList.add(enumC2931a3);
        EnumC2931a enumC2931a4 = EnumC2931a.CODE_93;
        arrayList.add(enumC2931a4);
        EnumC2931a enumC2931a5 = EnumC2931a.CODE_128;
        arrayList.add(enumC2931a5);
        EnumC2931a enumC2931a6 = EnumC2931a.DATA_MATRIX;
        arrayList.add(enumC2931a6);
        EnumC2931a enumC2931a7 = EnumC2931a.EAN_8;
        arrayList.add(enumC2931a7);
        EnumC2931a enumC2931a8 = EnumC2931a.EAN_13;
        arrayList.add(enumC2931a8);
        EnumC2931a enumC2931a9 = EnumC2931a.ITF;
        arrayList.add(enumC2931a9);
        EnumC2931a enumC2931a10 = EnumC2931a.MAXICODE;
        arrayList.add(enumC2931a10);
        EnumC2931a enumC2931a11 = EnumC2931a.PDF_417;
        arrayList.add(enumC2931a11);
        EnumC2931a enumC2931a12 = EnumC2931a.QR_CODE;
        arrayList.add(enumC2931a12);
        EnumC2931a enumC2931a13 = EnumC2931a.RSS_14;
        arrayList.add(enumC2931a13);
        EnumC2931a enumC2931a14 = EnumC2931a.RSS_EXPANDED;
        arrayList.add(enumC2931a14);
        EnumC2931a enumC2931a15 = EnumC2931a.UPC_A;
        arrayList.add(enumC2931a15);
        EnumC2931a enumC2931a16 = EnumC2931a.UPC_E;
        arrayList.add(enumC2931a16);
        EnumC2931a enumC2931a17 = EnumC2931a.UPC_EAN_EXTENSION;
        arrayList.add(enumC2931a17);
        EnumC2935e enumC2935e = EnumC2935e.POSSIBLE_FORMATS;
        enumMap.put((EnumMap) enumC2935e, (EnumC2935e) arrayList);
        EnumC2935e enumC2935e2 = EnumC2935e.TRY_HARDER;
        Boolean bool = Boolean.TRUE;
        enumMap.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        EnumC2935e enumC2935e3 = EnumC2935e.CHARACTER_SET;
        enumMap.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap2 = new EnumMap(EnumC2935e.class);
        f13434b = enumMap2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(enumC2931a2);
        arrayList2.add(enumC2931a3);
        arrayList2.add(enumC2931a4);
        arrayList2.add(enumC2931a5);
        arrayList2.add(enumC2931a7);
        arrayList2.add(enumC2931a8);
        arrayList2.add(enumC2931a9);
        arrayList2.add(enumC2931a11);
        arrayList2.add(enumC2931a13);
        arrayList2.add(enumC2931a14);
        arrayList2.add(enumC2931a15);
        arrayList2.add(enumC2931a16);
        arrayList2.add(enumC2931a17);
        enumMap2.put((EnumMap) enumC2935e, (EnumC2935e) arrayList2);
        enumMap2.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap2.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap3 = new EnumMap(EnumC2935e.class);
        f13435c = enumMap3;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(enumC2931a);
        arrayList3.add(enumC2931a6);
        arrayList3.add(enumC2931a10);
        arrayList3.add(enumC2931a12);
        enumMap3.put((EnumMap) enumC2935e, (EnumC2935e) arrayList3);
        enumMap3.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap3.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap4 = new EnumMap(EnumC2935e.class);
        f13436d = enumMap4;
        enumMap4.put((EnumMap) enumC2935e, (EnumC2935e) Collections.singletonList(enumC2931a12));
        enumMap4.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap4.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap5 = new EnumMap(EnumC2935e.class);
        f13437e = enumMap5;
        enumMap5.put((EnumMap) enumC2935e, (EnumC2935e) Collections.singletonList(enumC2931a5));
        enumMap5.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap5.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap6 = new EnumMap(EnumC2935e.class);
        f13438f = enumMap6;
        enumMap6.put((EnumMap) enumC2935e, (EnumC2935e) Collections.singletonList(enumC2931a8));
        enumMap6.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap6.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
        EnumMap enumMap7 = new EnumMap(EnumC2935e.class);
        f13439g = enumMap7;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(enumC2931a12);
        arrayList4.add(enumC2931a15);
        arrayList4.add(enumC2931a8);
        arrayList4.add(enumC2931a5);
        enumMap7.put((EnumMap) enumC2935e, (EnumC2935e) arrayList4);
        enumMap7.put((EnumMap) enumC2935e2, (EnumC2935e) bool);
        enumMap7.put((EnumMap) enumC2935e3, (EnumC2935e) "utf-8");
    }

    /* renamed from: a */
    public static String m14642a(Bitmap bitmap) {
        C2942l c2942l;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            c2942l = new C2942l(width, height, iArr);
        } catch (Exception e) {
            e = e;
            c2942l = null;
        }
        try {
            return new C2939i().mo15218a(new C2933c(new C2966j(c2942l)), f13433a).m15740f();
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            if (c2942l != null) {
                try {
                    return new C2939i().mo15218a(new C2933c(new C2964h(c2942l)), f13433a).m15740f();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
