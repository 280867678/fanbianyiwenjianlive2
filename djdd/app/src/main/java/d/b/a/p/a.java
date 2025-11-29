package d.b.a.p;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* compiled from: GifDecoder.java */
/* loaded from: classes.dex */
public interface a {
    public static final int STATUS_FORMAT_ERROR = 1;
    public static final int STATUS_OK = 0;
    public static final int STATUS_OPEN_ERROR = 2;
    public static final int STATUS_PARTIAL_DECODE = 3;
    public static final int TOTAL_ITERATION_COUNT_FOREVER = 0;

    /* compiled from: GifDecoder.java */
    /* renamed from: d.b.a.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0164a {
        @g0
        Bitmap a(int i2, int i3, @g0 Bitmap.Config config);

        void a(@g0 Bitmap bitmap);

        void a(@g0 byte[] bArr);

        void a(@g0 int[] iArr);

        @g0
        int[] a(int i2);

        @g0
        byte[] b(int i2);
    }

    /* compiled from: GifDecoder.java */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface b {
    }

    int a(int i2);

    int a(@h0 InputStream inputStream, int i2);

    @h0
    Bitmap a();

    void a(@g0 Bitmap.Config config);

    void a(@g0 c cVar, @g0 ByteBuffer byteBuffer);

    void a(@g0 c cVar, @g0 ByteBuffer byteBuffer, int i2);

    void a(@g0 c cVar, @g0 byte[] bArr);

    void b();

    int c();

    void clear();

    int d();

    @g0
    ByteBuffer e();

    void f();

    int g();

    int getHeight();

    int getWidth();

    int h();

    int i();

    int j();

    int k();

    @Deprecated
    int l();

    int read(@h0 byte[] bArr);
}
