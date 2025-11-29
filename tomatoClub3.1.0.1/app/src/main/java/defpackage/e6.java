package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.support.annotation.NonNull;

/* compiled from: ThumbDrawable.java */
/* renamed from: e6  reason: default package */
/* loaded from: classes.dex */
public class e6 extends d6 implements Animatable {
    private final int e;
    private boolean f;
    private boolean g;
    private Runnable h = new a();

    /* compiled from: ThumbDrawable.java */
    /* renamed from: e6$a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e6.this.f = true;
            e6.this.invalidateSelf();
            e6.this.g = false;
        }
    }

    public e6(@NonNull ColorStateList colorStateList, int i) {
        super(colorStateList);
        this.e = i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.e;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.g;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        a();
    }

    @Override // defpackage.d6
    public void a(Canvas canvas, Paint paint) {
        if (!this.f) {
            Rect bounds = getBounds();
            canvas.drawCircle(bounds.centerX(), bounds.centerY(), this.e / 2, paint);
        }
    }

    public void b() {
        scheduleSelf(this.h, SystemClock.uptimeMillis() + 100);
        this.g = true;
    }

    public void a() {
        this.f = false;
        this.g = false;
        unscheduleSelf(this.h);
        invalidateSelf();
    }
}
