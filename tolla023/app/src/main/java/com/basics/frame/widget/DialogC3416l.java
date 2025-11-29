package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p063c.p089d.p090a.C1450h;

/* renamed from: com.basics.frame.widget.l */
/* loaded from: classes.dex */
public class DialogC3416l extends Dialog {

    /* renamed from: a */
    private Context f13823a;

    /* renamed from: b */
    private TextView f13824b;

    public DialogC3416l(Context context) {
        super(context, C1450h.f6653c);
        this.f13823a = context;
        m15465b();
    }

    /* renamed from: a */
    public static Dialog m15466a(Context context) {
        return new DialogC3416l(context);
    }

    /* renamed from: b */
    private void m15465b() {
        View inflate = LayoutInflater.from(this.f13823a).inflate(C1448f.f6642i, (ViewGroup) null);
        this.f13824b = (TextView) inflate.findViewById(C1447e.f6628m);
        setCancelable(true);
        setContentView((LinearLayout) inflate.findViewById(C1447e.f6622g));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
