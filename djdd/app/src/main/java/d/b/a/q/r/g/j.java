package d.b.a.q.r.g;

import a.b.a.g0;
import android.util.Log;
import d.b.a.q.f;
import d.b.a.q.g;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import d.b.a.q.p.z.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: StreamGifDecoder.java */
/* loaded from: classes.dex */
public class j implements l<InputStream, c> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7072d = "StreamGifDecoder";

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f7073a;

    /* renamed from: b  reason: collision with root package name */
    private final l<ByteBuffer, c> f7074b;

    /* renamed from: c  reason: collision with root package name */
    private final b f7075c;

    public j(List<f> list, l<ByteBuffer, c> lVar, b bVar) {
        this.f7073a = list;
        this.f7074b = lVar;
        this.f7075c = bVar;
    }

    public boolean a(@g0 InputStream inputStream, @g0 k kVar) throws IOException {
        return !((Boolean) kVar.a(i.DISABLE_ANIMATION)).booleanValue() && g.b(this.f7073a, inputStream, this.f7075c) == f.a.GIF;
    }

    public u<c> a(@g0 InputStream inputStream, int i2, int i3, @g0 k kVar) throws IOException {
        byte[] a2 = a(inputStream);
        if (a2 == null) {
            return null;
        }
        return this.f7074b.a(ByteBuffer.wrap(a2), i2, i3, kVar);
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e2) {
            if (!Log.isLoggable(f7072d, 5)) {
                return null;
            }
            Log.w(f7072d, "Error reading data from stream", e2);
            return null;
        }
    }
}
