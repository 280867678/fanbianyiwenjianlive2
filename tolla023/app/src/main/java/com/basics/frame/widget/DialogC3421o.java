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

/* renamed from: com.basics.frame.widget.o */
/* loaded from: classes.dex */
public class DialogC3421o extends Dialog {

    /* renamed from: a */
    private String f13839a;

    /* renamed from: b */
    private String f13840b;

    /* renamed from: c */
    private AbstractC3422a f13841c;

    /* renamed from: d */
    private TextView f13842d;

    /* renamed from: com.basics.frame.widget.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC3422a {
        /* renamed from: a */
        void mo6620a();
    }

    public DialogC3421o(Context context, String str) {
        super(context, C1450h.f6654d);
        this.f13839a = str;
    }

    public DialogC3421o(Context context, String str, String str2) {
        super(context, C1450h.f6654d);
        this.f13839a = str;
        this.f13840b = str2;
    }

    /* renamed from: a */
    private void m15442a() {
        TextView textView = (TextView) findViewById(C1447e.f6627l);
        this.f13842d = (TextView) findViewById(C1447e.f6619d);
        ((TextView) findViewById(C1447e.f6630o)).setText(this.f13839a);
        if (!TextUtils.isEmpty(this.f13840b)) {
            textView.setVisibility(0);
            textView.setText(this.f13840b);
        }
        this.f13842d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.h
            {
                DialogC3421o.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3421o.this.m15440c(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m15440c(View view) {
        AbstractC3422a abstractC3422a;
        if (C3412i.m15482a() && (abstractC3422a = this.f13841c) != null) {
            abstractC3422a.mo6620a();
        }
    }

    /* renamed from: d */
    public void m15439d(String str) {
        TextView textView = this.f13842d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: e */
    public void m15438e(AbstractC3422a abstractC3422a) {
        this.f13841c = abstractC3422a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1448f.f6637d);
        m15442a();
    }
}
