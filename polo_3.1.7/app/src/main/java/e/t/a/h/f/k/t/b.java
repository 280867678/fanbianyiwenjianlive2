package e.t.a.h.f.k.t;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.slzhibo.library.ui.view.widget.luban.Checker;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Engine.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public c f13581a;

    /* renamed from: b  reason: collision with root package name */
    public File f13582b;

    /* renamed from: c  reason: collision with root package name */
    public int f13583c;

    /* renamed from: d  reason: collision with root package name */
    public int f13584d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13585e;

    public b(c cVar, File file, boolean z) throws IOException {
        this.f13582b = file;
        this.f13581a = cVar;
        this.f13585e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(cVar.open(), null, options);
        this.f13583c = options.outWidth;
        this.f13584d = options.outHeight;
    }

    public final Bitmap a(Bitmap bitmap, int i2) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i2);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public final int b() {
        int i2 = this.f13583c;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f13583c = i2;
        int i3 = this.f13584d;
        if (i3 % 2 == 1) {
            i3++;
        }
        this.f13584d = i3;
        int max = Math.max(this.f13583c, this.f13584d);
        float min = Math.min(this.f13583c, this.f13584d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d2 = min;
            if (d2 > 0.5625d || d2 <= 0.5d) {
                double d3 = max;
                Double.isNaN(d2);
                Double.isNaN(d3);
                return (int) Math.ceil(d3 / (1280.0d / d2));
            }
            int i4 = max / 1280;
            if (i4 == 0) {
                return 1;
            }
            return i4;
        } else if (max < 1664) {
            return 1;
        } else {
            if (max < 4990) {
                return 2;
            }
            if (max > 4990 && max < 10240) {
                return 4;
            }
            int i5 = max / 1280;
            if (i5 == 0) {
                return 1;
            }
            return i5;
        }
    }

    public File a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f13581a.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Checker.SINGLE.isJPG(this.f13581a.open())) {
            decodeStream = a(decodeStream, Checker.SINGLE.getOrientation(this.f13581a.open()));
        }
        decodeStream.compress(this.f13585e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f13582b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f13582b;
    }
}
