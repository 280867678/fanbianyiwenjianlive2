package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p063c.p089d.p090a.C1441h;

/* renamed from: com.basics.frame.widget.j */
/* loaded from: classes.dex */
public class DialogC3346j extends Dialog {

    /* renamed from: a */
    private String f13660a;

    /* renamed from: b */
    private String f13661b;

    /* renamed from: c */
    private AbstractC3347a f13662c;

    /* renamed from: d */
    private AbstractC3347a f13663d;

    /* renamed from: e */
    private TextView f13664e;

    /* renamed from: f */
    private TextView f13665f;

    /* renamed from: com.basics.frame.widget.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC3347a {
        /* renamed from: a */
        void mo6364a();
    }

    public DialogC3346j(Context context, String str, String str2) {
        super(context, C1441h.f6662d);
        this.f13660a = str;
        this.f13661b = str2;
    }

    /* renamed from: a */
    private void m14540a() {
        TextView textView = (TextView) findViewById(C1438e.f6636i);
        this.f13664e = (TextView) findViewById(C1438e.f6630c);
        this.f13665f = (TextView) findViewById(C1438e.f6629b);
        ((TextView) findViewById(C1438e.f6639l)).setText(this.f13660a);
        if (!TextUtils.isEmpty(this.f13661b)) {
            textView.setVisibility(0);
            textView.setText(this.f13661b);
        }
        this.f13664e.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.c
            {
                DialogC3346j.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3346j.this.m14538c(view);
            }
        });
        this.f13665f.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.d
            {
                DialogC3346j.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3346j.this.m14536e(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m14538c(View view) {
        AbstractC3347a abstractC3347a;
        if (C3341f.m14558a() && (abstractC3347a = this.f13662c) != null) {
            abstractC3347a.mo6364a();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m14536e(View view) {
        dismiss();
        this.f13663d.mo6364a();
    }

    /* renamed from: f */
    public void m14535f(String str) {
        TextView textView = this.f13665f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void m14534g(String str) {
        TextView textView = this.f13664e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: h */
    public void m14533h(AbstractC3347a abstractC3347a) {
        this.f13662c = abstractC3347a;
    }

    /* renamed from: i */
    public void m14532i(AbstractC3347a abstractC3347a) {
        this.f13663d = abstractC3347a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1439f.f6647e);
        m14540a();
    }
}
