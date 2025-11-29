package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.e;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.l.d;

/* compiled from: MaskTransformation.java */
/* loaded from: classes2.dex */
public class h extends a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f9827d = 1;
    private static final String e = "jp.wasabeef.glide.transformations.MaskTransformation.1";
    private static Paint f = new Paint();

    /* renamed from: c  reason: collision with root package name */
    private int f9828c;

    static {
        f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public h(int i) {
        this.f9828c = i;
    }

    @Override // jp.wasabeef.glide.transformations.a
    protected Bitmap a(@NonNull Context context, @NonNull e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap a2 = eVar.a(width, height, Bitmap.Config.ARGB_8888);
        a2.setHasAlpha(true);
        Drawable a3 = d.a(context.getApplicationContext(), this.f9828c);
        Canvas canvas = new Canvas(a2);
        a3.setBounds(0, 0, width, height);
        a3.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f);
        return a2;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        return (obj instanceof h) && ((h) obj).f9828c == this.f9828c;
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public int hashCode() {
        return e.hashCode() + (this.f9828c * 10);
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.f9828c + ")";
    }

    @Override // jp.wasabeef.glide.transformations.a, com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((e + this.f9828c).getBytes(c.f3727b));
    }
}
