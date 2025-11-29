package com.slzhibo.library.p018ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.custom.PKInfoView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p316h.p325d.OnPkViewListener;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimationListener;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimatorListener;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack;
import p067e.p304t.p305a.p432i.C5970b0;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.SvgaUtils;
import p481f.p482a.Flowable;
import p481f.p482a.p483a0.Action;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView */
/* loaded from: classes2.dex */
public class PKInfoView extends RelativeLayout {

    /* renamed from: A */
    public ImageView f6327A;

    /* renamed from: B */
    public TextView f6328B;

    /* renamed from: C */
    public TextView f6329C;

    /* renamed from: D */
    public ImageView f6330D;

    /* renamed from: E */
    public ImageView f6331E;

    /* renamed from: F */
    public ImageView f6332F;

    /* renamed from: G */
    public TextView f6333G;

    /* renamed from: H */
    public ImageView f6334H;

    /* renamed from: I */
    public ImageView f6335I;

    /* renamed from: J */
    public ImageView f6336J;

    /* renamed from: K */
    public TextView f6337K;

    /* renamed from: L */
    public View f6338L;

    /* renamed from: M */
    public View f6339M;

    /* renamed from: N */
    public View f6340N;

    /* renamed from: O */
    public SVGAImageView f6341O;

    /* renamed from: P */
    public SVGAImageView f6342P;

    /* renamed from: Q */
    public SVGAImageView f6343Q;

    /* renamed from: R */
    public SVGAParser f6344R;

    /* renamed from: T */
    public AnimatorSet f6346T;

    /* renamed from: U */
    public AnimatorSet f6347U;

    /* renamed from: V */
    public AnimatorSet f6348V;

    /* renamed from: W */
    public RotateAnimation f6349W;

    /* renamed from: a0 */
    public AnimatorSet f6350a0;

    /* renamed from: b */
    public Context f6351b;

    /* renamed from: b0 */
    public Disposable f6352b0;

    /* renamed from: c */
    public View f6353c;

    /* renamed from: c0 */
    public Disposable f6354c0;

    /* renamed from: d */
    public ImageView f6355d;

    /* renamed from: d0 */
    public OnPkViewListener f6356d0;

    /* renamed from: e */
    public View f6357e;

    /* renamed from: e0 */
    public long f6358e0;

    /* renamed from: f */
    public View f6359f;

    /* renamed from: g */
    public View f6361g;

    /* renamed from: g0 */
    public String f6362g0;

    /* renamed from: h */
    public View f6363h;

    /* renamed from: h0 */
    public String f6364h0;

    /* renamed from: i */
    public View f6365i;

    /* renamed from: i0 */
    public String f6366i0;

    /* renamed from: j */
    public View f6367j;

    /* renamed from: k */
    public TextView f6369k;

    /* renamed from: l */
    public TextView f6371l;

    /* renamed from: m */
    public ImageView f6373m;

    /* renamed from: n */
    public ImageView f6375n;

    /* renamed from: o */
    public ImageView f6377o;

    /* renamed from: o0 */
    public long f6378o0;

    /* renamed from: p */
    public ImageView f6379p;

    /* renamed from: q */
    public ImageView f6380q;

    /* renamed from: r */
    public ImageView f6381r;

    /* renamed from: s */
    public ImageView f6382s;

    /* renamed from: t */
    public ImageView f6383t;

    /* renamed from: u */
    public PKBarView f6384u;

    /* renamed from: v */
    public View f6385v;

    /* renamed from: w */
    public View f6386w;

    /* renamed from: x */
    public ImageView f6387x;

    /* renamed from: y */
    public ImageView f6388y;

    /* renamed from: z */
    public TextView f6389z;

    /* renamed from: S */
    public int[] f6345S = {R$drawable.fq_ic_pk_number_1, R$drawable.fq_ic_pk_number_2, R$drawable.fq_ic_pk_number_3, R$drawable.fq_ic_pk_number_4, R$drawable.fq_ic_pk_number_5, R$drawable.fq_ic_pk_number_6, R$drawable.fq_ic_pk_number_7, R$drawable.fq_ic_pk_number_8, R$drawable.fq_ic_pk_number_9, R$drawable.fq_ic_pk_number_10};

    /* renamed from: f0 */
    public long f6360f0 = 20;

    /* renamed from: j0 */
    public long f6368j0 = 500;

    /* renamed from: k0 */
    public long f6370k0 = 300;

    /* renamed from: l0 */
    public long f6372l0 = 900;

    /* renamed from: m0 */
    public long f6374m0 = 200;

    /* renamed from: n0 */
    public long f6376n0 = 1000;

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$a */
    /* loaded from: classes2.dex */
    public class C2376a extends SimpleSVGACallBack {
        public C2376a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            PKInfoView.this.f6341O.m13367f();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$b */
    /* loaded from: classes2.dex */
    public class C2377b implements Consumer<Long> {
        public C2377b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            long longValue = PKInfoView.this.f6358e0 - l.longValue();
            if (longValue <= 10) {
                PKInfoView.this.f6371l.setVisibility(4);
                PKInfoView.this.f6387x.setVisibility(0);
                PKInfoView.this.m16117k();
                int i = (int) longValue;
                if (i != 0) {
                    PKInfoView.this.f6387x.setImageResource(PKInfoView.this.f6345S[i - 1]);
                    if (PKInfoView.this.f6350a0 != null) {
                        PKInfoView.this.f6350a0.start();
                        return;
                    }
                    return;
                }
                return;
            }
            PKInfoView pKInfoView = PKInfoView.this;
            pKInfoView.setPkCountDownText(pKInfoView.f6358e0 - l.longValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$c */
    /* loaded from: classes2.dex */
    public class C2378c implements Action {
        public C2378c() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            PKInfoView.this.m16113n();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$d */
    /* loaded from: classes2.dex */
    public class C2379d implements Consumer<Long> {
        public C2379d() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            PKInfoView pKInfoView = PKInfoView.this;
            pKInfoView.setPunishmentCountDownText(pKInfoView.f6360f0 - l.longValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$e */
    /* loaded from: classes2.dex */
    public class C2380e extends SimpleAnimatorListener {
        public C2380e(PKInfoView pKInfoView) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$f */
    /* loaded from: classes2.dex */
    public class C2381f extends SimpleAnimatorListener {

        /* renamed from: b */
        public final /* synthetic */ String f6394b;

        public C2381f(String str) {
            this.f6394b = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PKInfoView.this.m16139b(this.f6394b);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$g */
    /* loaded from: classes2.dex */
    public class C2382g extends SimpleAnimatorListener {
        public C2382g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PKInfoView.this.m16112o();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.PKInfoView$h */
    /* loaded from: classes2.dex */
    public class C2383h extends SimpleAnimationListener {
        public C2383h() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleAnimationListener, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            PKInfoView.this.m16119j();
        }
    }

    public PKInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6351b = context;
        m16133d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkCountDownText(long j) {
        if (j <= 60) {
            this.f6369k.setVisibility(4);
            this.f6371l.setVisibility(0);
            this.f6371l.setText(String.valueOf(j));
            return;
        }
        this.f6369k.setText(this.f6351b.getString(R$string.fq_clock_down, C5991i.m1475e(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPunishmentCountDownText(long j) {
        this.f6371l.setText(this.f6351b.getString(R$string.fq_punishment_clock_down, C5991i.m1475e(j)));
    }

    /* renamed from: l */
    public final void m16115l() {
        this.f6369k.setVisibility(4);
        this.f6371l.setVisibility(4);
        long j = this.f6358e0;
        if (j > 60) {
            this.f6369k.setVisibility(0);
        } else if (j <= 60 && j > 10) {
            this.f6371l.setVisibility(0);
        }
        this.f6384u.setVisibility(0);
        setPkCountDownText(this.f6358e0);
        ViewGroup.LayoutParams layoutParams = this.f6371l.getLayoutParams();
        layoutParams.width = ConvertUtils.m10356a(22.0f);
        layoutParams.height = ConvertUtils.m10356a(22.0f);
        this.f6371l.setPadding(0, 0, 0, 0);
        this.f6371l.setLayoutParams(layoutParams);
        this.f6352b0 = Flowable.m577a(0L, 1 + this.f6358e0, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m570a(new C2377b()).m571a(new Action() { // from class: e.t.a.h.f.a.x0
            @Override // p481f.p482a.p483a0.Action
            public final void run() {
                PKInfoView.this.m16130e();
            }
        }).m553d();
    }

    /* renamed from: m */
    public void m16114m() {
        if (this.f6360f0 <= 0) {
            m16113n();
            return;
        }
        Disposable bVar = this.f6354c0;
        if (bVar == null || bVar.isDisposed()) {
            this.f6354c0 = Flowable.m577a(0L, this.f6360f0 + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m570a(new C2379d()).m571a(new C2378c()).m553d();
        }
    }

    /* renamed from: n */
    public final void m16113n() {
        m16105v();
        this.f6371l.setVisibility(4);
        this.f6384u.setVisibility(4);
        this.f6357e.setVisibility(4);
        this.f6359f.setVisibility(4);
        this.f6380q.setVisibility(4);
        this.f6383t.setVisibility(4);
        this.f6379p.setVisibility(4);
        this.f6382s.setVisibility(4);
        this.f6355d.setVisibility(4);
        this.f6377o.setAlpha(0.0f);
        this.f6381r.setAlpha(0.0f);
        this.f6385v.setAlpha(0.0f);
        this.f6386w.setAlpha(0.0f);
    }

    /* renamed from: o */
    public final void m16112o() {
        this.f6371l.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.f6371l.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        this.f6371l.setPadding(ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(5.0f), ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(5.0f));
        this.f6371l.setLayoutParams(layoutParams);
        m16114m();
    }

    /* renamed from: p */
    public void m16111p() {
        m16115l();
        m16125g();
    }

    /* renamed from: q */
    public final void m16110q() {
        AnimatorSet animatorSet = this.f6347U;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f6347U.cancel();
            this.f6347U = null;
        }
        AnimatorSet animatorSet2 = this.f6348V;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.f6348V.cancel();
            this.f6348V = null;
        }
    }

    /* renamed from: r */
    public final void m16109r() {
        AnimatorSet animatorSet = this.f6350a0;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f6350a0.cancel();
            this.f6350a0 = null;
        }
    }

    /* renamed from: s */
    public final void m16108s() {
        AnimatorSet animatorSet = this.f6346T;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f6346T.cancel();
            this.f6346T = null;
        }
    }

    public void setOnPkViewListener(OnPkViewListener kVar) {
        this.f6356d0 = kVar;
    }

    /* renamed from: t */
    public final void m16107t() {
        SVGAImageView sVGAImageView = this.f6343Q;
        if (sVGAImageView != null && sVGAImageView.m13371c()) {
            this.f6343Q.m13367f();
        }
    }

    /* renamed from: u */
    public final void m16106u() {
        SVGAImageView sVGAImageView = this.f6341O;
        if (sVGAImageView != null && sVGAImageView.m13371c()) {
            this.f6341O.m13367f();
        }
        SVGAImageView sVGAImageView2 = this.f6342P;
        if (sVGAImageView2 != null && sVGAImageView2.m13371c()) {
            this.f6342P.m13367f();
        }
    }

    /* renamed from: v */
    public final void m16105v() {
        RotateAnimation rotateAnimation = this.f6349W;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.f6349W.setAnimationListener(null);
        }
        this.f6380q.clearAnimation();
        this.f6383t.clearAnimation();
        this.f6380q.setVisibility(4);
        this.f6383t.setVisibility(4);
    }

    /* renamed from: w */
    public final void m16104w() {
        m16142b(this.f6330D, (String) null);
        m16142b(this.f6331E, (String) null);
        m16142b(this.f6332F, (String) null);
        m16156a(this.f6334H, (String) null);
        m16156a(this.f6335I, (String) null);
        m16156a(this.f6336J, (String) null);
        this.f6329C.setText("0");
        this.f6333G.setText("0");
        m16144b(0L, 0L);
    }

    /* renamed from: c */
    public final void m16136c() {
        this.f6339M.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.m16157a(view);
            }
        });
        this.f6338L.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.m16143b(view);
            }
        });
        this.f6337K.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.m16135c(view);
            }
        });
        this.f6357e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.m16132d(view);
            }
        });
    }

    /* renamed from: d */
    public final void m16133d() {
        RelativeLayout.inflate(this.f6351b, R$layout.fq_layout_pk_info_view, this);
        this.f6340N = findViewById(R$id.tv_home_court);
        this.f6338L = findViewById(R$id.tv_attention_anchor);
        this.f6339M = findViewById(R$id.tv_enter_live);
        this.f6355d = (ImageView) findViewById(R$id.iv_vs_status);
        this.f6357e = findViewById(R$id.rl_versus_red_bg);
        this.f6359f = findViewById(R$id.rl_versus_blue_bg);
        this.f6337K = (TextView) findViewById(R$id.tv_prepare);
        this.f6369k = (TextView) findViewById(R$id.tv_clock);
        this.f6371l = (TextView) findViewById(R$id.tv_clock_60);
        this.f6361g = findViewById(R$id.rl_red_start_bg);
        this.f6363h = findViewById(R$id.rl_blue_start_bg);
        this.f6365i = findViewById(R$id.ll_red_assist_bg);
        this.f6367j = findViewById(R$id.ll_blue_assist_bg);
        this.f6373m = (ImageView) findViewById(R$id.iv_red_group_fail);
        this.f6375n = (ImageView) findViewById(R$id.iv_blue_group_fail);
        this.f6377o = (ImageView) findViewById(R$id.iv_red_pk_emblem);
        this.f6381r = (ImageView) findViewById(R$id.iv_blue_pk_emblem);
        this.f6380q = (ImageView) findViewById(R$id.iv_red_pk_emblem_light);
        this.f6383t = (ImageView) findViewById(R$id.iv_blue_pk_emblem_light);
        this.f6379p = (ImageView) findViewById(R$id.iv_red_pk_emblem_small);
        this.f6382s = (ImageView) findViewById(R$id.iv_blue_pk_emblem_small);
        this.f6386w = findViewById(R$id.iv_blue_shadow_bg);
        this.f6385v = findViewById(R$id.iv_red_shadow_bg);
        this.f6387x = (ImageView) findViewById(R$id.iv_countdown_num);
        this.f6353c = findViewById(R$id.rl_player_bg);
        this.f6384u = (PKBarView) findViewById(R$id.pk_bar);
        this.f6388y = (ImageView) findViewById(R$id.iv_red_anchor_avatar);
        this.f6389z = (TextView) findViewById(R$id.tv_red_anchor_name);
        this.f6327A = (ImageView) findViewById(R$id.iv_blue_anchor_avatar);
        this.f6328B = (TextView) findViewById(R$id.tv_blue_anchor_name);
        this.f6329C = (TextView) findViewById(R$id.tv_red_popularity);
        this.f6330D = (ImageView) findViewById(R$id.iv_red_assist_avatar_1);
        this.f6331E = (ImageView) findViewById(R$id.iv_red_assist_avatar_2);
        this.f6332F = (ImageView) findViewById(R$id.iv_red_assist_avatar_3);
        this.f6333G = (TextView) findViewById(R$id.tv_blue_popularity);
        this.f6334H = (ImageView) findViewById(R$id.iv_blue_assist_avatar_1);
        this.f6335I = (ImageView) findViewById(R$id.iv_blue_assist_avatar_2);
        this.f6336J = (ImageView) findViewById(R$id.iv_blue_assist_avatar_3);
        this.f6385v.setPivotX(0.0f);
        this.f6385v.setPivotY(0.0f);
        this.f6386w.setPivotX(0.0f);
        this.f6386w.setPivotY(0.0f);
        this.f6341O = (SVGAImageView) findViewById(R$id.svga_first_kill_star_light);
        this.f6342P = (SVGAImageView) findViewById(R$id.svga_first_kill_medal);
        this.f6343Q = (SVGAImageView) findViewById(R$id.svga_fire);
        this.f6380q.setImageResource(R$drawable.fq_ic_pk_emblem_victory_light);
        this.f6383t.setImageResource(R$drawable.fq_ic_pk_emblem_victory_light);
        m16136c();
    }

    /* renamed from: e */
    public /* synthetic */ void m16130e() throws Exception {
        this.f6378o0 = System.currentTimeMillis();
        this.f6387x.setVisibility(8);
        m16107t();
        OnPkViewListener kVar = this.f6356d0;
        if (kVar != null) {
            kVar.mo4274a();
        }
    }

    /* renamed from: f */
    public void m16127f() {
        m16104w();
        this.f6385v.setAlpha(0.0f);
        this.f6386w.setAlpha(0.0f);
        this.f6380q.setVisibility(4);
        this.f6383t.setVisibility(4);
        this.f6340N.setVisibility(4);
        this.f6339M.setVisibility(4);
        this.f6338L.setVisibility(4);
        this.f6337K.setVisibility(4);
        m16123h();
        m16121i();
        m16107t();
        m16109r();
        m16108s();
        m16110q();
        m16106u();
        m16105v();
        setVisibility(4);
    }

    /* renamed from: g */
    public void m16125g() {
        this.f6337K.setVisibility(4);
        this.f6361g.setAlpha(1.0f);
        this.f6365i.setAlpha(0.0f);
        this.f6363h.setAlpha(1.0f);
        this.f6367j.setAlpha(0.0f);
        this.f6357e.setVisibility(0);
        this.f6359f.setVisibility(0);
        this.f6355d.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f6357e, "translationX", -507.0f, 0.0f).setDuration(this.f6368j0);
        duration.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f6359f, "translationX", 507.0f, 0.0f).setDuration(this.f6368j0);
        duration2.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.f6355d, "scaleX", 0.0f, 1.0f).setDuration(this.f6368j0);
        duration3.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.f6355d, "scaleY", 0.0f, 1.0f).setDuration(this.f6368j0);
        duration4.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.f6355d, "scaleX", 1.0f, 1.9f, 1.0f).setDuration(this.f6372l0);
        duration5.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.f6355d, "scaleY", 1.0f, 1.9f, 1.0f).setDuration(this.f6372l0);
        duration6.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration7 = ObjectAnimator.ofFloat(this.f6361g, "alpha", 1.0f, 0.0f).setDuration(this.f6374m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration8 = ObjectAnimator.ofFloat(this.f6363h, "alpha", 1.0f, 0.0f).setDuration(this.f6374m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration9 = ObjectAnimator.ofFloat(this.f6365i, "alpha", 0.0f, 1.0f).setDuration(this.f6374m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration10 = ObjectAnimator.ofFloat(this.f6367j, "alpha", 0.0f, 1.0f).setDuration(this.f6374m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        this.f6346T = new AnimatorSet();
        this.f6346T.play(duration).with(duration2).with(duration3).with(duration4).before(duration5).before(duration6);
        this.f6346T.play(duration5).before(duration7).before(duration8);
        this.f6346T.play(duration8).before(duration9).before(duration10);
        this.f6346T.addListener(new C2380e(this));
        this.f6346T.start();
    }

    /* renamed from: h */
    public final void m16123h() {
        Disposable bVar = this.f6352b0;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6352b0.dispose();
            this.f6352b0 = null;
        }
    }

    /* renamed from: i */
    public final void m16121i() {
        Disposable bVar = this.f6354c0;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6354c0.dispose();
            this.f6354c0 = null;
        }
    }

    /* renamed from: j */
    public final void m16119j() {
        this.f6377o.setAlpha(0.0f);
        this.f6381r.setAlpha(0.0f);
        this.f6379p.setVisibility(0);
        this.f6382s.setVisibility(0);
        this.f6380q.setVisibility(4);
        this.f6383t.setVisibility(4);
    }

    /* renamed from: k */
    public final void m16117k() {
        if (this.f6344R == null) {
            this.f6344R = new SVGAParser(getContext());
        }
        if (!this.f6343Q.m13371c()) {
            SvgaUtils.m1615a(ConstantUtils.FIREPOWER_VALUE_SVGA_PATH, this.f6343Q, this.f6344R);
        }
    }

    /* renamed from: b */
    public final void m16138b(String str, String str2) {
        if (this.f6344R == null) {
            this.f6344R = new SVGAParser(getContext());
        }
        boolean equals = TextUtils.equals(this.f6362g0, str);
        SvgaUtils.m1615a(ConstantUtils.FIRST_KILL_STAR_LIGHT_PATH, this.f6341O, this.f6344R);
        SvgaUtils.m1613a(ConstantUtils.FIRST_KILL_MEDAL_PATH, this.f6342P, GlideUtils.getFirstKillSVGADynamicEntity(this.f6351b, str2, equals), this.f6344R);
        this.f6342P.setCallback(new C2376a());
    }

    /* renamed from: a */
    public void m16150a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, boolean z) {
        this.f6362g0 = str;
        this.f6364h0 = str4;
        this.f6366i0 = str5;
        this.f6358e0 = j;
        this.f6360f0 = j2;
        m16142b(this.f6388y, str3);
        this.f6389z.setText(C5970b0.m1622a(str2, 7));
        m16156a(this.f6327A, str6);
        this.f6328B.setText(C5970b0.m1622a(str7, 7));
        m16146a(true);
        m16145b();
        if (z && j > 0) {
            m16158a(j, j2);
        }
        setVisibility(0);
    }

    /* renamed from: c */
    public /* synthetic */ void m16135c(View view) {
        OnPkViewListener kVar = this.f6356d0;
        if (kVar != null) {
            kVar.mo4273a(view);
        }
    }

    /* renamed from: e */
    public final void m16129e(View view) {
        this.f6349W = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f6349W.setDuration(4000L);
        this.f6349W.setAnimationListener(new C2383h());
        view.startAnimation(this.f6349W);
    }

    /* renamed from: b */
    public /* synthetic */ void m16143b(View view) {
        OnPkViewListener kVar = this.f6356d0;
        if (kVar != null) {
            kVar.mo4271a(this.f6364h0, view);
        }
    }

    /* renamed from: b */
    public void m16144b(long j, long j2) {
        this.f6384u.m16161a(j, j2);
    }

    /* renamed from: b */
    public final void m16145b() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6387x, "scaleX", 1.0f, 1.6f, 1.2f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6387x, "scaleY", 1.0f, 1.6f, 1.2f);
        this.f6350a0 = new AnimatorSet();
        this.f6350a0.playTogether(ofFloat, ofFloat2);
        this.f6350a0.setDuration(800L);
    }

    /* renamed from: a */
    public void m16149a(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        this.f6362g0 = str;
        this.f6364h0 = str4;
        this.f6366i0 = str5;
        m16142b(this.f6388y, str3);
        this.f6389z.setText(C5970b0.m1622a(str2, 7));
        m16156a(this.f6327A, str6);
        this.f6328B.setText(C5970b0.m1622a(str7, 7));
        m16146a(z);
        m16145b();
        setVisibility(0);
    }

    /* renamed from: b */
    public final void m16139b(String str) {
        char c;
        ImageView imageView;
        int hashCode = str.hashCode();
        if (hashCode != -1335637709) {
            if (hashCode == 117724 && str.equals("win")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("defeat")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            this.f6380q.setVisibility(0);
            this.f6383t.setVisibility(4);
            this.f6375n.setVisibility(0);
            m16129e(this.f6380q);
            imageView = this.f6375n;
        } else if (c != 1) {
            imageView = null;
        } else {
            this.f6380q.setVisibility(4);
            this.f6383t.setVisibility(0);
            this.f6373m.setVisibility(0);
            m16129e(this.f6383t);
            imageView = this.f6373m;
        }
        if (imageView != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(imageView, "scaleX", 1.7f, 1.0f).setDuration(this.f6370k0);
            duration.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.7f, 1.0f).setDuration(this.f6370k0);
            duration2.setInterpolator(new AccelerateInterpolator());
            this.f6348V = new AnimatorSet();
            this.f6348V.playTogether(duration, duration2);
            this.f6348V.start();
            this.f6348V.addListener(new C2382g());
            return;
        }
        m16119j();
        m16112o();
    }

    /* renamed from: a */
    public void m16158a(long j, long j2) {
        this.f6358e0 = j;
        this.f6360f0 = j2;
        if (j > 0) {
            Disposable bVar = this.f6352b0;
            if (bVar == null || bVar.isDisposed()) {
                m16111p();
            }
        }
    }

    /* renamed from: a */
    public void m16151a(String str, String str2) {
        m16138b(str, str2);
    }

    /* renamed from: a */
    public final void m16146a(boolean z) {
        int i = 0;
        if (!TextUtils.isEmpty(this.f6364h0)) {
            this.f6338L.setVisibility(AppUtils.isAttentionAnchor(this.f6364h0) ? 4 : 0);
        }
        this.f6339M.setVisibility(z ? 0 : 8);
        this.f6340N.setVisibility(0);
        this.f6387x.setVisibility(4);
        this.f6369k.setVisibility(4);
        this.f6371l.setVisibility(4);
        this.f6357e.setVisibility(4);
        this.f6361g.setAlpha(0.0f);
        this.f6365i.setAlpha(0.0f);
        this.f6377o.setAlpha(0.0f);
        this.f6373m.setVisibility(4);
        this.f6379p.setVisibility(4);
        this.f6380q.setVisibility(4);
        this.f6385v.setAlpha(0.0f);
        this.f6359f.setVisibility(4);
        this.f6363h.setAlpha(0.0f);
        this.f6367j.setAlpha(0.0f);
        this.f6381r.setAlpha(0.0f);
        this.f6375n.setVisibility(4);
        this.f6382s.setVisibility(4);
        this.f6383t.setVisibility(4);
        this.f6386w.setAlpha(0.0f);
        this.f6384u.setVisibility(4);
        TextView textView = this.f6337K;
        if (z) {
            i = 4;
        }
        textView.setVisibility(i);
        this.f6337K.setText(R$string.fq_ready_ok);
        this.f6337K.setEnabled(true);
        this.f6355d.setVisibility(4);
        this.f6355d.setImageResource(R$drawable.fq_ic_pk_versus);
    }

    /* renamed from: b */
    public void m16137b(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        m16160a();
        m16148a(str, str2, str3, list, str4, str5, str6, list2);
        long string2long = NumberUtils.string2long(str2);
        long string2long2 = NumberUtils.string2long(str5);
        if (TextUtils.equals(this.f6362g0, str)) {
            string2long = NumberUtils.string2long(str2);
            string2long2 = NumberUtils.string2long(str5);
        } else if (TextUtils.equals(this.f6362g0, str4)) {
            string2long = NumberUtils.string2long(str5);
            string2long2 = NumberUtils.string2long(str2);
        }
        m16152a(string2long > string2long2 ? "win" : string2long < string2long2 ? "defeat" : "tie");
    }

    /* renamed from: b */
    public final void m16142b(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R$drawable.fq_ic_pk_versus_red_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.f6351b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m16132d(View view) {
        OnPkViewListener kVar = this.f6356d0;
        if (kVar != null) {
            kVar.mo4270b();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16157a(View view) {
        OnPkViewListener kVar = this.f6356d0;
        if (kVar != null) {
            kVar.mo4272a(this.f6366i0);
        }
    }

    /* renamed from: a */
    public void m16159a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.f6353c.getLayoutParams();
        layoutParams.height = i;
        this.f6353c.setLayoutParams(layoutParams);
        findViewById(R$id.margin_placeholder).setTranslationY(i2);
    }

    /* renamed from: a */
    public void m16152a(String str) {
        char c;
        View view;
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("rotation", 0.0f, 720.0f);
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.5f, 1.0f);
        PropertyValuesHolder ofFloat3 = PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.5f, 1.0f);
        PropertyValuesHolder ofFloat4 = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.f6377o, ofFloat, ofFloat2, ofFloat3, ofFloat4).setDuration(this.f6376n0);
        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(this.f6381r, ofFloat, ofFloat2, ofFloat3, ofFloat4).setDuration(this.f6376n0);
        int hashCode = str.hashCode();
        if (hashCode == -1335637709) {
            if (str.equals("defeat")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 114832) {
            if (hashCode == 117724 && str.equals("win")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("tie")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                this.f6377o.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.f6379p.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.f6381r.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.f6382s.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.f6355d.setImageResource(R$drawable.fq_ic_pk_versus_tie);
            } else if (c == 2) {
                this.f6377o.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
                this.f6379p.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
                this.f6381r.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
                this.f6382s.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
                this.f6355d.setImageResource(R$drawable.fq_ic_pk_versus_ko);
                view = this.f6385v;
            }
            view = null;
        } else {
            this.f6377o.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
            this.f6379p.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
            this.f6381r.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
            this.f6382s.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
            this.f6355d.setImageResource(R$drawable.fq_ic_pk_versus_ko);
            view = this.f6386w;
        }
        this.f6347U = new AnimatorSet();
        if (view != null) {
            this.f6347U.play(duration).with(duration2).before(ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f).setDuration(this.f6376n0)).before(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(100L));
        } else {
            this.f6347U.playTogether(duration, duration2);
        }
        this.f6347U.addListener(new C2381f(str));
        this.f6347U.start();
    }

    /* renamed from: a */
    public void m16147a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z) {
        if (z) {
            this.f6360f0 -= (System.currentTimeMillis() - this.f6378o0) / 1000;
        }
        m16137b(str, str2, str3, list, str4, str5, str6, list2);
    }

    /* renamed from: a */
    public void m16148a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        if (!TextUtils.equals(this.f6362g0, str) && TextUtils.equals(this.f6362g0, str4)) {
            str5 = str2;
            str2 = str5;
            str6 = str3;
            str3 = str6;
            list2 = list;
            list = list2;
        }
        this.f6329C.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str3)));
        if (list == null || list.isEmpty()) {
            m16142b(this.f6330D, (String) null);
            m16142b(this.f6331E, (String) null);
            m16142b(this.f6332F, (String) null);
        } else if (list.size() >= 3) {
            m16142b(this.f6330D, list.get(0));
            m16142b(this.f6331E, list.get(1));
            m16142b(this.f6332F, list.get(2));
        } else if (list.size() >= 2) {
            m16142b(this.f6330D, list.get(0));
            m16142b(this.f6331E, list.get(1));
            m16142b(this.f6332F, (String) null);
        } else {
            m16142b(this.f6330D, list.get(0));
            m16142b(this.f6331E, (String) null);
            m16142b(this.f6332F, (String) null);
        }
        this.f6333G.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str6)));
        if (list2 == null || list2.isEmpty()) {
            m16156a(this.f6334H, (String) null);
            m16156a(this.f6335I, (String) null);
            m16156a(this.f6336J, (String) null);
        } else if (list2.size() >= 3) {
            m16156a(this.f6334H, list2.get(0));
            m16156a(this.f6335I, list2.get(1));
            m16156a(this.f6336J, list2.get(2));
        } else if (list2.size() >= 2) {
            m16156a(this.f6334H, list2.get(0));
            m16156a(this.f6335I, list2.get(1));
            m16156a(this.f6336J, (String) null);
        } else {
            m16156a(this.f6334H, list2.get(0));
            m16156a(this.f6335I, (String) null);
            m16156a(this.f6336J, (String) null);
        }
        m16144b(NumberUtils.string2long(str2), NumberUtils.string2long(str5));
    }

    /* renamed from: a */
    public final void m16156a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R$drawable.fq_ic_pk_versus_blue_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.f6351b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
        }
    }

    /* renamed from: a */
    public void m16160a() {
        m16123h();
        m16109r();
        m16107t();
        this.f6369k.setVisibility(4);
        this.f6371l.setVisibility(4);
        this.f6387x.setVisibility(4);
        this.f6384u.setVisibility(0);
        this.f6357e.setVisibility(0);
        this.f6359f.setVisibility(0);
        this.f6355d.setVisibility(0);
        this.f6365i.setAlpha(1.0f);
        this.f6367j.setAlpha(1.0f);
    }
}
