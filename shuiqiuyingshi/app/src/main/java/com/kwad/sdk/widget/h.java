package com.kwad.sdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import com.kwad.sdk.R;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public float[] f3808a;

    /* renamed from: b  reason: collision with root package name */
    private float f3809b;
    private Path c;
    private Paint d;
    private RectF e;
    private boolean f;
    private a g;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3810a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3811b = true;
        private boolean c = true;
        private boolean d = true;

        public final a a(boolean z) {
            this.f3810a = z;
            return this;
        }

        public final boolean a() {
            return this.f3810a;
        }

        public final a b(boolean z) {
            this.f3811b = z;
            return this;
        }

        public final boolean b() {
            return this.f3811b;
        }

        public final a c(boolean z) {
            this.c = z;
            return this;
        }

        public final boolean c() {
            return this.c;
        }

        public final a d(boolean z) {
            this.d = z;
            return this;
        }

        public final boolean d() {
            return this.d;
        }

        public final void e(boolean z) {
            this.f3810a = true;
            this.f3811b = true;
            this.c = true;
            this.d = true;
        }
    }

    public h() {
        this.f3808a = new float[8];
        this.g = new a();
    }

    public h(a aVar) {
        this.f3808a = new float[8];
        this.g = aVar;
    }

    private float[] b() {
        float f = 0.0f;
        this.f3808a[0] = this.g.a() ? this.f3809b : 0.0f;
        this.f3808a[1] = this.g.a() ? this.f3809b : 0.0f;
        this.f3808a[2] = this.g.b() ? this.f3809b : 0.0f;
        this.f3808a[3] = this.g.b() ? this.f3809b : 0.0f;
        this.f3808a[4] = this.g.c() ? this.f3809b : 0.0f;
        this.f3808a[5] = this.g.c() ? this.f3809b : 0.0f;
        this.f3808a[6] = this.g.d() ? this.f3809b : 0.0f;
        float[] fArr = this.f3808a;
        if (this.g.d()) {
            f = this.f3809b;
        }
        fArr[7] = f;
        return this.f3808a;
    }

    private Path c() {
        try {
            this.c.reset();
        } catch (Exception unused) {
        }
        this.c.addRoundRect(this.e, this.f3809b == 0.0f ? this.f3808a : b(), Path.Direction.CW);
        return this.c;
    }

    public final a a() {
        return this.g;
    }

    public final void a(float f) {
        this.f3809b = f;
    }

    public final void a(int i, int i2) {
        this.e.set(0.0f, 0.0f, i, i2);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            int i = R.attr.ksad_radius;
            int i2 = R.attr.ksad_clipBackground;
            int[] iArr = {i, i2};
            Arrays.sort(iArr);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            this.f3809b = obtainStyledAttributes.getDimensionPixelOffset(Arrays.binarySearch(iArr, i), 0);
            this.f = obtainStyledAttributes.getBoolean(Arrays.binarySearch(iArr, i2), true);
            obtainStyledAttributes.recycle();
        }
        this.c = new Path();
        this.d = new Paint(1);
        this.e = new RectF();
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public final void a(Canvas canvas) {
        if (!this.f) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            canvas.saveLayer(this.e, null, 31);
            return;
        }
        canvas.save();
        canvas.clipPath(c());
    }

    public final void a(float[] fArr) {
        this.f3808a = fArr;
    }

    public final void b(Canvas canvas) {
        if (!this.f) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            canvas.drawPath(c(), this.d);
        }
        canvas.restore();
    }

    public final void c(Canvas canvas) {
        if (Build.VERSION.SDK_INT < 28) {
            canvas.saveLayer(this.e, null, 31);
            return;
        }
        canvas.save();
        canvas.clipPath(c());
    }

    public final void d(Canvas canvas) {
        if (Build.VERSION.SDK_INT < 28) {
            canvas.drawPath(c(), this.d);
        }
        canvas.restore();
    }
}
