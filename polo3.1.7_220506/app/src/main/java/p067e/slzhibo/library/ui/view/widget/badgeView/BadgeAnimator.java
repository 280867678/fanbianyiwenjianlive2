package p067e.slzhibo.library.ui.view.widget.badgeView;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* renamed from: e.t.a.h.f.k.k.b */
/* loaded from: classes2.dex */
public class BadgeAnimator extends ValueAnimator {

    /* renamed from: b */
    public C5816c[][] f19158b;

    /* renamed from: c */
    public WeakReference<QBadgeView> f19159c;

    /* compiled from: BadgeAnimator.java */
    /* renamed from: e.t.a.h.f.k.k.b$a */
    /* loaded from: classes2.dex */
    public class C5814a implements ValueAnimator.AnimatorUpdateListener {
        public C5814a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            QBadgeView qBadgeView = (QBadgeView) BadgeAnimator.this.f19159c.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                BadgeAnimator.this.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* compiled from: BadgeAnimator.java */
    /* renamed from: e.t.a.h.f.k.k.b$b */
    /* loaded from: classes2.dex */
    public class C5815b extends AnimatorListenerAdapter {
        public C5815b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QBadgeView qBadgeView = (QBadgeView) BadgeAnimator.this.f19159c.get();
            if (qBadgeView != null) {
                qBadgeView.m14220j();
            }
        }
    }

    /* compiled from: BadgeAnimator.java */
    /* renamed from: e.t.a.h.f.k.k.b$c */
    /* loaded from: classes2.dex */
    public class C5816c {

        /* renamed from: b */
        public float f19163b;

        /* renamed from: c */
        public float f19164c;

        /* renamed from: d */
        public float f19165d;

        /* renamed from: e */
        public int f19166e;

        /* renamed from: f */
        public int f19167f;

        /* renamed from: g */
        public Paint f19168g = new Paint();

        /* renamed from: a */
        public Random f19162a = new Random();

        public C5816c(BadgeAnimator bVar) {
            this.f19168g.setAntiAlias(true);
            this.f19168g.setStyle(Paint.Style.FILL);
        }

        /* renamed from: a */
        public void m2713a(float f, Canvas canvas) {
            this.f19168g.setColor(this.f19166e);
            this.f19163b += this.f19162a.nextInt(this.f19167f) * 0.1f * (this.f19162a.nextFloat() - 0.5f);
            this.f19164c += this.f19162a.nextInt(this.f19167f) * 0.1f * (this.f19162a.nextFloat() - 0.5f);
            float f2 = this.f19163b;
            float f3 = this.f19164c;
            float f4 = this.f19165d;
            canvas.drawCircle(f2, f3, f4 - (f * f4), this.f19168g);
        }
    }

    public BadgeAnimator(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        this.f19159c = new WeakReference<>(qBadgeView);
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
        this.f19158b = m2716a(bitmap, pointF);
        addUpdateListener(new C5814a());
        addListener(new C5815b());
    }

    /* renamed from: a */
    public void m2715a(Canvas canvas) {
        for (int i = 0; i < this.f19158b.length; i++) {
            int i2 = 0;
            while (true) {
                C5816c[][] cVarArr = this.f19158b;
                if (i2 < cVarArr[i].length) {
                    cVarArr[i][i2].m2713a(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i2++;
                }
            }
        }
    }

    /* renamed from: a */
    public final C5816c[][] m2716a(Bitmap bitmap, PointF pointF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float min = Math.min(width, height) / 6.0f;
        float width2 = pointF.x - (bitmap.getWidth() / 2.0f);
        float height2 = pointF.y - (bitmap.getHeight() / 2.0f);
        C5816c[][] cVarArr = (C5816c[][]) Array.newInstance(C5816c.class, (int) (height / min), (int) (width / min));
        for (int i = 0; i < cVarArr.length; i++) {
            for (int i2 = 0; i2 < cVarArr[i].length; i2++) {
                C5816c cVar = new C5816c(this);
                float f = i2 * min;
                float f2 = i * min;
                cVar.f19166e = bitmap.getPixel((int) f, (int) f2);
                cVar.f19163b = f + width2;
                cVar.f19164c = f2 + height2;
                cVar.f19165d = min;
                cVar.f19167f = Math.max(width, height);
                cVarArr[i][i2] = cVar;
            }
        }
        bitmap.recycle();
        return cVarArr;
    }
}
