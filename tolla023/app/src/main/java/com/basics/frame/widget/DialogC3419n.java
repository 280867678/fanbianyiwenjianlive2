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

/* renamed from: com.basics.frame.widget.n */
/* loaded from: classes.dex */
public class DialogC3419n extends Dialog {

    /* renamed from: a */
    private String f13831a;

    /* renamed from: b */
    private String f13832b;

    /* renamed from: c */
    private AbstractC3420a f13833c;

    /* renamed from: d */
    private AbstractC3420a f13834d;

    /* renamed from: e */
    private AbstractC3420a f13835e;

    /* renamed from: f */
    private TextView f13836f;

    /* renamed from: g */
    private TextView f13837g;

    /* renamed from: h */
    private TextView f13838h;

    /* renamed from: com.basics.frame.widget.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC3420a {
        /* renamed from: a */
        void mo7673a();
    }

    public DialogC3419n(Context context, String str, String str2) {
        super(context, C1450h.f6654d);
        this.f13831a = str;
        this.f13832b = str2;
    }

    /* renamed from: a */
    private void m15455a() {
        TextView textView = (TextView) findViewById(C1447e.f6627l);
        this.f13836f = (TextView) findViewById(C1447e.f6620e);
        this.f13837g = (TextView) findViewById(C1447e.f6621f);
        this.f13838h = (TextView) findViewById(C1447e.f6618c);
        ((TextView) findViewById(C1447e.f6630o)).setText(this.f13831a);
        if (!TextUtils.isEmpty(this.f13832b)) {
            textView.setVisibility(0);
            textView.setText(this.f13832b);
        }
        this.f13836f.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3419n.this.m15453c(view);
            }
        });
        this.f13837g.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3419n.this.m15451e(view);
            }
        });
        this.f13838h.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3419n.this.m15449g(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15453c(View view) {
        AbstractC3420a abstractC3420a;
        if (C3412i.m15482a() && (abstractC3420a = this.f13833c) != null) {
            abstractC3420a.mo7673a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m15451e(View view) {
        AbstractC3420a abstractC3420a;
        if (C3412i.m15482a() && (abstractC3420a = this.f13834d) != null) {
            abstractC3420a.mo7673a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m15449g(View view) {
        dismiss();
        this.f13835e.mo7673a();
    }

    /* renamed from: h */
    public void m15448h(String str) {
        TextView textView = this.f13838h;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: i */
    public void m15447i(String str) {
        TextView textView = this.f13836f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: j */
    public void m15446j(String str) {
        TextView textView = this.f13837g;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: k */
    public void m15445k(AbstractC3420a abstractC3420a) {
        this.f13833c = abstractC3420a;
    }

    /* renamed from: l */
    public void m15444l(AbstractC3420a abstractC3420a) {
        this.f13834d = abstractC3420a;
    }

    /* renamed from: m */
    public void m15443m(AbstractC3420a abstractC3420a) {
        this.f13835e = abstractC3420a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1448f.f6639f);
        m15455a();
    }
}
