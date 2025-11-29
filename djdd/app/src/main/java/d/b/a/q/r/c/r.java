package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.h;
import d.b.a.q.p.z.e;
import java.security.MessageDigest;

/* compiled from: FitCenter.java */
/* loaded from: classes.dex */
public class r extends g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6983a = "com.bumptech.glide.load.resource.bitmap.FitCenter";

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f6984b = f6983a.getBytes(h.CHARSET);

    @Override // d.b.a.q.r.c.g
    protected Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        return y.d(eVar, bitmap, i2, i3);
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        return obj instanceof r;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return f6983a.hashCode();
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(f6984b);
    }
}
