package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p063c.p089d.p090a.C1441h;

/* renamed from: com.basics.frame.widget.g */
/* loaded from: classes.dex */
public class DialogC3342g extends Dialog {

    /* renamed from: a */
    private CharSequence f13645a;

    /* renamed from: b */
    private Context f13646b;

    /* renamed from: c */
    private AbstractC3343a f13647c;

    /* renamed from: d */
    private TextView f13648d;

    /* renamed from: com.basics.frame.widget.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC3343a {
        /* renamed from: a */
        void mo5347a();
    }

    public DialogC3342g(Context context, CharSequence charSequence) {
        super(context, C1441h.f6662d);
        this.f13646b = context;
        this.f13645a = charSequence;
    }

    /* renamed from: a */
    private void m14557a() {
        this.f13648d = (TextView) findViewById(C1438e.f6630c);
        ((TextView) findViewById(C1438e.f6629b)).setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3342g.this.m14555c(view);
            }
        });
        ((TextView) findViewById(C1438e.f6639l)).setText(this.f13645a);
        this.f13648d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3342g.this.m14553e(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14555c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m14553e(View view) {
        AbstractC3343a abstractC3343a;
        if (C3341f.m14558a() && (abstractC3343a = this.f13647c) != null) {
            abstractC3343a.mo5347a();
        }
    }

    /* renamed from: f */
    public void m14552f(String str) {
        TextView textView = this.f13648d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void m14551g(AbstractC3343a abstractC3343a) {
        this.f13647c = abstractC3343a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1439f.f6644b);
        C7786c.m177c().m164p(this);
        m14557a();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        if (isShowing()) {
            dismiss();
        }
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        if (isShowing()) {
            dismiss();
        }
    }
}
