package p416e.p417a.p418a.p419a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.security.MessageDigest;
import p416e.p417a.p418a.p419a.p420d.C7082a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.b */
/* loaded from: classes2.dex */
public class C7078b extends AbstractC7077a {

    /* renamed from: b */
    private static int f29085b = 25;

    /* renamed from: c */
    private static int f29086c = 1;

    /* renamed from: d */
    private int f29087d;

    /* renamed from: e */
    private int f29088e;

    public C7078b() {
        this(f29085b, f29086c);
    }

    public C7078b(int i, int i2) {
        this.f29087d = i;
        this.f29088e = i2;
    }

    @Override // p416e.p417a.p418a.p419a.AbstractC7077a
    /* renamed from: b */
    protected Bitmap mo2242b(Context context, AbstractC3559e abstractC3559e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f29088e;
        Bitmap mo13869d = abstractC3559e.mo13869d(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mo13869d);
        int i4 = this.f29088e;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C7082a.m2226a(mo13869d, this.f29087d, true);
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C7078b) {
            C7078b c7078b = (C7078b) obj;
            if (c7078b.f29087d == this.f29087d && c7078b.f29088e == this.f29088e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return 737513610 + (this.f29087d * IjkMediaCodecInfo.RANK_MAX) + (this.f29088e * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f29087d + ", sampling=" + this.f29088e + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f29087d + this.f29088e).getBytes(AbstractC3537g.f14087a));
    }
}
