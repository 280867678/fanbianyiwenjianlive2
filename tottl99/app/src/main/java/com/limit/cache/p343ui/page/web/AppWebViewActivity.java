package com.limit.cache.p343ui.page.web;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.AppWebViewActivity */
/* loaded from: classes.dex */
public final class AppWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f22287u;

    /* renamed from: G0 */
    private final void m26592G0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.web.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppWebViewActivity.m26593H0(AppWebViewActivity.this, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final void m26593H0(AppWebViewActivity appWebViewActivity, String str, View view) {
        C7234l.m30617e(appWebViewActivity, "this$0");
        C5352i.m23837o(appWebViewActivity, str);
    }

    /* renamed from: I0 */
    private final void m26594I0() {
        Class<?> cls;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        boolean z = extras.getBoolean("need_float_btn");
        mo12190F0(extras.getString("title"));
        this.f22287u = new AppWebFragment(string, false, z);
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f22287u;
        C7234l.m30615c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f22287u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        mo3359i.mo3470c(R.id.fl, appWebFragment, str);
        mo3359i.mo3233h();
        m26592G0(string);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f22287u;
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
        setContentView(R.layout.activity_game_webview);
        mo12188C0();
        m26594I0();
    }
}
