package com.limit.cache.p342ui.page.web;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.page.web.AppWebViewActivity */
/* loaded from: classes.dex */
public final class AppWebViewActivity extends BaseActivity {

    /* renamed from: u */
    private AppWebFragment f24439u;

    /* renamed from: G0 */
    private final void m5343G0(final String str) {
        TextView textView = (TextView) findViewById(R.id.tvRight);
        textView.setVisibility(0);
        textView.setTextSize(11.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setText("浏览器打开");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.web.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppWebViewActivity.m5342H0(AppWebViewActivity.this, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public static final void m5342H0(AppWebViewActivity appWebViewActivity, String str, View view) {
        C7261l.m1863e(appWebViewActivity, "this$0");
        C5377i.m7499o(appWebViewActivity, str);
    }

    /* renamed from: I0 */
    private final void m5341I0() {
        Class<?> cls;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        boolean z = extras.getBoolean("need_float_btn");
        m14612F0(extras.getString("title"));
        this.f24439u = new AppWebFragment(string, false, z);
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        AppWebFragment appWebFragment = this.f24439u;
        C7261l.m1865c(appWebFragment);
        AppWebFragment appWebFragment2 = this.f24439u;
        String str = null;
        if (appWebFragment2 != null && (cls = appWebFragment2.getClass()) != null) {
            str = cls.getSimpleName();
        }
        m24163i.m24063c(R.id.fl, appWebFragment, str);
        m24163i.mo24058h();
        m5343G0(string);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppWebFragment appWebFragment = this.f24439u;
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
        setContentView(R.layout.activity_game_webview);
        m14615C0();
        m5341I0();
    }
}
