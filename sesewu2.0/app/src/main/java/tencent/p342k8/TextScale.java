package tencent.p342k8;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;
import tencent.p459o1.AbstractC3628h;
import tencent.p459o1.TransitionValues;

/* renamed from: tencent.k8.j */
/* loaded from: classes.dex */
public class TextScale extends AbstractC3628h {

    /* compiled from: TextScale.java */
    /* renamed from: tencent.k8.j$a */
    /* loaded from: classes.dex */
    public class C2869a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f12720a;

        public C2869a(TextScale jVar, TextView textView) {
            this.f12720a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f12720a.setScaleX(floatValue);
            this.f12720a.setScaleY(floatValue);
        }
    }

    /* renamed from: H */
    public final void m7405H(TransitionValues pVar) {
        View view = pVar.f15398b;
        if (view instanceof TextView) {
            pVar.f15397a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: d */
    public void mo6460d(TransitionValues pVar) {
        m7405H(pVar);
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: g */
    public void mo6458g(TransitionValues pVar) {
        m7405H(pVar);
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: k */
    public Animator mo6486k(ViewGroup viewGroup, TransitionValues pVar, TransitionValues pVar2) {
        if (pVar == null || pVar2 == null || !(pVar.f15398b instanceof TextView)) {
            return null;
        }
        View view = pVar2.f15398b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = pVar.f15397a;
        Map<String, Object> map2 = pVar2.f15397a;
        float f = 1.0f;
        float floatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        if (map2.get("android:textscale:scale") != null) {
            f = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new C2869a(this, textView));
        return ofFloat;
    }
}
