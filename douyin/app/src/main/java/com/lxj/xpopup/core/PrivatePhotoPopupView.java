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
import com.lxj.xpopup.PhotosInfoModel;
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
public class PrivatePhotoPopupView extends BasePopupView implements com.lxj.xpopup.d.d, View.OnClickListener {
    protected PhotoViewContainer D0;
    protected BlankView E0;
    protected TextView F0;
    protected TextView G0;
    protected LinearLayout H0;
    protected LinearLayout I0;
    protected LinearLayout J0;
    protected HackyViewPager K0;
    protected PhotosInfoModel N0;
    protected k O0;
    protected h P0;
    protected com.lxj.xpopup.d.f Q0;
    protected ImageView T0;
    protected PhotoView U0;
    protected View c1;
    private IndicatorCirclePointsLayout e1;
    private ImageLoadingView f1;
    private ImageView g1;
    private ImageView h1;
    private TextView i1;
    private TextView j1;
    private g l1;
    protected ArgbEvaluator L0 = new ArgbEvaluator();
    protected List<String> M0 = new ArrayList();
    protected int R0 = 0;
    protected Rect S0 = null;
    protected boolean V0 = false;
    protected int W0 = -1;
    protected int X0 = -1;
    protected int Y0 = -1;
    protected boolean Z0 = true;
    protected boolean a1 = true;
    protected boolean b1 = false;
    protected int d1 = Color.rgb(0, 0, 0);
    boolean k1 = true;
    protected FrameLayout C0 = (FrameLayout) findViewById(R.id.container);

    /* loaded from: classes2.dex */
    class a extends ViewPager.k {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            Log.d("addOnPageChangeListener", "position = " + i + "; positionOffset = " + f + "; positionOffsetPixels = " + i2);
            PrivatePhotoPopupView.this.e1.a(i, f);
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            Log.d("addOnPageChangeListener", "onPageSelected");
            PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
            privatePhotoPopupView.R0 = i;
            if (privatePhotoPopupView.N0.getIs_free_all() == 0) {
                PrivatePhotoPopupView privatePhotoPopupView2 = PrivatePhotoPopupView.this;
                if (privatePhotoPopupView2.R0 == Integer.valueOf(privatePhotoPopupView2.N0.getFree_count()).intValue() - 1) {
                    PrivatePhotoPopupView.this.setShowDialog(true);
                    PrivatePhotoPopupView.this.K0.setScanScroll(false);
                }
            }
            PrivatePhotoPopupView.this.z();
            PrivatePhotoPopupView privatePhotoPopupView3 = PrivatePhotoPopupView.this;
            h hVar = privatePhotoPopupView3.P0;
            if (hVar != null) {
                hVar.a(privatePhotoPopupView3, i);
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
                PrivatePhotoPopupView.this.K0.setVisibility(0);
                PrivatePhotoPopupView.this.U0.setVisibility(4);
                PrivatePhotoPopupView.this.z();
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                privatePhotoPopupView.D0.t0 = false;
                b.super.f();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.a((ViewGroup) PrivatePhotoPopupView.this.U0.getParent(), new TransitionSet().a(com.lxj.xpopup.b.a()).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new a()));
            PrivatePhotoPopupView.this.U0.setTranslationY(0.0f);
            PrivatePhotoPopupView.this.U0.setTranslationX(0.0f);
            PrivatePhotoPopupView.this.U0.setScaleType(ImageView.ScaleType.FIT_CENTER);
            PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
            com.lxj.xpopup.e.c.a(privatePhotoPopupView.U0, privatePhotoPopupView.D0.getWidth(), PrivatePhotoPopupView.this.D0.getHeight());
            PrivatePhotoPopupView privatePhotoPopupView2 = PrivatePhotoPopupView.this;
            privatePhotoPopupView2.b(privatePhotoPopupView2.d1);
            View view = PrivatePhotoPopupView.this.c1;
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
            PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
            privatePhotoPopupView.D0.setBackgroundColor(((Integer) privatePhotoPopupView.L0.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.o0), Integer.valueOf(this.p0))).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends s {
        d() {
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            PrivatePhotoPopupView.this.e();
            PrivatePhotoPopupView.this.K0.setVisibility(4);
            PrivatePhotoPopupView.this.U0.setVisibility(0);
            PrivatePhotoPopupView.this.K0.setScaleX(1.0f);
            PrivatePhotoPopupView.this.K0.setScaleY(1.0f);
            PrivatePhotoPopupView.this.U0.setScaleX(1.0f);
            PrivatePhotoPopupView.this.U0.setScaleY(1.0f);
            PrivatePhotoPopupView.this.E0.setVisibility(4);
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
            View view = PrivatePhotoPopupView.this.c1;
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
            Context context = PrivatePhotoPopupView.this.getContext();
            PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
            k kVar = privatePhotoPopupView.O0;
            List<String> list = privatePhotoPopupView.M0;
            boolean z = privatePhotoPopupView.b1;
            int i = privatePhotoPopupView.R0;
            if (z) {
                i %= list.size();
            }
            com.lxj.xpopup.e.c.a(context, kVar, list.get(i));
        }

        @Override // com.lxj.xpermission.XPermission.d
        public void b() {
            Toast.makeText(PrivatePhotoPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
        }
    }

    public PrivatePhotoPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.c1 = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.C0, false);
            this.c1.setVisibility(4);
            this.c1.setAlpha(0.0f);
            this.C0.addView(this.c1);
        }
    }

    private void x() {
        if (this.T0 != null) {
            if (this.U0 == null) {
                this.U0 = new PhotoView(getContext());
                this.D0.addView(this.U0);
                this.U0.setScaleType(this.T0.getScaleType());
                this.U0.setTranslationX(this.S0.left);
                this.U0.setTranslationY(this.S0.top);
                com.lxj.xpopup.e.c.a(this.U0, this.S0.width(), this.S0.height());
            }
            y();
            this.U0.setImageDrawable(this.T0.getDrawable());
        }
    }

    private void y() {
        this.E0.setVisibility(this.V0 ? 0 : 4);
        if (this.V0) {
            int i = this.W0;
            if (i != -1) {
                this.E0.r0 = i;
            }
            int i2 = this.Y0;
            if (i2 != -1) {
                this.E0.q0 = i2;
            }
            int i3 = this.X0;
            if (i3 != -1) {
                this.E0.s0 = i3;
            }
            com.lxj.xpopup.e.c.a(this.E0, this.S0.width(), this.S0.height());
            this.E0.setTranslationX(this.S0.left);
            this.E0.setTranslationY(this.S0.top);
            this.E0.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (this.M0.size() > 1) {
            int size = this.b1 ? this.R0 % this.M0.size() : this.R0;
            TextView textView = this.F0;
            textView.setText((size + 1) + "/" + this.M0.size());
        }
    }

    public PrivatePhotoPopupView e(boolean z) {
        this.b1 = z;
        return this;
    }

    public PrivatePhotoPopupView f(boolean z) {
        this.a1 = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void f() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void g() {
        if (this.T0 == null) {
            this.D0.setBackgroundColor(0);
            e();
            this.K0.setVisibility(4);
            this.E0.setVisibility(4);
            return;
        }
        this.F0.setVisibility(4);
        this.G0.setVisibility(4);
        this.K0.setVisibility(4);
        this.U0.setVisibility(0);
        this.D0.t0 = true;
        t.a((ViewGroup) this.U0.getParent(), new TransitionSet().a(com.lxj.xpopup.b.a()).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new d()));
        this.U0.setTranslationY(this.S0.top);
        this.U0.setTranslationX(this.S0.left);
        this.U0.setScaleX(1.0f);
        this.U0.setScaleY(1.0f);
        this.U0.setScaleType(this.T0.getScaleType());
        com.lxj.xpopup.e.c.a(this.U0, this.S0.width(), this.S0.height());
        b(0);
        View view = this.c1;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(com.lxj.xpopup.b.a()).setListener(new e()).start();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    public g getPhotoViewAdapter() {
        return this.l1;
    }

    public PhotosInfoModel getPhotosInfoModel() {
        return this.N0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_private_photo_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void h() {
        u();
        if (this.T0 == null) {
            this.D0.setBackgroundColor(this.d1);
            this.K0.setVisibility(0);
            z();
            this.D0.t0 = false;
            super.f();
            return;
        }
        this.D0.t0 = true;
        this.U0.setVisibility(0);
        View view = this.c1;
        if (view != null) {
            view.setVisibility(0);
        }
        this.U0.post(new b());
    }

    public void i(boolean z) {
        if (this.f1.getVisibility() == 0 && z) {
            return;
        }
        if (this.f1.getVisibility() == 0 || z) {
            this.f1.setVisibility(z ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.F0 = (TextView) findViewById(R.id.tv_pager_indicator);
        this.H0 = (LinearLayout) findViewById(R.id.bottomContainer);
        this.I0 = (LinearLayout) findViewById(R.id.headerContainer);
        this.J0 = (LinearLayout) findViewById(R.id.llEarnVip);
        this.f1 = (ImageLoadingView) findViewById(R.id.loading_view);
        this.f1.b();
        this.e1 = (IndicatorCirclePointsLayout) findViewById(R.id.indicator);
        this.G0 = (TextView) findViewById(R.id.tv_save);
        this.E0 = (BlankView) findViewById(R.id.placeholderView);
        this.D0 = (PhotoViewContainer) findViewById(R.id.photoViewContainer);
        this.g1 = (ImageView) findViewById(R.id.ivBack);
        this.h1 = (ImageView) findViewById(R.id.ivHeart);
        this.i1 = (TextView) findViewById(R.id.tvTitle);
        this.j1 = (TextView) findViewById(R.id.tvHeartNum);
        this.D0.setOnDragChangeListener(this);
        this.K0 = (HackyViewPager) findViewById(R.id.pager);
        this.l1 = new g();
        this.K0.setAdapter(this.l1);
        this.K0.setOffscreenPageLimit(this.M0.size());
        this.K0.setCurrentItem(this.R0);
        this.K0.setVisibility(4);
        this.e1.setIndicatorsCount(this.M0.size());
        findViewById(R.id.llHeartContainer).setOnClickListener(this);
        this.g1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.I0.setOnClickListener(this);
        this.H0.setOnClickListener(this);
        this.J0.setOnClickListener(this);
        x();
        int intValue = this.N0.getFree_count() != null ? Integer.valueOf(this.N0.getFree_count()).intValue() : 5;
        if (this.N0.getIs_free_all() == 0 && this.R0 == intValue - 1) {
            setShowDialog(true);
            this.K0.setScanScroll(false);
        }
        this.K0.a(new a());
        if (!this.a1) {
            this.F0.setVisibility(8);
        }
        if (!this.Z0) {
            this.G0.setVisibility(8);
        } else {
            this.G0.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.lxj.xpopup.d.f fVar;
        if (view.getId() == R.id.llHeartContainer) {
            com.lxj.xpopup.d.f fVar2 = this.Q0;
            if (fVar2 != null) {
                fVar2.onLikeClick(this);
            }
        } else if (view.getId() != R.id.tvTitle) {
            if (view.getId() == R.id.ivBack) {
                c();
            } else if (view.getId() == R.id.llEarnVip && (fVar = this.Q0) != null) {
                fVar.a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void p() {
        super.p();
        this.T0 = null;
    }

    public void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.f1;
        if (imageLoadingView != null && imageLoadingView.getVisibility() == 0) {
            this.f1.setProgress(i);
        }
    }

    public void setPhotosInfoModel(PhotosInfoModel photosInfoModel) {
        this.N0 = photosInfoModel;
    }

    public PrivatePhotoPopupView setPlaceholderColor(int i) {
        this.W0 = i;
        return this;
    }

    public PrivatePhotoPopupView setPlaceholderRadius(int i) {
        this.Y0 = i;
        return this;
    }

    public PrivatePhotoPopupView setPlaceholderStrokeColor(int i) {
        this.X0 = i;
        return this;
    }

    public void setShowDialog(boolean z) {
        this.k1 = z;
    }

    public PrivatePhotoPopupView setSrcViewUpdateListener(h hVar) {
        this.P0 = hVar;
        return this;
    }

    public void setViewPagerIndex(int i) {
        this.K0.setCurrentItem(i);
    }

    public void u() {
        this.i1.setText(this.N0.getSource_title());
        TextView textView = this.j1;
        textView.setText(this.N0.getLike_count() + "");
        this.h1.setImageResource(this.N0.getIs_like() == 1 ? R.drawable.home_praise_icon : R.drawable.home_unpraise_icon);
    }

    public int v() {
        return this.f1.getVisibility();
    }

    protected void w() {
        XPermission.a(getContext(), PermissionConstants.i).a(new f()).e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        int color = ((ColorDrawable) this.D0.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new c(color, i));
        ofFloat.setDuration(com.lxj.xpopup.b.a()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void c() {
        if (this.s0 == PopupStatus.Show) {
            this.s0 = PopupStatus.Dismissing;
            if (this.T0 != null) {
                HackyViewPager hackyViewPager = this.K0;
                PhotoView photoView = (PhotoView) hackyViewPager.getChildAt(hackyViewPager.getCurrentItem());
                if (photoView != null) {
                    Matrix matrix = new Matrix();
                    photoView.b(matrix);
                    this.U0.d(matrix);
                }
            }
            g();
            com.lxj.xpopup.d.f fVar = this.Q0;
            if (fVar != null) {
                fVar.onDisMiss();
            }
        }
    }

    public void d(boolean z) {
        this.K0.setScanScroll(z);
        this.N0.setIs_free_all(z ? 1 : 0);
    }

    public void a(int i) {
        this.N0.setIs_like(i);
        PhotosInfoModel photosInfoModel = this.N0;
        int like_count = photosInfoModel.getLike_count();
        photosInfoModel.setLike_count(i == 1 ? like_count + 1 : like_count - 1);
        TextView textView = this.j1;
        textView.setText(this.N0.getLike_count() + "");
        this.h1.setImageResource(i == 1 ? R.drawable.home_praise_icon : R.drawable.home_unpraise_icon);
    }

    /* loaded from: classes2.dex */
    public class g extends androidx.viewpager.widget.a {

        /* loaded from: classes2.dex */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }

        public g() {
        }

        @Override // androidx.viewpager.widget.a
        public int a() {
            if (PrivatePhotoPopupView.this.N0.getIs_free_all() == 0) {
                Log.d("PhotoViewAdapter", "photosInfoModel.getFree_count() = " + PrivatePhotoPopupView.this.N0.getFree_count());
                if (PrivatePhotoPopupView.this.N0.getFree_count() != null) {
                    return Integer.valueOf(PrivatePhotoPopupView.this.N0.getFree_count()).intValue();
                }
                return 5;
            } else if (PrivatePhotoPopupView.this.N0.getIs_free_all() == 1) {
                return PrivatePhotoPopupView.this.M0.size();
            } else {
                PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
                return privatePhotoPopupView.b1 ? m.i : privatePhotoPopupView.M0.size();
            }
        }

        @Override // androidx.viewpager.widget.a
        public boolean a(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        @Override // androidx.viewpager.widget.a
        @NonNull
        public Object a(@NonNull ViewGroup viewGroup, int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            PrivatePhotoPopupView privatePhotoPopupView = PrivatePhotoPopupView.this;
            k kVar = privatePhotoPopupView.O0;
            if (kVar != null) {
                int i2 = privatePhotoPopupView.R0;
                List<String> list = privatePhotoPopupView.M0;
                kVar.a(i2, i, list.get(privatePhotoPopupView.b1 ? i % list.size() : i), photoView);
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

    public PrivatePhotoPopupView a(PhotosInfoModel photosInfoModel) {
        this.N0 = photosInfoModel;
        this.M0 = photosInfoModel.getImages();
        return this;
    }

    public PrivatePhotoPopupView a(com.lxj.xpopup.d.f fVar) {
        this.Q0 = fVar;
        return this;
    }

    public PrivatePhotoPopupView a(k kVar) {
        this.O0 = kVar;
        return this;
    }

    public PrivatePhotoPopupView a(ImageView imageView, int i) {
        this.T0 = imageView;
        this.R0 = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            this.T0.getLocationInWindow(iArr);
            this.S0 = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    public PrivatePhotoPopupView h(boolean z) {
        this.Z0 = z;
        return this;
    }

    public void a(ImageView imageView) {
        a(imageView, this.R0);
        x();
    }

    @Override // com.lxj.xpopup.d.d
    public void a() {
        c();
    }

    @Override // com.lxj.xpopup.d.d
    public void a(int i, float f2, float f3) {
        Log.d("onDragChange", "onDragChange dy = " + i);
        float f4 = 1.0f - f3;
        this.F0.setAlpha(f4);
        this.H0.setAlpha(f4);
        this.I0.setAlpha(f4);
        View view = this.c1;
        if (view != null) {
            view.setAlpha(f4);
        }
        if (this.Z0) {
            this.G0.setAlpha(f4);
        }
        this.D0.setBackgroundColor(((Integer) this.L0.evaluate(f3 * 0.8f, Integer.valueOf(this.d1), 0)).intValue());
    }

    @Override // com.lxj.xpopup.d.d
    public void a(boolean z) {
        if (this.k1) {
            if (z) {
                this.K0.setScanScroll(true);
                this.K0.setCurrentItem(this.R0 - 1);
                this.k1 = false;
            } else if (this.N0.getIs_free_all() == 0 && this.Q0 != null && this.k1 && this.R0 == Integer.valueOf(this.N0.getFree_count()).intValue() - 1) {
                this.Q0.b(this);
                this.k1 = false;
            }
        }
    }

    public PrivatePhotoPopupView g(boolean z) {
        this.V0 = z;
        return this;
    }
}
