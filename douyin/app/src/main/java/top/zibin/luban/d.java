package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Engine.java */
/* loaded from: classes2.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    private e f10636a;

    /* renamed from: b  reason: collision with root package name */
    private File f10637b;

    /* renamed from: c  reason: collision with root package name */
    private int f10638c;

    /* renamed from: d  reason: collision with root package name */
    private int f10639d;
    private boolean e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(e eVar, File file, boolean z) throws IOException {
        this.f10637b = file;
        this.f10636a = eVar;
        this.e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(eVar.open(), null, options);
        this.f10638c = options.outWidth;
        this.f10639d = options.outHeight;
    }

    private Bitmap a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private int b() {
        int i = this.f10638c;
        if (i % 2 == 1) {
            i++;
        }
        this.f10638c = i;
        int i2 = this.f10639d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f10639d = i2;
        int max = Math.max(this.f10638c, this.f10639d);
        float min = Math.min(this.f10638c, this.f10639d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d2 = min;
            if (d2 > 0.5625d || d2 <= 0.5d) {
                return (int) Math.ceil(max / (1280.0d / d2));
            }
            int i3 = max / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        } else if (max < 1664) {
            return 1;
        } else {
            if (max < 4990) {
                return 2;
            }
            if (max > 4990 && max < 10240) {
                return 4;
            }
            int i4 = max / 1280;
            if (i4 == 0) {
                return 1;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f10636a.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (b.SINGLE.b(this.f10636a.open())) {
            decodeStream = a(decodeStream, b.SINGLE.a(this.f10636a.open()));
        }
        decodeStream.compress(this.e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f10637b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f10637b;
    }
}
