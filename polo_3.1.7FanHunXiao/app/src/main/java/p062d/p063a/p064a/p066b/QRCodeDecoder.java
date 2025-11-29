package p062d.p063a.p064a.p066b;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.MultiFormatReader;
import p067e.p170j.p222b.RGBLuminanceSource;
import p067e.p170j.p222b.p226o.GlobalHistogramBinarizer;
import p067e.p170j.p222b.p226o.HybridBinarizer;

/* renamed from: d.a.a.b.a */
/* loaded from: classes.dex */
public class QRCodeDecoder {

    /* renamed from: a */
    public static final Map<DecodeHintType, Object> f11715a = new EnumMap(DecodeHintType.class);

    /* renamed from: b */
    public static final Map<DecodeHintType, Object> f11716b = new EnumMap(DecodeHintType.class);

    /* renamed from: c */
    public static final Map<DecodeHintType, Object> f11717c = new EnumMap(DecodeHintType.class);

    /* renamed from: d */
    public static final Map<DecodeHintType, Object> f11718d = new EnumMap(DecodeHintType.class);

    /* renamed from: e */
    public static final Map<DecodeHintType, Object> f11719e = new EnumMap(DecodeHintType.class);

    /* renamed from: f */
    public static final Map<DecodeHintType, Object> f11720f = new EnumMap(DecodeHintType.class);

    /* renamed from: g */
    public static final Map<DecodeHintType, Object> f11721g = new EnumMap(DecodeHintType.class);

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
        f11715a.put(DecodeHintType.POSSIBLE_FORMATS, arrayList);
        f11715a.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11715a.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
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
        f11716b.put(DecodeHintType.POSSIBLE_FORMATS, arrayList2);
        f11716b.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11716b.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(BarcodeFormat.AZTEC);
        arrayList3.add(BarcodeFormat.DATA_MATRIX);
        arrayList3.add(BarcodeFormat.MAXICODE);
        arrayList3.add(BarcodeFormat.QR_CODE);
        f11717c.put(DecodeHintType.POSSIBLE_FORMATS, arrayList3);
        f11717c.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11717c.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f11718d.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.QR_CODE));
        f11718d.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11718d.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f11719e.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.CODE_128));
        f11719e.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11719e.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f11720f.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.EAN_13));
        f11720f.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11720f.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(BarcodeFormat.QR_CODE);
        arrayList4.add(BarcodeFormat.UPC_A);
        arrayList4.add(BarcodeFormat.EAN_13);
        arrayList4.add(BarcodeFormat.CODE_128);
        f11721g.put(DecodeHintType.POSSIBLE_FORMATS, arrayList4);
        f11721g.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f11721g.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
    }

    /* renamed from: a */
    public static String m11026a(Bitmap bitmap) {
        RGBLuminanceSource hVar;
        Exception e;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            hVar = new RGBLuminanceSource(width, height, iArr);
        } catch (Exception e2) {
            e = e2;
            hVar = null;
        }
        try {
            return new MultiFormatReader().mo5275a(new BinaryBitmap(new HybridBinarizer(hVar)), f11715a).m5909e();
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            if (hVar != null) {
                try {
                    return new MultiFormatReader().mo5275a(new BinaryBitmap(new GlobalHistogramBinarizer(hVar)), f11715a).m5909e();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
