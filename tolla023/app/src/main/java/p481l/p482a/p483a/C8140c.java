package p481l.p482a.p483a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.p385uc.crashsdk.export.LogType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/* renamed from: l.a.a.c */
/* loaded from: classes2.dex */
class C8140c {

    /* renamed from: a */
    private AbstractC8141d f31522a;

    /* renamed from: b */
    private File f31523b;

    /* renamed from: c */
    private int f31524c;

    /* renamed from: d */
    private int f31525d;

    /* renamed from: e */
    private boolean f31526e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8140c(AbstractC8141d abstractC8141d, File file, boolean z) {
        this.f31523b = file;
        this.f31522a = abstractC8141d;
        this.f31526e = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(abstractC8141d.mo214a(), null, options);
        this.f31524c = options.outWidth;
        this.f31525d = options.outHeight;
    }

    /* renamed from: b */
    private int m238b() {
        int i = this.f31524c;
        if (i % 2 == 1) {
            i++;
        }
        this.f31524c = i;
        int i2 = this.f31525d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f31525d = i2;
        int max = Math.max(i, i2);
        float min = Math.min(this.f31524c, this.f31525d) / max;
        if (min > 1.0f || min <= 0.5625d) {
            double d = min;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(max / (1280.0d / d));
            }
            int i3 = max / LogType.UNEXP_ANR;
            if (i3 != 0) {
                return i3;
            }
            return 1;
        } else if (max < 1664) {
            return 1;
        } else {
            if (max < 4990) {
                return 2;
            }
            if (max > 4990 && max < 10240) {
                return 4;
            }
            int i4 = max / LogType.UNEXP_ANR;
            if (i4 != 0) {
                return i4;
            }
            return 1;
        }
    }

    /* renamed from: c */
    private Bitmap m237c(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m239a() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = m238b();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.f31522a.mo214a(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        EnumC8138a enumC8138a = EnumC8138a.SINGLE;
        if (enumC8138a.isJPG(this.f31522a.mo214a())) {
            decodeStream = m237c(decodeStream, enumC8138a.getOrientation(this.f31522a.mo214a()));
        }
        decodeStream.compress(this.f31526e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f31523b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f31523b;
    }
}
