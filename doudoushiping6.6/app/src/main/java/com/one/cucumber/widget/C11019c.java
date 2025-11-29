package com.one.cucumber.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.widget.c */
/* loaded from: classes3.dex */
public class C11019c extends PopupWindow {

    /* renamed from: a */
    protected Activity f37720a;

    /* renamed from: b */
    LayoutInflater f37721b;

    /* renamed from: c */
    private View f37722c;

    public C11019c(Activity activity) {
        this.f37720a = activity;
        this.f37721b = LayoutInflater.from(activity);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(C8607R.style.AnimBottom);
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.widget.-$$Lambda$c$Wt1--ozjZCXaoi5p-sMoAtwJWuA
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C11019c.this.m34999d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m34999d() {
        m35010a(1.0f);
    }

    public C11019c(Activity activity, int i) {
        this.f37720a = activity;
        this.f37721b = LayoutInflater.from(activity);
        setWidth(i);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(C8607R.style.AnimRight);
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.widget.-$$Lambda$c$HnoFLkYKKsqPF_O2Rh3IV4QzfM4
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C11019c.this.m35001c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m35001c() {
        m35010a(1.0f);
    }

    /* renamed from: a */
    public void m35009a(int i) {
        this.f37722c = this.f37721b.inflate(i, (ViewGroup) null);
        setContentView(this.f37722c);
    }

    /* renamed from: b */
    public View m35002b(int i) {
        return this.f37722c.findViewById(i);
    }

    /* renamed from: c */
    public <T extends View> T m35000c(int i) {
        return (T) this.f37722c.findViewById(i);
    }

    /* renamed from: a */
    public void m35007a(int i, String str) {
        ((TextView) this.f37722c.findViewById(i)).setText(str);
    }

    /* renamed from: a */
    public void m35008a(int i, int i2) {
        ((ImageView) this.f37722c.findViewById(i)).setImageResource(i2);
    }

    /* renamed from: a */
    public void m35005a(View.OnClickListener onClickListener, int... iArr) {
        if (onClickListener != null) {
            if (iArr == null) {
                iArr = new int[0];
            }
            for (int i : iArr) {
                this.f37722c.findViewById(i).setOnClickListener(onClickListener);
            }
        }
    }

    /* renamed from: a */
    public void m35004a(View view) {
        showAtLocation(view, 80, 0, 0);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i, int i2, int i3) {
        m35010a(0.618f);
        super.showAtLocation(view, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35010a(float f) {
        WindowManager.LayoutParams attributes = this.f37720a.getWindow().getAttributes();
        attributes.alpha = f;
        this.f37720a.getWindow().setAttributes(attributes);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
    }

    /* renamed from: a */
    public void m35006a(Activity activity, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        inputMethodManager.showSoftInput(view, 2);
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: a */
    public void m35011a() {
        showAtLocation(this.f37720a.getWindow().getDecorView(), 17, 0, 0);
    }

    /* renamed from: b */
    public void m35003b() {
        showAtLocation(this.f37720a.getWindow().getDecorView(), 80, 0, 0);
    }
}
