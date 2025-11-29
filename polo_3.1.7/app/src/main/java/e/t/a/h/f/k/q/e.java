package e.t.a.h.f.k.q;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.slzhibo.library.R$id;
import com.slzhibo.library.ui.view.widget.guideview.Configuration;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder;
import com.slzhibo.library.ui.view.widget.guideview.MaskView;

/* compiled from: Guide.java */
/* loaded from: classes2.dex */
public class e implements View.OnKeyListener, View.OnTouchListener {

    /* renamed from: b  reason: collision with root package name */
    public Configuration f13549b;

    /* renamed from: c  reason: collision with root package name */
    public MaskView f13550c;

    /* renamed from: d  reason: collision with root package name */
    public c[] f13551d;

    /* renamed from: e  reason: collision with root package name */
    public GuideBuilder.b f13552e;

    /* renamed from: f  reason: collision with root package name */
    public GuideBuilder.a f13553f;

    /* renamed from: g  reason: collision with root package name */
    public float f13554g = -1.0f;

    /* compiled from: Guide.java */
    /* loaded from: classes2.dex */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (e.this.f13552e != null) {
                e.this.f13552e.onShown();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: Guide.java */
    /* loaded from: classes2.dex */
    public class b implements Animation.AnimationListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f13556b;

        public b(ViewGroup viewGroup) {
            this.f13556b = viewGroup;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f13556b.removeView(e.this.f13550c);
            if (e.this.f13552e != null) {
                e.this.f13552e.onDismiss();
            }
            e.this.c();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i2, KeyEvent keyEvent) {
        Configuration configuration;
        if (i2 != 4 || keyEvent.getAction() != 1 || (configuration = this.f13549b) == null || !configuration.p) {
            return false;
        }
        b();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        GuideBuilder.a aVar;
        if (motionEvent.getAction() == 0) {
            this.f13554g = motionEvent.getY();
        } else if (motionEvent.getAction() == 1) {
            if (this.f13554g - motionEvent.getY() > d.a(view.getContext(), 30.0f)) {
                GuideBuilder.a aVar2 = this.f13553f;
                if (aVar2 != null) {
                    aVar2.a(GuideBuilder.SlideState.UP);
                }
            } else if (motionEvent.getY() - this.f13554g > d.a(view.getContext(), 30.0f) && (aVar = this.f13553f) != null) {
                aVar.a(GuideBuilder.SlideState.DOWN);
            }
            Configuration configuration = this.f13549b;
            if (configuration != null && configuration.p) {
                b();
            }
        }
        return true;
    }

    public void setCallback(GuideBuilder.b bVar) {
        this.f13552e = bVar;
    }

    public void setOnSlideListener(GuideBuilder.a aVar) {
        this.f13553f = aVar;
    }

    public void a(Configuration configuration) {
        this.f13549b = configuration;
    }

    public void b(Activity activity, ViewGroup viewGroup) {
        this.f13550c = a(activity, viewGroup);
        this.f13550c.findViewById(R$id.fq_guide_confirm).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.k.q.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.this.a(view);
            }
        });
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        if (this.f13550c.getParent() == null && this.f13549b.f5184b != null) {
            viewGroup.addView(this.f13550c);
            int i2 = this.f13549b.r;
            if (i2 != -1) {
                Animation loadAnimation = AnimationUtils.loadAnimation(activity, i2);
                loadAnimation.setAnimationListener(new a());
                this.f13550c.startAnimation(loadAnimation);
                return;
            }
            GuideBuilder.b bVar = this.f13552e;
            if (bVar != null) {
                bVar.onShown();
            }
        }
    }

    public final void c() {
        this.f13549b = null;
        this.f13551d = null;
        this.f13552e = null;
        this.f13553f = null;
        this.f13550c.removeAllViews();
        this.f13550c = null;
    }

    public void a(c[] cVarArr) {
        this.f13551d = cVarArr;
    }

    public void a(Activity activity) {
        b(activity, null);
    }

    public /* synthetic */ void a(View view) {
        b();
    }

    public void a() {
        ViewGroup viewGroup;
        MaskView maskView = this.f13550c;
        if (maskView != null && (viewGroup = (ViewGroup) maskView.getParent()) != null) {
            viewGroup.removeView(this.f13550c);
            c();
        }
    }

    public final MaskView a(Activity activity, ViewGroup viewGroup) {
        int i2;
        int i3;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        MaskView maskView = new MaskView(activity);
        maskView.setFullingColor(activity.getResources().getColor(this.f13549b.o));
        maskView.setFullingAlpha(this.f13549b.j);
        maskView.setHighTargetCorner(this.f13549b.m);
        maskView.setPadding(this.f13549b.f5186d);
        maskView.setPaddingLeft(this.f13549b.f5187e);
        maskView.setPaddingTop(this.f13549b.f5188f);
        maskView.setPaddingRight(this.f13549b.f5189g);
        maskView.setPaddingBottom(this.f13549b.f5190h);
        maskView.setHighTargetGraphStyle(this.f13549b.n);
        maskView.setOverlayTarget(this.f13549b.q);
        maskView.setOnKeyListener(this);
        if (viewGroup != null) {
            int[] iArr = new int[2];
            viewGroup.getLocationInWindow(iArr);
            i2 = iArr[0];
            i3 = iArr[1];
        } else {
            i2 = 0;
            i3 = 0;
        }
        Configuration configuration = this.f13549b;
        View view = configuration.f5184b;
        if (view != null) {
            maskView.setTargetRect(e.t.a.h.f.k.q.b.a(view, i2, i3));
        } else {
            View findViewById = activity.findViewById(configuration.l);
            if (findViewById != null) {
                maskView.setTargetRect(e.t.a.h.f.k.q.b.a(findViewById, i2, i3));
            }
        }
        Bitmap bitmap = this.f13549b.f5185c;
        if (bitmap != null) {
            maskView.setBitmap(bitmap);
        }
        if (this.f13549b.f5191i) {
            maskView.setClickable(false);
        } else {
            maskView.setOnTouchListener(null);
        }
        for (c cVar : this.f13551d) {
            maskView.addView(e.t.a.h.f.k.q.b.a(activity.getLayoutInflater(), cVar));
        }
        return maskView;
    }

    public void b() {
        ViewGroup viewGroup;
        MaskView maskView = this.f13550c;
        if (maskView != null && (viewGroup = (ViewGroup) maskView.getParent()) != null) {
            if (this.f13549b.s != -1) {
                Animation loadAnimation = AnimationUtils.loadAnimation(this.f13550c.getContext(), this.f13549b.s);
                loadAnimation.setAnimationListener(new b(viewGroup));
                this.f13550c.startAnimation(loadAnimation);
                return;
            }
            viewGroup.removeView(this.f13550c);
            GuideBuilder.b bVar = this.f13552e;
            if (bVar != null) {
                bVar.onDismiss();
            }
            c();
        }
    }
}
