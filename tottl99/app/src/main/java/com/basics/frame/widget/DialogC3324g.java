package com.basics.frame.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p063c.p089d.p090a.C1423h;

/* renamed from: com.basics.frame.widget.g */
/* loaded from: classes.dex */
public class DialogC3324g extends Dialog {

    /* renamed from: a */
    private CharSequence f13639a;

    /* renamed from: b */
    private Context f13640b;

    /* renamed from: c */
    private AbstractC3325a f13641c;

    /* renamed from: d */
    private TextView f13642d;

    /* renamed from: com.basics.frame.widget.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC3325a {
        /* renamed from: a */
        void mo12564a();
    }

    public DialogC3324g(Context context, CharSequence charSequence) {
        super(context, C1423h.f6656d);
        this.f13640b = context;
        this.f13639a = charSequence;
    }

    /* renamed from: a */
    private void m15250a() {
        this.f13642d = (TextView) findViewById(C1420e.f6624c);
        ((TextView) findViewById(C1420e.f6623b)).setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3324g.this.mo12556c(view);
            }
        });
        ((TextView) findViewById(C1420e.f6633l)).setText(this.f13639a);
        this.f13642d.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC3324g.this.mo12557e(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo12556c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void mo12557e(View view) {
        AbstractC3325a abstractC3325a;
        if (C3323f.m15249a() && (abstractC3325a = this.f13641c) != null) {
            abstractC3325a.mo12564a();
        }
    }

    /* renamed from: f */
    public void mo12558f(String str) {
        TextView textView = this.f13642d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: g */
    public void mo12559g(AbstractC3325a abstractC3325a) {
        this.f13641c = abstractC3325a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1421f.f6638b);
        C7759c.m32683c().mo26426p(this);
        m15250a();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        if (isShowing()) {
            dismiss();
        }
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        if (isShowing()) {
            dismiss();
        }
    }
}
