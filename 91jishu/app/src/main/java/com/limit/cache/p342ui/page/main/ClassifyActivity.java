package com.limit.cache.p342ui.page.main;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p342ui.fragment.ClassifyFragment;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;

/* renamed from: com.limit.cache.ui.page.main.ClassifyActivity */
/* loaded from: classes.dex */
public class ClassifyActivity extends BaseActivity {

    /* renamed from: u */
    private int f23786u;

    /* renamed from: G0 */
    private void m6295G0() {
        String str;
        String stringExtra = getIntent().getStringExtra("category_id");
        this.f23786u = getIntent().getIntExtra("type_id", 0);
        findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClassifyActivity.this.m6293I0(view);
            }
        });
        AbstractC0579r m24163i = m24335c0().m24163i();
        m24163i.m24064b(R.id.frameLayout, TextUtils.isEmpty(stringExtra) ? ClassifyFragment.m6916N("", this.f23786u) : ClassifyFragment.m6916N(stringExtra, this.f23786u));
        m24163i.mo24058h();
        int i = this.f23786u;
        if (i == 1) {
            str = "热门视频";
        } else if (i == 2) {
            str = "最新片源";
        } else if (i != 3) {
            return;
        } else {
            str = "主编推荐";
        }
        m14612F0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public /* synthetic */ void m6293I0(View view) {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (C6223c.m5022p(this)) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_classify);
        m14616B0(findViewById(R.id.toolbar));
        m6295G0();
    }
}
