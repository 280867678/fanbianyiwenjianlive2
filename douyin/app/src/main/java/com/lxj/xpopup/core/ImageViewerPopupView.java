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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import androidx.transition.s;
import androidx.transition.t;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpermission.PermissionConstants;
import com.lxj.xpermission.XPermission;
import com.lxj.xpopup.R;
import com.lxj.xpopup.d.h;
import com.lxj.xpopup.d.k;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.IndicatorCirclePointsLayout;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.m;

/* loaded from: classes2.dex */
public class ImageViewerPopupView extends BasePopupView implements com.lxj.xpopup.d.d, View.OnClickListener {
    protected PhotoViewContainer D0;
    protected BlankView E0;
    protected TextView F0;
    protected TextView G0;
    protected HackyViewPager H0;
    protected k K0;
    protected h L0;
    protected int M0;
    protected ImageView O0;
    protected PhotoView P0;
    protected View X0;
    private IndicatorCirclePointsLayout Z0;
    private ImageLoadingView a1;
    protected ArgbEvaluator I0 = new ArgbEvaluator();
    protected List<Object> J0 = new ArrayList();
    protected Rect N0 = null;
    protected boolean Q0 = false;
    protected int R0 = -1;
    protected int S0 = -1;
    protected int T0 = -1;
    protected boolean U0 = true;
    protected boolean V0 = true;
    protected boolean W0 = false;
    protected int Y0 = Color.rgb(32, 36, 46);
    protected FrameLayout C0 = (FrameLayout) findViewById(R.id.container);

    /* loaded from: classes2.dex */
    class a extends ViewPager.k {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            ImageViewerPopupView.this.Z0.a(i, f);
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.M0 = i;
            h hVar = imageViewerPopupView.L0;
            if (hVar != null) {
                hVar.a(imageViewerPopupView, i);
            }
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {

        /* loaded from: classes2.dex */
        class a extends s {
            a() {
            }

            @Override // androidx.transition.s, androidx.transition.Transition.g
            public void c(@NonNull Transition transition) {
                ImageViewerPopupView.this.H0.setVisibility(0);
                ImageViewerPopupView.this.P0.setVisibility(4);
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.D0.t0 = false;
                b.super.f();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.a((ViewGroup) ImageViewerPopupView.this.P0.getParent(), new TransitionSet().a(com.lxj.xpopup.b.a()).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new a()));
            ImageViewerPopupView.this.P0.setTranslationY(0.0f);
            ImageViewerPopupView.this.P0.setTranslationX(0.0f);
            ImageViewerPopupView.this.P0.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            com.lxj.xpopup.e.c.a(imageViewerPopupView.P0, imageViewerPopupView.D0.getWidth(), ImageViewerPopupView.this.D0.getHeight());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            imageViewerPopupView2.a(imageViewerPopupView2.Y0);
            View view = ImageViewerPopupView.this.X0;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(com.lxj.xpopup.b.a()).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int o0;
        final /* synthetic */ int p0;

        c(int i, int i2) {
            this.o0 = i;
            this.p0 = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.D0.setBackgroundColor(((Integer) imageViewerPopupView.I0.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.o0), Integer.valueOf(this.p0))).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends s {
        d() {
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            ImageViewerPopupView.this.e();
            ImageViewerPopupView.this.H0.setVisibility(4);
            ImageViewerPopupView.this.P0.setVisibility(0);
            ImageViewerPopupView.this.H0.setScaleX(1.0f);
            ImageViewerPopupView.this.H0.setScaleY(1.0f);
            ImageViewerPopupView.this.P0.setScaleX(1.0f);
            ImageViewerPopupView.this.P0.setScaleY(1.0f);
            ImageViewerPopupView.this.E0.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            View view = ImageViewerPopupView.this.X0;
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    class f implements XPermission.d {
        f() {
        }

        @Override // com.lxj.xpermission.XPermission.d
        public void a() {
            Context context = ImageViewerPopupView.this.getContext();
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            k kVar = imageViewerPopupView.K0;
            List<Object> list = imageViewerPopupView.J0;
            boolean z = imageViewerPopupView.W0;
            int i = imageViewerPopupView.M0;
            if (z) {
                i %= list.size();
            }
            com.lxj.xpopup.e.c.a(context, kVar, list.get(i));
        }

        @Override // com.lxj.xpermission.XPermission.d
        public void b() {
            Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
        }
    }

    /* loaded from: classes2.dex */
    public class g extends androidx.viewpager.widget.a {

        /* loaded from: classes2.dex */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageViewerPopupView.this.c();
            }
        }

        public g() {
        }

        @Override // androidx.viewpager.widget.a
        public int a() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            return imageViewerPopupView.W0 ? m.i : imageViewerPopupView.J0.size();
        }

        @Override // androidx.viewpager.widget.a
        public boolean a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        @Override // androidx.viewpager.widget.a
        @NonNull
        public Object a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            k kVar = imageViewerPopupView.K0;
            if (kVar != null) {
                List<Object> list = imageViewerPopupView.J0;
                kVar.a(i, i, list.get(imageViewerPopupView.W0 ? i % list.size() : i), photoView);
            }
            viewGroup.addView(photoView);
            photoView.setOnClickListener(new a());
            return photoView;
        }

        @Override // androidx.viewpager.widget.a
        public void a(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.X0 = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.C0, false);
            this.X0.setVisibility(4);
            this.X0.setAlpha(0.0f);
            this.C0.addView(this.X0);
        }
    }

    private void w() {
        if (this.O0 != null) {
            if (this.P0 == null) {
                this.P0 = new PhotoView(getContext());
                this.D0.addView(this.P0);
                this.P0.setScaleType(this.O0.getScaleType());
                this.P0.setTranslationX(this.N0.left);
                this.P0.setTranslationY(this.N0.top);
                com.lxj.xpopup.e.c.a(this.P0, this.N0.width(), this.N0.height());
            }
            x();
            this.P0.setImageDrawable(this.O0.getDrawable());
        }
    }

    private void x() {
        this.E0.setVisibility(this.Q0 ? 0 : 4);
        if (this.Q0) {
            int i = this.R0;
            if (i != -1) {
                this.E0.r0 = i;
            }
            int i2 = this.T0;
            if (i2 != -1) {
                this.E0.q0 = i2;
            }
            int i3 = this.S0;
            if (i3 != -1) {
                this.E0.s0 = i3;
            }
            com.lxj.xpopup.e.c.a(this.E0, this.N0.width(), this.N0.height());
            this.E0.setTranslationX(this.N0.left);
            this.E0.setTranslationY(this.N0.top);
            this.E0.invalidate();
        }
    }

    private void y() {
        if (this.J0.size() > 1) {
            int size = this.W0 ? this.M0 % this.J0.size() : this.M0;
            TextView textView = this.F0;
            textView.setText((size + 1) + "/" + this.J0.size());
        }
        if (this.U0) {
            this.G0.setVisibility(0);
        }
    }

    @Override // com.lxj.xpopup.d.d
    public void a(boolean z) {
    }

    public ImageViewerPopupView d(boolean z) {
        this.W0 = z;
        return this;
    }

    public ImageViewerPopupView e(boolean z) {
        this.V0 = z;
        return this;
    }

    public ImageViewerPopupView f(boolean z) {
        this.Q0 = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void f() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void g() {
        if (this.O0 == null) {
            this.D0.setBackgroundColor(0);
            e();
            this.H0.setVisibility(4);
            this.E0.setVisibility(4);
            return;
        }
        this.F0.setVisibility(4);
        this.G0.setVisibility(4);
        this.H0.setVisibility(4);
        this.P0.setVisibility(0);
        this.D0.t0 = true;
        t.a((ViewGroup) this.P0.getParent(), new TransitionSet().a(1000L).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new d()));
        this.P0.setTranslationY(this.N0.top);
        this.P0.setTranslationX(this.N0.left);
        this.P0.setScaleX(1.0f);
        this.P0.setScaleY(1.0f);
        this.P0.setScaleType(this.O0.getScaleType());
        com.lxj.xpopup.e.c.a(this.P0, this.N0.width(), this.N0.height());
        a(0);
        View view = this.X0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(com.lxj.xpopup.b.a()).setListener(new e()).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_image_viewer_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void h() {
        if (this.O0 == null) {
            this.D0.setBackgroundColor(this.Y0);
            this.H0.setVisibility(0);
            this.D0.t0 = false;
            super.f();
            return;
        }
        this.D0.t0 = true;
        this.P0.setVisibility(0);
        View view = this.X0;
        if (view != null) {
            view.setVisibility(0);
        }
        this.P0.post(new b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.F0 = (TextView) findViewById(R.id.tv_pager_indicator);
        this.a1 = (ImageLoadingView) findViewById(R.id.loading_view);
        this.a1.b();
        this.Z0 = (IndicatorCirclePointsLayout) findViewById(R.id.indicator);
        this.G0 = (TextView) findViewById(R.id.tv_save);
        this.E0 = (BlankView) findViewById(R.id.placeholderView);
        this.D0 = (PhotoViewContainer) findViewById(R.id.photoViewContainer);
        this.D0.setOnDragChangeListener(this);
        this.H0 = (HackyViewPager) findViewById(R.id.pager);
        this.H0.setAdapter(new g());
        this.H0.setOffscreenPageLimit(this.J0.size());
        this.H0.setCurrentItem(this.M0);
        this.H0.setVisibility(4);
        this.Z0.setIndicatorsCount(this.J0.size());
        w();
        if (this.W0) {
            this.H0.setOffscreenPageLimit(this.J0.size() / 2);
        }
        this.H0.a(new a());
        if (!this.V0) {
            this.F0.setVisibility(8);
        }
        if (!this.U0) {
            this.G0.setVisibility(8);
        } else {
            this.G0.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void p() {
        super.p();
        this.O0 = null;
    }

    public void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.a1;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.a1.setProgress(i);
        }
    }

    public ImageViewerPopupView setPlaceholderColor(int i) {
        this.R0 = i;
        return this;
    }

    public ImageViewerPopupView setPlaceholderRadius(int i) {
        this.T0 = i;
        return this;
    }

    public ImageViewerPopupView setPlaceholderStrokeColor(int i) {
        this.S0 = i;
        return this;
    }

    public ImageViewerPopupView setSrcViewUpdateListener(h hVar) {
        this.L0 = hVar;
        return this;
    }

    public int u() {
        return this.a1.getVisibility();
    }

    protected void v() {
        XPermission.a(getContext(), PermissionConstants.i).a(new f()).e();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void c() {
        if (this.s0 == PopupStatus.Show) {
            this.s0 = PopupStatus.Dismissing;
            if (this.O0 != null) {
                HackyViewPager hackyViewPager = this.H0;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.b(matrix);
                    this.P0.d(matrix);
                }
            }
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        int color = ((ColorDrawable) this.D0.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new c(color, i));
        ofFloat.setDuration(com.lxj.xpopup.b.a()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    public ImageViewerPopupView a(List<Object> list) {
        this.J0 = list;
        return this;
    }

    public ImageViewerPopupView a(k kVar) {
        this.K0 = kVar;
        return this;
    }

    public void h(boolean z) {
        if (this.a1.getVisibility() == 0 && z) {
            return;
        }
        if (this.a1.getVisibility() == 0 || z) {
            this.a1.setVisibility(z ? 0 : 4);
        }
    }

    public ImageViewerPopupView a(ImageView imageView, Object obj) {
        if (this.J0 == null) {
            this.J0 = new ArrayList();
        }
        this.J0.clear();
        this.J0.add(obj);
        a(imageView, 0);
        return this;
    }

    public ImageViewerPopupView a(ImageView imageView, int i) {
        this.O0 = imageView;
        this.M0 = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.O0.getLocationInWindow(iArr);
            this.N0 = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    public void a(ImageView imageView) {
        a(imageView, this.M0);
        w();
    }

    @Override // com.lxj.xpopup.d.d
    public void a() {
        c();
    }

    @Override // com.lxj.xpopup.d.d
    public void a(int i, float f2, float f3) {
        float f4 = 1.0f - f3;
        this.F0.setAlpha(f4);
        View view = this.X0;
        if (view != null) {
            view.setAlpha(f4);
        }
        if (this.U0) {
            this.G0.setAlpha(f4);
        }
        this.D0.setBackgroundColor(((Integer) this.I0.evaluate(f3 * 0.8f, Integer.valueOf(this.Y0), 0)).intValue());
    }

    public ImageViewerPopupView g(boolean z) {
        this.U0 = z;
        return this;
    }
}
