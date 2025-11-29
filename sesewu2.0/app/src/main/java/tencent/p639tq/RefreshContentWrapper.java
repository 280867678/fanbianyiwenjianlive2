package tencent.p639tq;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.viewpager.widget.ViewPager;
import tencent.p453nq.RefreshContent;
import tencent.p546qq.CoordinatorLayoutListener;
import tencent.p577rq.SimpleBoundaryDecider;
import tencent.p608sq.SmartUtil;

/* renamed from: tencent.tq.a */
/* loaded from: classes.dex */
public class RefreshContentWrapper implements RefreshContent, CoordinatorLayoutListener, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public View f20876a;

    /* renamed from: b */
    public View f20877b;

    /* renamed from: c */
    public View f20878c;

    /* renamed from: d */
    public View f20879d;

    /* renamed from: e */
    public View f20880e;

    /* renamed from: f */
    public int f20881f = 0;

    /* renamed from: g */
    public boolean f20882g = true;

    /* renamed from: h */
    public boolean f20883h = true;

    /* renamed from: i */
    public SimpleBoundaryDecider f20884i = new SimpleBoundaryDecider();

    public RefreshContentWrapper(View view) {
        this.f20878c = view;
        this.f20877b = view;
        this.f20876a = view;
    }

    /* renamed from: a */
    public boolean m3289a() {
        return this.f20883h && this.f20884i.m3734a(this.f20876a);
    }

    /* renamed from: b */
    public boolean m3288b() {
        return this.f20882g && this.f20884i.m3733b(this.f20876a);
    }

    /* renamed from: c */
    public View m3287c(View view, PointF pointF, View view2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                childCount--;
                View childAt = viewGroup.getChildAt(childCount);
                if (SmartUtil.m3439f(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && SmartUtil.m3441d(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View c = m3287c(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return c;
                }
            }
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m3286d(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r7 == r1) goto L21
            android.view.View r4 = r5.f20877b
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L21
            if (r6 <= 0) goto L16
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = r0
            goto L22
        L16:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L21
            r7.setTranslationY(r3)
        L21:
            r7 = r2
        L22:
            if (r8 == r1) goto L3e
            android.view.View r1 = r5.f20877b
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L3e
            if (r6 >= 0) goto L33
            float r7 = (float) r6
            r8.setTranslationY(r7)
            goto L3f
        L33:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3e
            r8.setTranslationY(r3)
        L3e:
            r0 = r7
        L3f:
            if (r0 != 0) goto L48
            android.view.View r7 = r5.f20877b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.f20877b
            r7.setTranslationY(r3)
        L4d:
            android.view.View r7 = r5.f20879d
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.f20880e
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p639tq.RefreshContentWrapper.m3286d(int, int, int):void");
    }

    /* renamed from: e */
    public ValueAnimator.AnimatorUpdateListener m3285e(int i) {
        View view = this.f20878c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f20878c.canScrollVertically(-1))) {
            return null;
        }
        this.f20881f = i;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f20881f) * this.f20878c.getScaleY();
            View view = this.f20878c;
            if (view instanceof AbsListView) {
                float f = SmartUtil.f20402a;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f20881f = intValue;
    }
}
