package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.C1422g;
import p063c.p089d.p090a.C1423h;

/* renamed from: com.basics.frame.dialog.b */
/* loaded from: classes.dex */
public class DialogC3311b extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    private int f13561a;

    /* renamed from: b */
    private Context f13562b;

    /* renamed from: c */
    private AbstractC3312a f13563c;

    /* renamed from: com.basics.frame.dialog.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3312a {
        /* renamed from: a */
        void mo12504a(String str);
    }

    public DialogC3311b(Context context, int i) {
        super(context, C1423h.f6654b);
        this.f13562b = context;
        this.f13561a = i;
    }

    /* renamed from: a */
    private void m15210a() {
        Context context;
        int i;
        Context context2;
        int i2;
        TextView textView = (TextView) findViewById(C1420e.f6634m);
        TextView textView2 = (TextView) findViewById(C1420e.f6636o);
        TextView textView3 = (TextView) findViewById(C1420e.f6635n);
        textView3.setVisibility(0);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3311b.this.mo12500c(view);
            }
        });
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        int i3 = this.f13561a;
        if (i3 == 1) {
            textView.setText(this.f13562b.getString(C1422g.f6650d));
            context2 = this.f13562b;
            i2 = C1422g.f6649c;
        } else {
            if (i3 == 2) {
                context = this.f13562b;
                i = C1422g.f6651e;
            } else {
                context = this.f13562b;
                i = C1422g.f6652f;
            }
            textView.setText(context.getString(i));
            context2 = this.f13562b;
            i2 = C1422g.f6648b;
        }
        textView2.setText(context2.getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo12500c(View view) {
        dismiss();
    }

    /* renamed from: e */
    private void m15212e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: d */
    public void mo12501d(AbstractC3312a abstractC3312a) {
        this.f13563c = abstractC3312a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String charSequence = ((TextView) view).getText().toString();
        if (view.getId() == C1420e.f6635n) {
            dismiss();
            return;
        }
        AbstractC3312a abstractC3312a = this.f13563c;
        if (abstractC3312a == null) {
            return;
        }
        abstractC3312a.mo12504a(charSequence);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1421f.f6639c);
        m15212e();
        m15210a();
    }
}
