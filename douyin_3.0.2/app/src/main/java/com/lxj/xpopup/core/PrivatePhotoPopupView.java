package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpermission.XPermission;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p252b.OnDragChangeListener;
import com.lxj.xpopup.p252b.OnPrivateOptionListener;
import com.lxj.xpopup.p252b.OnSrcViewUpdateListener;
import com.lxj.xpopup.p252b.XPopupImageLoader;
import com.lxj.xpopup.p253c.XPopupUtils;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.IndicatorCirclePointsLayout;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public class PrivatePhotoPopupView extends BasePopupView implements View.OnClickListener, OnDragChangeListener {

    /* renamed from: F */
    protected View f25741F;

    /* renamed from: I */
    private IndicatorCirclePointsLayout f25744I;

    /* renamed from: J */
    private ImageLoadingView f25745J;

    /* renamed from: K */
    private ImageView f25746K;

    /* renamed from: L */
    private ImageView f25747L;

    /* renamed from: M */
    private TextView f25748M;

    /* renamed from: N */
    private TextView f25749N;

    /* renamed from: O */
    private C4555a f25750O;

    /* renamed from: b */
    protected PhotoViewContainer f25752b;

    /* renamed from: c */
    protected BlankView f25753c;

    /* renamed from: d */
    protected TextView f25754d;

    /* renamed from: e */
    protected TextView f25755e;

    /* renamed from: f */
    protected LinearLayout f25756f;

    /* renamed from: g */
    protected LinearLayout f25757g;

    /* renamed from: h */
    protected LinearLayout f25758h;

    /* renamed from: i */
    protected HackyViewPager f25759i;

    /* renamed from: q */
    protected PhotosInfoModel f25762q;

    /* renamed from: r */
    protected XPopupImageLoader f25763r;

    /* renamed from: s */
    protected OnSrcViewUpdateListener f25764s;

    /* renamed from: t */
    protected OnPrivateOptionListener f25765t;

    /* renamed from: w */
    protected ImageView f25768w;

    /* renamed from: x */
    protected PhotoView f25769x;

    /* renamed from: j */
    protected ArgbEvaluator f25760j = new ArgbEvaluator();

    /* renamed from: p */
    protected List<String> f25761p = new ArrayList();

    /* renamed from: u */
    protected int f25766u = 0;

    /* renamed from: v */
    protected Rect f25767v = null;

    /* renamed from: y */
    protected boolean f25770y = false;

    /* renamed from: z */
    protected int f25771z = -1;

    /* renamed from: A */
    protected int f25736A = -1;

    /* renamed from: B */
    protected int f25737B = -1;

    /* renamed from: C */
    protected boolean f25738C = true;

    /* renamed from: D */
    protected boolean f25739D = true;

    /* renamed from: E */
    protected boolean f25740E = false;

    /* renamed from: G */
    protected int f25742G = Color.rgb(0, 0, 0);

    /* renamed from: H */
    boolean f25743H = true;

    /* renamed from: a */
    protected FrameLayout f25751a = (FrameLayout) findViewById(C4496R.C4498id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo10594g() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    public C4555a getPhotoViewAdapter() {
        return this.f25750O;
    }

    public PrivatePhotoPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.f25741F = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25751a, false);
            this.f25741F.setVisibility(4);
            this.f25741F.setAlpha(0.0f);
            this.f25751a.addView(this.f25741F);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_private_photo_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25754d = (TextView) findViewById(C4496R.C4498id.tv_pager_indicator);
        this.f25756f = (LinearLayout) findViewById(C4496R.C4498id.bottomContainer);
        this.f25757g = (LinearLayout) findViewById(C4496R.C4498id.headerContainer);
        this.f25758h = (LinearLayout) findViewById(C4496R.C4498id.llEarnVip);
        this.f25745J = (ImageLoadingView) findViewById(C4496R.C4498id.loading_view);
        this.f25745J.m10645a();
        this.f25744I = (IndicatorCirclePointsLayout) findViewById(C4496R.C4498id.indicator);
        this.f25755e = (TextView) findViewById(C4496R.C4498id.tv_save);
        this.f25753c = (BlankView) findViewById(C4496R.C4498id.placeholderView);
        this.f25752b = (PhotoViewContainer) findViewById(C4496R.C4498id.photoViewContainer);
        this.f25746K = (ImageView) findViewById(C4496R.C4498id.ivBack);
        this.f25747L = (ImageView) findViewById(C4496R.C4498id.ivHeart);
        this.f25748M = (TextView) findViewById(C4496R.C4498id.tvTitle);
        this.f25749N = (TextView) findViewById(C4496R.C4498id.tvHeartNum);
        this.f25752b.setOnDragChangeListener(this);
        this.f25759i = (HackyViewPager) findViewById(C4496R.C4498id.pager);
        this.f25750O = new C4555a();
        this.f25759i.setAdapter(this.f25750O);
        this.f25759i.setOffscreenPageLimit(this.f25761p.size());
        this.f25759i.setCurrentItem(this.f25766u);
        this.f25759i.setVisibility(4);
        this.f25744I.setIndicatorsCount(this.f25761p.size());
        findViewById(C4496R.C4498id.llHeartContainer).setOnClickListener(this);
        this.f25746K.setOnClickListener(this);
        this.f25748M.setOnClickListener(this);
        this.f25757g.setOnClickListener(this);
        this.f25756f.setOnClickListener(this);
        this.f25758h.setOnClickListener(this);
        m10582z();
        int intValue = this.f25762q.getFree_count() != null ? Integer.valueOf(this.f25762q.getFree_count()).intValue() : 5;
        if (this.f25762q.getIs_free_all() == 0 && this.f25766u == intValue - 1) {
            setShowDialog(true);
            this.f25759i.setScanScroll(false);
        }
        this.f25759i.m31144a(new ViewPager.C1088g() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4096a(int i) {
                Log.d("addOnPageChangeListener", "onPageSelected");
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                privatePhotoPopupView.f25766u = i;
                if (privatePhotoPopupView.f25762q.getIs_free_all() == 0 && PrivatePhotoPopupView.this.f25766u == Integer.valueOf(PrivatePhotoPopupView.this.f25762q.getFree_count()).intValue() - 1) {
                    PrivatePhotoPopupView.this.setShowDialog(true);
                    PrivatePhotoPopupView.this.f25759i.setScanScroll(false);
                }
                PrivatePhotoPopupView.this.m10583y();
                if (PrivatePhotoPopupView.this.f25764s != null) {
                    PrivatePhotoPopupView.this.f25764s.m10727a(PrivatePhotoPopupView.this, i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4095a(int i, float f, int i2) {
                super.mo4095a(i, f, i2);
                Log.d("addOnPageChangeListener", "position = " + i + "; positionOffset = " + f + "; positionOffsetPixels = " + i2);
                PrivatePhotoPopupView.this.f25744I.m10423a(i, f);
            }
        });
        if (!this.f25739D) {
            this.f25754d.setVisibility(8);
        }
        if (!this.f25738C) {
            this.f25755e.setVisibility(8);
        } else {
            this.f25755e.setOnClickListener(this);
        }
    }

    /* renamed from: x */
    private void m10584x() {
        this.f25753c.setVisibility(this.f25770y ? 0 : 4);
        if (this.f25770y) {
            int i = this.f25771z;
            if (i != -1) {
                this.f25753c.f25952b = i;
            }
            int i2 = this.f25737B;
            if (i2 != -1) {
                this.f25753c.f25951a = i2;
            }
            int i3 = this.f25736A;
            if (i3 != -1) {
                this.f25753c.f25953c = i3;
            }
            XPopupUtils.m10686a(this.f25753c, this.f25767v.width(), this.f25767v.height());
            this.f25753c.setTranslationX(this.f25767v.left);
            this.f25753c.setTranslationY(this.f25767v.top);
            this.f25753c.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m10583y() {
        if (this.f25761p.size() > 1) {
            int size = this.f25740E ? this.f25766u % this.f25761p.size() : this.f25766u;
            TextView textView = this.f25754d;
            textView.setText((size + 1) + "/" + this.f25761p.size());
        }
    }

    /* renamed from: z */
    private void m10582z() {
        if (this.f25768w != null) {
            if (this.f25769x == null) {
                this.f25769x = new PhotoView(getContext());
                this.f25752b.addView(this.f25769x);
                this.f25769x.setScaleType(this.f25768w.getScaleType());
                this.f25769x.setTranslationX(this.f25767v.left);
                this.f25769x.setTranslationY(this.f25767v.top);
                XPopupUtils.m10686a(this.f25769x, this.f25767v.width(), this.f25767v.height());
            }
            m10584x();
            this.f25769x.setImageDrawable(this.f25768w.getDrawable());
        }
    }

    /* renamed from: c */
    public void m10604c() {
        this.f25748M.setText(this.f25762q.getSource_title());
        TextView textView = this.f25749N;
        textView.setText(this.f25762q.getLike_count() + "");
        this.f25747L.setImageResource(this.f25762q.getIs_like() == 1 ? C4496R.C4497drawable.home_praise_icon : C4496R.C4497drawable.home_unpraise_icon);
    }

    /* renamed from: a */
    public void m10617a(int i) {
        this.f25762q.setIs_like(i);
        PhotosInfoModel photosInfoModel = this.f25762q;
        photosInfoModel.setLike_count(i == 1 ? photosInfoModel.getLike_count() + 1 : photosInfoModel.getLike_count() - 1);
        TextView textView = this.f25749N;
        textView.setText(this.f25762q.getLike_count() + "");
        this.f25747L.setImageResource(i == 1 ? C4496R.C4497drawable.home_praise_icon : C4496R.C4497drawable.home_unpraise_icon);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo10590l() {
        m10604c();
        if (this.f25768w == null) {
            this.f25752b.setBackgroundColor(this.f25742G);
            this.f25759i.setVisibility(0);
            m10583y();
            this.f25752b.f25994b = false;
            super.mo10594g();
            return;
        }
        this.f25752b.f25994b = true;
        this.f25769x.setVisibility(0);
        View view = this.f25741F;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f25769x.post(new Runnable() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.m31408a((ViewGroup) PrivatePhotoPopupView.this.f25769x.getParent(), new TransitionSet().mo31604a(XPopup.m10782c()).m31596a(new ChangeBounds()).m31596a(new ChangeTransform()).m31596a(new ChangeImageTransform()).mo31603a(new FastOutSlowInInterpolator()).mo31597a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: b */
                    public void mo10581b(@NonNull Transition transition) {
                        PrivatePhotoPopupView.this.f25759i.setVisibility(0);
                        PrivatePhotoPopupView.this.f25769x.setVisibility(4);
                        PrivatePhotoPopupView.this.m10583y();
                        PrivatePhotoPopupView.this.f25752b.f25994b = false;
                        RunnableC45492.super.mo10594g();
                    }
                }));
                PrivatePhotoPopupView.this.f25769x.setTranslationY(0.0f);
                PrivatePhotoPopupView.this.f25769x.setTranslationX(0.0f);
                PrivatePhotoPopupView.this.f25769x.setScaleType(ImageView.ScaleType.FIT_CENTER);
                XPopupUtils.m10686a(PrivatePhotoPopupView.this.f25769x, PrivatePhotoPopupView.this.f25752b.getWidth(), PrivatePhotoPopupView.this.f25752b.getHeight());
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                privatePhotoPopupView.m10597e(privatePhotoPopupView.f25742G);
                if (PrivatePhotoPopupView.this.f25741F != null) {
                    PrivatePhotoPopupView.this.f25741F.animate().alpha(1.0f).setDuration(XPopup.m10782c()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10597e(final int i) {
        final int color = ((ColorDrawable) this.f25752b.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PrivatePhotoPopupView.this.f25752b.setBackgroundColor(((Integer) PrivatePhotoPopupView.this.f25760j.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration(XPopup.m10782c()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo10589m() {
        if (this.f25768w == null) {
            this.f25752b.setBackgroundColor(0);
            m10656o();
            this.f25759i.setVisibility(4);
            this.f25753c.setVisibility(4);
            return;
        }
        this.f25754d.setVisibility(4);
        this.f25755e.setVisibility(4);
        this.f25759i.setVisibility(4);
        this.f25769x.setVisibility(0);
        this.f25752b.f25994b = true;
        TransitionManager.m31408a((ViewGroup) this.f25769x.getParent(), new TransitionSet().mo31604a(XPopup.m10782c()).m31596a(new ChangeBounds()).m31596a(new ChangeTransform()).m31596a(new ChangeImageTransform()).mo31603a(new FastOutSlowInInterpolator()).mo31597a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.4
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
            /* renamed from: b */
            public void mo10581b(@NonNull Transition transition) {
                PrivatePhotoPopupView.this.m10656o();
                PrivatePhotoPopupView.this.f25759i.setVisibility(4);
                PrivatePhotoPopupView.this.f25769x.setVisibility(0);
                PrivatePhotoPopupView.this.f25759i.setScaleX(1.0f);
                PrivatePhotoPopupView.this.f25759i.setScaleY(1.0f);
                PrivatePhotoPopupView.this.f25769x.setScaleX(1.0f);
                PrivatePhotoPopupView.this.f25769x.setScaleY(1.0f);
                PrivatePhotoPopupView.this.f25753c.setVisibility(4);
            }
        }));
        this.f25769x.setTranslationY(this.f25767v.top);
        this.f25769x.setTranslationX(this.f25767v.left);
        this.f25769x.setScaleX(1.0f);
        this.f25769x.setScaleY(1.0f);
        this.f25769x.setScaleType(this.f25768w.getScaleType());
        XPopupUtils.m10686a(this.f25769x, this.f25767v.width(), this.f25767v.height());
        m10597e(0);
        View view = this.f25741F;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(XPopup.m10782c()).setListener(new AnimatorListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (PrivatePhotoPopupView.this.f25741F != null) {
                        PrivatePhotoPopupView.this.f25741F.setVisibility(4);
                    }
                }
            }).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo10588n() {
        if (this.f25670n == PopupStatus.Show) {
            this.f25670n = PopupStatus.Dismissing;
            if (this.f25768w != null) {
                HackyViewPager hackyViewPager = this.f25759i;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.m10529c(matrix);
                    this.f25769x.m10528d(matrix);
                }
            }
            mo10589m();
            OnPrivateOptionListener fVar = this.f25765t;
            if (fVar != null) {
                fVar.mo6345b();
            }
        }
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m10613a(PhotosInfoModel photosInfoModel) {
        this.f25762q = photosInfoModel;
        this.f25761p = photosInfoModel.getImages();
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m10611a(OnSrcViewUpdateListener hVar) {
        this.f25764s = hVar;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m10612a(OnPrivateOptionListener fVar) {
        this.f25765t = fVar;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m10610a(XPopupImageLoader kVar) {
        this.f25763r = kVar;
        return this;
    }

    /* renamed from: c */
    public PrivatePhotoPopupView m10601c(boolean z) {
        this.f25770y = z;
        return this;
    }

    /* renamed from: d */
    public PrivatePhotoPopupView m10598d(boolean z) {
        this.f25739D = z;
        return this;
    }

    /* renamed from: e */
    public PrivatePhotoPopupView m10596e(boolean z) {
        this.f25738C = z;
        return this;
    }

    /* renamed from: f */
    public PrivatePhotoPopupView m10595f(boolean z) {
        this.f25740E = z;
        return this;
    }

    /* renamed from: b */
    public PrivatePhotoPopupView m10606b(int i) {
        this.f25771z = i;
        return this;
    }

    /* renamed from: c */
    public PrivatePhotoPopupView m10603c(int i) {
        this.f25737B = i;
        return this;
    }

    /* renamed from: d */
    public PrivatePhotoPopupView m10600d(int i) {
        this.f25736A = i;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m10614a(ImageView imageView, int i) {
        this.f25768w = imageView;
        this.f25766u = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.f25768w.getLocationInWindow(iArr);
            this.f25767v = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    /* renamed from: a */
    public void m10615a(ImageView imageView) {
        m10614a(imageView, this.f25766u);
        m10582z();
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: b */
    public void mo10607b() {
        mo10588n();
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: a */
    public void mo10616a(int i, float f, float f2) {
        Log.d("onDragChange", "onDragChange dy = " + i);
        float f3 = 1.0f - f2;
        this.f25754d.setAlpha(f3);
        this.f25756f.setAlpha(f3);
        this.f25757g.setAlpha(f3);
        View view = this.f25741F;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f25738C) {
            this.f25755e.setAlpha(f3);
        }
        this.f25752b.setBackgroundColor(((Integer) this.f25760j.evaluate(f2 * 0.8f, Integer.valueOf(this.f25742G), 0)).intValue());
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: g */
    public void mo10593g(boolean z) {
        if (this.f25743H) {
            if (z) {
                this.f25759i.setScanScroll(true);
                this.f25759i.setCurrentItem(this.f25766u - 1);
                this.f25743H = false;
            } else if (this.f25762q.getIs_free_all() == 0 && this.f25765t != null && this.f25743H && this.f25766u == Integer.valueOf(this.f25762q.getFree_count()).intValue() - 1) {
                this.f25765t.mo6343c(this);
                this.f25743H = false;
            }
        }
    }

    /* renamed from: h */
    public void m10592h(boolean z) {
        this.f25759i.setScanScroll(z);
        this.f25762q.setIs_free_all(z ? 1 : 0);
    }

    public void setViewPagerIndex(int i) {
        this.f25759i.setCurrentItem(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: s */
    public void mo10587s() {
        super.mo10587s();
        this.f25768w = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnPrivateOptionListener fVar;
        if (view.getId() == C4496R.C4498id.llHeartContainer) {
            OnPrivateOptionListener fVar2 = this.f25765t;
            if (fVar2 != null) {
                fVar2.mo6346a(this);
            }
        } else if (view.getId() != C4496R.C4498id.tvTitle) {
            if (view.getId() == C4496R.C4498id.ivBack) {
                mo10588n();
            } else if (view.getId() == C4496R.C4498id.llEarnVip && (fVar = this.f25765t) != null) {
                fVar.mo6344b(this);
            }
        }
    }

    /* renamed from: v */
    protected void m10586v() {
        XPermission.m10843a(getContext(), "android.permission-group.STORAGE").m10821c(new XPermission.AbstractC4493c() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.6
            @Override // com.lxj.xpermission.XPermission.AbstractC4493c
            /* renamed from: a */
            public void mo10580a() {
                XPopupUtils.m10689a(PrivatePhotoPopupView.this.getContext(), PrivatePhotoPopupView.this.f25763r, PrivatePhotoPopupView.this.f25761p.get(PrivatePhotoPopupView.this.f25740E ? PrivatePhotoPopupView.this.f25766u % PrivatePhotoPopupView.this.f25761p.size() : PrivatePhotoPopupView.this.f25766u));
            }

            @Override // com.lxj.xpermission.XPermission.AbstractC4493c
            /* renamed from: b */
            public void mo10579b() {
                Toast.makeText(PrivatePhotoPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
            }
        }).m10816e();
    }

    /* renamed from: com.lxj.xpopup.core.PrivatePhotoPopupView$a */
    /* loaded from: classes2.dex */
    public class C4555a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo4054a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public C4555a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            if (PrivatePhotoPopupView.this.f25762q.getIs_free_all() == 0) {
                Log.d("PhotoViewAdapter", "photosInfoModel.getFree_count() = " + PrivatePhotoPopupView.this.f25762q.getFree_count());
                if (PrivatePhotoPopupView.this.f25762q.getFree_count() != null) {
                    return Integer.valueOf(PrivatePhotoPopupView.this.f25762q.getFree_count()).intValue();
                }
                return 5;
            } else if (PrivatePhotoPopupView.this.f25762q.getIs_free_all() == 1) {
                return PrivatePhotoPopupView.this.f25761p.size();
            } else {
                return PrivatePhotoPopupView.this.f25740E ? LockFreeTaskQueueCore.f32579e : PrivatePhotoPopupView.this.f25761p.size();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        /* renamed from: a */
        public Object mo4053a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            if (PrivatePhotoPopupView.this.f25763r != null) {
                PrivatePhotoPopupView.this.f25763r.mo6352a(PrivatePhotoPopupView.this.f25766u, i, PrivatePhotoPopupView.this.f25761p.get(PrivatePhotoPopupView.this.f25740E ? i % PrivatePhotoPopupView.this.f25761p.size() : i), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            return photoView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public void mo4052a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    public void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.f25745J;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.f25745J.setProgress(i);
        }
    }

    /* renamed from: i */
    public void m10591i(boolean z) {
        if (this.f25745J.getVisibility() == 0 && z) {
            return;
        }
        if (this.f25745J.getVisibility() == 0 || z) {
            this.f25745J.setVisibility(z ? 0 : 4);
        }
    }

    /* renamed from: w */
    public int m10585w() {
        return this.f25745J.getVisibility();
    }

    public void setShowDialog(boolean z) {
        this.f25743H = z;
    }

    public PhotosInfoModel getPhotosInfoModel() {
        return this.f25762q;
    }

    public void setPhotosInfoModel(PhotosInfoModel photosInfoModel) {
        this.f25762q = photosInfoModel;
    }
}
