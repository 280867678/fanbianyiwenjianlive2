package com.limit.cache.p342ui.page.dialogAct;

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
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p340h.C5550w;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.CustomerServiceDialogActivity */
/* loaded from: classes.dex */
public final class CustomerServiceDialogActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f23713u;

    /* renamed from: G0 */
    private final void m6398G0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m6397H0(CustomerServiceDialogActivity.this, str, view);
            }
        });
        ((ImageButton) findViewById(R.id.btnBack)).setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final void m6397H0(CustomerServiceDialogActivity customerServiceDialogActivity, String str, View view) {
        C7261l.m1863e(customerServiceDialogActivity, "this$0");
        C5377i.m7499o(customerServiceDialogActivity, str);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: I0 */
    private final void m6396I0() {
        findViewById(R$id.vw_empty_customer_service).setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.dialogAct.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m6395J0;
                m6395J0 = CustomerServiceDialogActivity.m6395J0(CustomerServiceDialogActivity.this, view, motionEvent);
                return m6395J0;
            }
        });
        findViewById(R$id.vw_close_customer_service).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.dialogAct.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceDialogActivity.m6394K0(CustomerServiceDialogActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static final boolean m6395J0(CustomerServiceDialogActivity customerServiceDialogActivity, View view, MotionEvent motionEvent) {
        C7261l.m1863e(customerServiceDialogActivity, "this$0");
        C7261l.m1863e(motionEvent, "$noName_1");
        customerServiceDialogActivity.finish();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public static final void m6394K0(CustomerServiceDialogActivity customerServiceDialogActivity, View view) {
        C7261l.m1863e(customerServiceDialogActivity, "this$0");
        customerServiceDialogActivity.finish();
    }

    /* renamed from: L0 */
    private final void m6393L0() {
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
        this.f23713u = new AppWebFragment(string, false, z);
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f23713u;
        C7261l.m1865c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f23713u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m24163i.m24063c(R.id.fl, appWebFragment, str);
        m24163i.mo24058h();
        m6398G0(string);
    }

    @Override // android.app.Activity
    public void finish() {
        C5550w.m6939a(this, findViewById(R$id.vw_empty_customer_service));
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f23713u;
        boolean z = false;
        if (appWebFragment != null && !appWebFragment.m6400Q()) {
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
        m6393L0();
        m6396I0();
    }
}
