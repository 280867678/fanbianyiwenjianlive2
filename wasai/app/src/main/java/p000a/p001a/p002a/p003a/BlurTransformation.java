package p000a.p001a.p002a.p003a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.renderscript.RSRuntimeException;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import p000a.p001a.p002a.p003a.p004a.FastBlur;
import p000a.p001a.p002a.p003a.p004a.RSBlur;

/* renamed from: a.a.a.a.b */
/* loaded from: classes.dex */
public class BlurTransformation extends BitmapTransformation {

    /* renamed from: b */
    private static int f0b = 25;

    /* renamed from: c */
    private static int f1c = 1;

    /* renamed from: d */
    private int f2d;

    /* renamed from: e */
    private int f3e;

    public BlurTransformation() {
        this(f0b, f1c);
    }

    public BlurTransformation(int i, int i2) {
        this.f2d = i;
        this.f3e = i2;
    }

    @Override // p000a.p001a.p002a.p003a.BitmapTransformation
    /* renamed from: a */
    protected Bitmap mo26284a(Context context, BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f3e;
        Bitmap a = eVar.mo11019a(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a);
        int i4 = this.f3e;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT < 18) {
            return FastBlur.m26287a(a, this.f2d, true);
        }
        try {
            return RSBlur.m26286a(context, a, this.f2d);
        } catch (RSRuntimeException unused) {
            return FastBlur.m26287a(a, this.f2d, true);
        }
    }

    @Override // p000a.p001a.p002a.p003a.BitmapTransformation
    /* renamed from: a */
    public String mo26285a() {
        return "BlurTransformation(radius=" + this.f2d + ", sampling=" + this.f3e + ")";
    }
}
