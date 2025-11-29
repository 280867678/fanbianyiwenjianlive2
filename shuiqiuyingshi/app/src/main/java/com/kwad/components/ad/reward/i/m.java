package com.kwad.components.ad.reward.i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.az;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class m extends x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.ad.reward.l f1997a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1998b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private View f;
    private TextView g;
    private View h;
    private Set<ImageView> i = new HashSet();
    private TextView j;
    private Animator k;

    public m(com.kwad.components.ad.reward.l lVar) {
        this.f1997a = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Animator a(View view) {
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", view.getResources().getDimension(R.dimen.ksad_live_subscribe_card_count_area_trans_y)).setDuration(250L);
        duration.setInterpolator(create);
        return duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Animator a(View view, long j, float f) {
        if (view == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Interpolator create = PathInterpolatorCompat.create(0.22f, 0.59f, 0.36f, 1.0f);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        ofFloat.setDuration(100L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "rotation", 0.0f, f).setDuration(j);
        float f2 = -f;
        long j2 = j * 2;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "rotation", f, f2).setDuration(j2);
        duration2.setInterpolator(create);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "rotation", f2, f).setDuration(j2);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "rotation", f, f2).setDuration(j2);
        duration4.setInterpolator(create);
        animatorSet.playSequentially(ofFloat, duration, duration2, duration3, duration4, ObjectAnimator.ofFloat(view, "rotation", f2, 0.0f).setDuration(j));
        return animatorSet;
    }

    private void a(com.kwad.components.ad.reward.model.a aVar) {
        this.d.setText(aVar.b());
        this.e.setText(aVar.t());
        String a2 = aVar.a();
        Drawable drawable = this.c.getResources().getDrawable(R.drawable.ksad_ic_default_user_avatar);
        KSImageLoader.loadCircleIcon(this.c, a2, drawable);
        String c = com.kwad.components.ad.c.b.c();
        if (!at.a(c)) {
            KSImageLoader.loadImage(this.f1998b, c, aVar.j());
        }
        if (!aVar.r()) {
            this.h.setVisibility(8);
            return;
        }
        this.h.setVisibility(0);
        String o = aVar.o();
        if (!TextUtils.isEmpty(o)) {
            this.j.setText(String.format("%s已预约直播", o));
        }
        if (aVar.s() == null) {
            return;
        }
        List<String> s = aVar.s();
        int i = 0;
        for (ImageView imageView : this.i) {
            if (i < s.size()) {
                imageView.setVisibility(0);
                KSImageLoader.loadCircleIcon(imageView, s.get(i), drawable);
            }
            i++;
        }
    }

    private void d() {
        if (this.m == null) {
            return;
        }
        this.g = (TextView) this.m.findViewById(R.id.ksad_reward_live_subscribe_badge);
        this.f1998b = (ImageView) this.m.findViewById(R.id.ksad_reward_live_subscribe_kwai_logo);
        this.c = (ImageView) this.m.findViewById(R.id.ksad_reward_live_subscribe_icon);
        this.d = (TextView) this.m.findViewById(R.id.ksad_reward_live_subscribe_name);
        this.e = (TextView) this.m.findViewById(R.id.ksad_reward_live_subscribe_desc);
        this.f = this.m.findViewById(R.id.ksad_reward_live_subscribe_btn_follow);
        this.h = this.m.findViewById(R.id.ksad_reward_live_subscribe_follower_area);
        this.i.add((ImageView) this.m.findViewById(R.id.ksad_reward_live_subscribe_follower_icon1));
        this.i.add((ImageView) this.m.findViewById(R.id.ksad_reward_live_subscribe_follower_icon2));
        this.i.add((ImageView) this.m.findViewById(R.id.ksad_reward_live_subscribe_follower_icon3));
        this.j = (TextView) this.m.findViewById(R.id.ksad_reward_live_subscribe_count);
        this.m.setOnClickListener(this);
        this.f.setOnClickListener(this);
    }

    private void e() {
        this.g.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.i.m.1
            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                mVar.k = m.a(mVar.g, 100L, 8.0f);
                m.this.k.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.i.m.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (m.this.k != null) {
                            m.this.k.start();
                        }
                    }
                });
                m.this.k.start();
            }
        }, 500L);
    }

    private void f() {
        az.a(new Runnable() { // from class: com.kwad.components.ad.reward.i.m.2
            @Override // java.lang.Runnable
            public final void run() {
                m.a(m.this.h).start();
            }
        }, 2000L);
    }

    public final void a(ViewGroup viewGroup) {
        super.a(viewGroup, R.id.ksad_reward_live_subscribe_stub, R.id.ksad_reward_live_subscribe_root);
        d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        AdTemplate a2 = wVar.a();
        if (a2 != null) {
            a(com.kwad.components.ad.reward.model.a.d(a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.ad.reward.i.d
    public final void a(boolean z) {
        super.a(z);
        Context context = this.m.getContext();
        if (!ae.e(context)) {
            ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_live_subscribe_card_width_horizontal);
            this.m.setLayoutParams(layoutParams);
        }
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void b() {
        super.b();
        Animator animator = this.k;
        if (animator != null) {
            animator.cancel();
            this.k = null;
        }
    }

    public final void c() {
        e();
        f();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f)) {
            this.f1997a.a(view.getContext(), 29, 1);
        } else if (!view.equals(this.m)) {
        } else {
            this.f1997a.a(view.getContext(), 53, 2);
        }
    }
}
