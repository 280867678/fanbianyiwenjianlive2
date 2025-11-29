package p062d.p063a.p064a.p066b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.EnumMap;
import java.util.Map;
import p067e.p170j.p222b.MultiFormatWriter;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: d.a.a.b.b */
/* loaded from: classes.dex */
public class QRCodeEncoder {

    /* renamed from: a */
    public static final Map<EncodeHintType, Object> f11722a = new EnumMap(EncodeHintType.class);

    static {
        f11722a.put(EncodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        f11722a.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        f11722a.put(EncodeHintType.MARGIN, 0);
    }

    /* renamed from: a */
    public static Bitmap m11023a(String str, int i, int i2, Bitmap bitmap) {
        return m11024a(str, i, i2, -1, bitmap);
    }

    /* renamed from: a */
    public static Bitmap m11024a(String str, int i, int i2, int i3, Bitmap bitmap) {
        try {
            BitMatrix a = new MultiFormatWriter().mo5271a(str, BarcodeFormat.QR_CODE, i, i, f11722a);
            int[] iArr = new int[i * i];
            for (int i4 = 0; i4 < i; i4++) {
                for (int i5 = 0; i5 < i; i5++) {
                    if (a.m5816b(i5, i4)) {
                        iArr[(i4 * i) + i5] = i2;
                    } else {
                        iArr[(i4 * i) + i5] = i3;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i, 0, 0, i, i);
            return m11025a(createBitmap, bitmap);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m11025a(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap2 == null) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        float f = ((width * 1.0f) / 5.0f) / width2;
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            canvas.scale(f, f, width / 2, height / 2);
            canvas.drawBitmap(bitmap2, (width - width2) / 2, (height - height2) / 2, (Paint) null);
            canvas.save();
            canvas.restore();
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
