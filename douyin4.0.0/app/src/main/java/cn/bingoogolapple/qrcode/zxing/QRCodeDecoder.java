package cn.bingoogolapple.qrcode.zxing;

import android.graphics.Bitmap;
import cn.bingoogolapple.qrcode.core.BGAQRCodeUtil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* renamed from: cn.bingoogolapple.qrcode.zxing.b */
/* loaded from: classes.dex */
public class QRCodeDecoder {

    /* renamed from: a */
    static final Map<DecodeHintType, Object> f10613a = new EnumMap(DecodeHintType.class);

    /* renamed from: b */
    static final Map<DecodeHintType, Object> f10614b = new EnumMap(DecodeHintType.class);

    /* renamed from: c */
    static final Map<DecodeHintType, Object> f10615c = new EnumMap(DecodeHintType.class);

    /* renamed from: d */
    static final Map<DecodeHintType, Object> f10616d = new EnumMap(DecodeHintType.class);

    /* renamed from: e */
    static final Map<DecodeHintType, Object> f10617e = new EnumMap(DecodeHintType.class);

    /* renamed from: f */
    static final Map<DecodeHintType, Object> f10618f = new EnumMap(DecodeHintType.class);

    /* renamed from: g */
    static final Map<DecodeHintType, Object> f10619g = new EnumMap(DecodeHintType.class);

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
        f10613a.put(DecodeHintType.POSSIBLE_FORMATS, arrayList);
        f10613a.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10613a.put(DecodeHintType.CHARACTER_SET, "utf-8");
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
        f10614b.put(DecodeHintType.POSSIBLE_FORMATS, arrayList2);
        f10614b.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10614b.put(DecodeHintType.CHARACTER_SET, "utf-8");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(BarcodeFormat.AZTEC);
        arrayList3.add(BarcodeFormat.DATA_MATRIX);
        arrayList3.add(BarcodeFormat.MAXICODE);
        arrayList3.add(BarcodeFormat.QR_CODE);
        f10615c.put(DecodeHintType.POSSIBLE_FORMATS, arrayList3);
        f10615c.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10615c.put(DecodeHintType.CHARACTER_SET, "utf-8");
        f10616d.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.QR_CODE));
        f10616d.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10616d.put(DecodeHintType.CHARACTER_SET, "utf-8");
        f10617e.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.CODE_128));
        f10617e.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10617e.put(DecodeHintType.CHARACTER_SET, "utf-8");
        f10618f.put(DecodeHintType.POSSIBLE_FORMATS, Collections.singletonList(BarcodeFormat.EAN_13));
        f10618f.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10618f.put(DecodeHintType.CHARACTER_SET, "utf-8");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(BarcodeFormat.QR_CODE);
        arrayList4.add(BarcodeFormat.UPC_A);
        arrayList4.add(BarcodeFormat.EAN_13);
        arrayList4.add(BarcodeFormat.CODE_128);
        f10619g.put(DecodeHintType.POSSIBLE_FORMATS, arrayList4);
        f10619g.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        f10619g.put(DecodeHintType.CHARACTER_SET, "utf-8");
    }

    private QRCodeDecoder() {
    }

    /* renamed from: a */
    public static String m33488a(String str) {
        return m33489a(BGAQRCodeUtil.m33510c(str));
    }

    /* renamed from: a */
    public static String m33489a(Bitmap bitmap) {
        RGBLuminanceSource iVar;
        Exception e;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            iVar = new RGBLuminanceSource(width, height, iArr);
        } catch (Exception e2) {
            e = e2;
            iVar = null;
        }
        try {
            return new MultiFormatReader().mo15041a(new BinaryBitmap(new HybridBinarizer(iVar)), f10613a).m15263a();
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            if (iVar != null) {
                try {
                    return new MultiFormatReader().mo15041a(new BinaryBitmap(new GlobalHistogramBinarizer(iVar)), f10613a).m15263a();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }
}
