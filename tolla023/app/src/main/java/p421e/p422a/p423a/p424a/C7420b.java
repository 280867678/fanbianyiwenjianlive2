package p421e.p422a.p423a.p424a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.security.MessageDigest;
import p421e.p422a.p423a.p424a.p425d.C7424a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: e.a.a.a.b */
/* loaded from: classes2.dex */
public class C7420b extends AbstractC7419a {

    /* renamed from: b */
    private static int f29843b = 25;

    /* renamed from: c */
    private static int f29844c = 1;

    /* renamed from: d */
    private int f29845d;

    /* renamed from: e */
    private int f29846e;

    public C7420b() {
        this(f29843b, f29844c);
    }

    public C7420b(int i, int i2) {
        this.f29845d = i;
        this.f29846e = i2;
    }

    @Override // p421e.p422a.p423a.p424a.AbstractC7419a
    /* renamed from: b */
    protected Bitmap mo2371b(Context context, AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f29846e;
        Bitmap mo14780d = abstractC3632e.mo14780d(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mo14780d);
        int i4 = this.f29846e;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C7424a.m2355a(mo14780d, this.f29845d, true);
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C7420b) {
            C7420b c7420b = (C7420b) obj;
            if (c7420b.f29845d == this.f29845d && c7420b.f29846e == this.f29846e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return 737513610 + (this.f29845d * IjkMediaCodecInfo.RANK_MAX) + (this.f29846e * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f29845d + ", sampling=" + this.f29846e + ")";
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f29845d + this.f29846e).getBytes(AbstractC3610g.f14260a));
    }
}
