package com.kwad.components.ad.reward.i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class g extends x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private TextView f1969a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.l f1970b;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public g(com.kwad.components.ad.reward.l lVar) {
        this.f1970b = lVar;
    }

    private static Animator a(View view) {
        if (view == null) {
            return null;
        }
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.ksad_live_card_tips_animation_y);
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", -dimensionPixelSize).setDuration(500L);
        duration.setInterpolator(create);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f).setDuration(2500L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "translationY", 0.0f).setDuration(500L);
        duration3.setInterpolator(create);
        animatorSet.playSequentially(duration, duration2, duration3);
        return animatorSet;
    }

    @Override // com.kwad.components.ad.reward.i.x, com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.m;
    }

    public final void a(ViewGroup viewGroup) {
        super.a(viewGroup, R.id.ksad_card_tips_view, R.id.ksad_card_tips_root);
        if (this.f1969a == null) {
            this.f1969a = (TextView) this.m.findViewById(R.id.ksad_card_tips_title);
        }
        this.m.setOnClickListener(this);
    }

    public final void a(final a aVar, long j) {
        final Animator a2 = a((View) this.m);
        if (a2 == null) {
            aVar.a();
            return;
        }
        a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.i.g.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        });
        this.m.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.i.g.2
            @Override // java.lang.Runnable
            public final void run() {
                a2.start();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        String str;
        TextView textView;
        super.a(wVar);
        AdTemplate a2 = wVar.a();
        if (a2 == null || (str = com.kwad.sdk.core.response.a.b.C(a2).title) == null || (textView = this.f1969a) == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.m)) {
            com.kwad.components.ad.reward.l lVar = this.f1970b;
            lVar.a(lVar.M, 1, 1);
        }
    }
}
