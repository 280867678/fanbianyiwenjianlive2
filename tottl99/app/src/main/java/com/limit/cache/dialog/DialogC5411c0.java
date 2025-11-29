package com.limit.cache.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.blankj.utilcode.util.C3406w;
import com.p486fq.p000x2d5a7ca1.R;

/* renamed from: com.limit.cache.dialog.c0 */
/* loaded from: classes.dex */
public class DialogC5411c0 extends Dialog {

    /* renamed from: a */
    private AbstractC5412a f20892a;

    /* renamed from: com.limit.cache.dialog.c0$a */
    /* loaded from: classes.dex */
    public interface AbstractC5412a {
        /* renamed from: a */
        void mo20945a(String str);
    }

    public DialogC5411c0(Context context, int i) {
        super(context, R.style.friend_dialog);
    }

    /* renamed from: a */
    private void m24136a() {
        TextView textView = (TextView) findViewById(R.id.tv_name);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5411c0.this.mo20940c(view);
            }
        });
        findViewById(R.id.dialog_share_copy).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5411c0.this.mo20941e(view);
            }
        });
        findViewById(R.id.dialog_share_save).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5411c0.this.mo20942g(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void mo20940c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void mo20941e(View view) {
        this.f20892a.mo20945a(C3406w.m15610b(R.string.dialog_share_copy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void mo20942g(View view) {
        this.f20892a.mo20945a(C3406w.m15610b(R.string.dialog_share_save_qr));
    }

    /* renamed from: i */
    private void m24140i() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: h */
    public void mo20943h(AbstractC5412a abstractC5412a) {
        this.f20892a = abstractC5412a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_share_save);
        m24140i();
        m24136a();
    }
}
