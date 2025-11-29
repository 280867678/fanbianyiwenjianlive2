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
import android.support.transition.ChangeBounds;
import android.support.transition.ChangeImageTransform;
import android.support.transition.ChangeTransform;
import android.support.transition.Transition;
import android.support.transition.TransitionListenerAdapter;
import android.support.transition.TransitionManager;
import android.support.transition.TransitionSet;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v4.view.animation.FastOutSlowInInterpolator;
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
import e.q.c.d.g;
import e.q.c.d.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ImageViewerPopupView extends BasePopupView implements e.q.c.d.d, View.OnClickListener {
    public ImageView A;
    public PhotoView B;
    public View J;
    public PhotoViewContainer p;
    public BlankView q;
    public TextView r;
    public TextView s;
    public HackyViewPager t;
    public i w;
    public g x;
    public int y;
    public ArgbEvaluator u = new ArgbEvaluator();
    public List<Object> v = new ArrayList();
    public Rect z = null;
    public boolean C = true;
    public int D = -1;
    public int E = -1;
    public int F = -1;
    public boolean G = true;
    public boolean H = true;
    public boolean I = false;
    public int K = Color.rgb(32, 36, 46);
    public FrameLayout o = (FrameLayout) findViewById(R$id.container);

    /* loaded from: classes.dex */
    public class PhotoViewAdapter extends PagerAdapter {

        /* loaded from: classes.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageViewerPopupView.this.c();
            }
        }

        public PhotoViewAdapter() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i2, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.I) {
                return 1073741823;
            }
            return imageViewerPopupView.v.size();
        }

        @Override // android.support.v4.view.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i2) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            i iVar = imageViewerPopupView.w;
            if (iVar != null) {
                List<Object> list = imageViewerPopupView.v;
                iVar.a(i2, list.get(imageViewerPopupView.I ? i2 % list.size() : i2), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new a());
            return photoView;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }
    }

    /* loaded from: classes.dex */
    public class a extends ViewPager.SimpleOnPageChangeListener {
        public a() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.y = i2;
            imageViewerPopupView.t();
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            g gVar = imageViewerPopupView2.x;
            if (gVar != null && imageViewerPopupView2.A != null) {
                gVar.a(imageViewerPopupView2, i2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* loaded from: classes.dex */
        public class a extends TransitionListenerAdapter {
            public a() {
            }

            @Override // android.support.transition.TransitionListenerAdapter, android.support.transition.Transition.TransitionListener
            public void onTransitionEnd(@NonNull Transition transition) {
                ImageViewerPopupView.this.t.setVisibility(0);
                ImageViewerPopupView.this.B.setVisibility(4);
                ImageViewerPopupView.this.t();
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.p.f2924g = false;
                b.super.e();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.B.getParent(), new TransitionSet().setDuration(e.q.c.a.a()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new a()));
            ImageViewerPopupView.this.B.setTranslationY(0.0f);
            ImageViewerPopupView.this.B.setTranslationX(0.0f);
            ImageViewerPopupView.this.B.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            e.q.c.f.c.a(imageViewerPopupView.B, imageViewerPopupView.p.getWidth(), ImageViewerPopupView.this.p.getHeight());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            imageViewerPopupView2.a(imageViewerPopupView2.K);
            View view = ImageViewerPopupView.this.J;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(e.q.c.a.a()).start();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f2877b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2878c;

        public c(int i2, int i3) {
            this.f2877b = i2;
            this.f2878c = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.p.setBackgroundColor(((Integer) imageViewerPopupView.u.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.f2877b), Integer.valueOf(this.f2878c))).intValue());
        }
    }

    /* loaded from: classes.dex */
    public class d extends TransitionListenerAdapter {
        public d() {
        }

        @Override // android.support.transition.TransitionListenerAdapter, android.support.transition.Transition.TransitionListener
        public void onTransitionEnd(@NonNull Transition transition) {
            ImageViewerPopupView.this.d();
            ImageViewerPopupView.this.t.setVisibility(4);
            ImageViewerPopupView.this.B.setVisibility(0);
            ImageViewerPopupView.this.t.setScaleX(1.0f);
            ImageViewerPopupView.this.t.setScaleY(1.0f);
            ImageViewerPopupView.this.B.setScaleX(1.0f);
            ImageViewerPopupView.this.B.setScaleY(1.0f);
            ImageViewerPopupView.this.q.setVisibility(4);
        }
    }

    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            View view = ImageViewerPopupView.this.J;
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements XPermission.d {
        public f() {
        }

        @Override // com.lxj.xpermission.XPermission.d
        public void a() {
            Context context = ImageViewerPopupView.this.getContext();
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            e.q.c.f.c.a(context, imageViewerPopupView.w, imageViewerPopupView.v.get(imageViewerPopupView.y));
        }

        @Override // com.lxj.xpermission.XPermission.d
        public void b() {
            Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
        }
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.J = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.o, false);
            this.J.setVisibility(4);
            this.J.setAlpha(0.0f);
            this.o.addView(this.J);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void e() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void f() {
        if (this.A == null) {
            this.p.setBackgroundColor(0);
            d();
            this.t.setVisibility(4);
            this.q.setVisibility(4);
            return;
        }
        this.r.setVisibility(4);
        this.s.setVisibility(4);
        this.t.setVisibility(4);
        this.B.setVisibility(0);
        this.p.f2924g = true;
        TransitionManager.beginDelayedTransition((ViewGroup) this.B.getParent(), new TransitionSet().setDuration(e.q.c.a.a()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new d()));
        this.B.setTranslationY(this.z.top);
        this.B.setTranslationX(this.z.left);
        this.B.setScaleX(1.0f);
        this.B.setScaleY(1.0f);
        this.B.setScaleType(this.A.getScaleType());
        e.q.c.f.c.a(this.B, this.z.width(), this.z.height());
        a(0);
        View view = this.J;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(e.q.c.a.a()).setListener(new e()).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void g() {
        if (this.A == null) {
            this.p.setBackgroundColor(this.K);
            this.t.setVisibility(0);
            t();
            this.p.f2924g = false;
            super.e();
            return;
        }
        this.p.f2924g = true;
        this.B.setVisibility(0);
        View view = this.J;
        if (view != null) {
            view.setVisibility(0);
        }
        this.B.post(new b());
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
    public void k() {
        super.k();
        this.r = (TextView) findViewById(R$id.tv_pager_indicator);
        this.s = (TextView) findViewById(R$id.tv_save);
        this.q = (BlankView) findViewById(R$id.placeholderView);
        this.p = (PhotoViewContainer) findViewById(R$id.photoViewContainer);
        this.p.setOnDragChangeListener(this);
        this.t = (HackyViewPager) findViewById(R$id.pager);
        this.t.setAdapter(new PhotoViewAdapter());
        this.t.setOffscreenPageLimit(this.v.size());
        this.t.setCurrentItem(this.y);
        this.t.setVisibility(4);
        q();
        this.t.addOnPageChangeListener(new a());
        if (!this.H) {
            this.r.setVisibility(8);
        }
        if (!this.G) {
            this.s.setVisibility(8);
        } else {
            this.s.setOnClickListener(this);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void m() {
        super.m();
        this.A = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.s) {
            r();
        }
    }

    public final void q() {
        if (this.A != null) {
            if (this.B == null) {
                this.B = new PhotoView(getContext());
                this.p.addView(this.B);
                this.B.setScaleType(this.A.getScaleType());
                this.B.setTranslationX(this.z.left);
                this.B.setTranslationY(this.z.top);
                e.q.c.f.c.a(this.B, this.z.width(), this.z.height());
            }
            s();
            this.B.setImageDrawable(this.A.getDrawable());
        }
    }

    public void r() {
        XPermission a2 = XPermission.a(getContext(), "android.permission-group.STORAGE");
        a2.a(new f());
        a2.e();
    }

    public final void s() {
        this.q.setVisibility(this.C ? 0 : 4);
        if (this.C) {
            int i2 = this.D;
            if (i2 != -1) {
                this.q.f2901e = i2;
            }
            int i3 = this.F;
            if (i3 != -1) {
                this.q.f2900d = i3;
            }
            int i4 = this.E;
            if (i4 != -1) {
                this.q.f2902f = i4;
            }
            e.q.c.f.c.a(this.q, this.z.width(), this.z.height());
            this.q.setTranslationX(this.z.left);
            this.q.setTranslationY(this.z.top);
            this.q.invalidate();
        }
    }

    public final void t() {
        if (this.v.size() > 1) {
            int size = this.I ? this.y % this.v.size() : this.y;
            TextView textView = this.r;
            textView.setText((size + 1) + "/" + this.v.size());
        }
        if (this.G) {
            this.s.setVisibility(0);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void c() {
        if (this.f2853f == PopupStatus.Show) {
            this.f2853f = PopupStatus.Dismissing;
            if (this.A != null) {
                HackyViewPager hackyViewPager = this.t;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.a(matrix);
                    this.B.b(matrix);
                }
            }
            f();
        }
    }

    public final void a(int i2) {
        int color = ((ColorDrawable) this.p.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new c(color, i2));
        ofFloat.setDuration(e.q.c.a.a()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // e.q.c.d.d
    public void a() {
        c();
    }

    @Override // e.q.c.d.d
    public void a(int i2, float f2, float f3) {
        float f4 = 1.0f - f3;
        this.r.setAlpha(f4);
        View view = this.J;
        if (view != null) {
            view.setAlpha(f4);
        }
        if (this.G) {
            this.s.setAlpha(f4);
        }
        this.p.setBackgroundColor(((Integer) this.u.evaluate(f3 * 0.8f, Integer.valueOf(this.K), 0)).intValue());
    }
}
