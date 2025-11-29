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

/* renamed from: com.basics.frame.widget.k */
/* loaded from: classes.dex */
public class DialogC3348k extends Dialog {

    /* renamed from: a */
    private String f13666a;

    /* renamed from: b */
    private String f13667b;

    /* renamed from: c */
    private AbstractC3349a f13668c;

    /* renamed from: d */
    private TextView f13669d;

    /* renamed from: com.basics.frame.widget.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3349a {
        /* renamed from: a */
        void mo6297a();
    }

    public DialogC3348k(Context context, String str) {
        super(context, C1441h.f6662d);
        this.f13666a = str;
    }

    public DialogC3348k(Context context, String str, String str2) {
        super(context, C1441h.f6662d);
        this.f13666a = str;
        this.f13667b = str2;
    }

    /* renamed from: a */
    private void m14531a() {
        TextView textView = (TextView) findViewById(C1438e.f6636i);
        this.f13669d = (TextView) findViewById(C1438e.f6630c);
        ((TextView) findViewById(C1438e.f6639l)).setText(this.f13666a);
        if (!TextUtils.isEmpty(this.f13667b)) {
            textView.setVisibility(0);
            textView.setText(this.f13667b);
        }
        this.f13669d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.e
            {
                DialogC3348k.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3348k.this.m14529c(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m14529c(View view) {
        AbstractC3349a abstractC3349a;
        if (C3341f.m14558a() && (abstractC3349a = this.f13668c) != null) {
            abstractC3349a.mo6297a();
        }
    }

    /* renamed from: d */
    public void m14528d(String str) {
        TextView textView = this.f13669d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: e */
    public void m14527e(AbstractC3349a abstractC3349a) {
        this.f13668c = abstractC3349a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1439f.f6646d);
        m14531a();
    }
}
