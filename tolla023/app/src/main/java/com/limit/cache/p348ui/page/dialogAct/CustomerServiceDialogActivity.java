package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p346h.C5651b0;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.CustomerServiceDialogActivity */
/* loaded from: classes.dex */
public final class CustomerServiceDialogActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f24291u;

    /* renamed from: Q0 */
    private final void m6755Q0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m6754R0(CustomerServiceDialogActivity.this, str, view);
            }
        });
        ((ImageButton) findViewById(R.id.btnBack)).setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m6754R0(CustomerServiceDialogActivity customerServiceDialogActivity, String str, View view) {
        C7603l.m1980e(customerServiceDialogActivity, "this$0");
        C5477j.m8294s(customerServiceDialogActivity, str);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: S0 */
    private final void m6753S0() {
        findViewById(R$id.vw_empty_customer_service).setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.dialogAct.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m6752T0;
                m6752T0 = CustomerServiceDialogActivity.m6752T0(CustomerServiceDialogActivity.this, view, motionEvent);
                return m6752T0;
            }
        });
        findViewById(R$id.vw_close_customer_service).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m6751U0(CustomerServiceDialogActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final boolean m6752T0(CustomerServiceDialogActivity customerServiceDialogActivity, View view, MotionEvent motionEvent) {
        C7603l.m1980e(customerServiceDialogActivity, "this$0");
        C7603l.m1980e(motionEvent, "$noName_1");
        customerServiceDialogActivity.finish();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m6751U0(CustomerServiceDialogActivity customerServiceDialogActivity, View view) {
        C7603l.m1980e(customerServiceDialogActivity, "this$0");
        customerServiceDialogActivity.finish();
    }

    /* renamed from: V0 */
    private final void m6750V0() {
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
        this.f24291u = new AppWebFragment(string, false, z);
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f24291u;
        C7603l.m1982c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f24291u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m25198i.m25098c(R.id.fl, appWebFragment, str);
        m25198i.mo25093h();
        m6755Q0(string);
    }

    @Override // android.app.Activity
    public void finish() {
        C5651b0.m7694a(this, findViewById(R$id.vw_empty_customer_service));
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f24291u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6839V()) {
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
        m6750V0();
        m6753S0();
    }
}
