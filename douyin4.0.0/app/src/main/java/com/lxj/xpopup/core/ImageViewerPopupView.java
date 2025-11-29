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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p276b.OnDragChangeListener;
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
public class ImageViewerPopupView extends BasePopupView implements View.OnClickListener, OnDragChangeListener {

    /* renamed from: A */
    protected View f27882A;

    /* renamed from: C */
    private IndicatorCirclePointsLayout f27884C;

    /* renamed from: D */
    private ImageLoadingView f27885D;

    /* renamed from: b */
    protected PhotoViewContainer f27887b;

    /* renamed from: c */
    protected BlankView f27888c;

    /* renamed from: d */
    protected TextView f27889d;

    /* renamed from: e */
    protected TextView f27890e;

    /* renamed from: f */
    protected HackyViewPager f27891f;

    /* renamed from: i */
    protected XPopupImageLoader f27894i;

    /* renamed from: j */
    protected OnSrcViewUpdateListener f27895j;

    /* renamed from: p */
    protected int f27896p;

    /* renamed from: r */
    protected ImageView f27898r;

    /* renamed from: s */
    protected PhotoView f27899s;

    /* renamed from: g */
    protected ArgbEvaluator f27892g = new ArgbEvaluator();

    /* renamed from: h */
    protected List<Object> f27893h = new ArrayList();

    /* renamed from: q */
    protected Rect f27897q = null;

    /* renamed from: t */
    protected boolean f27900t = false;

    /* renamed from: u */
    protected int f27901u = -1;

    /* renamed from: v */
    protected int f27902v = -1;

    /* renamed from: w */
    protected int f27903w = -1;

    /* renamed from: x */
    protected boolean f27904x = true;

    /* renamed from: y */
    protected boolean f27905y = true;

    /* renamed from: z */
    protected boolean f27906z = false;

    /* renamed from: B */
    protected int f27883B = Color.rgb(32, 36, 46);

    /* renamed from: a */
    protected FrameLayout f27886a = (FrameLayout) findViewById(C4885R.C4887id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo6290g() {
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: g */
    public void mo6289g(boolean z) {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.f27882A = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27886a, false);
            this.f27882A.setVisibility(4);
            this.f27882A.setAlpha(0.0f);
            this.f27886a.addView(this.f27882A);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_image_viewer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27889d = (TextView) findViewById(C4885R.C4887id.tv_pager_indicator);
        this.f27885D = (ImageLoadingView) findViewById(C4885R.C4887id.loading_view);
        this.f27885D.m13048a();
        this.f27884C = (IndicatorCirclePointsLayout) findViewById(C4885R.C4887id.indicator);
        this.f27890e = (TextView) findViewById(C4885R.C4887id.tv_save);
        this.f27888c = (BlankView) findViewById(C4885R.C4887id.placeholderView);
        this.f27887b = (PhotoViewContainer) findViewById(C4885R.C4887id.photoViewContainer);
        this.f27887b.setOnDragChangeListener(this);
        this.f27891f = (HackyViewPager) findViewById(C4885R.C4887id.pager);
        this.f27891f.setAdapter(new C4934a());
        this.f27891f.setOffscreenPageLimit(this.f27893h.size());
        this.f27891f.setCurrentItem(this.f27896p);
        this.f27891f.setVisibility(4);
        this.f27884C.setIndicatorsCount(this.f27893h.size());
        m13021y();
        if (this.f27906z) {
            this.f27891f.setOffscreenPageLimit(this.f27893h.size() / 2);
        }
        this.f27891f.m35130a(new ViewPager.C1249g() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6019a(int i) {
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.f27896p = i;
                if (imageViewerPopupView.f27895j != null) {
                    ImageViewerPopupView.this.f27895j.m13129a(ImageViewerPopupView.this, i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
            /* renamed from: a */
            public void mo6018a(int i, float f, int i2) {
                super.mo6018a(i, f, i2);
                ImageViewerPopupView.this.f27884C.m12836a(i, f);
            }
        });
        if (!this.f27905y) {
            this.f27889d.setVisibility(8);
        }
        if (!this.f27904x) {
            this.f27890e.setVisibility(8);
        } else {
            this.f27890e.setOnClickListener(this);
        }
    }

    /* renamed from: w */
    private void m13023w() {
        this.f27888c.setVisibility(this.f27900t ? 0 : 4);
        if (this.f27900t) {
            int i = this.f27901u;
            if (i != -1) {
                this.f27888c.f28136b = i;
            }
            int i2 = this.f27903w;
            if (i2 != -1) {
                this.f27888c.f28135a = i2;
            }
            int i3 = this.f27902v;
            if (i3 != -1) {
                this.f27888c.f28137c = i3;
            }
            XPopupUtils.m13088a(this.f27888c, this.f27897q.width(), this.f27897q.height());
            this.f27888c.setTranslationX(this.f27897q.left);
            this.f27888c.setTranslationY(this.f27897q.top);
            this.f27888c.invalidate();
        }
    }

    /* renamed from: x */
    private void m13022x() {
        if (this.f27893h.size() > 1) {
            int size = this.f27906z ? this.f27896p % this.f27893h.size() : this.f27896p;
            TextView textView = this.f27889d;
            textView.setText((size + 1) + "/" + this.f27893h.size());
        }
        if (this.f27904x) {
            this.f27890e.setVisibility(0);
        }
    }

    /* renamed from: y */
    private void m13021y() {
        if (this.f27898r != null) {
            if (this.f27899s == null) {
                this.f27899s = new PhotoView(getContext());
                this.f27887b.addView(this.f27899s);
                this.f27899s.setScaleType(this.f27898r.getScaleType());
                this.f27899s.setTranslationX(this.f27897q.left);
                this.f27899s.setTranslationY(this.f27897q.top);
                XPopupUtils.m13088a(this.f27899s, this.f27897q.width(), this.f27897q.height());
            }
            m13023w();
            this.f27899s.setImageDrawable(this.f27898r.getDrawable());
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo6287l() {
        if (this.f27898r == null) {
            this.f27887b.setBackgroundColor(this.f27883B);
            this.f27891f.setVisibility(0);
            this.f27887b.f28178b = false;
            super.mo6290g();
            return;
        }
        this.f27887b.f28178b = true;
        this.f27899s.setVisibility(0);
        View view = this.f27882A;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f27899s.post(new Runnable() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.m35394a((ViewGroup) ImageViewerPopupView.this.f27899s.getParent(), new TransitionSet().mo35590a(XPopup.m13184c()).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: b */
                    public void mo6274b(@NonNull Transition transition) {
                        ImageViewerPopupView.this.f27891f.setVisibility(0);
                        ImageViewerPopupView.this.f27899s.setVisibility(4);
                        ImageViewerPopupView.this.f27887b.f28178b = false;
                        RunnableC49282.super.mo6290g();
                    }
                }));
                ImageViewerPopupView.this.f27899s.setTranslationY(0.0f);
                ImageViewerPopupView.this.f27899s.setTranslationX(0.0f);
                ImageViewerPopupView.this.f27899s.setScaleType(ImageView.ScaleType.FIT_CENTER);
                XPopupUtils.m13088a(ImageViewerPopupView.this.f27899s, ImageViewerPopupView.this.f27887b.getWidth(), ImageViewerPopupView.this.f27887b.getHeight());
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.m13029d(imageViewerPopupView.f27883B);
                if (ImageViewerPopupView.this.f27882A != null) {
                    ImageViewerPopupView.this.f27882A.animate().alpha(1.0f).setDuration(XPopup.m13184c()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m13029d(final int i) {
        final int color = ((ColorDrawable) this.f27887b.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ImageViewerPopupView.this.f27887b.setBackgroundColor(((Integer) ImageViewerPopupView.this.f27892g.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration(XPopup.m13184c()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo6286m() {
        if (this.f27898r == null) {
            this.f27887b.setBackgroundColor(0);
            m13059o();
            this.f27891f.setVisibility(4);
            this.f27888c.setVisibility(4);
            return;
        }
        this.f27889d.setVisibility(4);
        this.f27890e.setVisibility(4);
        this.f27891f.setVisibility(4);
        this.f27899s.setVisibility(0);
        this.f27887b.f28178b = true;
        TransitionManager.m35394a((ViewGroup) this.f27899s.getParent(), new TransitionSet().mo35590a(1000L).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.4
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
            /* renamed from: b */
            public void mo6274b(@NonNull Transition transition) {
                ImageViewerPopupView.this.m13059o();
                ImageViewerPopupView.this.f27891f.setVisibility(4);
                ImageViewerPopupView.this.f27899s.setVisibility(0);
                ImageViewerPopupView.this.f27891f.setScaleX(1.0f);
                ImageViewerPopupView.this.f27891f.setScaleY(1.0f);
                ImageViewerPopupView.this.f27899s.setScaleX(1.0f);
                ImageViewerPopupView.this.f27899s.setScaleY(1.0f);
                ImageViewerPopupView.this.f27888c.setVisibility(4);
            }
        }));
        this.f27899s.setTranslationY(this.f27897q.top);
        this.f27899s.setTranslationX(this.f27897q.left);
        this.f27899s.setScaleX(1.0f);
        this.f27899s.setScaleY(1.0f);
        this.f27899s.setScaleType(this.f27898r.getScaleType());
        XPopupUtils.m13088a(this.f27899s, this.f27897q.width(), this.f27897q.height());
        m13029d(0);
        View view = this.f27882A;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(XPopup.m13184c()).setListener(new AnimatorListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (ImageViewerPopupView.this.f27882A != null) {
                        ImageViewerPopupView.this.f27882A.setVisibility(4);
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
            if (this.f27898r != null) {
                HackyViewPager hackyViewPager = this.f27891f;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.m12942c(matrix);
                    this.f27899s.m12941d(matrix);
                }
            }
            mo6286m();
        }
    }

    /* renamed from: a */
    public ImageViewerPopupView m13036a(List<Object> list) {
        this.f27893h = list;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m13040a(OnSrcViewUpdateListener hVar) {
        this.f27895j = hVar;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m13039a(XPopupImageLoader kVar) {
        this.f27894i = kVar;
        return this;
    }

    /* renamed from: c */
    public ImageViewerPopupView m13030c(boolean z) {
        this.f27900t = z;
        return this;
    }

    /* renamed from: d */
    public ImageViewerPopupView m13028d(boolean z) {
        this.f27905y = z;
        return this;
    }

    /* renamed from: e */
    public ImageViewerPopupView m13027e(boolean z) {
        this.f27904x = z;
        return this;
    }

    /* renamed from: f */
    public ImageViewerPopupView m13026f(boolean z) {
        this.f27906z = z;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m13044a(int i) {
        this.f27901u = i;
        return this;
    }

    /* renamed from: b */
    public ImageViewerPopupView m13035b(int i) {
        this.f27903w = i;
        return this;
    }

    /* renamed from: c */
    public ImageViewerPopupView m13032c(int i) {
        this.f27902v = i;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m13041a(ImageView imageView, Object obj) {
        if (this.f27893h == null) {
            this.f27893h = new ArrayList();
        }
        this.f27893h.clear();
        this.f27893h.add(obj);
        m13042a(imageView, 0);
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m13042a(ImageView imageView, int i) {
        this.f27898r = imageView;
        this.f27896p = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.f27898r.getLocationInWindow(iArr);
            this.f27897q = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    /* renamed from: a */
    public void m13043a(ImageView imageView) {
        m13042a(imageView, this.f27896p);
        m13021y();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: b */
    public void mo6302b() {
        mo6285n();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: a */
    public void mo6312a(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.f27889d.setAlpha(f3);
        View view = this.f27882A;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f27904x) {
            this.f27890e.setAlpha(f3);
        }
        this.f27887b.setBackgroundColor(((Integer) this.f27892g.evaluate(f2 * 0.8f, Integer.valueOf(this.f27883B), 0)).intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: s */
    public void mo6284s() {
        super.mo6284s();
        this.f27898r = null;
    }

    /* renamed from: c */
    protected void m13033c() {
        XPermission.m13245a(getContext(), PermissionConstants.f27706i).m13223c(new XPermission.AbstractC4882c() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.6
            @Override // com.lxj.xpermission.XPermission.AbstractC4882c
            /* renamed from: a */
            public void mo12992a() {
                XPopupUtils.m13091a(ImageViewerPopupView.this.getContext(), ImageViewerPopupView.this.f27894i, ImageViewerPopupView.this.f27893h.get(ImageViewerPopupView.this.f27906z ? ImageViewerPopupView.this.f27896p % ImageViewerPopupView.this.f27893h.size() : ImageViewerPopupView.this.f27896p));
            }

            @Override // com.lxj.xpermission.XPermission.AbstractC4882c
            /* renamed from: b */
            public void mo12991b() {
                Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
            }
        }).m13218e();
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$a */
    /* loaded from: classes2.dex */
    public class C4934a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo6278a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public C4934a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            return ImageViewerPopupView.this.f27906z ? LockFreeTaskQueueCore.f36097e : ImageViewerPopupView.this.f27893h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        /* renamed from: a */
        public Object mo6277a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            if (ImageViewerPopupView.this.f27894i != null) {
                ImageViewerPopupView.this.f27894i.mo6385a(i, i, ImageViewerPopupView.this.f27893h.get(ImageViewerPopupView.this.f27906z ? i % ImageViewerPopupView.this.f27893h.size() : i), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ImageViewerPopupView.this.mo6285n();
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
        ImageLoadingView imageLoadingView = this.f27885D;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.f27885D.setProgress(i);
        }
    }

    /* renamed from: h */
    public void m13025h(boolean z) {
        if (this.f27885D.getVisibility() == 0 && z) {
            return;
        }
        if (this.f27885D.getVisibility() == 0 || z) {
            this.f27885D.setVisibility(z ? 0 : 4);
        }
    }

    /* renamed from: v */
    public int m13024v() {
        return this.f27885D.getVisibility();
    }
}
