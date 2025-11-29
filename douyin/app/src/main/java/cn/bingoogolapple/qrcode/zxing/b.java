package cn.bingoogolapple.qrcode.zxing;

import android.graphics.Bitmap;
import cn.bingoogolapple.qrcode.core.a;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.common.g;
import com.google.zxing.f;
import com.google.zxing.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: QRCodeDecoder.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final Map<DecodeHintType, Object> f2918a = new EnumMap(DecodeHintType.class);

    /* renamed from: b  reason: collision with root package name */
    static final Map<DecodeHintType, Object> f2919b = new EnumMap(DecodeHintType.class);

    /* renamed from: c  reason: collision with root package name */
    static final Map<DecodeHintType, Object> f2920c = new EnumMap(DecodeHintType.class);

    /* renamed from: d  reason: collision with root package name */
    static final Map<DecodeHintType, Object> f2921d = new EnumMap(DecodeHintType.class);
    static final Map<DecodeHintType, Object> e = new EnumMap(DecodeHintType.class);
    static final Map<DecodeHintType, Object> f = new EnumMap(DecodeHintType.class);
    static final Map<DecodeHintType, Object> g = new EnumMap(DecodeHintType.class);

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(BarcodeFormat.AZTEC);
        arrayList.add(BarcodeFormat.CODABAR);
        arrayList.add(BarcodeFormat.CODE_39);
        arrayList.add(BarcodeFormat.CODE_93);
        arrayList.add(BarcodeFormat.CODE_128);
        arrayList.add(BarcodeFormat.DATA_MATRIX);
        arrayList.add(BarcodeFormat.EAN_8);
        arrayList.add(BarcodeFormat.EAN_13);
        arrayList.add(BarcodeFormat.ITF);
        arrayList.add(BarcodeFormat.MAXICODE);
        arrayList.add(BarcodeFormat.PDF_417);
        arrayList.add(BarcodeFormat.QR_CODE);
        arrayList.add(BarcodeFormat.RSS_14);
        arrayList.add(BarcodeFormat.RSS_EXPANDED);
        arrayList.add(BarcodeFormat.UPC_A);
        arrayList.add(BarcodeFormat.UPC_E);
        arrayList.add(BarcodeFormat.UPC_EAN_EXTENSION);
        f2918a.put(DecodeHintType.POSSIBLE_FORMATS, arrayList);
        f2918a.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f2918a.put(DecodeHintType.CHARACTER_SET, "utf-8");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(BarcodeFormat.CODABAR);
        arrayList2.add(BarcodeFormat.CODE_39);
        arrayList2.add(BarcodeFormat.CODE_93);
        arrayList2.add(BarcodeFormat.CODE_128);
        arrayList2.add(BarcodeFormat.EAN_8);
        arrayList2.add(BarcodeFormat.EAN_13);
        arrayList2.add(BarcodeFormat.ITF);
        arrayList2.add(BarcodeFormat.PDF_417);
        arrayList2.add(BarcodeFormat.RSS_14);
        arrayList2.add(BarcodeFormat.RSS_EXPANDED);
        arrayList2.add(BarcodeFormat.UPC_A);
        arrayList2.add(BarcodeFormat.UPC_E);
        arrayList2.add(BarcodeFormat.UPC_EAN_EXTENSION);
        f2919b.put(DecodeHintType.POSSIBLE_FORMATS, arrayList2);
        f2919b.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f2919b.put(DecodeHintType.CHARACTER_SET, "utf-8");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(BarcodeFormat.AZTEC);
        arrayList3.add(BarcodeFormat.DATA_MATRIX);
        arrayList3.add(BarcodeFormat.MAXICODE);
        arrayList3.add(BarcodeFormat.QR_CODE);
        f2920c.put(DecodeHintType.POSSIBLE_FORMATS, arrayList3);
        f2920c.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f2920c.put(DecodeHintType.CHARACTER_SET, "utf-8");
        f2921d.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.QR_CODE));
        f2921d.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f2921d.put(DecodeHintType.CHARACTER_SET, "utf-8");
        e.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.CODE_128));
        e.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        e.put(DecodeHintType.CHARACTER_SET, "utf-8");
        f.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.EAN_13));
        f.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f.put(DecodeHintType.CHARACTER_SET, "utf-8");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(BarcodeFormat.QR_CODE);
        arrayList4.add(BarcodeFormat.UPC_A);
        arrayList4.add(BarcodeFormat.EAN_13);
        arrayList4.add(BarcodeFormat.CODE_128);
        g.put(DecodeHintType.POSSIBLE_FORMATS, arrayList4);
        g.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        g.put(DecodeHintType.CHARACTER_SET, "utf-8");
    }

    private b() {
    }

    public static String a(String str) {
        return a(a.c(str));
    }

    public static String a(Bitmap bitmap) {
        i iVar;
        Exception e2;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            iVar = new i(width, height, iArr);
        } catch (Exception e3) {
            e2 = e3;
            iVar = null;
        }
        try {
            return new f().a(new com.google.zxing.b(new com.google.zxing.common.i(iVar)), f2918a).f();
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            if (iVar != null) {
                try {
                    return new f().a(new com.google.zxing.b(new g(iVar)), f2918a).f();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
