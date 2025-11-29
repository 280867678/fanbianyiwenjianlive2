package net.lucode.hackware.magicindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

@TargetApi(11)
/* loaded from: classes2.dex */
public class FragmentContainerHelper {

    /* renamed from: b */
    public ValueAnimator f41116b;

    /* renamed from: a */
    public List<MagicIndicator> f41115a = new ArrayList();

    /* renamed from: c */
    public int f41117c = 150;

    /* renamed from: d */
    public Interpolator f41118d = new AccelerateDecelerateInterpolator();

    /* renamed from: e */
    public Animator.AnimatorListener f41119e = new AnimatorListenerAdapter() { // from class: net.lucode.hackware.magicindicator.FragmentContainerHelper.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FragmentContainerHelper.this.m3521a(0);
            FragmentContainerHelper.this.f41116b = null;
        }
    };

    /* renamed from: f */
    public ValueAnimator.AnimatorUpdateListener f41120f = new ValueAnimator.AnimatorUpdateListener() { // from class: net.lucode.hackware.magicindicator.FragmentContainerHelper.2
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = (int) floatValue;
            float f = floatValue - i;
            if (floatValue < 0.0f) {
                i--;
                f += 1.0f;
            }
            FragmentContainerHelper.this.m3520a(i, f, 0);
        }
    };

    /* renamed from: a */
    public static PositionData m3519a(List<PositionData> list, int i) {
        PositionData positionData;
        if (i >= 0 && i <= list.size() - 1) {
            return list.get(i);
        }
        PositionData positionData2 = new PositionData();
        if (i < 0) {
            positionData = list.get(0);
        } else {
            i = (i - list.size()) + 1;
            positionData = list.get(list.size() - 1);
        }
        positionData2.f41219a = positionData.f41219a + (positionData.m3454b() * i);
        positionData2.f41220b = positionData.f41220b;
        positionData2.f41221c = positionData.f41221c + (positionData.m3454b() * i);
        positionData2.f41222d = positionData.f41222d;
        positionData2.f41223e = positionData.f41223e + (positionData.m3454b() * i);
        positionData2.f41224f = positionData.f41224f;
        positionData2.f41225g = positionData.f41225g + (i * positionData.m3454b());
        positionData2.f41226h = positionData.f41226h;
        return positionData2;
    }

    /* renamed from: a */
    public final void m3521a(int i) {
        for (MagicIndicator magicIndicator : this.f41115a) {
            magicIndicator.m3515a(i);
        }
    }

    /* renamed from: a */
    public final void m3520a(int i, float f, int i2) {
        for (MagicIndicator magicIndicator : this.f41115a) {
            magicIndicator.m3514a(i, f, i2);
        }
    }
}
