package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.utils.C5448a;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout */
/* loaded from: classes4.dex */
public class CustomPlayerDialogFrameLayout extends FrameLayout {

    /* renamed from: a */
    boolean f16286a;

    /* renamed from: b */
    public boolean f16287b;

    /* renamed from: d */
    private AbstractView$OnClickListenerC5614a f16289d;

    /* renamed from: e */
    private View f16290e;

    /* renamed from: f */
    private TextView f16291f;

    /* renamed from: g */
    private View f16292g;

    /* renamed from: h */
    private LinearLayout f16293h;

    /* renamed from: i */
    private View f16294i;

    /* renamed from: j */
    private LinearLayout f16295j;

    /* renamed from: k */
    private boolean f16296k;

    /* renamed from: m */
    private AbstractC5619a f16298m;

    /* renamed from: c */
    private int f16288c = 500;

    /* renamed from: l */
    private int f16297l = 0;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5619a {
        /* renamed from: a */
        void mo51716a();
    }

    public CustomPlayerDialogFrameLayout(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16290e = LayoutInflater.from(context).inflate(C5201R.C5205layout.custom_view_base_player_dialog_container, (ViewGroup) null);
        addView(this.f16290e);
        m51820i();
    }

    /* renamed from: i */
    private void m51820i() {
        this.f16291f = (TextView) this.f16290e.findViewById(C5201R.C5204id.tv_player_dialog_title);
        this.f16292g = this.f16290e.findViewById(C5201R.C5204id.view_player_dialog_title_line);
        this.f16293h = (LinearLayout) this.f16290e.findViewById(C5201R.C5204id.ll_player_dialog_half_container);
        this.f16294i = this.f16290e.findViewById(C5201R.C5204id.view_player_dialog_half_left);
        this.f16295j = (LinearLayout) this.f16290e.findViewById(C5201R.C5204id.view_player_dialog_half_right);
    }

    /* renamed from: j */
    private void m51819j() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f16295j.getLayoutParams();
        layoutParams.width = (int) C5450c.m52105a(getContext(), this.f16286a ? 214.0f : 120.0f);
        this.f16295j.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public CustomPlayerDialogFrameLayout m51836a(AbstractView$OnClickListenerC5614a aVar) {
        if (aVar == null) {
            return this;
        }
        if (this.f16296k) {
            this.f16289d.m51838e();
            this.f16293h.removeAllViewsInLayout();
        }
        m51832b(aVar);
        this.f16297l = 0;
        return this;
    }

    /* renamed from: b */
    private CustomPlayerDialogFrameLayout m51832b(AbstractView$OnClickListenerC5614a aVar) {
        if (aVar == null) {
            return this;
        }
        this.f16289d = aVar;
        m51833b();
        m51825d(false);
        m51829c();
        this.f16293h.addView(this.f16289d.m51842a());
        this.f16296k = false;
        return this;
    }

    public AbstractView$OnClickListenerC5614a getContentView() {
        return this.f16289d;
    }

    /* renamed from: a */
    public CustomPlayerDialogFrameLayout m51837a() {
        this.f16291f.setVisibility(8);
        this.f16292g.setVisibility(8);
        return this;
    }

    /* renamed from: b */
    public CustomPlayerDialogFrameLayout m51833b() {
        this.f16293h.setGravity(17);
        return this;
    }

    /* renamed from: c */
    public CustomPlayerDialogFrameLayout m51829c() {
        this.f16294i.setVisibility(0);
        m51819j();
        return this;
    }

    /* renamed from: d */
    public void m51826d() {
        this.f16296k = true;
        setVisibility(0);
        m51824e();
    }

    /* renamed from: e */
    public void m51824e() {
        setAnimation(C5448a.m52118a(this.f16288c));
    }

    /* renamed from: f */
    public TranslateAnimation m51823f() {
        return C5448a.m52116b(this.f16288c);
    }

    /* renamed from: a */
    public void m51834a(boolean z) {
        this.f16296k = false;
        if (this.f16289d != null) {
            setVisibility(8);
            if (z) {
                TranslateAnimation f = m51823f();
                f.setAnimationListener(new Animation.AnimationListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        CustomPlayerDialogFrameLayout.this.f16289d.m51838e();
                        CustomPlayerDialogFrameLayout.this.f16293h.removeAllViewsInLayout();
                    }
                });
                setAnimation(f);
            } else {
                this.f16289d.m51838e();
                this.f16293h.removeAllViewsInLayout();
            }
            this.f16297l = 0;
        }
    }

    /* renamed from: g */
    public void m51822g() {
        m51834a(true);
    }

    /* renamed from: h */
    public boolean m51821h() {
        return this.f16296k;
    }

    /* renamed from: b */
    public CustomPlayerDialogFrameLayout m51830b(boolean z) {
        if (!z) {
            return this;
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    CustomPlayerDialogFrameLayout.this.m51822g();
                    if (CustomPlayerDialogFrameLayout.this.f16298m != null) {
                        CustomPlayerDialogFrameLayout.this.f16298m.mo51716a();
                    }
                }
                return true;
            }
        });
        return this;
    }

    /* renamed from: c */
    public void m51827c(boolean z) {
        this.f16286a = z;
        if (!this.f16287b) {
            m51834a(false);
            return;
        }
        AbstractView$OnClickListenerC5614a aVar = this.f16289d;
        if (aVar != null) {
            aVar.m51839a(z);
        }
    }

    /* renamed from: d */
    public CustomPlayerDialogFrameLayout m51825d(boolean z) {
        this.f16287b = z;
        return this;
    }

    public int getDialogType() {
        return this.f16297l;
    }

    public void setCallback(AbstractC5619a aVar) {
        this.f16298m = aVar;
    }
}
