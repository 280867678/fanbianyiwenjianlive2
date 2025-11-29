package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.C1423h;

/* renamed from: com.basics.frame.widget.k */
/* loaded from: classes.dex */
public class DialogC3330k extends Dialog {

    /* renamed from: a */
    private String f13660a;

    /* renamed from: b */
    private String f13661b;

    /* renamed from: c */
    private AbstractC3331a f13662c;

    /* renamed from: d */
    private TextView f13663d;

    /* renamed from: com.basics.frame.widget.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3331a {
        /* renamed from: a */
        void mo12578a();
    }

    public DialogC3330k(Context context, String str) {
        super(context, C1423h.f6656d);
        this.f13660a = str;
    }

    public DialogC3330k(Context context, String str, String str2) {
        super(context, C1423h.f6656d);
        this.f13660a = str;
        this.f13661b = str2;
    }

    /* renamed from: a */
    private void m15280a() {
        TextView textView = (TextView) findViewById(C1420e.f6630i);
        this.f13663d = (TextView) findViewById(C1420e.f6624c);
        ((TextView) findViewById(C1420e.f6633l)).setText(this.f13660a);
        if (!TextUtils.isEmpty(this.f13661b)) {
            textView.setVisibility(0);
            textView.setText(this.f13661b);
        }
        this.f13663d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.e
            {
                DialogC3330k.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3330k.this.mo12574c(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void mo12574c(View view) {
        AbstractC3331a abstractC3331a;
        if (C3323f.m15249a() && (abstractC3331a = this.f13662c) != null) {
            abstractC3331a.mo12578a();
        }
    }

    /* renamed from: d */
    public void mo12575d(String str) {
        TextView textView = this.f13663d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: e */
    public void mo12576e(AbstractC3331a abstractC3331a) {
        this.f13662c = abstractC3331a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1421f.f6640d);
        m15280a();
    }
}
