package d.b.a.q;

import a.b.a.g0;
import d.b.a.q.p.z.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ImageHeaderParser.java */
/* loaded from: classes.dex */
public interface f {
    public static final int UNKNOWN_ORIENTATION = -1;

    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes.dex */
    public enum a {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);
        

        /* renamed from: a  reason: collision with root package name */
        private final boolean f6410a;

        a(boolean z) {
            this.f6410a = z;
        }

        public boolean a() {
            return this.f6410a;
        }
    }

    int a(@g0 InputStream inputStream, @g0 b bVar) throws IOException;

    int a(@g0 ByteBuffer byteBuffer, @g0 b bVar) throws IOException;

    @g0
    a a(@g0 InputStream inputStream) throws IOException;

    @g0
    a a(@g0 ByteBuffer byteBuffer) throws IOException;
}
