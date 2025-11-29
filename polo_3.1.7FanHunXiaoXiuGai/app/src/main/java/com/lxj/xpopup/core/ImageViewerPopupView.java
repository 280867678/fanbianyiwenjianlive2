package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.NonNull;
import android.support.p001v4.view.PagerAdapter;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.view.animation.FastOutSlowInInterpolator;
import android.support.transition.ChangeBounds;
import android.support.transition.ChangeImageTransform;
import android.support.transition.ChangeTransform;
import android.support.transition.Transition;
import android.support.transition.TransitionListenerAdapter;
import android.support.transition.TransitionManager;
import android.support.transition.TransitionSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.lxj.xpermission.XPermission;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p279d.OnDragChangeListener;
import p067e.p273q.p276c.p279d.OnSrcViewUpdateListener;
import p067e.p273q.p276c.p279d.XPopupImageLoader;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class ImageViewerPopupView extends BasePopupView implements OnDragChangeListener, View.OnClickListener {

    /* renamed from: A */
    public ImageView f4099A;

    /* renamed from: B */
    public PhotoView f4100B;

    /* renamed from: J */
    public View f4108J;

    /* renamed from: p */
    public PhotoViewContainer f4111p;

    /* renamed from: q */
    public BlankView f4112q;

    /* renamed from: r */
    public TextView f4113r;

    /* renamed from: s */
    public TextView f4114s;

    /* renamed from: t */
    public HackyViewPager f4115t;

    /* renamed from: w */
    public XPopupImageLoader f4118w;

    /* renamed from: x */
    public OnSrcViewUpdateListener f4119x;

    /* renamed from: y */
    public int f4120y;

    /* renamed from: u */
    public ArgbEvaluator f4116u = new ArgbEvaluator();

    /* renamed from: v */
    public List<Object> f4117v = new ArrayList();

    /* renamed from: z */
    public Rect f4121z = null;

    /* renamed from: C */
    public boolean f4101C = true;

    /* renamed from: D */
    public int f4102D = -1;

    /* renamed from: E */
    public int f4103E = -1;

    /* renamed from: F */
    public int f4104F = -1;

    /* renamed from: G */
    public boolean f4105G = true;

    /* renamed from: H */
    public boolean f4106H = true;

    /* renamed from: I */
    public boolean f4107I = false;

    /* renamed from: K */
    public int f4109K = Color.rgb(32, 36, 46);

    /* renamed from: o */
    public FrameLayout f4110o = (FrameLayout) findViewById(R$id.container);

    /* loaded from: classes.dex */
    public class PhotoViewAdapter extends PagerAdapter {

        /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$PhotoViewAdapter$a */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC1748a implements View.OnClickListener {
            public View$OnClickListenerC1748a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageViewerPopupView.this.mo18613c();
            }
        }

        public PhotoViewAdapter() {
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getCount() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.f4107I) {
                return 1073741823;
            }
            return imageViewerPopupView.f4117v.size();
        }

        @Override // android.support.p001v4.view.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            XPopupImageLoader iVar = imageViewerPopupView.f4118w;
            if (iVar != null) {
                List<Object> list = imageViewerPopupView.f4117v;
                iVar.m4868a(i, list.get(imageViewerPopupView.f4107I ? i % list.size() : i), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new View$OnClickListenerC1748a());
            return photoView;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$a */
    /* loaded from: classes.dex */
    public class C1749a extends ViewPager.SimpleOnPageChangeListener {
        public C1749a() {
        }

        @Override // android.support.p001v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f4120y = i;
            imageViewerPopupView.m18604t();
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            OnSrcViewUpdateListener gVar = imageViewerPopupView2.f4119x;
            if (gVar != null && imageViewerPopupView2.f4099A != null) {
                gVar.m4870a(imageViewerPopupView2, i);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$b */
    /* loaded from: classes.dex */
    public class RunnableC1750b implements Runnable {

        /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$b$a */
        /* loaded from: classes.dex */
        public class C1751a extends TransitionListenerAdapter {
            public C1751a() {
            }

            @Override // android.support.transition.TransitionListenerAdapter, android.support.transition.Transition.TransitionListener
            public void onTransitionEnd(@NonNull Transition transition) {
                ImageViewerPopupView.this.f4115t.setVisibility(0);
                ImageViewerPopupView.this.f4100B.setVisibility(4);
                ImageViewerPopupView.this.m18604t();
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.f4111p.f4216g = false;
                RunnableC1750b.super.mo18611e();
            }
        }

        public RunnableC1750b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.f4100B.getParent(), new TransitionSet().setDuration(XPopup.m4898a()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new C1751a()));
            ImageViewerPopupView.this.f4100B.setTranslationY(0.0f);
            ImageViewerPopupView.this.f4100B.setTranslationX(0.0f);
            ImageViewerPopupView.this.f4100B.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            XPopupUtils.m4768a(imageViewerPopupView.f4100B, imageViewerPopupView.f4111p.getWidth(), ImageViewerPopupView.this.f4111p.getHeight());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            imageViewerPopupView2.m18617a(imageViewerPopupView2.f4109K);
            View view = ImageViewerPopupView.this.f4108J;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(XPopup.m4898a()).start();
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$c */
    /* loaded from: classes.dex */
    public class C1752c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ int f4127b;

        /* renamed from: c */
        public final /* synthetic */ int f4128c;

        public C1752c(int i, int i2) {
            this.f4127b = i;
            this.f4128c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f4111p.setBackgroundColor(((Integer) imageViewerPopupView.f4116u.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.f4127b), Integer.valueOf(this.f4128c))).intValue());
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$d */
    /* loaded from: classes.dex */
    public class C1753d extends TransitionListenerAdapter {
        public C1753d() {
        }

        @Override // android.support.transition.TransitionListenerAdapter, android.support.transition.Transition.TransitionListener
        public void onTransitionEnd(@NonNull Transition transition) {
            ImageViewerPopupView.this.m18630d();
            ImageViewerPopupView.this.f4115t.setVisibility(4);
            ImageViewerPopupView.this.f4100B.setVisibility(0);
            ImageViewerPopupView.this.f4115t.setScaleX(1.0f);
            ImageViewerPopupView.this.f4115t.setScaleY(1.0f);
            ImageViewerPopupView.this.f4100B.setScaleX(1.0f);
            ImageViewerPopupView.this.f4100B.setScaleY(1.0f);
            ImageViewerPopupView.this.f4112q.setVisibility(4);
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$e */
    /* loaded from: classes.dex */
    public class C1754e extends AnimatorListenerAdapter {
        public C1754e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            View view = ImageViewerPopupView.this.f4108J;
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$f */
    /* loaded from: classes.dex */
    public class C1755f implements XPermission.AbstractC1730d {
        public C1755f() {
        }

        @Override // com.lxj.xpermission.XPermission.AbstractC1730d
        /* renamed from: a */
        public void mo18603a() {
            Context context = ImageViewerPopupView.this.getContext();
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            XPopupUtils.m4771a(context, imageViewerPopupView.f4118w, imageViewerPopupView.f4117v.get(imageViewerPopupView.f4120y));
        }

        @Override // com.lxj.xpermission.XPermission.AbstractC1730d
        /* renamed from: b */
        public void mo18602b() {
            Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
        }
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.f4108J = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f4110o, false);
            this.f4108J.setVisibility(4);
            this.f4108J.setAlpha(0.0f);
            this.f4110o.addView(this.f4108J);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: e */
    public void mo18611e() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: f */
    public void mo18610f() {
        if (this.f4099A == null) {
            this.f4111p.setBackgroundColor(0);
            m18630d();
            this.f4115t.setVisibility(4);
            this.f4112q.setVisibility(4);
            return;
        }
        this.f4113r.setVisibility(4);
        this.f4114s.setVisibility(4);
        this.f4115t.setVisibility(4);
        this.f4100B.setVisibility(0);
        this.f4111p.f4216g = true;
        TransitionManager.beginDelayedTransition((ViewGroup) this.f4100B.getParent(), new TransitionSet().setDuration(XPopup.m4898a()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new C1753d()));
        this.f4100B.setTranslationY(this.f4121z.top);
        this.f4100B.setTranslationX(this.f4121z.left);
        this.f4100B.setScaleX(1.0f);
        this.f4100B.setScaleY(1.0f);
        this.f4100B.setScaleType(this.f4099A.getScaleType());
        XPopupUtils.m4768a(this.f4100B, this.f4121z.width(), this.f4121z.height());
        m18617a(0);
        View view = this.f4108J;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(XPopup.m4898a()).setListener(new C1754e()).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo18609g() {
        if (this.f4099A == null) {
            this.f4111p.setBackgroundColor(this.f4109K);
            this.f4115t.setVisibility(0);
            m18604t();
            this.f4111p.f4216g = false;
            super.mo18611e();
            return;
        }
        this.f4111p.f4216g = true;
        this.f4100B.setVisibility(0);
        View view = this.f4108J;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f4100B.post(new RunnableC1750b());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_image_viewer_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4113r = (TextView) findViewById(R$id.tv_pager_indicator);
        this.f4114s = (TextView) findViewById(R$id.tv_save);
        this.f4112q = (BlankView) findViewById(R$id.placeholderView);
        this.f4111p = (PhotoViewContainer) findViewById(R$id.photoViewContainer);
        this.f4111p.setOnDragChangeListener(this);
        this.f4115t = (HackyViewPager) findViewById(R$id.pager);
        this.f4115t.setAdapter(new PhotoViewAdapter());
        this.f4115t.setOffscreenPageLimit(this.f4117v.size());
        this.f4115t.setCurrentItem(this.f4120y);
        this.f4115t.setVisibility(4);
        m18607q();
        this.f4115t.addOnPageChangeListener(new C1749a());
        if (!this.f4106H) {
            this.f4113r.setVisibility(8);
        }
        if (!this.f4105G) {
            this.f4114s.setVisibility(8);
        } else {
            this.f4114s.setOnClickListener(this);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo18608m() {
        super.mo18608m();
        this.f4099A = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4114s) {
            m18606r();
        }
    }

    /* renamed from: q */
    public final void m18607q() {
        if (this.f4099A != null) {
            if (this.f4100B == null) {
                this.f4100B = new PhotoView(getContext());
                this.f4111p.addView(this.f4100B);
                this.f4100B.setScaleType(this.f4099A.getScaleType());
                this.f4100B.setTranslationX(this.f4121z.left);
                this.f4100B.setTranslationY(this.f4121z.top);
                XPopupUtils.m4768a(this.f4100B, this.f4121z.width(), this.f4121z.height());
            }
            m18605s();
            this.f4100B.setImageDrawable(this.f4099A.getDrawable());
        }
    }

    /* renamed from: r */
    public void m18606r() {
        XPermission a = XPermission.m18661a(getContext(), "android.permission-group.STORAGE");
        a.m18659a(new C1755f());
        a.m18642e();
    }

    /* renamed from: s */
    public final void m18605s() {
        this.f4112q.setVisibility(this.f4101C ? 0 : 4);
        if (this.f4101C) {
            int i = this.f4102D;
            if (i != -1) {
                this.f4112q.f4188e = i;
            }
            int i2 = this.f4104F;
            if (i2 != -1) {
                this.f4112q.f4187d = i2;
            }
            int i3 = this.f4103E;
            if (i3 != -1) {
                this.f4112q.f4189f = i3;
            }
            XPopupUtils.m4768a(this.f4112q, this.f4121z.width(), this.f4121z.height());
            this.f4112q.setTranslationX(this.f4121z.left);
            this.f4112q.setTranslationY(this.f4121z.top);
            this.f4112q.invalidate();
        }
    }

    /* renamed from: t */
    public final void m18604t() {
        if (this.f4117v.size() > 1) {
            int size = this.f4107I ? this.f4120y % this.f4117v.size() : this.f4120y;
            TextView textView = this.f4113r;
            textView.setText((size + 1) + "/" + this.f4117v.size());
        }
        if (this.f4105G) {
            this.f4114s.setVisibility(0);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: c */
    public void mo18613c() {
        if (this.f4072f == PopupStatus.Show) {
            this.f4072f = PopupStatus.Dismissing;
            if (this.f4099A != null) {
                HackyViewPager hackyViewPager = this.f4115t;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.m18589a(matrix);
                    this.f4100B.m18588b(matrix);
                }
            }
            mo18610f();
        }
    }

    /* renamed from: a */
    public final void m18617a(int i) {
        int color = ((ColorDrawable) this.f4111p.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new C1752c(color, i));
        ofFloat.setDuration(XPopup.m4898a()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // p067e.p273q.p276c.p279d.OnDragChangeListener
    /* renamed from: a */
    public void mo4874a() {
        mo18613c();
    }

    @Override // p067e.p273q.p276c.p279d.OnDragChangeListener
    /* renamed from: a */
    public void mo4873a(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.f4113r.setAlpha(f3);
        View view = this.f4108J;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f4105G) {
            this.f4114s.setAlpha(f3);
        }
        this.f4111p.setBackgroundColor(((Integer) this.f4116u.evaluate(f2 * 0.8f, Integer.valueOf(this.f4109K), 0)).intValue());
    }
}
