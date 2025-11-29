package p067e.p304t.p305a.p316h.p328f.p352k.p385q;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.slzhibo.library.R$id;
import com.slzhibo.library.p018ui.view.widget.guideview.Configuration;
import com.slzhibo.library.p018ui.view.widget.guideview.GuideBuilder;
import com.slzhibo.library.p018ui.view.widget.guideview.MaskView;

/* renamed from: e.t.a.h.f.k.q.e */
/* loaded from: classes2.dex */
public class Guide implements View.OnKeyListener, View.OnTouchListener {

    /* renamed from: b */
    public Configuration f19616b;

    /* renamed from: c */
    public MaskView f19617c;

    /* renamed from: d */
    public Component[] f19618d;

    /* renamed from: e */
    public GuideBuilder.AbstractC2898b f19619e;

    /* renamed from: f */
    public GuideBuilder.AbstractC2897a f19620f;

    /* renamed from: g */
    public float f19621g = -1.0f;

    /* compiled from: Guide.java */
    /* renamed from: e.t.a.h.f.k.q.e$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class animationAnimation$AnimationListenerC5892a implements Animation.AnimationListener {
        public animationAnimation$AnimationListenerC5892a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (Guide.this.f19619e != null) {
                Guide.this.f19619e.onShown();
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
    /* renamed from: e.t.a.h.f.k.q.e$b  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class animationAnimation$AnimationListenerC5893b implements Animation.AnimationListener {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f19623b;

        public animationAnimation$AnimationListenerC5893b(ViewGroup viewGroup) {
            this.f19623b = viewGroup;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f19623b.removeView(Guide.this.f19617c);
            if (Guide.this.f19619e != null) {
                Guide.this.f19619e.onDismiss();
            }
            Guide.this.m2131c();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        Configuration configuration;
        if (i != 4 || keyEvent.getAction() != 1 || (configuration = this.f19616b) == null || !configuration.f8643p) {
            return false;
        }
        m2134b();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        GuideBuilder.AbstractC2897a aVar;
        if (motionEvent.getAction() == 0) {
            this.f19621g = motionEvent.getY();
        } else if (motionEvent.getAction() == 1) {
            if (this.f19621g - motionEvent.getY() > DimenUtil.m2142a(view.getContext(), 30.0f)) {
                GuideBuilder.AbstractC2897a aVar2 = this.f19620f;
                if (aVar2 != null) {
                    aVar2.m13904a(GuideBuilder.SlideState.UP);
                }
            } else if (motionEvent.getY() - this.f19621g > DimenUtil.m2142a(view.getContext(), 30.0f) && (aVar = this.f19620f) != null) {
                aVar.m13904a(GuideBuilder.SlideState.DOWN);
            }
            Configuration configuration = this.f19616b;
            if (configuration != null && configuration.f8643p) {
                m2134b();
            }
        }
        return true;
    }

    public void setCallback(GuideBuilder.AbstractC2898b bVar) {
        this.f19619e = bVar;
    }

    public void setOnSlideListener(GuideBuilder.AbstractC2897a aVar) {
        this.f19620f = aVar;
    }

    /* renamed from: a */
    public void m2137a(Configuration configuration) {
        this.f19616b = configuration;
    }

    /* renamed from: b */
    public void m2133b(Activity activity, ViewGroup viewGroup) {
        this.f19617c = m2139a(activity, viewGroup);
        this.f19617c.findViewById(R$id.fq_guide_confirm).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.k.q.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Guide.this.m2138a(view);
            }
        });
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        if (this.f19617c.getParent() == null && this.f19616b.f8629b != null) {
            viewGroup.addView(this.f19617c);
            int i = this.f19616b.f8645r;
            if (i != -1) {
                Animation loadAnimation = AnimationUtils.loadAnimation(activity, i);
                loadAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5892a());
                this.f19617c.startAnimation(loadAnimation);
                return;
            }
            GuideBuilder.AbstractC2898b bVar = this.f19619e;
            if (bVar != null) {
                bVar.onShown();
            }
        }
    }

    /* renamed from: c */
    public final void m2131c() {
        this.f19616b = null;
        this.f19618d = null;
        this.f19619e = null;
        this.f19620f = null;
        this.f19617c.removeAllViews();
        this.f19617c = null;
    }

    /* renamed from: a */
    public void m2135a(Component[] cVarArr) {
        this.f19618d = cVarArr;
    }

    /* renamed from: a */
    public void m2140a(Activity activity) {
        m2133b(activity, null);
    }

    /* renamed from: a */
    public /* synthetic */ void m2138a(View view) {
        m2134b();
    }

    /* renamed from: a */
    public void m2141a() {
        ViewGroup viewGroup;
        MaskView maskView = this.f19617c;
        if (maskView != null && (viewGroup = (ViewGroup) maskView.getParent()) != null) {
            viewGroup.removeView(this.f19617c);
            m2131c();
        }
    }

    /* renamed from: a */
    public final MaskView m2139a(Activity activity, ViewGroup viewGroup) {
        int i;
        int i2;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        MaskView maskView = new MaskView(activity);
        maskView.setFullingColor(activity.getResources().getColor(this.f19616b.f8642o));
        maskView.setFullingAlpha(this.f19616b.f8637j);
        maskView.setHighTargetCorner(this.f19616b.f8640m);
        maskView.setPadding(this.f19616b.f8631d);
        maskView.setPaddingLeft(this.f19616b.f8632e);
        maskView.setPaddingTop(this.f19616b.f8633f);
        maskView.setPaddingRight(this.f19616b.f8634g);
        maskView.setPaddingBottom(this.f19616b.f8635h);
        maskView.setHighTargetGraphStyle(this.f19616b.f8641n);
        maskView.setOverlayTarget(this.f19616b.f8644q);
        maskView.setOnKeyListener(this);
        if (viewGroup != null) {
            int[] iArr = new int[2];
            viewGroup.getLocationInWindow(iArr);
            i = iArr[0];
            i2 = iArr[1];
        } else {
            i = 0;
            i2 = 0;
        }
        Configuration configuration = this.f19616b;
        View view = configuration.f8629b;
        if (view != null) {
            maskView.setTargetRect(Common.m2148a(view, i, i2));
        } else {
            View findViewById = activity.findViewById(configuration.f8639l);
            if (findViewById != null) {
                maskView.setTargetRect(Common.m2148a(findViewById, i, i2));
            }
        }
        Bitmap bitmap = this.f19616b.f8630c;
        if (bitmap != null) {
            maskView.setBitmap(bitmap);
        }
        if (this.f19616b.f8636i) {
            maskView.setClickable(false);
        } else {
            maskView.setOnTouchListener(null);
        }
        for (Component cVar : this.f19618d) {
            maskView.addView(Common.m2149a(activity.getLayoutInflater(), cVar));
        }
        return maskView;
    }

    /* renamed from: b */
    public void m2134b() {
        ViewGroup viewGroup;
        MaskView maskView = this.f19617c;
        if (maskView != null && (viewGroup = (ViewGroup) maskView.getParent()) != null) {
            if (this.f19616b.f8646s != -1) {
                Animation loadAnimation = AnimationUtils.loadAnimation(this.f19617c.getContext(), this.f19616b.f8646s);
                loadAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5893b(viewGroup));
                this.f19617c.startAnimation(loadAnimation);
                return;
            }
            viewGroup.removeView(this.f19617c);
            GuideBuilder.AbstractC2898b bVar = this.f19619e;
            if (bVar != null) {
                bVar.onDismiss();
            }
            m2131c();
        }
    }
}
