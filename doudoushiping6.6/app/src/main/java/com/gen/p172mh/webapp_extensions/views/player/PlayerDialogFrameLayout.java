package com.gen.p172mh.webapp_extensions.views.player;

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

/* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout */
/* loaded from: classes4.dex */
public class PlayerDialogFrameLayout extends FrameLayout {

    /* renamed from: a */
    int f16212a;

    /* renamed from: b */
    public boolean f16213b;

    /* renamed from: c */
    private int f16214c;

    /* renamed from: d */
    private AbstractView$OnClickListenerC5614a f16215d;

    /* renamed from: e */
    private View f16216e;

    /* renamed from: f */
    private TextView f16217f;

    /* renamed from: g */
    private View f16218g;

    /* renamed from: h */
    private LinearLayout f16219h;

    /* renamed from: i */
    private View f16220i;

    /* renamed from: j */
    private LinearLayout f16221j;

    /* renamed from: k */
    private boolean f16222k;

    /* renamed from: l */
    private int f16223l;

    /* renamed from: m */
    private AbstractC5582a f16224m;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5582a {
        /* renamed from: a */
        void mo51845a();

        /* renamed from: a */
        void mo51844a(int i);

        /* renamed from: b */
        void mo51843b(int i);
    }

    /* renamed from: i */
    private void m51863i() {
    }

    public PlayerDialogFrameLayout(@AbstractC0208af Context context) {
        this(context, null);
    }

    public PlayerDialogFrameLayout(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16214c = 300;
        this.f16223l = 0;
        this.f16212a = -1;
        this.f16216e = LayoutInflater.from(context).inflate(C5201R.C5205layout.web_sdk_view_player_dialog_container, (ViewGroup) null);
        addView(this.f16216e);
        m51864h();
    }

    /* renamed from: h */
    private void m51864h() {
        this.f16217f = (TextView) this.f16216e.findViewById(C5201R.C5204id.tv_player_dialog_title);
        this.f16218g = this.f16216e.findViewById(C5201R.C5204id.view_player_dialog_title_line);
        this.f16219h = (LinearLayout) this.f16216e.findViewById(C5201R.C5204id.ll_player_dialog_half_container);
        this.f16220i = this.f16216e.findViewById(C5201R.C5204id.view_player_dialog_half_left);
        this.f16221j = (LinearLayout) this.f16216e.findViewById(C5201R.C5204id.view_player_dialog_half_right);
    }

    /* renamed from: a */
    public PlayerDialogFrameLayout m51877a(AbstractView$OnClickListenerC5614a aVar) {
        if (aVar == null) {
            return this;
        }
        if (this.f16222k) {
            this.f16215d.m51838e();
            this.f16219h.removeAllViewsInLayout();
        }
        m51873b(aVar);
        this.f16223l = 0;
        return this;
    }

    /* renamed from: b */
    private PlayerDialogFrameLayout m51873b(AbstractView$OnClickListenerC5614a aVar) {
        if (aVar == null) {
            return this;
        }
        this.f16215d = aVar;
        m51880a();
        m51869c(false);
        m51875b();
        this.f16219h.addView(this.f16215d.m51842a());
        this.f16222k = false;
        return this;
    }

    /* renamed from: a */
    public PlayerDialogFrameLayout m51880a() {
        this.f16219h.setGravity(17);
        return this;
    }

    /* renamed from: b */
    public PlayerDialogFrameLayout m51875b() {
        this.f16220i.setVisibility(0);
        m51863i();
        return this;
    }

    /* renamed from: c */
    public void m51871c() {
        this.f16222k = true;
        setVisibility(0);
        m51868d();
    }

    /* renamed from: d */
    public void m51868d() {
        this.f16221j.startAnimation(C5448a.m52112f(this.f16214c));
    }

    /* renamed from: e */
    public TranslateAnimation m51867e() {
        return C5448a.m52113e(this.f16214c);
    }

    /* renamed from: a */
    public void m51876a(boolean z) {
        this.f16222k = false;
        AbstractView$OnClickListenerC5614a aVar = this.f16215d;
        if (aVar != null) {
            if (z) {
                TranslateAnimation e = m51867e();
                e.setAnimationListener(new Animation.AnimationListener() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        PlayerDialogFrameLayout.this.setVisibility(8);
                        PlayerDialogFrameLayout.this.f16215d.m51838e();
                        PlayerDialogFrameLayout.this.f16219h.removeAllViewsInLayout();
                        if (PlayerDialogFrameLayout.this.f16224m != null) {
                            PlayerDialogFrameLayout.this.f16224m.mo51844a(PlayerDialogFrameLayout.this.f16212a);
                        }
                    }
                });
                this.f16221j.startAnimation(e);
            } else {
                aVar.m51838e();
                this.f16219h.removeAllViewsInLayout();
            }
            this.f16223l = 0;
        }
    }

    /* renamed from: f */
    public void m51866f() {
        m51876a(true);
        this.f16212a = -1;
    }

    /* renamed from: a */
    public void m51879a(int i) {
        m51876a(true);
        this.f16212a = i;
    }

    /* renamed from: g */
    public boolean m51865g() {
        return this.f16222k;
    }

    /* renamed from: b */
    public PlayerDialogFrameLayout m51872b(boolean z) {
        if (!z) {
            return this;
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.player.PlayerDialogFrameLayout.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    PlayerDialogFrameLayout.this.m51866f();
                    if (PlayerDialogFrameLayout.this.f16224m != null) {
                        PlayerDialogFrameLayout.this.f16224m.mo51845a();
                    }
                }
                return true;
            }
        });
        return this;
    }

    public AbstractView$OnClickListenerC5614a getContentView() {
        return this.f16215d;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        AbstractC5582a aVar = this.f16224m;
        if (aVar != null) {
            aVar.mo51843b(i);
        }
    }

    /* renamed from: c */
    public PlayerDialogFrameLayout m51869c(boolean z) {
        this.f16213b = z;
        return this;
    }

    public int getDialogType() {
        return this.f16223l;
    }

    public void setCallback(AbstractC5582a aVar) {
        this.f16224m = aVar;
    }
}
