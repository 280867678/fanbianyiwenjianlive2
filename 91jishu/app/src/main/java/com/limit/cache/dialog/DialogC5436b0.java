package com.limit.cache.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.blankj.utilcode.util.C3424w;
import com.p481cw.p482x173d658.R;

/* renamed from: com.limit.cache.dialog.b0 */
/* loaded from: classes.dex */
public class DialogC5436b0 extends Dialog {

    /* renamed from: a */
    private AbstractC5437a f23041a;

    /* renamed from: com.limit.cache.dialog.b0$a */
    /* loaded from: classes.dex */
    public interface AbstractC5437a {
        /* renamed from: a */
        void mo5708a(String str);
    }

    public DialogC5436b0(Context context, int i) {
        super(context, R.style.friend_dialog);
    }

    /* renamed from: a */
    private void m7247a() {
        TextView textView = (TextView) findViewById(R.id.tv_name);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5436b0.this.m7245c(view);
            }
        });
        findViewById(R.id.dialog_share_copy).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5436b0.this.m7243e(view);
            }
        });
        findViewById(R.id.dialog_share_save).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5436b0.this.m7241g(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7245c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m7243e(View view) {
        this.f23041a.mo5708a(C3424w.m14216b(R.string.dialog_share_copy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m7241g(View view) {
        this.f23041a.mo5708a(C3424w.m14216b(R.string.dialog_share_save_qr));
    }

    /* renamed from: i */
    private void m7239i() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: h */
    public void m7240h(AbstractC5437a abstractC5437a) {
        this.f23041a = abstractC5437a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_share_save);
        m7239i();
        m7247a();
    }
}
