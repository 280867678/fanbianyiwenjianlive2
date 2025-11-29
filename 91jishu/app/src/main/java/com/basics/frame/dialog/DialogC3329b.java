package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p063c.p089d.p090a.C1440g;
import p063c.p089d.p090a.C1441h;

/* renamed from: com.basics.frame.dialog.b */
/* loaded from: classes.dex */
public class DialogC3329b extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    private int f13567a;

    /* renamed from: b */
    private Context f13568b;

    /* renamed from: c */
    private AbstractC3330a f13569c;

    /* renamed from: com.basics.frame.dialog.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3330a {
        /* renamed from: a */
        void mo5891a(String str);
    }

    public DialogC3329b(Context context, int i) {
        super(context, C1441h.f6660b);
        this.f13568b = context;
        this.f13567a = i;
    }

    /* renamed from: a */
    private void m14589a() {
        Context context;
        int i;
        Context context2;
        int i2;
        TextView textView = (TextView) findViewById(C1438e.f6640m);
        TextView textView2 = (TextView) findViewById(C1438e.f6642o);
        TextView textView3 = (TextView) findViewById(C1438e.f6641n);
        textView3.setVisibility(0);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3329b.this.m14587c(view);
            }
        });
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        int i3 = this.f13567a;
        if (i3 == 1) {
            textView.setText(this.f13568b.getString(C1440g.f6656d));
            context2 = this.f13568b;
            i2 = C1440g.f6655c;
        } else {
            if (i3 == 2) {
                context = this.f13568b;
                i = C1440g.f6657e;
            } else {
                context = this.f13568b;
                i = C1440g.f6658f;
            }
            textView.setText(context.getString(i));
            context2 = this.f13568b;
            i2 = C1440g.f6654b;
        }
        textView2.setText(context2.getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14587c(View view) {
        dismiss();
    }

    /* renamed from: e */
    private void m14585e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void m14586d(AbstractC3330a abstractC3330a) {
        this.f13569c = abstractC3330a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String charSequence = ((TextView) view).getText().toString();
        if (view.getId() == C1438e.f6641n) {
            dismiss();
            return;
        }
        AbstractC3330a abstractC3330a = this.f13569c;
        if (abstractC3330a == null) {
            return;
        }
        abstractC3330a.mo5891a(charSequence);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1439f.f6645c);
        m14585e();
        m14589a();
    }
}
