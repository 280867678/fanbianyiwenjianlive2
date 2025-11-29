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
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p252b.OnDragChangeListener;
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
public class ImageViewerPopupView extends BasePopupView implements View.OnClickListener, OnDragChangeListener {

    /* renamed from: A */
    protected View f25698A;

    /* renamed from: C */
    private IndicatorCirclePointsLayout f25700C;

    /* renamed from: D */
    private ImageLoadingView f25701D;

    /* renamed from: b */
    protected PhotoViewContainer f25703b;

    /* renamed from: c */
    protected BlankView f25704c;

    /* renamed from: d */
    protected TextView f25705d;

    /* renamed from: e */
    protected TextView f25706e;

    /* renamed from: f */
    protected HackyViewPager f25707f;

    /* renamed from: i */
    protected XPopupImageLoader f25710i;

    /* renamed from: j */
    protected OnSrcViewUpdateListener f25711j;

    /* renamed from: p */
    protected int f25712p;

    /* renamed from: r */
    protected ImageView f25714r;

    /* renamed from: s */
    protected PhotoView f25715s;

    /* renamed from: g */
    protected ArgbEvaluator f25708g = new ArgbEvaluator();

    /* renamed from: h */
    protected List<Object> f25709h = new ArrayList();

    /* renamed from: q */
    protected Rect f25713q = null;

    /* renamed from: t */
    protected boolean f25716t = false;

    /* renamed from: u */
    protected int f25717u = -1;

    /* renamed from: v */
    protected int f25718v = -1;

    /* renamed from: w */
    protected int f25719w = -1;

    /* renamed from: x */
    protected boolean f25720x = true;

    /* renamed from: y */
    protected boolean f25721y = true;

    /* renamed from: z */
    protected boolean f25722z = false;

    /* renamed from: B */
    protected int f25699B = Color.rgb(32, 36, 46);

    /* renamed from: a */
    protected FrameLayout f25702a = (FrameLayout) findViewById(C4496R.C4498id.container);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo10594g() {
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: g */
    public void mo10593g(boolean z) {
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
            this.f25698A = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25702a, false);
            this.f25698A.setVisibility(4);
            this.f25698A.setAlpha(0.0f);
            this.f25702a.addView(this.f25698A);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_image_viewer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25705d = (TextView) findViewById(C4496R.C4498id.tv_pager_indicator);
        this.f25701D = (ImageLoadingView) findViewById(C4496R.C4498id.loading_view);
        this.f25701D.m10645a();
        this.f25700C = (IndicatorCirclePointsLayout) findViewById(C4496R.C4498id.indicator);
        this.f25706e = (TextView) findViewById(C4496R.C4498id.tv_save);
        this.f25704c = (BlankView) findViewById(C4496R.C4498id.placeholderView);
        this.f25703b = (PhotoViewContainer) findViewById(C4496R.C4498id.photoViewContainer);
        this.f25703b.setOnDragChangeListener(this);
        this.f25707f = (HackyViewPager) findViewById(C4496R.C4498id.pager);
        this.f25707f.setAdapter(new C4545a());
        this.f25707f.setOffscreenPageLimit(this.f25709h.size());
        this.f25707f.setCurrentItem(this.f25712p);
        this.f25707f.setVisibility(4);
        this.f25700C.setIndicatorsCount(this.f25709h.size());
        m10618y();
        if (this.f25722z) {
            this.f25707f.setOffscreenPageLimit(this.f25709h.size() / 2);
        }
        this.f25707f.m31144a(new ViewPager.C1088g() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.1
            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4096a(int i) {
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.f25712p = i;
                if (imageViewerPopupView.f25711j != null) {
                    ImageViewerPopupView.this.f25711j.m10727a(ImageViewerPopupView.this, i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.C1088g, androidx.viewpager.widget.ViewPager.AbstractC1085d
            /* renamed from: a */
            public void mo4095a(int i, float f, int i2) {
                super.mo4095a(i, f, i2);
                ImageViewerPopupView.this.f25700C.m10423a(i, f);
            }
        });
        if (!this.f25721y) {
            this.f25705d.setVisibility(8);
        }
        if (!this.f25720x) {
            this.f25706e.setVisibility(8);
        } else {
            this.f25706e.setOnClickListener(this);
        }
    }

    /* renamed from: w */
    private void m10620w() {
        this.f25704c.setVisibility(this.f25716t ? 0 : 4);
        if (this.f25716t) {
            int i = this.f25717u;
            if (i != -1) {
                this.f25704c.f25952b = i;
            }
            int i2 = this.f25719w;
            if (i2 != -1) {
                this.f25704c.f25951a = i2;
            }
            int i3 = this.f25718v;
            if (i3 != -1) {
                this.f25704c.f25953c = i3;
            }
            XPopupUtils.m10686a(this.f25704c, this.f25713q.width(), this.f25713q.height());
            this.f25704c.setTranslationX(this.f25713q.left);
            this.f25704c.setTranslationY(this.f25713q.top);
            this.f25704c.invalidate();
        }
    }

    /* renamed from: x */
    private void m10619x() {
        if (this.f25709h.size() > 1) {
            int size = this.f25722z ? this.f25712p % this.f25709h.size() : this.f25712p;
            TextView textView = this.f25705d;
            textView.setText((size + 1) + "/" + this.f25709h.size());
        }
        if (this.f25720x) {
            this.f25706e.setVisibility(0);
        }
    }

    /* renamed from: y */
    private void m10618y() {
        if (this.f25714r != null) {
            if (this.f25715s == null) {
                this.f25715s = new PhotoView(getContext());
                this.f25703b.addView(this.f25715s);
                this.f25715s.setScaleType(this.f25714r.getScaleType());
                this.f25715s.setTranslationX(this.f25713q.left);
                this.f25715s.setTranslationY(this.f25713q.top);
                XPopupUtils.m10686a(this.f25715s, this.f25713q.width(), this.f25713q.height());
            }
            m10620w();
            this.f25715s.setImageDrawable(this.f25714r.getDrawable());
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo10590l() {
        if (this.f25714r == null) {
            this.f25703b.setBackgroundColor(this.f25699B);
            this.f25707f.setVisibility(0);
            this.f25703b.f25994b = false;
            super.mo10594g();
            return;
        }
        this.f25703b.f25994b = true;
        this.f25715s.setVisibility(0);
        View view = this.f25698A;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f25715s.post(new Runnable() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                TransitionManager.m31408a((ViewGroup) ImageViewerPopupView.this.f25715s.getParent(), new TransitionSet().mo31604a(XPopup.m10782c()).m31596a(new ChangeBounds()).m31596a(new ChangeTransform()).m31596a(new ChangeImageTransform()).mo31603a(new FastOutSlowInInterpolator()).mo31597a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.2.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                    /* renamed from: b */
                    public void mo10581b(@NonNull Transition transition) {
                        ImageViewerPopupView.this.f25707f.setVisibility(0);
                        ImageViewerPopupView.this.f25715s.setVisibility(4);
                        ImageViewerPopupView.this.f25703b.f25994b = false;
                        RunnableC45392.super.mo10594g();
                    }
                }));
                ImageViewerPopupView.this.f25715s.setTranslationY(0.0f);
                ImageViewerPopupView.this.f25715s.setTranslationX(0.0f);
                ImageViewerPopupView.this.f25715s.setScaleType(ImageView.ScaleType.FIT_CENTER);
                XPopupUtils.m10686a(ImageViewerPopupView.this.f25715s, ImageViewerPopupView.this.f25703b.getWidth(), ImageViewerPopupView.this.f25703b.getHeight());
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.m10626d(imageViewerPopupView.f25699B);
                if (ImageViewerPopupView.this.f25698A != null) {
                    ImageViewerPopupView.this.f25698A.animate().alpha(1.0f).setDuration(XPopup.m10782c()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m10626d(final int i) {
        final int color = ((ColorDrawable) this.f25703b.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ImageViewerPopupView.this.f25703b.setBackgroundColor(((Integer) ImageViewerPopupView.this.f25708g.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(color), Integer.valueOf(i))).intValue());
            }
        });
        ofFloat.setDuration(XPopup.m10782c()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo10589m() {
        if (this.f25714r == null) {
            this.f25703b.setBackgroundColor(0);
            m10656o();
            this.f25707f.setVisibility(4);
            this.f25704c.setVisibility(4);
            return;
        }
        this.f25705d.setVisibility(4);
        this.f25706e.setVisibility(4);
        this.f25707f.setVisibility(4);
        this.f25715s.setVisibility(0);
        this.f25703b.f25994b = true;
        TransitionManager.m31408a((ViewGroup) this.f25715s.getParent(), new TransitionSet().mo31604a(1000L).m31596a(new ChangeBounds()).m31596a(new ChangeTransform()).m31596a(new ChangeImageTransform()).mo31603a(new FastOutSlowInInterpolator()).mo31597a(new TransitionListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.4
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
            /* renamed from: b */
            public void mo10581b(@NonNull Transition transition) {
                ImageViewerPopupView.this.m10656o();
                ImageViewerPopupView.this.f25707f.setVisibility(4);
                ImageViewerPopupView.this.f25715s.setVisibility(0);
                ImageViewerPopupView.this.f25707f.setScaleX(1.0f);
                ImageViewerPopupView.this.f25707f.setScaleY(1.0f);
                ImageViewerPopupView.this.f25715s.setScaleX(1.0f);
                ImageViewerPopupView.this.f25715s.setScaleY(1.0f);
                ImageViewerPopupView.this.f25704c.setVisibility(4);
            }
        }));
        this.f25715s.setTranslationY(this.f25713q.top);
        this.f25715s.setTranslationX(this.f25713q.left);
        this.f25715s.setScaleX(1.0f);
        this.f25715s.setScaleY(1.0f);
        this.f25715s.setScaleType(this.f25714r.getScaleType());
        XPopupUtils.m10686a(this.f25715s, this.f25713q.width(), this.f25713q.height());
        m10626d(0);
        View view = this.f25698A;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(XPopup.m10782c()).setListener(new AnimatorListenerAdapter() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (ImageViewerPopupView.this.f25698A != null) {
                        ImageViewerPopupView.this.f25698A.setVisibility(4);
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
            if (this.f25714r != null) {
                HackyViewPager hackyViewPager = this.f25707f;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.m10529c(matrix);
                    this.f25715s.m10528d(matrix);
                }
            }
            mo10589m();
        }
    }

    /* renamed from: a */
    public ImageViewerPopupView m10633a(List<Object> list) {
        this.f25709h = list;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m10637a(OnSrcViewUpdateListener hVar) {
        this.f25711j = hVar;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m10636a(XPopupImageLoader kVar) {
        this.f25710i = kVar;
        return this;
    }

    /* renamed from: c */
    public ImageViewerPopupView m10627c(boolean z) {
        this.f25716t = z;
        return this;
    }

    /* renamed from: d */
    public ImageViewerPopupView m10625d(boolean z) {
        this.f25721y = z;
        return this;
    }

    /* renamed from: e */
    public ImageViewerPopupView m10624e(boolean z) {
        this.f25720x = z;
        return this;
    }

    /* renamed from: f */
    public ImageViewerPopupView m10623f(boolean z) {
        this.f25722z = z;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m10641a(int i) {
        this.f25717u = i;
        return this;
    }

    /* renamed from: b */
    public ImageViewerPopupView m10632b(int i) {
        this.f25719w = i;
        return this;
    }

    /* renamed from: c */
    public ImageViewerPopupView m10629c(int i) {
        this.f25718v = i;
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m10638a(ImageView imageView, Object obj) {
        if (this.f25709h == null) {
            this.f25709h = new ArrayList();
        }
        this.f25709h.clear();
        this.f25709h.add(obj);
        m10639a(imageView, 0);
        return this;
    }

    /* renamed from: a */
    public ImageViewerPopupView m10639a(ImageView imageView, int i) {
        this.f25714r = imageView;
        this.f25712p = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.f25714r.getLocationInWindow(iArr);
            this.f25713q = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    /* renamed from: a */
    public void m10640a(ImageView imageView) {
        m10639a(imageView, this.f25712p);
        m10618y();
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: b */
    public void mo10607b() {
        mo10588n();
    }

    @Override // com.lxj.xpopup.p252b.OnDragChangeListener
    /* renamed from: a */
    public void mo10616a(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.f25705d.setAlpha(f3);
        View view = this.f25698A;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f25720x) {
            this.f25706e.setAlpha(f3);
        }
        this.f25703b.setBackgroundColor(((Integer) this.f25708g.evaluate(f2 * 0.8f, Integer.valueOf(this.f25699B), 0)).intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: s */
    public void mo10587s() {
        super.mo10587s();
        this.f25714r = null;
    }

    /* renamed from: c */
    protected void m10630c() {
        XPermission.m10843a(getContext(), "android.permission-group.STORAGE").m10821c(new XPermission.AbstractC4493c() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.6
            @Override // com.lxj.xpermission.XPermission.AbstractC4493c
            /* renamed from: a */
            public void mo10580a() {
                XPopupUtils.m10689a(ImageViewerPopupView.this.getContext(), ImageViewerPopupView.this.f25710i, ImageViewerPopupView.this.f25709h.get(ImageViewerPopupView.this.f25722z ? ImageViewerPopupView.this.f25712p % ImageViewerPopupView.this.f25709h.size() : ImageViewerPopupView.this.f25712p));
            }

            @Override // com.lxj.xpermission.XPermission.AbstractC4493c
            /* renamed from: b */
            public void mo10579b() {
                Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
            }
        }).m10816e();
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$a */
    /* loaded from: classes2.dex */
    public class C4545a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo4054a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public C4545a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            return ImageViewerPopupView.this.f25722z ? LockFreeTaskQueueCore.f32579e : ImageViewerPopupView.this.f25709h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        /* renamed from: a */
        public Object mo4053a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            if (ImageViewerPopupView.this.f25710i != null) {
                ImageViewerPopupView.this.f25710i.mo6352a(i, i, ImageViewerPopupView.this.f25709h.get(ImageViewerPopupView.this.f25722z ? i % ImageViewerPopupView.this.f25709h.size() : i), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.ImageViewerPopupView.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ImageViewerPopupView.this.mo10588n();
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
        ImageLoadingView imageLoadingView = this.f25701D;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.f25701D.setProgress(i);
        }
    }

    /* renamed from: h */
    public void m10622h(boolean z) {
        if (this.f25701D.getVisibility() == 0 && z) {
            return;
        }
        if (this.f25701D.getVisibility() == 0 || z) {
            this.f25701D.setVisibility(z ? 0 : 4);
        }
    }

    /* renamed from: v */
    public int m10621v() {
        return this.f25701D.getVisibility();
    }
}
