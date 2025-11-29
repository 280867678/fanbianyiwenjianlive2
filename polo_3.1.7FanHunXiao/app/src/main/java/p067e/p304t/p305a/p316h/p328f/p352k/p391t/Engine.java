package p067e.p304t.p305a.p316h.p328f.p352k.p391t;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.slzhibo.library.p018ui.view.widget.luban.Checker;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: e.t.a.h.f.k.t.b */
/* loaded from: classes2.dex */
public class Engine {

    /* renamed from: a */
    public InputStreamProvider f19649a;

    /* renamed from: b */
    public File f19650b;

    /* renamed from: c */
    public int f19651c;

    /* renamed from: d */
    public int f19652d;

    /* renamed from: e */
    public boolean f19653e;

    public Engine(InputStreamProvider cVar, File file, boolean z) throws IOException {
        this.f19650b = file;
        this.f19649a = cVar;
        this.f19653e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(cVar.open(), null, options);
        this.f19651c = options.outWidth;
        this.f19652d = options.outHeight;
    }

    /* renamed from: a */
    public final Bitmap m2121a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: b */
    public final int m2120b() {
        int i = this.f19651c;
        if (i % 2 == 1) {
            i++;
        }
        this.f19651c = i;
        int i2 = this.f19652d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f19652d = i2;
        int max = Math.max(this.f19651c, this.f19652d);
        float min = Math.min(this.f19651c, this.f19652d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d = min;
            if (d > 0.5625d || d <= 0.5d) {
                double d2 = max;
                Double.isNaN(d);
                Double.isNaN(d2);
                return (int) Math.ceil(d2 / (1280.0d / d));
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
    public File m2122a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m2120b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f19649a.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Checker.SINGLE.isJPG(this.f19649a.open())) {
            decodeStream = m2121a(decodeStream, Checker.SINGLE.getOrientation(this.f19649a.open()));
        }
        decodeStream.compress(this.f19653e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f19650b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f19650b;
    }
}
