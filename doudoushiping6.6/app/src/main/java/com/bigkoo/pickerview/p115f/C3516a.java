package com.bigkoo.pickerview.p115f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.bigkoo.pickerview.C3495R;
import com.bigkoo.pickerview.p112c.C3505a;
import com.bigkoo.pickerview.p113d.AbstractC3508c;
import com.bigkoo.pickerview.p114e.C3515c;

/* renamed from: com.bigkoo.pickerview.f.a */
/* loaded from: classes2.dex */
public class C3516a {

    /* renamed from: a */
    protected ViewGroup f10505a;

    /* renamed from: b */
    protected C3505a f10506b;

    /* renamed from: d */
    protected View f10508d;

    /* renamed from: e */
    private Context f10509e;

    /* renamed from: f */
    private ViewGroup f10510f;

    /* renamed from: g */
    private ViewGroup f10511g;

    /* renamed from: h */
    private AbstractC3508c f10512h;

    /* renamed from: i */
    private boolean f10513i;

    /* renamed from: j */
    private Animation f10514j;

    /* renamed from: k */
    private Animation f10515k;

    /* renamed from: l */
    private boolean f10516l;

    /* renamed from: m */
    private Dialog f10517m;

    /* renamed from: c */
    protected int f10507c = 80;

    /* renamed from: n */
    private boolean f10518n = true;

    /* renamed from: o */
    private View.OnKeyListener f10519o = new View.OnKeyListener() { // from class: com.bigkoo.pickerview.f.a.4
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0 || !C3516a.this.m60194e()) {
                return false;
            }
            C3516a.this.m60193f();
            return true;
        }
    };

    /* renamed from: p */
    private final View.OnTouchListener f10520p = new View.OnTouchListener() { // from class: com.bigkoo.pickerview.f.a.5
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            C3516a.this.m60193f();
            return false;
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m60197c() {
    }

    /* renamed from: l */
    public boolean mo60166l() {
        return false;
    }

    public C3516a(Context context) {
        this.f10509e = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m60210a() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater from = LayoutInflater.from(this.f10509e);
        if (mo60166l()) {
            this.f10511g = (ViewGroup) from.inflate(C3495R.C3499layout.layout_basepickerview, (ViewGroup) null, false);
            this.f10511g.setBackgroundColor(0);
            this.f10505a = (ViewGroup) this.f10511g.findViewById(C3495R.C3498id.content_container);
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            this.f10505a.setLayoutParams(layoutParams);
            m60190i();
            this.f10511g.setOnClickListener(new View.OnClickListener() { // from class: com.bigkoo.pickerview.f.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C3516a.this.m60193f();
                }
            });
        } else {
            if (this.f10506b.f10442Q == null) {
                this.f10506b.f10442Q = (ViewGroup) ((Activity) this.f10509e).getWindow().getDecorView();
            }
            this.f10510f = (ViewGroup) from.inflate(C3495R.C3499layout.layout_basepickerview, this.f10506b.f10442Q, false);
            this.f10510f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (this.f10506b.f10459ah != -1) {
                this.f10510f.setBackgroundColor(this.f10506b.f10459ah);
            }
            this.f10505a = (ViewGroup) this.f10510f.findViewById(C3495R.C3498id.content_container);
            this.f10505a.setLayoutParams(layoutParams);
        }
        m60198b(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m60202b() {
        this.f10515k = m60187m();
        this.f10514j = m60186n();
    }

    /* renamed from: a */
    public void m60207a(View view, boolean z) {
        this.f10508d = view;
        this.f10518n = z;
        m60195d();
    }

    /* renamed from: a */
    public void m60203a(boolean z) {
        m60207a((View) null, z);
    }

    /* renamed from: a */
    public void m60208a(View view) {
        this.f10508d = view;
        m60195d();
    }

    /* renamed from: d */
    public void m60195d() {
        if (mo60166l()) {
            m60185o();
        } else if (!m60194e()) {
            this.f10516l = true;
            m60201b(this.f10510f);
            this.f10510f.requestFocus();
        }
    }

    /* renamed from: b */
    private void m60201b(View view) {
        this.f10506b.f10442Q.addView(view);
        if (this.f10518n) {
            this.f10505a.startAnimation(this.f10515k);
        }
    }

    /* renamed from: e */
    public boolean m60194e() {
        if (mo60166l()) {
            return false;
        }
        return this.f10510f.getParent() != null || this.f10516l;
    }

    /* renamed from: f */
    public void m60193f() {
        if (mo60166l()) {
            m60184p();
        } else if (!this.f10513i) {
            if (this.f10518n) {
                this.f10514j.setAnimationListener(new Animation.AnimationListener() { // from class: com.bigkoo.pickerview.f.a.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        C3516a.this.m60192g();
                    }
                });
                this.f10505a.startAnimation(this.f10514j);
            } else {
                m60192g();
            }
            this.f10513i = true;
        }
    }

    /* renamed from: g */
    public void m60192g() {
        this.f10506b.f10442Q.post(new Runnable() { // from class: com.bigkoo.pickerview.f.a.3
            @Override // java.lang.Runnable
            public void run() {
                C3516a.this.f10506b.f10442Q.removeView(C3516a.this.f10510f);
                C3516a.this.f10516l = false;
                C3516a.this.f10513i = false;
                if (C3516a.this.f10512h != null) {
                    C3516a.this.f10512h.m60239a(C3516a.this);
                }
            }
        });
    }

    /* renamed from: m */
    private Animation m60187m() {
        return AnimationUtils.loadAnimation(this.f10509e, C3515c.m60211a(this.f10507c, true));
    }

    /* renamed from: n */
    private Animation m60186n() {
        return AnimationUtils.loadAnimation(this.f10509e, C3515c.m60211a(this.f10507c, false));
    }

    /* renamed from: a */
    public C3516a m60206a(AbstractC3508c cVar) {
        this.f10512h = cVar;
        return this;
    }

    /* renamed from: b */
    public void m60198b(boolean z) {
        ViewGroup viewGroup;
        if (mo60166l()) {
            viewGroup = this.f10511g;
        } else {
            viewGroup = this.f10510f;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.f10519o);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public C3516a m60196c(boolean z) {
        ViewGroup viewGroup = this.f10510f;
        if (viewGroup != null) {
            View findViewById = viewGroup.findViewById(C3495R.C3498id.outmost_container);
            if (z) {
                findViewById.setOnTouchListener(this.f10520p);
            } else {
                findViewById.setOnTouchListener(null);
            }
        }
        return this;
    }

    /* renamed from: h */
    public void m60191h() {
        Dialog dialog = this.f10517m;
        if (dialog != null) {
            dialog.setCancelable(this.f10506b.f10462ak);
        }
    }

    /* renamed from: a */
    public View m60209a(int i) {
        return this.f10505a.findViewById(i);
    }

    /* renamed from: i */
    public void m60190i() {
        if (this.f10511g != null) {
            this.f10517m = new Dialog(this.f10509e, C3495R.style.custom_dialog2);
            this.f10517m.setCancelable(this.f10506b.f10462ak);
            this.f10517m.setContentView(this.f10511g);
            Window window = this.f10517m.getWindow();
            if (window != null) {
                window.setWindowAnimations(C3495R.style.picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f10517m.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bigkoo.pickerview.f.a.6
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (C3516a.this.f10512h != null) {
                        C3516a.this.f10512h.m60239a(C3516a.this);
                    }
                }
            });
        }
    }

    /* renamed from: o */
    private void m60185o() {
        Dialog dialog = this.f10517m;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* renamed from: p */
    private void m60184p() {
        Dialog dialog = this.f10517m;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: j */
    public ViewGroup m60189j() {
        return this.f10505a;
    }

    /* renamed from: k */
    public Dialog m60188k() {
        return this.f10517m;
    }
}
