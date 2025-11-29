package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p341h.C5524w;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.CustomerServiceDialogActivity */
/* loaded from: classes.dex */
public final class CustomerServiceDialogActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f21561u;

    /* renamed from: G0 */
    private final void m25271G0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m25272H0(CustomerServiceDialogActivity.this, str, view);
            }
        });
        ((ImageButton) findViewById(R.id.btnBack)).setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final void m25272H0(CustomerServiceDialogActivity customerServiceDialogActivity, String str, View view) {
        C7234l.m30617e(customerServiceDialogActivity, "this$0");
        C5352i.m23837o(customerServiceDialogActivity, str);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: I0 */
    private final void m25273I0() {
        findViewById(R$id.vw_empty_customer_service).setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.dialogAct.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m25274J0;
                m25274J0 = CustomerServiceDialogActivity.m25274J0(CustomerServiceDialogActivity.this, view, motionEvent);
                return m25274J0;
            }
        });
        findViewById(R$id.vw_close_customer_service).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m25275K0(CustomerServiceDialogActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final boolean m25274J0(CustomerServiceDialogActivity customerServiceDialogActivity, View view, MotionEvent motionEvent) {
        C7234l.m30617e(customerServiceDialogActivity, "this$0");
        C7234l.m30617e(motionEvent, "$noName_1");
        customerServiceDialogActivity.finish();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public static final void m25275K0(CustomerServiceDialogActivity customerServiceDialogActivity, View view) {
        C7234l.m30617e(customerServiceDialogActivity, "this$0");
        customerServiceDialogActivity.finish();
    }

    /* renamed from: L0 */
    private final void m25276L0() {
        Class<?> cls;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        boolean z = extras.getBoolean("need_float_btn");
        TextView textView = (TextView) findViewById(R.id.tvTitle);
        if (textView != null) {
            textView.setText(extras.getString("title"));
        }
        this.f21561u = new AppWebFragment(string, false, z);
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f21561u;
        C7234l.m30615c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f21561u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        mo3359i.mo3470c(R.id.fl, appWebFragment, str);
        mo3359i.mo3233h();
        m25271G0(string);
    }

    @Override // android.app.Activity
    public void finish() {
        C5524w.m24505a(this, findViewById(R$id.vw_empty_customer_service));
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f21561u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.mo21393Q()) {
            z = true;
        }
        if (z) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_customer_service);
        m25276L0();
        m25273I0();
    }
}
