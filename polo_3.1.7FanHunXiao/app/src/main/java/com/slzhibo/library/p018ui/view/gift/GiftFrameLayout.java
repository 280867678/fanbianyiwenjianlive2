package com.slzhibo.library.p018ui.view.gift;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.GlideUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimModel;
import p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimationUtil;
import p067e.p304t.p305a.p316h.p328f.p337d.ICustomAnim;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback;

/* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout */
/* loaded from: classes2.dex */
public class GiftFrameLayout extends RelativeLayout implements Handler.Callback {

    /* renamed from: A */
    public AbstractC2803h f7761A;

    /* renamed from: B */
    public boolean f7762B;

    /* renamed from: b */
    public Context f7763b;

    /* renamed from: c */
    public Handler f7764c;

    /* renamed from: d */
    public Handler f7765d;

    /* renamed from: e */
    public Runnable f7766e;

    /* renamed from: f */
    public Runnable f7767f;

    /* renamed from: g */
    public GiftAnimModel f7768g;

    /* renamed from: h */
    public int f7769h;

    /* renamed from: i */
    public volatile int f7770i;

    /* renamed from: j */
    public volatile int f7771j;

    /* renamed from: k */
    public volatile int f7772k;

    /* renamed from: l */
    public boolean f7773l;

    /* renamed from: m */
    public ICustomAnim f7774m;

    /* renamed from: n */
    public boolean f7775n;

    /* renamed from: o */
    public final int[] f7776o;

    /* renamed from: p */
    public View f7777p;

    /* renamed from: q */
    public RelativeLayout f7778q;

    /* renamed from: r */
    public TextView f7779r;

    /* renamed from: s */
    public TextView f7780s;

    /* renamed from: t */
    public ImageView f7781t;

    /* renamed from: u */
    public SVGAImageView f7782u;

    /* renamed from: v */
    public SVGAParser f7783v;

    /* renamed from: w */
    public LinearLayout f7784w;

    /* renamed from: x */
    public LinearLayout f7785x;

    /* renamed from: y */
    public LinearLayout f7786y;

    /* renamed from: z */
    public AbstractC2801f f7787z;

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$a */
    /* loaded from: classes2.dex */
    public class RunnableC2796a implements Runnable {
        public RunnableC2796a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GiftFrameLayout.this.f7770i > GiftFrameLayout.this.f7771j) {
                GiftFrameLayout.this.f7764c.sendEmptyMessage(1002);
            }
            GiftFrameLayout.this.f7765d.postDelayed(GiftFrameLayout.this.f7766e, 200L);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$b */
    /* loaded from: classes2.dex */
    public class C2797b extends AnimatorListenerAdapter {
        public C2797b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            GiftFrameLayout.this.m14589f();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$c */
    /* loaded from: classes2.dex */
    public class C2798c extends AnimatorListenerAdapter {
        public C2798c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GiftFrameLayout.this.m14596b(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            GiftFrameLayout.this.f7782u.setVisibility(0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$d */
    /* loaded from: classes2.dex */
    public class C2799d extends AnimatorListenerAdapter {
        public C2799d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GiftFrameLayout.this.m14595c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$e */
    /* loaded from: classes2.dex */
    public class C2800e extends AnimatorListenerAdapter {
        public C2800e(GiftFrameLayout giftFrameLayout) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$f */
    /* loaded from: classes2.dex */
    public interface AbstractC2801f {
        /* renamed from: a */
        void mo14578a(GiftAnimModel dVar);

        /* renamed from: b */
        void mo14577b(GiftAnimModel dVar);
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$g */
    /* loaded from: classes2.dex */
    public class RunnableC2802g implements Runnable {
        public RunnableC2802g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GiftFrameLayout.this.m14593d();
        }

        public /* synthetic */ RunnableC2802g(GiftFrameLayout giftFrameLayout, RunnableC2796a aVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$h */
    /* loaded from: classes2.dex */
    public interface AbstractC2803h {
        /* renamed from: a */
        void mo3312a(GiftFrameLayout giftFrameLayout);

        /* renamed from: a */
        void mo3307a(GiftAnimModel dVar);
    }

    /* renamed from: com.slzhibo.library.ui.view.gift.GiftFrameLayout$i */
    /* loaded from: classes2.dex */
    public class C2804i implements SVGACallback {
        public C2804i() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            if (GiftFrameLayout.this.f7768g != null) {
                GiftFrameLayout.this.m14583i();
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2832a(int i, double d) {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: b */
        public void mo2831b() {
        }

        public /* synthetic */ C2804i(GiftFrameLayout giftFrameLayout, RunnableC2796a aVar) {
            this();
        }
    }

    public GiftFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m14601a(boolean z) {
    }

    public int getCombo() {
        return this.f7771j;
    }

    public String getCurrentGiftId() {
        GiftAnimModel dVar = this.f7768g;
        if (dVar != null) {
            return dVar.m3280d();
        }
        return null;
    }

    public String getCurrentSendUserId() {
        GiftAnimModel dVar = this.f7768g;
        if (dVar != null) {
            return dVar.m3256n();
        }
        return null;
    }

    public GiftAnimModel getGift() {
        return this.f7768g;
    }

    public int getGiftCount() {
        int i;
        synchronized (this) {
            i = this.f7770i;
        }
        return i;
    }

    public int getIndex() {
        return this.f7769h;
    }

    public int getJumpCombo() {
        return this.f7772k;
    }

    public long getSendGiftTime() {
        long longValue;
        synchronized (this) {
            longValue = this.f7768g.m3266i().longValue();
        }
        return longValue;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1002) {
            this.f7771j++;
            m14602a(String.valueOf(this.f7771j));
            m14596b(false);
            m14581k();
        }
        return true;
    }

    /* renamed from: i */
    public final void m14583i() {
        if (this.f7768g != null) {
            GlideUtils.loadImage(getContext(), this.f7782u, this.f7768g.m3274f(), ConvertUtils.m10356a(35.0f), ConvertUtils.m10356a(35.0f));
        }
    }

    /* renamed from: j */
    public void m14582j() {
        Handler handler = this.f7764c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f7764c = null;
        }
        Handler handler2 = this.f7765d;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f7765d = null;
        }
        if (this.f7761A != null) {
            this.f7761A = null;
        }
        if (this.f7787z != null) {
            this.f7787z = null;
        }
        SVGAImageView sVGAImageView = this.f7782u;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback(null);
        }
        if (this.f7783v != null) {
            this.f7783v = null;
        }
    }

    /* renamed from: k */
    public final void m14581k() {
        m14579m();
        Runnable runnable = this.f7767f;
        if (runnable != null) {
            this.f7764c.removeCallbacks(runnable);
            this.f7767f = null;
        }
    }

    /* renamed from: l */
    public final void m14580l() {
        this.f7766e = null;
        this.f7767f = null;
        this.f7768g = null;
        this.f7769h = -1;
        this.f7770i = 0;
        this.f7771j = 0;
        this.f7772k = 0;
        this.f7773l = false;
        this.f7775n = false;
    }

    /* renamed from: m */
    public final void m14579m() {
        this.f7765d.removeCallbacksAndMessages(null);
    }

    public void setCurrentShowStatus(boolean z) {
        this.f7771j = 0;
        this.f7773l = z;
    }

    public void setCurrentStart(boolean z) {
        this.f7768g.m3288a(z);
    }

    public void setDelete(boolean z) {
        this.f7762B = z;
    }

    public synchronized void setGiftAddCount(int i) {
        this.f7770i = i;
        if (this.f7768g != null) {
            this.f7768g.m3292a(this.f7770i);
        }
    }

    public void setGiftAnimationListener(AbstractC2803h hVar) {
        this.f7761A = hVar;
    }

    public synchronized void setGiftCount(int i) {
        this.f7770i += i;
        if (this.f7768g != null) {
            this.f7768g.m3292a(this.f7770i);
        }
    }

    public void setGiftViewEndVisibility(boolean z) {
        if (!this.f7775n || !z) {
            setVisibility(4);
        } else {
            setVisibility(8);
        }
    }

    public void setHideMode(boolean z) {
        this.f7775n = z;
    }

    public void setIndex(int i) {
        this.f7769h = i;
    }

    public void setJumpCombo(int i) {
        this.f7772k = i;
    }

    public synchronized void setSendGiftTime(long j) {
        this.f7768g.m3290a(Long.valueOf(j));
    }

    public GiftFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7764c = new Handler(this);
        this.f7765d = new Handler(this);
        this.f7769h = 1;
        this.f7771j = 0;
        this.f7772k = 1;
        this.f7773l = false;
        this.f7775n = false;
        this.f7776o = new int[]{R$drawable.fq_ic_gift_num_0, R$drawable.fq_ic_gift_num_1, R$drawable.fq_ic_gift_num_2, R$drawable.fq_ic_gift_num_3, R$drawable.fq_ic_gift_num_4, R$drawable.fq_ic_gift_num_5, R$drawable.fq_ic_gift_num_6, R$drawable.fq_ic_gift_num_7, R$drawable.fq_ic_gift_num_8, R$drawable.fq_ic_gift_num_9};
        this.f7763b = context;
        m14587g();
    }

    /* renamed from: a */
    public /* synthetic */ void m14606a(View view) {
        AbstractC2803h hVar = this.f7761A;
        if (hVar != null) {
            hVar.mo3307a(this.f7768g);
        }
    }

    /* renamed from: b */
    public void m14600b() {
        Handler handler = this.f7764c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f7764c = null;
        }
        Handler handler2 = this.f7765d;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f7765d = null;
        }
        if (this.f7761A != null) {
            this.f7761A = null;
        }
        if (this.f7787z != null) {
            this.f7787z = null;
        }
        SVGAImageView sVGAImageView = this.f7782u;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback(null);
        }
        if (this.f7783v != null) {
            this.f7783v = null;
        }
        m14580l();
    }

    /* renamed from: c */
    public void m14595c() {
        if (this.f7764c == null) {
            return;
        }
        if (this.f7770i > this.f7771j) {
            this.f7764c.sendEmptyMessage(1002);
            return;
        }
        this.f7767f = new RunnableC2802g(this, null);
        Handler handler = this.f7764c;
        Runnable runnable = this.f7767f;
        GiftAnimModel dVar = this.f7768g;
        handler.postDelayed(runnable, dVar == null ? 3000L : dVar.m3271g());
        m14607a();
    }

    /* renamed from: d */
    public final void m14593d() {
        m14581k();
        AbstractC2803h hVar = this.f7761A;
        if (hVar != null) {
            hVar.mo3312a(this);
        }
    }

    /* renamed from: e */
    public void m14591e() {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f));
        ofPropertyValuesHolder.setStartDelay(0L);
        ofPropertyValuesHolder.setDuration(0L);
        ofPropertyValuesHolder.start();
    }

    /* renamed from: f */
    public void m14589f() {
        if (this.f7768g != null) {
            setVisibility(0);
            m14583i();
        }
    }

    /* renamed from: g */
    public final void m14587g() {
        this.f7777p = LayoutInflater.from(this.f7763b).inflate(R$layout.fq_layout_gift_anim_view, (ViewGroup) null);
        this.f7778q = (RelativeLayout) this.f7777p.findViewById(R$id.fq_rl_name_bg);
        this.f7779r = (TextView) this.f7777p.findViewById(R$id.fq_stv_name);
        this.f7780s = (TextView) this.f7777p.findViewById(R$id.fq_tv_gift_name);
        this.f7781t = (ImageView) this.f7777p.findViewById(R$id.iv_avatar);
        this.f7782u = (SVGAImageView) this.f7777p.findViewById(R$id.fq_iv_gift_svga_view);
        this.f7784w = (LinearLayout) this.f7777p.findViewById(R$id.ll_gift_num_bg);
        this.f7785x = (LinearLayout) this.f7777p.findViewById(R$id.ll_gift_num);
        this.f7786y = (LinearLayout) this.f7777p.findViewById(R$id.ll_batch_num);
        this.f7783v = new SVGAParser(this.f7763b);
        this.f7782u.setCallback(new C2804i(this, null));
        this.f7779r.setSelected(true);
        for (int i = 0; i < 5; i++) {
            ImageView imageView = new ImageView(this.f7763b);
            imageView.setVisibility(8);
            this.f7785x.addView(imageView);
        }
        for (int i2 = 0; i2 < 5; i2++) {
            ImageView imageView2 = new ImageView(this.f7763b);
            imageView2.setVisibility(8);
            this.f7786y.addView(imageView2);
        }
        addView(this.f7777p);
        findViewById(R$id.fq_rl_name_bg).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftFrameLayout.this.m14606a(view);
            }
        });
    }

    /* renamed from: h */
    public boolean m14585h() {
        return this.f7773l;
    }

    /* renamed from: a */
    public boolean m14604a(GiftAnimModel dVar) {
        if (dVar == null) {
            return false;
        }
        this.f7768g = dVar;
        if (this.f7768g.m3268h() == 0) {
            this.f7770i = this.f7768g.m3283c();
            this.f7771j = 1;
        } else {
            this.f7770i = this.f7768g.m3268h();
            this.f7771j = this.f7768g.m3268h();
        }
        this.f7772k = this.f7768g.m3268h();
        if (!TextUtils.isEmpty(dVar.m3254o())) {
            this.f7779r.setText(dVar.m3254o());
        }
        if (!TextUtils.isEmpty(dVar.m3280d())) {
            this.f7780s.setText(this.f7763b.getString(R$string.fq_send) + this.f7763b.getString(R$string.fq_black_space) + dVar.m3277e());
        }
        this.f7787z = dVar.m3293a();
        if (!this.f7768g.m3246s()) {
            m14597b(this.f7768g.f18912n);
        }
        GlideUtils.loadAvatar(this.f7763b, this.f7781t, dVar.m3262k(), R$drawable.fq_ic_placeholder_avatar);
        this.f7773l = true;
        return true;
    }

    /* renamed from: b */
    public void m14598b(ICustomAnim fVar) {
        GiftAnimModel gift = getGift();
        gift.m3282c(this.f7771j);
        AbstractC2801f fVar2 = this.f7787z;
        if (fVar2 != null) {
            fVar2.mo14577b(gift);
        }
        this.f7774m = fVar;
        if (fVar == null) {
            ObjectAnimator a = GiftAnimationUtil.m3242a(this.f7778q, -getWidth(), 0.0f, 400, new OvershootInterpolator());
            a.addListener(new C2797b());
            ObjectAnimator a2 = GiftAnimationUtil.m3242a(this.f7782u, -getWidth(), 0.0f, 400, new DecelerateInterpolator());
            a2.addListener(new C2798c());
            GiftAnimationUtil.m3245a(a, a2);
            return;
        }
        fVar.mo3239b(this, this.f7777p);
    }

    /* renamed from: a */
    public final void m14607a() {
        this.f7766e = new RunnableC2796a();
        this.f7765d.postDelayed(this.f7766e, 200L);
    }

    /* renamed from: a */
    public AnimatorSet m14603a(ICustomAnim fVar) {
        GiftAnimModel gift = getGift();
        gift.m3282c(this.f7771j);
        AbstractC2801f fVar2 = this.f7787z;
        if (fVar2 != null && !this.f7762B) {
            fVar2.mo14578a(gift);
        }
        if (fVar != null) {
            return fVar.mo3241a(this, this.f7777p);
        }
        ObjectAnimator a = GiftAnimationUtil.m3243a(this, 0.0f, -80.0f, 300, 0);
        a.addListener(new C2800e(this));
        return GiftAnimationUtil.m3245a(a, GiftAnimationUtil.m3243a(this, 100.0f, 0.0f, 0, 0));
    }

    /* renamed from: b */
    public void m14596b(boolean z) {
        ICustomAnim fVar = this.f7774m;
        if (fVar != null) {
            fVar.mo3240a(this, this.f7777p, z);
        } else if (z) {
            m14595c();
        } else {
            ObjectAnimator a = GiftAnimationUtil.m3244a(this.f7784w);
            a.addListener(new C2799d());
            a.start();
        }
    }

    /* renamed from: a */
    public void m14602a(String str) {
        this.f7785x.setVisibility(8);
        int childCount = this.f7785x.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.f7785x.getChildAt(i).setVisibility(8);
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int parseInt = Integer.parseInt(String.valueOf(str.charAt(i2)));
            ImageView imageView = (ImageView) this.f7785x.getChildAt(i2);
            imageView.setVisibility(0);
            if (imageView.getTag() == null || ((Integer) imageView.getTag()).intValue() != parseInt) {
                switch (parseInt) {
                    case 0:
                        imageView.setImageResource(this.f7776o[0]);
                        continue;
                    case 1:
                        imageView.setImageResource(this.f7776o[1]);
                        continue;
                    case 2:
                        imageView.setImageResource(this.f7776o[2]);
                        continue;
                    case 3:
                        imageView.setImageResource(this.f7776o[3]);
                        continue;
                    case 4:
                        imageView.setImageResource(this.f7776o[4]);
                        continue;
                    case 5:
                        imageView.setImageResource(this.f7776o[5]);
                        continue;
                    case 6:
                        imageView.setImageResource(this.f7776o[6]);
                        continue;
                    case 7:
                        imageView.setImageResource(this.f7776o[7]);
                        continue;
                    case 8:
                        imageView.setImageResource(this.f7776o[8]);
                        continue;
                    case 9:
                        imageView.setImageResource(this.f7776o[9]);
                        continue;
                    default:
                        imageView.setTag(Integer.valueOf(parseInt));
                        continue;
                }
            }
        }
        this.f7785x.setVisibility(0);
    }

    /* renamed from: b */
    public void m14597b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f7786y.setVisibility(8);
            int childCount = this.f7786y.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f7786y.getChildAt(i).setVisibility(8);
            }
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                int parseInt = Integer.parseInt(String.valueOf(str.charAt(i2)));
                ImageView imageView = (ImageView) this.f7786y.getChildAt(i2);
                imageView.setVisibility(0);
                if (imageView.getTag() == null || ((Integer) imageView.getTag()).intValue() != parseInt) {
                    switch (parseInt) {
                        case 0:
                            imageView.setImageResource(this.f7776o[0]);
                            continue;
                        case 1:
                            imageView.setImageResource(this.f7776o[1]);
                            continue;
                        case 2:
                            imageView.setImageResource(this.f7776o[2]);
                            continue;
                        case 3:
                            imageView.setImageResource(this.f7776o[3]);
                            continue;
                        case 4:
                            imageView.setImageResource(this.f7776o[4]);
                            continue;
                        case 5:
                            imageView.setImageResource(this.f7776o[5]);
                            continue;
                        case 6:
                            imageView.setImageResource(this.f7776o[6]);
                            continue;
                        case 7:
                            imageView.setImageResource(this.f7776o[7]);
                            continue;
                        case 8:
                            imageView.setImageResource(this.f7776o[8]);
                            continue;
                        case 9:
                            imageView.setImageResource(this.f7776o[9]);
                            continue;
                        default:
                            imageView.setTag(Integer.valueOf(parseInt));
                            continue;
                    }
                }
            }
            this.f7786y.setVisibility(0);
        }
    }
}
