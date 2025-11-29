package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p063c.p089d.p090a.C1441h;

/* renamed from: com.basics.frame.widget.i */
/* loaded from: classes.dex */
public class DialogC3345i extends Dialog {

    /* renamed from: a */
    private Context f13658a;

    /* renamed from: b */
    private TextView f13659b;

    public DialogC3345i(Context context) {
        super(context, C1441h.f6661c);
        this.f13658a = context;
        m14541b();
    }

    /* renamed from: a */
    public static Dialog m14542a(Context context) {
        return new DialogC3345i(context);
    }

    /* renamed from: b */
    private void m14541b() {
        View inflate = LayoutInflater.from(this.f13658a).inflate(C1439f.f6650h, (ViewGroup) null);
        this.f13659b = (TextView) inflate.findViewById(C1438e.f6637j);
        setCancelable(true);
        setContentView((LinearLayout) inflate.findViewById(C1438e.f6631d));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
