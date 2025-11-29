package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.C1423h;

/* renamed from: com.basics.frame.widget.j */
/* loaded from: classes.dex */
public class DialogC3328j extends Dialog {

    /* renamed from: a */
    private String f13654a;

    /* renamed from: b */
    private String f13655b;

    /* renamed from: c */
    private AbstractC3329a f13656c;

    /* renamed from: d */
    private AbstractC3329a f13657d;

    /* renamed from: e */
    private TextView f13658e;

    /* renamed from: f */
    private TextView f13659f;

    /* renamed from: com.basics.frame.widget.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC3329a {
        /* renamed from: a */
        void mo12573a();
    }

    public DialogC3328j(Context context, String str, String str2) {
        super(context, C1423h.f6656d);
        this.f13654a = str;
        this.f13655b = str2;
    }

    /* renamed from: a */
    private void m15270a() {
        TextView textView = (TextView) findViewById(C1420e.f6630i);
        this.f13658e = (TextView) findViewById(C1420e.f6624c);
        this.f13659f = (TextView) findViewById(C1420e.f6623b);
        ((TextView) findViewById(C1420e.f6633l)).setText(this.f13654a);
        if (!TextUtils.isEmpty(this.f13655b)) {
            textView.setVisibility(0);
            textView.setText(this.f13655b);
        }
        this.f13658e.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.c
            {
                DialogC3328j.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3328j.this.mo12566c(view);
            }
        });
        this.f13659f.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.d
            {
                DialogC3328j.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3328j.this.mo12567e(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void mo12566c(View view) {
        AbstractC3329a abstractC3329a;
        if (C3323f.m15249a() && (abstractC3329a = this.f13656c) != null) {
            abstractC3329a.mo12573a();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void mo12567e(View view) {
        dismiss();
        this.f13657d.mo12573a();
    }

    /* renamed from: f */
    public void mo12568f(String str) {
        TextView textView = this.f13659f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void mo12569g(String str) {
        TextView textView = this.f13658e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: h */
    public void mo12570h(AbstractC3329a abstractC3329a) {
        this.f13656c = abstractC3329a;
    }

    /* renamed from: i */
    public void mo12571i(AbstractC3329a abstractC3329a) {
        this.f13657d = abstractC3329a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1421f.f6641e);
        m15270a();
    }
}
