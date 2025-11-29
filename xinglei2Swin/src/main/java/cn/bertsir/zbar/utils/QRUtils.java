package cn.bertsir.zbar.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.util.Pair;
import cn.bertsir.zbar.Qr.Image;
import cn.bertsir.zbar.Qr.ImageScanner;
import cn.bertsir.zbar.Qr.Symbol;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.io.File;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

public class QRUtils {
    private static QRUtils instance;
    private Context mContext;
    private Bitmap scanBitmap;

    public static class TextViewConfig {
        private int color = -16777216;
        private int gravity = 17;
        private int maxLines = 1;
        private float size;

        public void setGravity(int i) {
            this.gravity = i;
        }

        public void setMaxLines(int i) {
            this.maxLines = i;
        }

        public void setColor(int i) {
            this.color = i;
        }

        public void setSize(float f) {
            this.size = f;
        }
    }

    public java.lang.String decodeQRcodeByZxing(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: cn.bertsir.zbar.utils.QRUtils.decodeQRcodeByZxing(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = android.text.TextUtils.isEmpty(r13);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
        return r1;
        r0 = new java.util.Hashtable;
        r0.<init>();
        r2 = com.google.zxing.DecodeHintType.CHARACTER_SET;
        r3 = "UTF-8";
        r0.put(r2, r3);
        r13 = r12.compressImage(r13);
        r2 = r13.getWidth();
        r3 = r13.getHeight();
        r2 = r2 * r3;
        r2 = new int[r2];
        r6 = 0;
        r7 = r13.getWidth();
        r8 = 0;
        r9 = 0;
        r10 = r13.getWidth();
        r11 = r13.getHeight();
        r4 = r13;
        r5 = r2;
        r4.getPixels(r5, r6, r7, r8, r9, r10, r11);
        r3 = new com.google.zxing.RGBLuminanceSource;
        r4 = r13.getWidth();
        r13 = r13.getHeight();
        r3.<init>(r4, r13, r2);
        r13 = new com.google.zxing.BinaryBitmap;
        r2 = new com.google.zxing.common.GlobalHistogramBinarizer;
        r2.<init>(r3);
        r13.<init>(r2);
        r2 = new com.google.zxing.qrcode.QRCodeReader;
        r2.<init>();
        r1 = r2.decode(r13, r0);
        goto L_0x005a;
        if (r1 != 0) goto L_0x005f;
        r13 = "";
        return r13;
        r13 = r1.getText();
        return r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.utils.QRUtils.decodeQRcodeByZxing(java.lang.String):java.lang.String");
    }

    public static QRUtils getInstance() {
        if (instance == null) {
            instance = new QRUtils();
        }
        return instance;
    }

    public String decodeQRcode(String str) throws Exception {
        Bitmap toGrayscale = toGrayscale(compressImage(str));
        return toGrayscale != null ? decodeQRcode(toGrayscale) : "";
    }

    public String decodeQRcode(ImageView imageView) throws Exception {
        Bitmap bitmap = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
        return bitmap != null ? decodeQRcode(bitmap) : "";
    }

    public String decodeQRcode(Bitmap bitmap) throws Exception {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[(width * height)];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Image image = new Image(width, height, "RGB4");
        image.setData(iArr);
        ImageScanner imageScanner = new ImageScanner();
        imageScanner.setConfig(0, 0, 0);
        imageScanner.setConfig(64, 0, 1);
        String str = null;
        if (imageScanner.scanImage(image.convert("Y800")) != 0) {
            Iterator it = imageScanner.getResults().iterator();
            while (it.hasNext()) {
                str = ((Symbol) it.next()).getData();
            }
        }
        bitmap.recycle();
        return str;
    }

    public java.lang.String decodeQRcodeByZxing(android.graphics.Bitmap r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = new java.util.Hashtable;
        r0.<init>();
        r1 = com.google.zxing.DecodeHintType.CHARACTER_SET;
        r2 = "UTF-8";
        r0.put(r1, r2);
        r9.scanBitmap = r10;
        r10 = r9.scanBitmap;
        r10 = r10.getWidth();
        r1 = r9.scanBitmap;
        r1 = r1.getHeight();
        r10 = r10 * r1;
        r10 = new int[r10];
        r1 = r9.scanBitmap;
        r4 = r1.getWidth();
        r2 = r9.scanBitmap;
        r7 = r2.getWidth();
        r2 = r9.scanBitmap;
        r8 = r2.getHeight();
        r3 = 0;
        r5 = 0;
        r6 = 0;
        r2 = r10;
        r1.getPixels(r2, r3, r4, r5, r6, r7, r8);
        r1 = new com.google.zxing.RGBLuminanceSource;
        r2 = r9.scanBitmap;
        r2 = r2.getWidth();
        r3 = r9.scanBitmap;
        r3 = r3.getHeight();
        r1.<init>(r2, r3, r10);
        r10 = new com.google.zxing.BinaryBitmap;
        r2 = new com.google.zxing.common.GlobalHistogramBinarizer;
        r2.<init>(r1);
        r10.<init>(r2);
        r1 = new com.google.zxing.qrcode.QRCodeReader;
        r1.<init>();
        r10 = r1.decode(r10, r0);	 Catch:{ NotFoundException -> 0x005c, NotFoundException -> 0x005c, NotFoundException -> 0x005c }
        goto L_0x005d;
    L_0x005c:
        r10 = 0;
    L_0x005d:
        if (r10 != 0) goto L_0x0062;
    L_0x005f:
        r10 = "";
        return r10;
    L_0x0062:
        r10 = r10.getText();
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.utils.QRUtils.decodeQRcodeByZxing(android.graphics.Bitmap):java.lang.String");
    }

    public Pair<String, Integer> decodeQRcodeDetail(String str) throws Exception {
        Options options = new Options();
        options.inPreferredConfig = Config.RGB_565;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        return decodeFile != null ? decodeQRcodeDetail(decodeFile) : null;
    }

    public Pair<String, Integer> decodeQRcodeDetail(Bitmap bitmap) throws Exception {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[(width * height)];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmap = new Image(width, height, "RGB4");
        bitmap.setData(iArr);
        ImageScanner imageScanner = new ImageScanner();
        imageScanner.setConfig(0, 0, 0);
        imageScanner.setConfig(64, 0, 1);
        Object obj = null;
        int i = -1;
        if (imageScanner.scanImage(bitmap.convert("Y800")) != null) {
            bitmap = imageScanner.getResults().iterator();
            while (bitmap.hasNext()) {
                Symbol symbol = (Symbol) bitmap.next();
                obj = symbol.getData();
                i = symbol.getType();
            }
        }
        return new Pair(obj, Integer.valueOf(i));
    }

    public Pair<String, Integer> decodeBarcodeDetail(String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        return decodeFile != null ? decodeBarcodeDetail(decodeFile) : null;
    }

    public Pair<String, Integer> decodeBarcodeDetail(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[(width * height)];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmap = new Image(width, height, "RGB4");
        bitmap.setData(iArr);
        ImageScanner imageScanner = new ImageScanner();
        imageScanner.setConfig(0, 0, 0);
        imageScanner.setConfig(128, 0, 1);
        imageScanner.setConfig(39, 0, 1);
        imageScanner.setConfig(13, 0, 1);
        imageScanner.setConfig(8, 0, 1);
        imageScanner.setConfig(12, 0, 1);
        imageScanner.setConfig(9, 0, 1);
        Object obj = null;
        int i = -1;
        if (imageScanner.scanImage(bitmap.convert("Y800")) != null) {
            bitmap = imageScanner.getResults().iterator();
            while (bitmap.hasNext()) {
                Symbol symbol = (Symbol) bitmap.next();
                obj = symbol.getData();
                i = symbol.getType();
            }
        }
        return new Pair(obj, Integer.valueOf(i));
    }

    public String decodeBarcode(String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        return decodeFile != null ? decodeBarcode(decodeFile) : "";
    }

    public String decodeBarcode(ImageView imageView) {
        Bitmap bitmap = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
        return bitmap != null ? decodeBarcode(bitmap) : "";
    }

    public String decodeBarcode(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[(width * height)];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmap = new Image(width, height, "RGB4");
        bitmap.setData(iArr);
        ImageScanner imageScanner = new ImageScanner();
        imageScanner.setConfig(0, 0, 0);
        imageScanner.setConfig(128, 0, 1);
        imageScanner.setConfig(39, 0, 1);
        imageScanner.setConfig(13, 0, 1);
        imageScanner.setConfig(8, 0, 1);
        imageScanner.setConfig(12, 0, 1);
        imageScanner.setConfig(9, 0, 1);
        String str = null;
        if (imageScanner.scanImage(bitmap.convert("Y800")) != null) {
            bitmap = imageScanner.getResults().iterator();
            while (bitmap.hasNext()) {
                str = ((Symbol) bitmap.next()).getData();
            }
        }
        return str;
    }

    public Bitmap createQRCode(String str) {
        return createQRCode(str, 300, 300);
    }

    public Bitmap createQRCode(String str, int i, int i2) {
        Bitmap createBitmap;
        Exception e;
        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
        try {
            Map hashtable = new Hashtable();
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hashtable.put(EncodeHintType.MARGIN, Integer.valueOf(1));
            BitMatrix encode = multiFormatWriter.encode(new String(str.getBytes("UTF-8"), "ISO-8859-1"), BarcodeFormat.QR_CODE, i, i2, hashtable);
            int width = encode.getWidth();
            int height = encode.getHeight();
            int[] iArr = new int[(width * height)];
            for (int i3 = 0; i3 < height; i3++) {
                int i4 = i3 * width;
                for (int i5 = 0; i5 < width; i5++) {
                    iArr[i4 + i5] = encode.get(i5, i3) ? -16777216 : -1;
                }
            }
            createBitmap = Bitmap.createBitmap(width, height, Config.ARGB_8888);
            try {
                createBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return createBitmap;
            }
        } catch (Exception e3) {
            e = e3;
            createBitmap = null;
            e.printStackTrace();
            return createBitmap;
        }
        return createBitmap;
    }

    public Bitmap createQRCodeAddLogo(String str, Bitmap bitmap) {
        str = createQRCode(str);
        str.getHeight();
        double width = (double) str.getWidth();
        Double.isNaN(width);
        return createWaterMaskCenter(str, zoomImg(bitmap, ((float) ((int) (width * 0.3d))) / ((float) bitmap.getWidth())));
    }

    public Bitmap createQRCodeAddLogo(String str, int i, int i2, Bitmap bitmap) {
        str = createQRCode(str, i, i2);
        str.getHeight();
        i = (double) str.getWidth();
        Double.isNaN(i);
        return createWaterMaskCenter(str, zoomImg(bitmap, ((float) ((int) (i * 0.3d))) / ((float) bitmap.getWidth())));
    }

    @Deprecated
    public Bitmap createBarcode(Context context, String str, int i, int i2) {
        if (TextUtils.isEmpty(str) != null) {
            throw new NullPointerException("contents not be null");
        } else if (i != 0 && i2 != 0) {
            return encodeAsBitmap(str, BarcodeFormat.CODE_128, i, i2);
        } else {
            throw new NullPointerException("desiredWidth or desiredHeight not be null");
        }
    }

    public Bitmap createBarCodeWithText(Context context, String str, int i, int i2) {
        return createBarCodeWithText(context, str, i, i2, null);
    }

    public Bitmap createBarCodeWithText(Context context, String str, int i, int i2, TextViewConfig textViewConfig) {
        if (TextUtils.isEmpty(str)) {
            throw new NullPointerException("contents not be null");
        } else if (i == 0 || i2 == 0) {
            throw new NullPointerException("desiredWidth or desiredHeight not be null");
        } else {
            i = encodeAsBitmap(str, BarcodeFormat.CODE_128, i, i2);
            return mixtureBitmap(i, createCodeBitmap(str, i.getWidth(), i.getHeight(), context, textViewConfig), new PointF(null, (float) i2));
        }
    }

    private Bitmap encodeAsBitmap(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        try {
            str = new MultiFormatWriter().encode(str, barcodeFormat, i, i2, null);
        } catch (String str2) {
            str2.printStackTrace();
            str2 = null;
        }
        int width = str2.getWidth();
        int height = str2.getHeight();
        int[] iArr = new int[(width * height)];
        for (i = 0; i < height; i++) {
            i2 = i * width;
            for (int i3 = 0; i3 < width; i3++) {
                iArr[i2 + i3] = str2.get(i3, i) ? -16777216 : -1;
            }
        }
        str2 = Bitmap.createBitmap(width, height, Config.ARGB_8888);
        str2.setPixels(iArr, 0, width, 0, 0, width, height);
        return str2;
    }

    private Bitmap createCodeBitmap(String str, int i, int i2, Context context, TextViewConfig textViewConfig) {
        if (textViewConfig == null) {
            textViewConfig = new TextViewConfig();
        }
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LayoutParams(-1, -2));
        textView.setText(str);
        textView.setTextSize(textViewConfig.size == null ? textView.getTextSize() : textViewConfig.size);
        textView.setHeight(i2);
        textView.setGravity(textViewConfig.gravity);
        textView.setMaxLines(textViewConfig.maxLines);
        textView.setWidth(i);
        textView.setDrawingCacheEnabled(true);
        textView.setTextColor(textViewConfig.color);
        textView.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        textView.buildDrawingCache();
        return textView.getDrawingCache();
    }

    private Bitmap mixtureBitmap(Bitmap bitmap, Bitmap bitmap2, PointF pointF) {
        if (!(bitmap == null || bitmap2 == null)) {
            if (pointF != null) {
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(bitmap.getWidth(), bitmap2.getWidth()), bitmap.getHeight() + bitmap2.getHeight(), Config.ARGB_4444);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, null);
                canvas.drawBitmap(bitmap2, pointF.x, pointF.y, null);
                canvas.save();
                canvas.restore();
                return createBitmap;
            }
        }
        return null;
    }

    private Bitmap createWaterMaskCenter(Bitmap bitmap, Bitmap bitmap2) {
        return createWaterMaskBitmap(bitmap, bitmap2, (bitmap.getWidth() - bitmap2.getWidth()) / 2, (bitmap.getHeight() - bitmap2.getHeight()) / 2);
    }

    private Bitmap createWaterMaskBitmap(Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, null);
        canvas.drawBitmap(bitmap2, (float) i, (float) i2, null);
        canvas.save();
        canvas.restore();
        return createBitmap;
    }

    private Bitmap zoomImg(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public boolean isMIUI() {
        return "xiaomi".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public int getScreenWidth(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealSize(point);
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point.x;
    }

    public int getScreenHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealSize(point);
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point.y;
    }

    public boolean isScreenOriatationPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public float getFingerSpacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((double) ((x * x) + (y * y)));
    }

    private Bitmap toGrayscale(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    private Bitmap compressImage(String str) {
        Options options = new Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        this.scanBitmap = BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int max = Math.max((int) (((float) options.outHeight) / 800.0f), (int) (((float) options.outWidth) / 800.0f));
        if (max > 0) {
            i = max;
        }
        options.inSampleSize = i;
        options.inPreferredConfig = Config.RGB_565;
        return BitmapFactory.decodeFile(str, options);
    }

    public boolean deleteTempFile(String str) {
        File file = new File(str);
        if (file.exists() == null || file.isFile() == null || file.delete() == null) {
            return false;
        }
        return true;
    }
}
