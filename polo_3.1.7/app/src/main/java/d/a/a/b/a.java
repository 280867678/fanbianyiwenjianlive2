package d.a.a.b;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.slzhibo.library.http.utils.EncryptUtil;
import e.j.b.b;
import e.j.b.e;
import e.j.b.h;
import e.j.b.o.g;
import e.j.b.o.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: QRCodeDecoder.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7506a = new EnumMap(DecodeHintType.class);

    /* renamed from: b  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7507b = new EnumMap(DecodeHintType.class);

    /* renamed from: c  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7508c = new EnumMap(DecodeHintType.class);

    /* renamed from: d  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7509d = new EnumMap(DecodeHintType.class);

    /* renamed from: e  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7510e = new EnumMap(DecodeHintType.class);

    /* renamed from: f  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7511f = new EnumMap(DecodeHintType.class);

    /* renamed from: g  reason: collision with root package name */
    public static final Map<DecodeHintType, Object> f7512g = new EnumMap(DecodeHintType.class);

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
        f7506a.put(DecodeHintType.POSSIBLE_FORMATS, arrayList);
        f7506a.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7506a.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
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
        f7507b.put(DecodeHintType.POSSIBLE_FORMATS, arrayList2);
        f7507b.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7507b.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(BarcodeFormat.AZTEC);
        arrayList3.add(BarcodeFormat.DATA_MATRIX);
        arrayList3.add(BarcodeFormat.MAXICODE);
        arrayList3.add(BarcodeFormat.QR_CODE);
        f7508c.put(DecodeHintType.POSSIBLE_FORMATS, arrayList3);
        f7508c.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7508c.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f7509d.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.QR_CODE));
        f7509d.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7509d.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f7510e.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.CODE_128));
        f7510e.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7510e.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f7511f.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.EAN_13));
        f7511f.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7511f.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(BarcodeFormat.QR_CODE);
        arrayList4.add(BarcodeFormat.UPC_A);
        arrayList4.add(BarcodeFormat.EAN_13);
        arrayList4.add(BarcodeFormat.CODE_128);
        f7512g.put(DecodeHintType.POSSIBLE_FORMATS, arrayList4);
        f7512g.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f7512g.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
    }

    public static String a(Bitmap bitmap) {
        h hVar;
        Exception e2;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            hVar = new h(width, height, iArr);
        } catch (Exception e3) {
            e2 = e3;
            hVar = null;
        }
        try {
            return new e().a(new b(new i(hVar)), f7506a).e();
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            if (hVar != null) {
                try {
                    return new e().a(new b(new g(hVar)), f7506a).e();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
