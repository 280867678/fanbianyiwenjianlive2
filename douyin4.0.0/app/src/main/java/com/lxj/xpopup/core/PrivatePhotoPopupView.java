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
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpermission.PermissionConstants;
import com.lxj.xpermission.XPermission;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p276b.OnDragChangeListener;
import com.lxj.xpopup.p276b.OnPrivateOptionListener;
import com.lxj.xpopup.p276b.OnSrcViewUpdateListener;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import com.lxj.xpopup.p277c.XPopupUtils;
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
    protected View f27925F;

    /* renamed from: I */
    private IndicatorCirclePointsLayout f27928I;

    /* renamed from: J */
    private ImageLoadingView f27929J;

    /* renamed from: K */
    private ImageView f27930K;

    /* renamed from: L */
    private ImageView f27931L;

    /* renamed from: M */
    private TextView f27932M;

    /* renamed from: N */
    private TextView f27933N;

    /* renamed from: O */
    private C4944a f27934O;

    /* renamed from: b */
    protected PhotoViewContainer f27936b;

    /* renamed from: c */
    protected BlankView f27937c;

    /* renamed from: d */
    protected TextView f27938d;

    /* renamed from: e */
    protected TextView f27939e;

    /* renamed from: f */
    protected LinearLayout f27940f;

    /* renamed from: g */
    protected LinearLayout f27941g;

    /* renamed from: h */
    protected LinearLayout f27942h;

    /* renamed from: i */
    protected HackyViewPager f27943i;

    /* renamed from: q */
    protected PhotosInfoModel f27946q;

    /* renamed from: r */
    protected XPopupImageLoader f27947r;

    /* renamed from: s */
    protected OnSrcViewUpdateListener f27948s;

    /* renamed from: t */
    protected OnPrivateOptionListener f27949t;

    /* renamed from: w */
    protected ImageView f27952w;

    /* renamed from: x */
    protected PhotoView f27953x;

    /* renamed from: j */
    protected ArgbEvaluator f27944j = new ArgbEvaluator();

    /* renamed from: p */
    protected List<String> f27945p = new ArrayList();

    /* renamed from: u */
    protected int f27950u = 0;

    /* renamed from: v */
    protected Rect f27951v = null;

    /* renamed from: y */
    protected boolean f27954y = false;

    /* renamed from: z */
    protected int f27955z = -1;

    /* renamed from: A */
    protected int f27920A = -1;

    /* renamed from: B */
    protected int f27921B = -1;

    /* renamed from: C */
    protected boolean f27922C = true;

    /* renamed from: D */
    protected boolean f27923D = true;

    /* renamed from: E */
    protected boolean f27924E = false;

    /* renamed from: G */
    protected int f27926G = Color.rgb(0, 0, 0);

    /* renamed from: H */
    boolean f27927H = true;

    /* renamed from: a */
    protected FrameLayout f27935a = (FrameLayout) findViewById(C4885R.C4887id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo6290g() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    public C4944a getPhotoViewAdapter() {
        return this.f27934O;
    }

    public PrivatePhotoPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.f27925F = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27935a, false);
            this.f27925F.setVisibility(4);
            this.f27925F.setAlpha(0.0f);
            this.f27935a.addView(this.f27925F);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_private_photo_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27938d = (TextView) findViewById(C4885R.C4887id.tv_pager_indicator);
        this.f27940f = (LinearLayout) findViewById(C4885R.C4887id.bottomContainer);
        this.f27941g = (LinearLayout) findViewById(C4885R.C4887id.headerContainer);
        this.f27942h = (LinearLayout) findViewById(C4885R.C4887id.llEarnVip);
        this.f27929J = (ImageLoadingView) findViewById(C4885R.C4887id.loading_view);
        this.f27929J.m13048a();
        this.f27928I = (IndicatorCirclePointsLayout) findViewById(C4885R.C4887id.indicator);
        this.f27939e = (TextView) findViewById(C4885R.C4887id.tv_save);
        this.f27937c = (BlankView) findViewById(C4885R.C4887id.placeholderView);
        this.f27936b = (PhotoViewContainer) findViewById(C4885R.C4887id.photoViewContainer);
        this.f27930K = (ImageView) findViewById(C4885R.C4887id.ivBack);
        this.f27931L = (ImageView) findViewById(C4885R.C4887id.ivHeart);
        this.f27932M = (TextView) findViewById(C4885R.C4887id.tvTitle);
        this.f27933N = (TextView) findViewById(C4885R.C4887id.tvHeartNum);
        this.f27936b.setOnDragChangeListener(this);
        this.f27943i = (HackyViewPager) findViewById(C4885R.C4887id.pager);
        this.f27934O = new C4944a();
        this.f27943i.setAdapter(this.f27934O);
        this.f27943i.setOffscreenPageLimit(this.f27945p.size());
        this.f27943i.setCurrentItem(this.f27950u);
        this.f27943i.setVisibility(4);
        this.f27928I.setIndicatorsCount(this.f27945p.size());
        findViewById(C4885R.C4887id.llHeartContainer).setOnClickListener(this);
        this.f27930K.setOnClickListener(this);
        this.f27932M.setOnClickListener(this);
        this.f27941g.setOnClickListener(this);
        this.f27940f.setOnClickListener(this);
        this.f27942h.setOnClickListener(this);
        m12993z();
        int intValue = this.f27946q.getFree_count() != null ? Integer.valueOf(this.f27946q.getFree_count()).intValue() : 5;
        if (this.f27946q.getIs_free_all() == 0 && this.f27950u == intValue - 1) {
            setShowDialog(true);
            this.f27943i.setScanScroll(false);
        }
        this.f27943i.m35130a(new ViewPager.C1249g() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6019a(int i) {
                Log.d("addOnPageChangeListener", "onPageSelected");
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                privatePhotoPopupView.f27950u = i;
                if (privatePhotoPopupView.f27946q.getIs_free_all() == 0 && PrivatePhotoPopupView.this.f27950u == Integer.valueOf(PrivatePhotoPopupView.this.f27946q.getFree_count()).intValue() - 1) {
                    PrivatePhotoPopupView.this.setShowDialog(true);
                    PrivatePhotoPopupView.this.f27943i.setScanScroll(false);
                }
                PrivatePhotoPopupView.this.m12994y();
                if (PrivatePhotoPopupView.this.f27948s != null) {
                    PrivatePhotoPopupView.this.f27948s.m13129a(PrivatePhotoPopupView.this, i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6018a(int i, float f, int i2) {
                super.mo6018a(i, f, i2);
                Log.d("addOnPageChangeListener", "position = " + i + "; positionOffset = " + f + "; positionOffsetPixels = " + i2);
                PrivatePhotoPopupView.this.f27928I.m12836a(i, f);
            }
        });
        if (!this.f27923D) {
            this.f27938d.setVisibility(8);
        }
        if (!this.f27922C) {
            this.f27939e.setVisibility(8);
        } else {
            this.f27939e.setOnClickListener(this);
        }
    }

    /* renamed from: x */
    private void m12995x() {
        this.f27937c.setVisibility(this.f27954y ? 0 : 4);
        if (this.f27954y) {
            int i = this.f27955z;
            if (i != -1) {
                this.f27937c.f28136b = i;
            }
            int i2 = this.f27921B;
            if (i2 != -1) {
                this.f27937c.f28135a = i2;
            }
            int i3 = this.f27920A;
            if (i3 != -1) {
                this.f27937c.f28137c = i3;
            }
            XPopupUtils.m13088a(this.f27937c, this.f27951v.width(), this.f27951v.height());
            this.f27937c.setTranslationX(this.f27951v.left);
            this.f27937c.setTranslationY(this.f27951v.top);
            this.f27937c.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m12994y() {
        if (this.f27945p.size() > 1) {
            int size = this.f27924E ? this.f27950u % this.f27945p.size() : this.f27950u;
            TextView textView = this.f27938d;
            textView.setText((size + 1) + "/" + this.f27945p.size());
        }
    }

    /* renamed from: z */
    private void m12993z() {
        if (this.f27952w != null) {
            if (this.f27953x == null) {
                this.f27953x = new PhotoView(getContext());
                this.f27936b.addView(this.f27953x);
                this.f27953x.setScaleType(this.f27952w.getScaleType());
                this.f27953x.setTranslationX(this.f27951v.left);
                this.f27953x.setTranslationY(this.f27951v.top);
                XPopupUtils.m13088a(this.f27953x, this.f27951v.width(), this.f27951v.height());
            }
            m12995x();
            this.f27953x.setImageDrawable(this.f27952w.getDrawable());
        }
    }

    /* renamed from: c */
    public void m13009c() {
        this.f27932M.setText(this.f27946q.getSource_title());
        TextView textView = this.f27933N;
        textView.setText(this.f27946q.getLike_count() + "");
        this.f27931L.setImageResource(this.f27946q.getIs_like() == 1 ? C4885R.C4886drawable.home_praise_icon : C4885R.C4886drawable.home_unpraise_icon);
    }

    /* renamed from: a */
    public void m13020a(int i) {
        this.f27946q.setIs_like(i);
        PhotosInfoModel photosInfoModel = this.f27946q;
        photosInfoModel.setLike_count(i == 1 ? photosInfoModel.getLike_count() + 1 : photosInfoModel.getLike_count() - 1);
        TextView textView = this.f27933N;
        textView.setText(this.f27946q.getLike_count() + "");
        this.f27931L.setImageResource(i == 1 ? C4885R.C4886drawable.home_praise_icon : C4885R.C4886drawable.home_unpraise_icon);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo6287l() {
        m13009c();
        if (this.f27952w == null) {
            this.f27936b.setBackgroundColor(this.f27926G);
            this.f27943i.setVisibility(0);
            m12994y();
            this.f27936b.f28178b = false;
            super.mo6290g();
            return;
        }
        this.f27936b.f28178b = true;
        this.f27953x.setVisibility(0);
        View view = this.f27925F;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f27953x.post(new Runnable() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.m35394a((ViewGroup) PrivatePhotoPopupView.this.f27953x.getParent(), new TransitionSet().mo35590a(XPopup.m13184c()).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: b */
                    public void mo6274b(@NonNull Transition transition) {
                        PrivatePhotoPopupView.this.f27943i.setVisibility(0);
                        PrivatePhotoPopupView.this.f27953x.setVisibility(4);
                        PrivatePhotoPopupView.this.m12994y();
                        PrivatePhotoPopupView.this.f27936b.f28178b = false;
                        RunnableC49382.super.mo6290g();
                    }
                }));
                PrivatePhotoPopupView.this.f27953x.setTranslationY(0.0f);
                PrivatePhotoPopupView.this.f27953x.setTranslationX(0.0f);
                PrivatePhotoPopupView.this.f27953x.setScaleType(ImageView.ScaleType.FIT_CENTER);
                XPopupUtils.m13088a(PrivatePhotoPopupView.this.f27953x, PrivatePhotoPopupView.this.f27936b.getWidth(), PrivatePhotoPopupView.this.f27936b.getHeight());
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                privatePhotoPopupView.m13002e(privatePhotoPopupView.f27926G);
                if (PrivatePhotoPopupView.this.f27925F != null) {
                    PrivatePhotoPopupView.this.f27925F.animate().alpha(1.0f).setDuration(XPopup.m13184c()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13002e(final int i) {
        final int color = ((ColorDrawable) this.f27936b.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PrivatePhotoPopupView.this.f27936b.setBackgroundColor(((Integer) PrivatePhotoPopupView.this.f27944j.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration(XPopup.m13184c()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo6286m() {
        if (this.f27952w == null) {
            this.f27936b.setBackgroundColor(0);
            m13059o();
            this.f27943i.setVisibility(4);
            this.f27937c.setVisibility(4);
            return;
        }
        this.f27938d.setVisibility(4);
        this.f27939e.setVisibility(4);
        this.f27943i.setVisibility(4);
        this.f27953x.setVisibility(0);
        this.f27936b.f28178b = true;
        TransitionManager.m35394a((ViewGroup) this.f27953x.getParent(), new TransitionSet().mo35590a(XPopup.m13184c()).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.4
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
            /* renamed from: b */
            public void mo6274b(@NonNull Transition transition) {
                PrivatePhotoPopupView.this.m13059o();
                PrivatePhotoPopupView.this.f27943i.setVisibility(4);
                PrivatePhotoPopupView.this.f27953x.setVisibility(0);
                PrivatePhotoPopupView.this.f27943i.setScaleX(1.0f);
                PrivatePhotoPopupView.this.f27943i.setScaleY(1.0f);
                PrivatePhotoPopupView.this.f27953x.setScaleX(1.0f);
                PrivatePhotoPopupView.this.f27953x.setScaleY(1.0f);
                PrivatePhotoPopupView.this.f27937c.setVisibility(4);
            }
        }));
        this.f27953x.setTranslationY(this.f27951v.top);
        this.f27953x.setTranslationX(this.f27951v.left);
        this.f27953x.setScaleX(1.0f);
        this.f27953x.setScaleY(1.0f);
        this.f27953x.setScaleType(this.f27952w.getScaleType());
        XPopupUtils.m13088a(this.f27953x, this.f27951v.width(), this.f27951v.height());
        m13002e(0);
        View view = this.f27925F;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(XPopup.m13184c()).setListener(new AnimatorListenerAdapter() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (PrivatePhotoPopupView.this.f27925F != null) {
                        PrivatePhotoPopupView.this.f27925F.setVisibility(4);
                    }
                }
            }).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo6285n() {
        if (this.f27854n == PopupStatus.Show) {
            this.f27854n = PopupStatus.Dismissing;
            if (this.f27952w != null) {
                HackyViewPager hackyViewPager = this.f27943i;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.m12942c(matrix);
                    this.f27953x.m12941d(matrix);
                }
            }
            mo6286m();
            OnPrivateOptionListener fVar = this.f27949t;
            if (fVar != null) {
                fVar.mo6378b();
            }
        }
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m13017a(PhotosInfoModel photosInfoModel) {
        this.f27946q = photosInfoModel;
        this.f27945p = photosInfoModel.getImages();
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m13015a(OnSrcViewUpdateListener hVar) {
        this.f27948s = hVar;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m13016a(OnPrivateOptionListener fVar) {
        this.f27949t = fVar;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m13014a(XPopupImageLoader kVar) {
        this.f27947r = kVar;
        return this;
    }

    /* renamed from: c */
    public PrivatePhotoPopupView m13006c(boolean z) {
        this.f27954y = z;
        return this;
    }

    /* renamed from: d */
    public PrivatePhotoPopupView m13003d(boolean z) {
        this.f27923D = z;
        return this;
    }

    /* renamed from: e */
    public PrivatePhotoPopupView m13001e(boolean z) {
        this.f27922C = z;
        return this;
    }

    /* renamed from: f */
    public PrivatePhotoPopupView m13000f(boolean z) {
        this.f27924E = z;
        return this;
    }

    /* renamed from: b */
    public PrivatePhotoPopupView m13011b(int i) {
        this.f27955z = i;
        return this;
    }

    /* renamed from: c */
    public PrivatePhotoPopupView m13008c(int i) {
        this.f27921B = i;
        return this;
    }

    /* renamed from: d */
    public PrivatePhotoPopupView m13005d(int i) {
        this.f27920A = i;
        return this;
    }

    /* renamed from: a */
    public PrivatePhotoPopupView m13018a(ImageView imageView, int i) {
        this.f27952w = imageView;
        this.f27950u = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.f27952w.getLocationInWindow(iArr);
            this.f27951v = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    /* renamed from: a */
    public void m13019a(ImageView imageView) {
        m13018a(imageView, this.f27950u);
        m12993z();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: b */
    public void mo6302b() {
        mo6285n();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: a */
    public void mo6312a(int i, float f, float f2) {
        Log.d("onDragChange", "onDragChange dy = " + i);
        float f3 = 1.0f - f2;
        this.f27938d.setAlpha(f3);
        this.f27940f.setAlpha(f3);
        this.f27941g.setAlpha(f3);
        View view = this.f27925F;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f27922C) {
            this.f27939e.setAlpha(f3);
        }
        this.f27936b.setBackgroundColor(((Integer) this.f27944j.evaluate(f2 * 0.8f, Integer.valueOf(this.f27926G), 0)).intValue());
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: g */
    public void mo6289g(boolean z) {
        if (this.f27927H) {
            if (z) {
                this.f27943i.setScanScroll(true);
                this.f27943i.setCurrentItem(this.f27950u - 1);
                this.f27927H = false;
            } else if (this.f27946q.getIs_free_all() == 0 && this.f27949t != null && this.f27927H && this.f27950u == Integer.valueOf(this.f27946q.getFree_count()).intValue() - 1) {
                this.f27949t.mo6376c(this);
                this.f27927H = false;
            }
        }
    }

    /* renamed from: h */
    public void m12999h(boolean z) {
        this.f27943i.setScanScroll(z);
        this.f27946q.setIs_free_all(z ? 1 : 0);
    }

    public void setViewPagerIndex(int i) {
        this.f27943i.setCurrentItem(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: s */
    public void mo6284s() {
        super.mo6284s();
        this.f27952w = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnPrivateOptionListener fVar;
        if (view.getId() == C4885R.C4887id.llHeartContainer) {
            OnPrivateOptionListener fVar2 = this.f27949t;
            if (fVar2 != null) {
                fVar2.mo6379a(this);
            }
        } else if (view.getId() != C4885R.C4887id.tvTitle) {
            if (view.getId() == C4885R.C4887id.ivBack) {
                mo6285n();
            } else if (view.getId() == C4885R.C4887id.llEarnVip && (fVar = this.f27949t) != null) {
                fVar.mo6377b(this);
            }
        }
    }

    /* renamed from: v */
    protected void m12997v() {
        XPermission.m13245a(getContext(), PermissionConstants.f27706i).m13223c(new XPermission.AbstractC4882c() { // from class: com.lxj.xpopup.core.PrivatePhotoPopupView.6
            @Override // com.lxj.xpermission.XPermission.AbstractC4882c
            /* renamed from: a */
            public void mo12992a() {
                XPopupUtils.m13091a(PrivatePhotoPopupView.this.getContext(), PrivatePhotoPopupView.this.f27947r, PrivatePhotoPopupView.this.f27945p.get(PrivatePhotoPopupView.this.f27924E ? PrivatePhotoPopupView.this.f27950u % PrivatePhotoPopupView.this.f27945p.size() : PrivatePhotoPopupView.this.f27950u));
            }

            @Override // com.lxj.xpermission.XPermission.AbstractC4882c
            /* renamed from: b */
            public void mo12991b() {
                Toast.makeText(PrivatePhotoPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
            }
        }).m13218e();
    }

    /* renamed from: com.lxj.xpopup.core.PrivatePhotoPopupView$a */
    /* loaded from: classes2.dex */
    public class C4944a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo6278a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public C4944a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            if (PrivatePhotoPopupView.this.f27946q.getIs_free_all() == 0) {
                Log.d("PhotoViewAdapter", "photosInfoModel.getFree_count() = " + PrivatePhotoPopupView.this.f27946q.getFree_count());
                if (PrivatePhotoPopupView.this.f27946q.getFree_count() != null) {
                    return Integer.valueOf(PrivatePhotoPopupView.this.f27946q.getFree_count()).intValue();
                }
                return 5;
            } else if (PrivatePhotoPopupView.this.f27946q.getIs_free_all() == 1) {
                return PrivatePhotoPopupView.this.f27945p.size();
            } else {
                return PrivatePhotoPopupView.this.f27924E ? LockFreeTaskQueueCore.f36097e : PrivatePhotoPopupView.this.f27945p.size();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        /* renamed from: a */
        public Object mo6277a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            if (PrivatePhotoPopupView.this.f27947r != null) {
                PrivatePhotoPopupView.this.f27947r.mo6385a(PrivatePhotoPopupView.this.f27950u, i, PrivatePhotoPopupView.this.f27945p.get(PrivatePhotoPopupView.this.f27924E ? i % PrivatePhotoPopupView.this.f27945p.size() : i), photoView);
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
        public void mo6276a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    public void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.f27929J;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.f27929J.setProgress(i);
        }
    }

    /* renamed from: i */
    public void m12998i(boolean z) {
        if (this.f27929J.getVisibility() == 0 && z) {
            return;
        }
        if (this.f27929J.getVisibility() == 0 || z) {
            this.f27929J.setVisibility(z ? 0 : 4);
        }
    }

    /* renamed from: w */
    public int m12996w() {
        return this.f27929J.getVisibility();
    }

    public void setShowDialog(boolean z) {
        this.f27927H = z;
    }

    public PhotosInfoModel getPhotosInfoModel() {
        return this.f27946q;
    }

    public void setPhotosInfoModel(PhotosInfoModel photosInfoModel) {
        this.f27946q = photosInfoModel;
    }
}
