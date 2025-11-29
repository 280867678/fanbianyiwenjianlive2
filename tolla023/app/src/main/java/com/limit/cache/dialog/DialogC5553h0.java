package com.limit.cache.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.blankj.utilcode.util.C3497w;
import com.p490wr.p491xf0493707.R;

/* renamed from: com.limit.cache.dialog.h0 */
/* loaded from: classes.dex */
public class DialogC5553h0 extends Dialog {

    /* renamed from: a */
    private int f23349a;

    /* renamed from: b */
    private Context f23350b;

    /* renamed from: c */
    private AbstractC5554a f23351c;

    /* renamed from: com.limit.cache.dialog.h0$a */
    /* loaded from: classes.dex */
    public interface AbstractC5554a {
        /* renamed from: a */
        void mo5974a(String str);
    }

    public DialogC5553h0(Context context, int i) {
        super(context, R.style.friend_dialog);
        this.f23350b = context;
        this.f23349a = i;
    }

    /* renamed from: a */
    private void m8005a() {
        TextView textView = (TextView) findViewById(R.id.tv_name);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5553h0.this.m8003c(view);
            }
        });
        findViewById(R.id.dialog_share_copy).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5553h0.this.m8001e(view);
            }
        });
        findViewById(R.id.dialog_share_save).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC5553h0.this.m7999g(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8003c(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m8001e(View view) {
        this.f23351c.mo5974a(C3497w.m15127b(R.string.dialog_share_copy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m7999g(View view) {
        this.f23351c.mo5974a(C3497w.m15127b(R.string.dialog_share_save_qr));
    }

    /* renamed from: i */
    private void m7997i() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.gravity |= 80;
        attributes.verticalMargin = 0.0f;
    }

    /* renamed from: h */
    public void m7998h(AbstractC5554a abstractC5554a) {
        this.f23351c = abstractC5554a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_share_save);
        m7997i();
        m8005a();
    }
}
