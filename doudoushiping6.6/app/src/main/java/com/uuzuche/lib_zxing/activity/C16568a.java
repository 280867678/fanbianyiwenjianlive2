package com.uuzuche.lib_zxing.activity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7019b;
import com.google.zxing.C7101f;
import com.google.zxing.C7107k;
import com.google.zxing.DecodeHintType;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7068i;
import com.google.zxing.qrcode.C7206b;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.uuzuche.lib_zxing.decoding.C16573a;
import com.uuzuche.lib_zxing.p434a.C16558b;
import com.uuzuche.lib_zxing.p434a.C16560d;
import java.util.Hashtable;
import java.util.Vector;

/* renamed from: com.uuzuche.lib_zxing.activity.a */
/* loaded from: classes5.dex */
public class C16568a {

    /* renamed from: a */
    public static final String f52048a = "result_type";

    /* renamed from: b */
    public static final String f52049b = "result_string";

    /* renamed from: c */
    public static final int f52050c = 1;

    /* renamed from: d */
    public static final int f52051d = 2;

    /* renamed from: e */
    public static final String f52052e = "layout_id";

    /* renamed from: f */
    public static final String f52053f = "info_key";

    /* renamed from: com.uuzuche.lib_zxing.activity.a$a */
    /* loaded from: classes5.dex */
    public interface AbstractC16569a {
        /* renamed from: a */
        void mo22335a();

        /* renamed from: a */
        void mo22334a(Bitmap bitmap, String str);
    }

    /* renamed from: a */
    public static void m22337a(String str, AbstractC16569a aVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i2 = (int) (options.outHeight / 400.0f);
        if (i2 > 0) {
            i = i2;
        }
        options.inSampleSize = i;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        C7101f fVar = new C7101f();
        Hashtable hashtable = new Hashtable(2);
        Vector vector = new Vector();
        if (vector.isEmpty()) {
            vector = new Vector();
            vector.addAll(C16573a.f52067b);
            vector.addAll(C16573a.f52068c);
            vector.addAll(C16573a.f52069d);
        }
        hashtable.put(DecodeHintType.POSSIBLE_FORMATS, vector);
        fVar.m46563a(hashtable);
        C7107k kVar = null;
        try {
            kVar = fVar.m46562b(new C7019b(new C7068i(new C16558b(decodeFile))));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (kVar != null) {
            if (aVar != null) {
                aVar.mo22334a(decodeFile, kVar.m46555a());
            }
        } else if (aVar != null) {
            aVar.mo22335a();
        }
    }

    /* renamed from: a */
    public static Bitmap m22338a(String str, int i, int i2, Bitmap bitmap) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Bitmap a = m22340a(bitmap, i, i2);
            int i7 = i / 2;
            int i8 = i2 / 2;
            if (a != null) {
                int width = a.getWidth();
                int height = a.getHeight();
                i4 = width;
                i3 = height;
                i6 = (i - width) / 2;
                i5 = (i2 - height) / 2;
            } else {
                i6 = i7;
                i5 = i8;
                i4 = 0;
                i3 = 0;
            }
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hashtable.put(EncodeHintType.MARGIN, 0);
            C7061b a2 = new C7206b().mo46070a(str, BarcodeFormat.QR_CODE, i, i2, hashtable);
            int[] iArr = new int[i * i2];
            for (int i9 = 0; i9 < i2; i9++) {
                for (int i10 = 0; i10 < i; i10++) {
                    int i11 = -16777216;
                    if (i10 >= i6 && i10 < i6 + i4 && i9 >= i5 && i9 < i5 + i3) {
                        int pixel = a.getPixel(i10 - i6, i9 - i5);
                        if (pixel != 0) {
                            i11 = pixel;
                        } else if (!a2.m46793a(i10, i9)) {
                            i11 = -1;
                        }
                        iArr[(i9 * i) + i10] = i11;
                    } else if (a2.m46793a(i10, i9)) {
                        iArr[(i9 * i) + i10] = -16777216;
                    } else {
                        iArr[(i9 * i) + i10] = -1;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
            return createBitmap;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m22340a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        float min = Math.min(((i * 1.0f) / 5.0f) / bitmap.getWidth(), ((i2 * 1.0f) / 5.0f) / bitmap.getHeight());
        matrix.postScale(min, min);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: a */
    public static void m22339a(CaptureFragment captureFragment, int i, String str) {
        if (captureFragment != null && i != -1) {
            Bundle bundle = new Bundle();
            bundle.putInt(f52052e, i);
            bundle.putString(f52053f, str);
            captureFragment.setArguments(bundle);
        }
    }

    /* renamed from: a */
    public static void m22336a(boolean z) {
        if (z) {
            Camera h = C16560d.m22383a().m22370h();
            if (h != null) {
                Camera.Parameters parameters = h.getParameters();
                parameters.setFlashMode("torch");
                h.setParameters(parameters);
                return;
            }
            return;
        }
        Camera h2 = C16560d.m22383a().m22370h();
        if (h2 != null) {
            Camera.Parameters parameters2 = h2.getParameters();
            parameters2.setFlashMode("off");
            h2.setParameters(parameters2);
        }
    }
}
