package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import d.b.a.w.a;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: classes.dex */
public class i implements l<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final o f6945a;

    public i(o oVar) {
        this.f6945a = oVar;
    }

    public boolean a(@g0 ByteBuffer byteBuffer, @g0 k kVar) {
        return this.f6945a.a(byteBuffer);
    }

    public u<Bitmap> a(@g0 ByteBuffer byteBuffer, int i2, int i3, @g0 k kVar) throws IOException {
        return this.f6945a.a(a.c(byteBuffer), i2, i3, kVar);
    }
}
