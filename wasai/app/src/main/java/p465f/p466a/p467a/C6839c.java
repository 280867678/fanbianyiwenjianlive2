package p465f.p466a.p467a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: Engine.java */
/* renamed from: f.a.a.c */
/* loaded from: classes2.dex */
class C6839c {

    /* renamed from: a */
    private InputStreamProvider f26283a;

    /* renamed from: b */
    private File f26284b;

    /* renamed from: c */
    private int f26285c;

    /* renamed from: d */
    private int f26286d;

    /* renamed from: e */
    private boolean f26287e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6839c(InputStreamProvider dVar, File file, boolean z) throws IOException {
        this.f26284b = file;
        this.f26283a = dVar;
        this.f26287e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(dVar.mo124a(), null, options);
        this.f26285c = options.outWidth;
        this.f26286d = options.outHeight;
    }

    /* renamed from: b */
    private int m148b() {
        int i = this.f26285c;
        if (i % 2 == 1) {
            i++;
        }
        this.f26285c = i;
        int i2 = this.f26286d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f26286d = i2;
        int max = Math.max(this.f26285c, this.f26286d);
        float min = Math.min(this.f26285c, this.f26286d) / max;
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
    private Bitmap m149a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m150a() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m148b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f26283a.mo124a(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (EnumC6838a.SINGLE.m157a(this.f26283a.mo124a())) {
            decodeStream = m149a(decodeStream, EnumC6838a.SINGLE.m154b(this.f26283a.mo124a()));
        }
        decodeStream.compress(this.f26287e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f26284b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f26284b;
    }
}
