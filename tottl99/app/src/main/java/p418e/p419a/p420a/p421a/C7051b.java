package p418e.p419a.p420a.p421a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.security.MessageDigest;
import p418e.p419a.p420a.p421a.p422d.C7055a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.b */
/* loaded from: classes2.dex */
public class C7051b extends AbstractC7050a {

    /* renamed from: b */
    private static int f26236b = 25;

    /* renamed from: c */
    private static int f26237c = 1;

    /* renamed from: d */
    private int f26238d;

    /* renamed from: e */
    private int f26239e;

    public C7051b() {
        this(f26236b, f26237c);
    }

    public C7051b(int i, int i2) {
        this.f26238d = i;
        this.f26239e = i2;
    }

    @Override // p418e.p419a.p420a.p421a.AbstractC7050a
    /* renamed from: b */
    protected Bitmap mo24793b(Context context, AbstractC3541e abstractC3541e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f26239e;
        Bitmap mo13047d = abstractC3541e.mo13047d(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mo13047d);
        int i4 = this.f26239e;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C7055a.m30231a(mo13047d, this.f26238d, true);
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C7051b) {
            C7051b c7051b = (C7051b) obj;
            if (c7051b.f26238d == this.f26238d && c7051b.f26239e == this.f26239e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return 737513610 + (this.f26238d * IjkMediaCodecInfo.RANK_MAX) + (this.f26239e * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f26238d + ", sampling=" + this.f26239e + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f26238d + this.f26239e).getBytes(AbstractC3519g.f14081a));
    }
}
