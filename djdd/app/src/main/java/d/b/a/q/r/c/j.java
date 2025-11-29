package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.h;
import d.b.a.q.p.z.e;
import java.security.MessageDigest;

/* compiled from: CenterCrop.java */
/* loaded from: classes.dex */
public class j extends g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6946a = "com.bumptech.glide.load.resource.bitmap.CenterCrop";

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f6947b = f6946a.getBytes(h.CHARSET);

    @Override // d.b.a.q.r.c.g
    protected Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        return y.a(eVar, bitmap, i2, i3);
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return f6946a.hashCode();
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(f6947b);
    }
}
