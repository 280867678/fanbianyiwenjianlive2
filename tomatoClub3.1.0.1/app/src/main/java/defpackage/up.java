package defpackage;

import android.graphics.RectF;
import android.support.v4.view.MotionEventCompat;
import com.zzhoujay.richtext.ImageHolder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: DrawableSizeHolder.java */
/* renamed from: up  reason: default package */
/* loaded from: classes2.dex */
public class up {
    RectF a;
    ImageHolder.ScaleType b;
    tp c;

    private up(String str, RectF rectF, ImageHolder.ScaleType scaleType, tp tpVar) {
        this.a = rectF;
        this.b = scaleType;
        this.c = tpVar;
    }

    private static byte[] a(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) (i >>> 24)};
    }

    private static float b(InputStream inputStream) throws IOException {
        return Float.intBitsToFloat(c(inputStream));
    }

    private static int c(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4];
        inputStream.read(bArr);
        return a(bArr);
    }

    public void a(OutputStream outputStream) {
        try {
            a(outputStream, this.a.left);
            a(outputStream, this.a.top);
            a(outputStream, this.a.right);
            a(outputStream, this.a.bottom);
            a(outputStream, this.b.intValue());
            a(outputStream, this.c.d());
            a(outputStream, this.c.a());
            a(outputStream, this.c.b());
            a(outputStream, this.c.c());
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            zp.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public up(ImageHolder imageHolder) {
        this(imageHolder.d(), new RectF(0.0f, 0.0f, imageHolder.h(), imageHolder.c()), imageHolder.f(), new tp(imageHolder.a()));
    }

    public static up a(InputStream inputStream, String str) {
        try {
            float b = b(inputStream);
            float b2 = b(inputStream);
            float b3 = b(inputStream);
            float b4 = b(inputStream);
            int c = c(inputStream);
            boolean a = a(inputStream);
            int c2 = c(inputStream);
            float b5 = b(inputStream);
            float b6 = b(inputStream);
            inputStream.close();
            return new up(str, new RectF(b, b2, b3, b4), ImageHolder.ScaleType.valueOf(c), new tp(a, b5, c2, b6));
        } catch (IOException e) {
            zp.a(e);
            return null;
        }
    }

    private static void a(OutputStream outputStream, boolean z) throws IOException {
        outputStream.write(z ? 1 : 0);
    }

    private static boolean a(InputStream inputStream) throws IOException {
        return inputStream.read() != 0;
    }

    private static void a(OutputStream outputStream, int i) throws IOException {
        outputStream.write(a(i));
    }

    private static void a(OutputStream outputStream, float f) throws IOException {
        outputStream.write(a(Float.floatToIntBits(f)));
    }

    private static int a(byte[] bArr) {
        return (bArr[3] << 24) | (bArr[0] & 255) | ((bArr[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bArr[2] << 24) >>> 8);
    }
}
