package p067e.slzhibo.library.ui.view.widget.pickView.view;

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
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$style;
import p067e.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnDismissListener;
import p067e.slzhibo.library.ui.view.widget.pickView.utils.PickerViewAnimateUtil;

/* renamed from: e.t.a.h.f.k.x.h.a */
/* loaded from: classes2.dex */
public class BasePickerView {

    /* renamed from: b */
    public Context f19833b;

    /* renamed from: c */
    public ViewGroup f19834c;

    /* renamed from: d */
    public ViewGroup f19835d;

    /* renamed from: e */
    public ViewGroup f19836e;

    /* renamed from: f */
    public PickerOptions f19837f;

    /* renamed from: g */
    public OnDismissListener f19838g;

    /* renamed from: h */
    public boolean f19839h;

    /* renamed from: i */
    public Animation f19840i;

    /* renamed from: j */
    public Animation f19841j;

    /* renamed from: k */
    public boolean f19842k;

    /* renamed from: m */
    public Dialog f19844m;

    /* renamed from: n */
    public View f19845n;

    /* renamed from: l */
    public int f19843l = 80;

    /* renamed from: o */
    public boolean f19846o = true;

    /* renamed from: p */
    public View.OnKeyListener f19847p = new View$OnKeyListenerC5923d();

    /* renamed from: q */
    public final View.OnTouchListener f19848q = new View$OnTouchListenerC5924e();

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5920a implements View.OnClickListener {
        public View$OnClickListenerC5920a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePickerView.this.m1917b();
        }
    }

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$b  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class animationAnimation$AnimationListenerC5921b implements Animation.AnimationListener {
        public animationAnimation$AnimationListenerC5921b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            BasePickerView.this.m1912d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$c */
    /* loaded from: classes2.dex */
    public class RunnableC5922c implements Runnable {
        public RunnableC5922c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePickerView aVar = BasePickerView.this;
            aVar.f19837f.f19764O.removeView(aVar.f19835d);
            BasePickerView.this.f19842k = false;
            BasePickerView.this.f19839h = false;
            if (BasePickerView.this.f19838g != null) {
                BasePickerView.this.f19838g.m1941a(BasePickerView.this);
            }
        }
    }

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$d */
    /* loaded from: classes2.dex */
    public class View$OnKeyListenerC5923d implements View.OnKeyListener {
        public View$OnKeyListenerC5923d() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0 || !BasePickerView.this.m1905l()) {
                return false;
            }
            BasePickerView.this.m1917b();
            return true;
        }
    }

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$e */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5924e implements View.OnTouchListener {
        public View$OnTouchListenerC5924e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BasePickerView.this.m1917b();
            return false;
        }
    }

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$f */
    /* loaded from: classes2.dex */
    public class DialogInterface$OnDismissListenerC5925f implements DialogInterface.OnDismissListener {
        public DialogInterface$OnDismissListenerC5925f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (BasePickerView.this.f19838g != null) {
                BasePickerView.this.f19838g.m1941a(BasePickerView.this);
            }
        }
    }

    public BasePickerView(Context context) {
        this.f19833b = context;
    }

    /* renamed from: c */
    public final void m1913c() {
        Dialog dialog = this.f19844m;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: d */
    public void m1912d() {
        this.f19837f.f19764O.post(new RunnableC5922c());
    }

    /* renamed from: e */
    public ViewGroup m1911e() {
        return this.f19834c;
    }

    /* renamed from: f */
    public final Animation m1910f() {
        return AnimationUtils.loadAnimation(this.f19833b, PickerViewAnimateUtil.m1924a(this.f19843l, true));
    }

    /* renamed from: g */
    public final Animation m1909g() {
        return AnimationUtils.loadAnimation(this.f19833b, PickerViewAnimateUtil.m1924a(this.f19843l, false));
    }

    /* renamed from: h */
    public void m1908h() {
        this.f19841j = m1910f();
        this.f19840i = m1909g();
    }

    /* renamed from: i */
    public void m1907i() {
    }

    /* renamed from: j */
    public void m1906j() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater from = LayoutInflater.from(this.f19833b);
        if (mo1892k()) {
            this.f19836e = (ViewGroup) from.inflate(R$layout.fq_layout_basepickerview, (ViewGroup) null, false);
            this.f19836e.setBackgroundColor(0);
            this.f19834c = (ViewGroup) this.f19836e.findViewById(R$id.content_container);
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            this.f19834c.setLayoutParams(layoutParams);
            m1923a();
            this.f19836e.setOnClickListener(new View$OnClickListenerC5920a());
        } else {
            PickerOptions aVar = this.f19837f;
            if (aVar.f19764O == null) {
                aVar.f19764O = (ViewGroup) ((Activity) this.f19833b).getWindow().getDecorView();
            }
            this.f19835d = (ViewGroup) from.inflate(R$layout.fq_layout_basepickerview, this.f19837f.f19764O, false);
            this.f19835d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i = this.f19837f.f19787f0;
            if (i != -1) {
                this.f19835d.setBackgroundColor(i);
            }
            this.f19834c = (ViewGroup) this.f19835d.findViewById(R$id.content_container);
            this.f19834c.setLayoutParams(layoutParams);
        }
        m1918a(true);
    }

    /* renamed from: k */
    public boolean mo1892k() {
        throw null;
    }

    /* renamed from: l */
    public boolean m1905l() {
        if (mo1892k()) {
            return false;
        }
        return this.f19835d.getParent() != null || this.f19842k;
    }

    /* renamed from: m */
    public void m1904m() {
        Dialog dialog = this.f19844m;
        if (dialog != null) {
            dialog.setCancelable(this.f19837f.f19793i0);
        }
    }

    /* renamed from: n */
    public void m1903n() {
        if (mo1892k()) {
            m1902o();
        } else if (!m1905l()) {
            this.f19842k = true;
            m1921a(this.f19835d);
            this.f19835d.requestFocus();
        }
    }

    /* renamed from: o */
    public final void m1902o() {
        Dialog dialog = this.f19844m;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* renamed from: a */
    public final void m1921a(View view) {
        this.f19837f.f19764O.addView(view);
        if (this.f19846o) {
            this.f19834c.startAnimation(this.f19841j);
        }
    }

    /* renamed from: b */
    public void m1917b() {
        if (mo1892k()) {
            m1913c();
        } else if (!this.f19839h) {
            if (this.f19846o) {
                this.f19840i.setAnimationListener(new animationAnimation$AnimationListenerC5921b());
                this.f19834c.startAnimation(this.f19840i);
            } else {
                m1912d();
            }
            this.f19839h = true;
        }
    }

    /* renamed from: a */
    public void m1918a(boolean z) {
        ViewGroup viewGroup;
        if (mo1892k()) {
            viewGroup = this.f19836e;
        } else {
            viewGroup = this.f19835d;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.f19847p);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    /* renamed from: b */
    public BasePickerView m1914b(boolean z) {
        ViewGroup viewGroup = this.f19835d;
        if (viewGroup != null) {
            View findViewById = viewGroup.findViewById(R$id.outmost_container);
            if (z) {
                findViewById.setOnTouchListener(this.f19848q);
            } else {
                findViewById.setOnTouchListener(null);
            }
        }
        return this;
    }

    /* renamed from: a */
    public View m1922a(int i) {
        return this.f19834c.findViewById(i);
    }

    /* renamed from: a */
    public void m1923a() {
        if (this.f19836e != null) {
            this.f19844m = new Dialog(this.f19833b, R$style.fq_custom_dialog2);
            this.f19844m.setCancelable(this.f19837f.f19793i0);
            this.f19844m.setContentView(this.f19836e);
            Window window = this.f19844m.getWindow();
            if (window != null) {
                window.setWindowAnimations(R$style.fq_picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f19844m.setOnDismissListener(new DialogInterface$OnDismissListenerC5925f());
        }
    }
}
