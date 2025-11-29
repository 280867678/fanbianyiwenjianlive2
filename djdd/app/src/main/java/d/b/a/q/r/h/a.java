package d.b.a.q.r.h;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import d.b.a.q.k;
import d.b.a.q.p.u;
import d.b.a.q.r.d.b;
import java.io.ByteArrayOutputStream;

/* compiled from: BitmapBytesTranscoder.java */
/* loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap.CompressFormat f7076a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7077b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // d.b.a.q.r.h.e
    @h0
    public u<byte[]> a(@g0 u<Bitmap> uVar, @g0 k kVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        uVar.get().compress(this.f7076a, this.f7077b, byteArrayOutputStream);
        uVar.a();
        return new b(byteArrayOutputStream.toByteArray());
    }

    public a(@g0 Bitmap.CompressFormat compressFormat, int i2) {
        this.f7076a = compressFormat;
        this.f7077b = i2;
    }
}
