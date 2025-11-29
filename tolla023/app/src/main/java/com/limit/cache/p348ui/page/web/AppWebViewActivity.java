package com.limit.cache.p348ui.page.web;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.AppWebViewActivity */
/* loaded from: classes.dex */
public final class AppWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f25185u;

    /* renamed from: Q0 */
    private final void m5474Q0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.web.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppWebViewActivity.m5473R0(AppWebViewActivity.this, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5473R0(AppWebViewActivity appWebViewActivity, String str, View view) {
        C7603l.m1980e(appWebViewActivity, "this$0");
        C5477j.m8294s(appWebViewActivity, str);
    }

    /* renamed from: S0 */
    private final void m5472S0() {
        Class<?> cls;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        boolean z = extras.getBoolean("need_float_btn");
        m15548P0(extras.getString("title"));
        this.f25185u = new AppWebFragment(string, false, z);
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f25185u;
        C7603l.m1982c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f25185u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m25198i.m25098c(R.id.fl, appWebFragment, str);
        m25198i.mo25093h();
        m5474Q0(string);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f25185u;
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
        setContentView(R.layout.activity_game_webview);
        m15551M0();
        m5472S0();
    }
}
