package e.t.a.h.f.k.k;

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

/* compiled from: BadgeAnimator.java */
/* loaded from: classes2.dex */
public class b extends ValueAnimator {

    /* renamed from: b  reason: collision with root package name */
    public c[][] f13233b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<QBadgeView> f13234c;

    /* compiled from: BadgeAnimator.java */
    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            QBadgeView qBadgeView = (QBadgeView) b.this.f13234c.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                b.this.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* compiled from: BadgeAnimator.java */
    /* renamed from: e.t.a.h.f.k.k.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0139b extends AnimatorListenerAdapter {
        public C0139b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QBadgeView qBadgeView = (QBadgeView) b.this.f13234c.get();
            if (qBadgeView != null) {
                qBadgeView.j();
            }
        }
    }

    /* compiled from: BadgeAnimator.java */
    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: b  reason: collision with root package name */
        public float f13238b;

        /* renamed from: c  reason: collision with root package name */
        public float f13239c;

        /* renamed from: d  reason: collision with root package name */
        public float f13240d;

        /* renamed from: e  reason: collision with root package name */
        public int f13241e;

        /* renamed from: f  reason: collision with root package name */
        public int f13242f;

        /* renamed from: g  reason: collision with root package name */
        public Paint f13243g = new Paint();

        /* renamed from: a  reason: collision with root package name */
        public Random f13237a = new Random();

        public c(b bVar) {
            this.f13243g.setAntiAlias(true);
            this.f13243g.setStyle(Paint.Style.FILL);
        }

        public void a(float f2, Canvas canvas) {
            this.f13243g.setColor(this.f13241e);
            this.f13238b += this.f13237a.nextInt(this.f13242f) * 0.1f * (this.f13237a.nextFloat() - 0.5f);
            this.f13239c += this.f13237a.nextInt(this.f13242f) * 0.1f * (this.f13237a.nextFloat() - 0.5f);
            float f3 = this.f13238b;
            float f4 = this.f13239c;
            float f5 = this.f13240d;
            canvas.drawCircle(f3, f4, f5 - (f2 * f5), this.f13243g);
        }
    }

    public b(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        this.f13234c = new WeakReference<>(qBadgeView);
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
        this.f13233b = a(bitmap, pointF);
        addUpdateListener(new a());
        addListener(new C0139b());
    }

    public void a(Canvas canvas) {
        for (int i2 = 0; i2 < this.f13233b.length; i2++) {
            int i3 = 0;
            while (true) {
                c[][] cVarArr = this.f13233b;
                if (i3 < cVarArr[i2].length) {
                    cVarArr[i2][i3].a(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i3++;
                }
            }
        }
    }

    public final c[][] a(Bitmap bitmap, PointF pointF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float min = Math.min(width, height) / 6.0f;
        float width2 = pointF.x - (bitmap.getWidth() / 2.0f);
        float height2 = pointF.y - (bitmap.getHeight() / 2.0f);
        c[][] cVarArr = (c[][]) Array.newInstance(c.class, (int) (height / min), (int) (width / min));
        for (int i2 = 0; i2 < cVarArr.length; i2++) {
            for (int i3 = 0; i3 < cVarArr[i2].length; i3++) {
                c cVar = new c(this);
                float f2 = i3 * min;
                float f3 = i2 * min;
                cVar.f13241e = bitmap.getPixel((int) f2, (int) f3);
                cVar.f13238b = f2 + width2;
                cVar.f13239c = f3 + height2;
                cVar.f13240d = min;
                cVar.f13242f = Math.max(width, height);
                cVarArr[i2][i3] = cVar;
            }
        }
        bitmap.recycle();
        return cVarArr;
    }
}
