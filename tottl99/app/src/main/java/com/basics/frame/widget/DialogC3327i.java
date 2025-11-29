package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.C1423h;

/* renamed from: com.basics.frame.widget.i */
/* loaded from: classes.dex */
public class DialogC3327i extends Dialog {

    /* renamed from: a */
    private Context f13652a;

    /* renamed from: b */
    private TextView f13653b;

    public DialogC3327i(Context context) {
        super(context, C1423h.f6655c);
        this.f13652a = context;
        m15269b();
    }

    /* renamed from: a */
    public static Dialog m15268a(Context context) {
        return new DialogC3327i(context);
    }

    /* renamed from: b */
    private void m15269b() {
        View inflate = LayoutInflater.from(this.f13652a).inflate(C1421f.f6644h, (ViewGroup) null);
        this.f13653b = (TextView) inflate.findViewById(C1420e.f6631j);
        setCancelable(true);
        setContentView((LinearLayout) inflate.findViewById(C1420e.f6625d));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
