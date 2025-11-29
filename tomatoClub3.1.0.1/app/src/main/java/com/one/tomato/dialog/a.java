package com.one.tomato.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.method.ScrollingMovementMethod;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.fq.ad.R;

/* compiled from: CustomAlertDialog.java */
/* loaded from: classes.dex */
public class a {
    protected Context a;
    Dialog b;
    Window c;
    LinearLayout d;
    LinearLayout e;
    TextView f;
    LinearLayout g;
    LinearLayout h;
    protected TextView i;
    protected TextView j;
    View k;
    View l;
    boolean m = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomAlertDialog.java */
    /* renamed from: com.one.tomato.dialog.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0074a implements View.OnClickListener {
        View$OnClickListenerC0074a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomAlertDialog.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.b();
        }
    }

    public a(Context context) {
        this.a = context;
        this.b = new Dialog(context, R.style.BankListDialog);
        this.c = this.b.getWindow();
        if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
            this.b.show();
            this.c.setContentView(R.layout.dialog_custom);
            g();
            this.d = (LinearLayout) this.c.findViewById(R.id.ll_root);
            this.e = (LinearLayout) this.c.findViewById(R.id.ll_title);
            this.e.setVisibility(8);
            this.f = (TextView) this.c.findViewById(R.id.title);
            this.c.findViewById(R.id.line_title);
            this.g = (LinearLayout) this.c.findViewById(R.id.content);
            this.h = (LinearLayout) this.c.findViewById(R.id.bottom_layout);
            this.i = (TextView) this.c.findViewById(R.id.cancel);
            this.j = (TextView) this.c.findViewById(R.id.confirm);
            this.k = this.c.findViewById(R.id.line_bottom_horizontal);
            this.l = this.c.findViewById(R.id.line_bottom_vertical);
            a(0);
            this.b.setCanceledOnTouchOutside(false);
        }
    }

    private void g() {
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        WindowManager.LayoutParams attributes = this.c.getAttributes();
        attributes.gravity = 17;
        attributes.width = (int) (defaultDisplay.getWidth() * 0.8d);
        attributes.alpha = 1.0f;
        this.c.setAttributes(attributes);
    }

    public void a(Drawable drawable) {
        this.d.setBackground(drawable);
    }

    public void b(int i) {
        this.d.setBackgroundColor(i);
    }

    public void c(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void d(String str) {
        this.f.setText(str);
        this.e.setVisibility(0);
    }

    public void e(int i) {
        this.i.setBackgroundResource(i);
        if (i == R.drawable.dialog_custom_btn_bg) {
            this.i.setTextColor(this.a.getResources().getColor(R.color.colorPrimary));
        }
    }

    public void f(int i) {
        this.i.setTextColor(this.a.getResources().getColor(i));
    }

    public void h(int i) {
        this.j.setBackgroundResource(i);
        if (i == R.drawable.dialog_custom_btn_bg) {
            this.j.setTextColor(this.a.getResources().getColor(R.color.colorPrimary));
        }
    }

    public void i(int i) {
        this.j.setTextColor(this.a.getResources().getColor(i));
    }

    public void j(int i) {
        c(this.a.getResources().getString(i));
    }

    public void k(int i) {
        this.f.setText(i);
        this.e.setVisibility(0);
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.b.setOnDismissListener(onDismissListener);
    }

    public void setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.b.setOnKeyListener(onKeyListener);
    }

    public void a(String str, int i) {
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(this.a).inflate(R.layout.dialog_tip_textview, (ViewGroup) null);
        TextView textView = (TextView) linearLayout2.findViewById(R.id.text_view);
        textView.setText(str);
        textView.setScrollBarStyle(16777216);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        textView.setSingleLine(false);
        textView.setMaxLines(7);
        textView.setLayoutParams(layoutParams);
        textView.setHorizontallyScrolling(false);
        textView.setVerticalScrollBarEnabled(true);
        textView.setGravity(i);
        textView.setMovementMethod(new ScrollingMovementMethod());
        this.g.addView(linearLayout2);
    }

    public void b(Drawable drawable) {
        this.e.setBackground(drawable);
    }

    public void c(int i) {
        this.d.setBackgroundResource(i);
    }

    public void f() {
        this.b.show();
    }

    public void b(boolean z) {
        if (z) {
            this.l.setVisibility(0);
        } else {
            this.l.setVisibility(8);
        }
    }

    public void c(String str) {
        a(str, 17);
    }

    public void d(boolean z) {
        this.m = z;
    }

    public boolean e() {
        Dialog dialog = this.b;
        return dialog != null && dialog.isShowing();
    }

    public TextView c() {
        return this.i;
    }

    public TextView d() {
        return this.j;
    }

    public a b(int i, View.OnClickListener onClickListener) {
        this.j.setText(i);
        this.j.setOnClickListener(onClickListener);
        return this;
    }

    public a d(int i) {
        return a(this.a.getResources().getString(i));
    }

    public a b(String str, View.OnClickListener onClickListener) {
        this.j.setText(str);
        this.j.setOnClickListener(onClickListener);
        return this;
    }

    public a b(String str) {
        this.j.setText(str);
        this.j.setOnClickListener(new b());
        return this;
    }

    public a g(int i) {
        return b(this.a.getResources().getString(i));
    }

    public void b() {
        this.b.dismiss();
    }

    public void a(View view) {
        if (!this.m) {
            this.g.setPadding(0, 0, 0, 0);
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout == null) {
            b();
        } else {
            linearLayout.addView(view, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public void a() {
        this.h.setVisibility(8);
    }

    public a(Context context, boolean z) {
        this.a = context;
        this.b = new Dialog(context, R.style.BankListDialog);
        this.c = this.b.getWindow();
        if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
            if (z) {
                f();
            }
            this.c.setContentView(R.layout.dialog_custom);
            g();
            this.d = (LinearLayout) this.c.findViewById(R.id.ll_root);
            this.e = (LinearLayout) this.c.findViewById(R.id.ll_title);
            this.e.setVisibility(8);
            this.f = (TextView) this.c.findViewById(R.id.title);
            this.c.findViewById(R.id.line_title);
            this.g = (LinearLayout) this.c.findViewById(R.id.content);
            this.h = (LinearLayout) this.c.findViewById(R.id.bottom_layout);
            this.i = (TextView) this.c.findViewById(R.id.cancel);
            this.j = (TextView) this.c.findViewById(R.id.confirm);
            this.k = this.c.findViewById(R.id.line_bottom_horizontal);
            this.l = this.c.findViewById(R.id.line_bottom_vertical);
            a(0);
            this.b.setCanceledOnTouchOutside(false);
        }
    }

    public void a(int i) {
        if (i == 0) {
            this.k.setVisibility(0);
            this.i.setVisibility(0);
            this.j.setVisibility(0);
        } else if (i == 1) {
            this.k.setVisibility(0);
            this.j.setVisibility(8);
            this.i.setVisibility(0);
        } else if (i == 2) {
            this.k.setVisibility(0);
            this.i.setVisibility(8);
            this.j.setVisibility(0);
        } else if (i == 3) {
            this.h.setVisibility(8);
            this.m = false;
        }
    }

    public void a(boolean z) {
        if (z) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
    }

    public a a(int i, View.OnClickListener onClickListener) {
        this.i.setText(i);
        this.i.setOnClickListener(onClickListener);
        return this;
    }

    public a a(String str, View.OnClickListener onClickListener) {
        this.i.setText(str);
        this.i.setOnClickListener(onClickListener);
        return this;
    }

    public a a(String str) {
        this.i.setText(str);
        this.i.setOnClickListener(new View$OnClickListenerC0074a());
        return this;
    }
}
