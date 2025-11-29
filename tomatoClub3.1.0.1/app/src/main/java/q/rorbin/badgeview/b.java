package q.rorbin.badgeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* compiled from: BadgeAnimator.java */
/* loaded from: classes2.dex */
public class b extends ValueAnimator {
    private c[][] a;
    private WeakReference<QBadgeView> b;

    /* compiled from: BadgeAnimator.java */
    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            QBadgeView qBadgeView = (QBadgeView) b.this.b.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                b.this.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* compiled from: BadgeAnimator.java */
    /* renamed from: q.rorbin.badgeview.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0196b extends AnimatorListenerAdapter {
        C0196b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QBadgeView qBadgeView = (QBadgeView) b.this.b.get();
            if (qBadgeView != null) {
                qBadgeView.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BadgeAnimator.java */
    /* loaded from: classes2.dex */
    public class c {
        float b;
        float c;
        float d;
        int e;
        int f;
        Paint g = new Paint();
        Random a = new Random();

        public c(b bVar) {
            this.g.setAntiAlias(true);
            this.g.setStyle(Paint.Style.FILL);
        }

        public void a(float f, Canvas canvas) {
            this.g.setColor(this.e);
            this.b += this.a.nextInt(this.f) * 0.1f * (this.a.nextFloat() - 0.5f);
            this.c += this.a.nextInt(this.f) * 0.1f * (this.a.nextFloat() - 0.5f);
            float f2 = this.b;
            float f3 = this.c;
            float f4 = this.d;
            canvas.drawCircle(f2, f3, f4 - (f * f4), this.g);
        }
    }

    public b(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        this.b = new WeakReference<>(qBadgeView);
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
        this.a = a(bitmap, pointF);
        addUpdateListener(new a());
        addListener(new C0196b());
    }

    public void a(Canvas canvas) {
        for (int i = 0; i < this.a.length; i++) {
            int i2 = 0;
            while (true) {
                c[][] cVarArr = this.a;
                if (i2 < cVarArr[i].length) {
                    cVarArr[i][i2].a(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i2++;
                }
            }
        }
    }

    private c[][] a(Bitmap bitmap, PointF pointF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float min = Math.min(width, height) / 6.0f;
        float width2 = pointF.x - (bitmap.getWidth() / 2.0f);
        float height2 = pointF.y - (bitmap.getHeight() / 2.0f);
        c[][] cVarArr = (c[][]) Array.newInstance(c.class, (int) (height / min), (int) (width / min));
        for (int i = 0; i < cVarArr.length; i++) {
            for (int i2 = 0; i2 < cVarArr[i].length; i2++) {
                c cVar = new c(this);
                float f = i2 * min;
                float f2 = i * min;
                cVar.e = bitmap.getPixel((int) f, (int) f2);
                cVar.b = f + width2;
                cVar.c = f2 + height2;
                cVar.d = min;
                cVar.f = Math.max(width, height);
                cVarArr[i][i2] = cVar;
            }
        }
        bitmap.recycle();
        return cVarArr;
    }
}
