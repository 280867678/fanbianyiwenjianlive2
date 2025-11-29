package com.one.cucumber.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.method.ScrollingMovementMethod;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.widget.f */
/* loaded from: classes3.dex */
public class C11039f {

    /* renamed from: o */
    public static final int f37802o = 0;

    /* renamed from: p */
    public static final int f37803p = 1;

    /* renamed from: q */
    public static final int f37804q = 2;

    /* renamed from: r */
    public static final int f37805r = 3;

    /* renamed from: a */
    Context f37806a;

    /* renamed from: b */
    Dialog f37807b;

    /* renamed from: c */
    Window f37808c;

    /* renamed from: d */
    LinearLayout f37809d;

    /* renamed from: e */
    LinearLayout f37810e;

    /* renamed from: f */
    TextView f37811f;

    /* renamed from: g */
    View f37812g;

    /* renamed from: h */
    LinearLayout f37813h;

    /* renamed from: i */
    LinearLayout f37814i;

    /* renamed from: j */
    TextView f37815j;

    /* renamed from: k */
    TextView f37816k;

    /* renamed from: l */
    View f37817l;

    /* renamed from: m */
    View f37818m;

    /* renamed from: n */
    boolean f37819n = true;

    public C11039f(Context context) {
        this.f37806a = context;
        this.f37807b = new Dialog(context, C8607R.style.BankListDialog);
        this.f37808c = this.f37807b.getWindow();
        this.f37807b.show();
        this.f37808c.setContentView(C8607R.C8611layout.dialog_custom);
        m34878d();
        this.f37809d = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.ll_root);
        this.f37810e = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.ll_title);
        this.f37810e.setVisibility(8);
        this.f37811f = (TextView) this.f37808c.findViewById(C8607R.C8610id.title);
        this.f37812g = this.f37808c.findViewById(C8607R.C8610id.line_title);
        this.f37813h = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.content);
        this.f37814i = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.bottom_layout);
        this.f37815j = (TextView) this.f37808c.findViewById(C8607R.C8610id.cancel);
        this.f37816k = (TextView) this.f37808c.findViewById(C8607R.C8610id.confirm);
        this.f37817l = this.f37808c.findViewById(C8607R.C8610id.line_bottom_horizontal);
        this.f37818m = this.f37808c.findViewById(C8607R.C8610id.line_bottom_vertical);
        m34874f(0);
        this.f37807b.setCanceledOnTouchOutside(false);
    }

    public C11039f(Context context, boolean z) {
        this.f37806a = context;
        this.f37807b = new Dialog(context, C8607R.style.BankListDialog);
        this.f37808c = this.f37807b.getWindow();
        if (z) {
            m34887b();
        }
        m34878d();
        this.f37809d = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.ll_root);
        this.f37810e = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.ll_title);
        this.f37810e.setVisibility(8);
        this.f37811f = (TextView) this.f37808c.findViewById(C8607R.C8610id.title);
        this.f37812g = this.f37808c.findViewById(C8607R.C8610id.line_title);
        this.f37813h = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.content);
        this.f37814i = (LinearLayout) this.f37808c.findViewById(C8607R.C8610id.bottom_layout);
        this.f37815j = (TextView) this.f37808c.findViewById(C8607R.C8610id.cancel);
        this.f37816k = (TextView) this.f37808c.findViewById(C8607R.C8610id.confirm);
        this.f37817l = this.f37808c.findViewById(C8607R.C8610id.line_bottom_horizontal);
        this.f37818m = this.f37808c.findViewById(C8607R.C8610id.line_bottom_vertical);
        m34874f(0);
        this.f37807b.setCanceledOnTouchOutside(false);
    }

    /* renamed from: d */
    private void m34878d() {
        Display defaultDisplay = ((WindowManager) this.f37806a.getSystemService("window")).getDefaultDisplay();
        WindowManager.LayoutParams attributes = this.f37808c.getAttributes();
        attributes.gravity = 17;
        double width = defaultDisplay.getWidth();
        Double.isNaN(width);
        attributes.width = (int) (width * 0.8d);
        attributes.alpha = 1.0f;
        this.f37808c.setAttributes(attributes);
    }

    /* renamed from: a */
    public void m34896a(int i, int i2, float f) {
        ((WindowManager) this.f37806a.getSystemService("window")).getDefaultDisplay();
        WindowManager.LayoutParams attributes = this.f37808c.getAttributes();
        attributes.gravity = i;
        attributes.width = i2;
        attributes.alpha = f;
        this.f37808c.setAttributes(attributes);
    }

    /* renamed from: a */
    public void m34888a(boolean z) {
        this.f37807b.setCanceledOnTouchOutside(z);
    }

    /* renamed from: a */
    public void m34897a(int i) {
        this.f37809d.setBackgroundColor(i);
    }

    /* renamed from: b */
    public void m34886b(int i) {
        this.f37809d.setBackgroundResource(i);
    }

    /* renamed from: c */
    public void m34880c(int i) {
        this.f37811f.setText(i);
        this.f37810e.setVisibility(0);
    }

    /* renamed from: a */
    public void m34892a(String str) {
        this.f37811f.setText(str);
        this.f37810e.setVisibility(0);
    }

    /* renamed from: d */
    public void m34877d(int i) {
        m34884b(this.f37806a.getResources().getString(i));
    }

    /* renamed from: b */
    public void m34884b(String str) {
        m34891a(str, 17);
    }

    /* renamed from: a */
    public void m34891a(String str, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.f37806a).inflate(C8607R.C8611layout.dialog_tip_textview, (ViewGroup) null);
        TextView textView = (TextView) linearLayout.findViewById(C8607R.C8610id.text_view);
        textView.setTextColor(this.f37806a.getResources().getColor(C8607R.color.text_dark));
        textView.setTextSize(2, 18.0f);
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
        this.f37813h.addView(linearLayout);
    }

    /* renamed from: e */
    public void m34875e(int i) {
        m34894a(LayoutInflater.from(this.f37806a).inflate(i, (ViewGroup) null));
    }

    /* renamed from: b */
    public void m34882b(boolean z) {
        this.f37819n = z;
    }

    /* renamed from: a */
    public void m34894a(View view) {
        if (!this.f37819n) {
            this.f37813h.setPadding(0, 0, 0, 0);
        }
        this.f37813h.addView(view, new LinearLayout.LayoutParams(-1, -2));
    }

    /* renamed from: a */
    public void m34893a(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            m34894a(view);
            return;
        }
        if (!this.f37819n) {
            this.f37813h.setPadding(0, 0, 0, 0);
        }
        this.f37813h.addView(view, layoutParams);
    }

    /* renamed from: a */
    public void m34898a() {
        this.f37814i.setVisibility(8);
    }

    /* renamed from: f */
    public void m34874f(int i) {
        if (i == 0) {
            this.f37817l.setVisibility(0);
            this.f37815j.setVisibility(0);
            this.f37816k.setVisibility(0);
            this.f37815j.setBackgroundResource(C8607R.C8609drawable.dialog_cancel_button_selector);
            this.f37816k.setBackgroundResource(C8607R.C8609drawable.dialog_confirm_button_selector);
        } else if (i == 1) {
            this.f37817l.setVisibility(8);
            this.f37816k.setVisibility(8);
            this.f37815j.setVisibility(0);
            this.f37815j.setBackgroundResource(C8607R.C8609drawable.dialog_button_selector);
        } else if (i == 2) {
            this.f37817l.setVisibility(8);
            this.f37815j.setVisibility(8);
            this.f37816k.setVisibility(0);
            this.f37816k.setBackgroundResource(C8607R.C8609drawable.dialog_button_selector);
        } else if (i == 3) {
            this.f37814i.setVisibility(8);
            this.f37819n = false;
        }
    }

    /* renamed from: g */
    public void m34873g(int i) {
        this.f37815j.setBackgroundColor(i);
    }

    /* renamed from: h */
    public void m34872h(int i) {
        this.f37815j.setBackgroundResource(i);
    }

    /* renamed from: a */
    public C11039f m34895a(int i, View.OnClickListener onClickListener) {
        this.f37815j.setText(i);
        this.f37815j.setOnClickListener(onClickListener);
        return this;
    }

    /* renamed from: a */
    public C11039f m34889a(String str, View.OnClickListener onClickListener) {
        this.f37815j.setText(str);
        this.f37815j.setOnClickListener(onClickListener);
        return this;
    }

    /* renamed from: i */
    public C11039f m34871i(int i) {
        return m34879c(this.f37806a.getResources().getString(i));
    }

    /* renamed from: c */
    public C11039f m34879c(String str) {
        this.f37815j.setText(str);
        this.f37815j.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11039f.this.m34881c();
            }
        });
        return this;
    }

    /* renamed from: b */
    public C11039f m34885b(int i, View.OnClickListener onClickListener) {
        this.f37816k.setText(i);
        this.f37816k.setOnClickListener(onClickListener);
        return this;
    }

    /* renamed from: b */
    public C11039f m34883b(String str, View.OnClickListener onClickListener) {
        this.f37816k.setText(str);
        this.f37816k.setOnClickListener(onClickListener);
        return this;
    }

    /* renamed from: a */
    public C11039f m34890a(String str, int i, View.OnClickListener onClickListener) {
        this.f37816k.setText(str);
        this.f37816k.setTextColor(i);
        this.f37816k.setOnClickListener(onClickListener);
        return this;
    }

    /* renamed from: j */
    public C11039f m34870j(int i) {
        return m34876d(this.f37806a.getResources().getString(i));
    }

    /* renamed from: d */
    public C11039f m34876d(String str) {
        this.f37816k.setText(str);
        this.f37816k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.f.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11039f.this.m34881c();
            }
        });
        return this;
    }

    public void setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.f37807b.setOnKeyListener(onKeyListener);
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f37807b.setOnDismissListener(onDismissListener);
    }

    /* renamed from: b */
    public void m34887b() {
        this.f37807b.show();
    }

    /* renamed from: c */
    public void m34881c() {
        this.f37807b.dismiss();
    }
}
