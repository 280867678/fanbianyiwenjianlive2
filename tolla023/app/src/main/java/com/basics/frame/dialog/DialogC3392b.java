package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p063c.p089d.p090a.C1449g;
import p063c.p089d.p090a.C1450h;

/* renamed from: com.basics.frame.dialog.b */
/* loaded from: classes.dex */
public class DialogC3392b extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    private int f13712a;

    /* renamed from: b */
    private Context f13713b;

    /* renamed from: c */
    private AbstractC3393a f13714c;

    /* renamed from: com.basics.frame.dialog.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3393a {
        /* renamed from: a */
        void mo5573a(String str);
    }

    public DialogC3392b(Context context, int i) {
        super(context, C1450h.f6652b);
        this.f13713b = context;
        this.f13712a = i;
    }

    /* renamed from: a */
    private void m15524a() {
        Context context;
        int i;
        Context context2;
        int i2;
        TextView textView = (TextView) findViewById(C1447e.f6631p);
        TextView textView2 = (TextView) findViewById(C1447e.f6633r);
        TextView textView3 = (TextView) findViewById(C1447e.f6632q);
        textView3.setVisibility(0);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3392b.this.m15522c(view);
            }
        });
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        int i3 = this.f13712a;
        if (i3 == 1) {
            textView.setText(this.f13713b.getString(C1449g.f6648d));
            context2 = this.f13713b;
            i2 = C1449g.f6647c;
        } else {
            if (i3 == 2) {
                context = this.f13713b;
                i = C1449g.f6649e;
            } else {
                context = this.f13713b;
                i = C1449g.f6650f;
            }
            textView.setText(context.getString(i));
            context2 = this.f13713b;
            i2 = C1449g.f6646b;
        }
        textView2.setText(context2.getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15522c(View view) {
        dismiss();
    }

    /* renamed from: e */
    private void m15520e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void m15521d(AbstractC3393a abstractC3393a) {
        this.f13714c = abstractC3393a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String charSequence = ((TextView) view).getText().toString();
        if (view.getId() == C1447e.f6632q) {
            dismiss();
            return;
        }
        AbstractC3393a abstractC3393a = this.f13714c;
        if (abstractC3393a == null) {
            return;
        }
        abstractC3393a.mo5573a(charSequence);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1448f.f6636c);
        m15520e();
        m15524a();
    }
}
