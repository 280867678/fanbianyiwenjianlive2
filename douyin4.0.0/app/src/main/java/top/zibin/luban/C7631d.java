package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Engine.java */
/* renamed from: top.zibin.luban.d */
/* loaded from: classes2.dex */
class C7631d {

    /* renamed from: a */
    private InputStreamProvider f37617a;

    /* renamed from: b */
    private File f37618b;

    /* renamed from: c */
    private int f37619c;

    /* renamed from: d */
    private int f37620d;

    /* renamed from: e */
    private boolean f37621e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7631d(InputStreamProvider eVar, File file, boolean z) throws IOException {
        this.f37618b = file;
        this.f37617a = eVar;
        this.f37621e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(eVar.mo443a(), null, options);
        this.f37619c = options.outWidth;
        this.f37620d = options.outHeight;
    }

    /* renamed from: b */
    private int m481b() {
        int i = this.f37619c;
        if (i % 2 == 1) {
            i++;
        }
        this.f37619c = i;
        int i2 = this.f37620d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f37620d = i2;
        int max = Math.max(this.f37619c, this.f37620d);
        float min = Math.min(this.f37619c, this.f37620d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d = min;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(max / (1280.0d / d));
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

    /* renamed from: a */
    private Bitmap m482a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m483a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m481b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f37617a.mo443a(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Checker.SINGLE.m491a(this.f37617a.mo443a())) {
            decodeStream = m482a(decodeStream, Checker.SINGLE.m487b(this.f37617a.mo443a()));
        }
        decodeStream.compress(this.f37621e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f37618b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f37618b;
    }
}
