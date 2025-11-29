package e.t.a.h.f.k.x.h;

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

/* compiled from: BasePickerView.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    public Context f13695b;

    /* renamed from: c  reason: collision with root package name */
    public ViewGroup f13696c;

    /* renamed from: d  reason: collision with root package name */
    public ViewGroup f13697d;

    /* renamed from: e  reason: collision with root package name */
    public ViewGroup f13698e;

    /* renamed from: f  reason: collision with root package name */
    public e.t.a.h.f.k.x.c.a f13699f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.x.d.d f13700g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13701h;

    /* renamed from: i  reason: collision with root package name */
    public Animation f13702i;
    public Animation j;
    public boolean k;
    public Dialog m;
    public View n;
    public int l = 80;
    public boolean o = true;
    public View.OnKeyListener p = new d();
    public final View.OnTouchListener q = new e();

    /* compiled from: BasePickerView.java */
    /* renamed from: e.t.a.h.f.k.x.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0156a implements View.OnClickListener {
        public View$OnClickListenerC0156a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.b();
        }
    }

    /* compiled from: BasePickerView.java */
    /* loaded from: classes2.dex */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            a.this.d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: BasePickerView.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.f13699f.O.removeView(aVar.f13697d);
            a.this.k = false;
            a.this.f13701h = false;
            if (a.this.f13700g != null) {
                a.this.f13700g.a(a.this);
            }
        }
    }

    /* compiled from: BasePickerView.java */
    /* loaded from: classes2.dex */
    public class d implements View.OnKeyListener {
        public d() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i2, KeyEvent keyEvent) {
            if (i2 != 4 || keyEvent.getAction() != 0 || !a.this.l()) {
                return false;
            }
            a.this.b();
            return true;
        }
    }

    /* compiled from: BasePickerView.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnTouchListener {
        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            a.this.b();
            return false;
        }
    }

    /* compiled from: BasePickerView.java */
    /* loaded from: classes2.dex */
    public class f implements DialogInterface.OnDismissListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (a.this.f13700g != null) {
                a.this.f13700g.a(a.this);
            }
        }
    }

    public a(Context context) {
        this.f13695b = context;
    }

    public final void c() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void d() {
        this.f13699f.O.post(new c());
    }

    public ViewGroup e() {
        return this.f13696c;
    }

    public final Animation f() {
        return AnimationUtils.loadAnimation(this.f13695b, e.t.a.h.f.k.x.g.c.a(this.l, true));
    }

    public final Animation g() {
        return AnimationUtils.loadAnimation(this.f13695b, e.t.a.h.f.k.x.g.c.a(this.l, false));
    }

    public void h() {
        this.j = f();
        this.f13702i = g();
    }

    public void i() {
    }

    public void j() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater from = LayoutInflater.from(this.f13695b);
        if (k()) {
            this.f13698e = (ViewGroup) from.inflate(R$layout.fq_layout_basepickerview, (ViewGroup) null, false);
            this.f13698e.setBackgroundColor(0);
            this.f13696c = (ViewGroup) this.f13698e.findViewById(R$id.content_container);
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            this.f13696c.setLayoutParams(layoutParams);
            a();
            this.f13698e.setOnClickListener(new View$OnClickListenerC0156a());
        } else {
            e.t.a.h.f.k.x.c.a aVar = this.f13699f;
            if (aVar.O == null) {
                aVar.O = (ViewGroup) ((Activity) this.f13695b).getWindow().getDecorView();
            }
            this.f13697d = (ViewGroup) from.inflate(R$layout.fq_layout_basepickerview, this.f13699f.O, false);
            this.f13697d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i2 = this.f13699f.f0;
            if (i2 != -1) {
                this.f13697d.setBackgroundColor(i2);
            }
            this.f13696c = (ViewGroup) this.f13697d.findViewById(R$id.content_container);
            this.f13696c.setLayoutParams(layoutParams);
        }
        a(true);
    }

    public boolean k() {
        throw null;
    }

    public boolean l() {
        if (k()) {
            return false;
        }
        return this.f13697d.getParent() != null || this.k;
    }

    public void m() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.setCancelable(this.f13699f.i0);
        }
    }

    public void n() {
        if (k()) {
            o();
        } else if (!l()) {
            this.k = true;
            a(this.f13697d);
            this.f13697d.requestFocus();
        }
    }

    public final void o() {
        Dialog dialog = this.m;
        if (dialog != null) {
            dialog.show();
        }
    }

    public final void a(View view) {
        this.f13699f.O.addView(view);
        if (this.o) {
            this.f13696c.startAnimation(this.j);
        }
    }

    public void b() {
        if (k()) {
            c();
        } else if (!this.f13701h) {
            if (this.o) {
                this.f13702i.setAnimationListener(new b());
                this.f13696c.startAnimation(this.f13702i);
            } else {
                d();
            }
            this.f13701h = true;
        }
    }

    public void a(boolean z) {
        ViewGroup viewGroup;
        if (k()) {
            viewGroup = this.f13698e;
        } else {
            viewGroup = this.f13697d;
        }
        viewGroup.setFocusable(z);
        viewGroup.setFocusableInTouchMode(z);
        if (z) {
            viewGroup.setOnKeyListener(this.p);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    public a b(boolean z) {
        ViewGroup viewGroup = this.f13697d;
        if (viewGroup != null) {
            View findViewById = viewGroup.findViewById(R$id.outmost_container);
            if (z) {
                findViewById.setOnTouchListener(this.q);
            } else {
                findViewById.setOnTouchListener(null);
            }
        }
        return this;
    }

    public View a(int i2) {
        return this.f13696c.findViewById(i2);
    }

    public void a() {
        if (this.f13698e != null) {
            this.m = new Dialog(this.f13695b, R$style.fq_custom_dialog2);
            this.m.setCancelable(this.f13699f.i0);
            this.m.setContentView(this.f13698e);
            Window window = this.m.getWindow();
            if (window != null) {
                window.setWindowAnimations(R$style.fq_picker_view_scale_anim);
                window.setGravity(17);
            }
            this.m.setOnDismissListener(new f());
        }
    }
}
