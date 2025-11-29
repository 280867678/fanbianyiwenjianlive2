package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p063c.p089d.p090a.C1450h;

/* renamed from: com.basics.frame.widget.j */
/* loaded from: classes.dex */
public class DialogC3413j extends Dialog {

    /* renamed from: a */
    private CharSequence f13810a;

    /* renamed from: b */
    private Context f13811b;

    /* renamed from: c */
    private AbstractC3414a f13812c;

    /* renamed from: d */
    private TextView f13813d;

    /* renamed from: com.basics.frame.widget.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC3414a {
        /* renamed from: a */
        void mo5478a();
    }

    public DialogC3413j(Context context, CharSequence charSequence) {
        super(context, C1450h.f6654d);
        this.f13811b = context;
        this.f13810a = charSequence;
    }

    /* renamed from: a */
    private void m15481a() {
        this.f13813d = (TextView) findViewById(C1447e.f6619d);
        ((TextView) findViewById(C1447e.f6617b)).setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3413j.this.m15479c(view);
            }
        });
        ((TextView) findViewById(C1447e.f6630o)).setText(this.f13810a);
        this.f13813d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3413j.this.m15477e(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15479c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m15477e(View view) {
        AbstractC3414a abstractC3414a;
        if (C3412i.m15482a() && (abstractC3414a = this.f13812c) != null) {
            abstractC3414a.mo5478a();
        }
    }

    /* renamed from: f */
    public void m15476f(String str) {
        TextView textView = this.f13813d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void m15475g(AbstractC3414a abstractC3414a) {
        this.f13812c = abstractC3414a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1448f.f6635b);
        C8162c.m177c().m164p(this);
        m15481a();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        if (isShowing()) {
            dismiss();
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        if (isShowing()) {
            dismiss();
        }
    }
}
