package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.one.cucumber.utils.C10678bc;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: top.zibin.luban.c */
/* loaded from: classes.dex */
class C22210c {

    /* renamed from: a */
    private AbstractC22211d f67669a;

    /* renamed from: b */
    private File f67670b;

    /* renamed from: c */
    private int f67671c;

    /* renamed from: d */
    private int f67672d;

    /* renamed from: e */
    private boolean f67673e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22210c(AbstractC22211d dVar, File file, boolean z) throws IOException {
        this.f67670b = file;
        this.f67669a = dVar;
        this.f67673e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(dVar.mo186a(), null, options);
        this.f67671c = options.outWidth;
        this.f67672d = options.outHeight;
    }

    /* renamed from: b */
    private int m224b() {
        int i = this.f67671c;
        if (i % 2 == 1) {
            i++;
        }
        this.f67671c = i;
        int i2 = this.f67672d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f67672d = i2;
        int max = Math.max(this.f67671c, this.f67672d);
        float min = Math.min(this.f67671c, this.f67672d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d = min;
            if (d > 0.5625d || d <= 0.5d) {
                double d2 = max;
                Double.isNaN(d);
                Double.isNaN(d2);
                return (int) Math.ceil(d2 / (1280.0d / d));
            }
            int i3 = max / C10678bc.f36266a;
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
            int i4 = max / C10678bc.f36266a;
            if (i4 == 0) {
                return 1;
            }
            return i4;
        }
    }

    /* renamed from: a */
    private Bitmap m225a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m226a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m224b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f67669a.mo186a(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Checker.SINGLE.isJPG(this.f67669a.mo186a())) {
            decodeStream = m225a(decodeStream, Checker.SINGLE.getOrientation(this.f67669a.mo186a()));
        }
        decodeStream.compress(this.f67673e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f67670b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f67670b;
    }
}
