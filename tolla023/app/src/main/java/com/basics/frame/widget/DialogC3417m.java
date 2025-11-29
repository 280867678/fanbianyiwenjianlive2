package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p063c.p089d.p090a.C1450h;

/* renamed from: com.basics.frame.widget.m */
/* loaded from: classes.dex */
public class DialogC3417m extends Dialog {

    /* renamed from: a */
    private String f13825a;

    /* renamed from: b */
    private String f13826b;

    /* renamed from: c */
    private AbstractC3418a f13827c;

    /* renamed from: d */
    private AbstractC3418a f13828d;

    /* renamed from: e */
    private TextView f13829e;

    /* renamed from: f */
    private TextView f13830f;

    /* renamed from: com.basics.frame.widget.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC3418a {
        /* renamed from: a */
        void mo6715a();
    }

    public DialogC3417m(Context context, String str, String str2) {
        super(context, C1450h.f6654d);
        this.f13825a = str;
        this.f13826b = str2;
    }

    /* renamed from: a */
    private void m15464a() {
        TextView textView = (TextView) findViewById(C1447e.f6627l);
        this.f13829e = (TextView) findViewById(C1447e.f6619d);
        this.f13830f = (TextView) findViewById(C1447e.f6617b);
        ((TextView) findViewById(C1447e.f6630o)).setText(this.f13825a);
        if (!TextUtils.isEmpty(this.f13826b)) {
            textView.setVisibility(0);
            textView.setText(this.f13826b);
        }
        this.f13829e.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.c
            {
                DialogC3417m.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3417m.this.m15462c(view);
            }
        });
        this.f13830f.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.d
            {
                DialogC3417m.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3417m.this.m15460e(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m15462c(View view) {
        AbstractC3418a abstractC3418a;
        if (C3412i.m15482a() && (abstractC3418a = this.f13827c) != null) {
            abstractC3418a.mo6715a();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m15460e(View view) {
        dismiss();
        this.f13828d.mo6715a();
    }

    /* renamed from: f */
    public void m15459f(String str) {
        TextView textView = this.f13830f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void m15458g(String str) {
        TextView textView = this.f13829e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: h */
    public void m15457h(AbstractC3418a abstractC3418a) {
        this.f13827c = abstractC3418a;
    }

    /* renamed from: i */
    public void m15456i(AbstractC3418a abstractC3418a) {
        this.f13828d = abstractC3418a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1448f.f6638e);
        m15464a();
    }
}
