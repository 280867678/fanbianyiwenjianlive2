package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p348ui.fragment.ClassifyFragment;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;

/* renamed from: com.limit.cache.ui.page.main.ClassifyActivity */
/* loaded from: classes.dex */
public class ClassifyActivity extends BaseActivity {

    /* renamed from: u */
    private int f24398u;

    /* renamed from: Q0 */
    private void m6605Q0() {
        String str;
        String stringExtra = getIntent().getStringExtra("category_id");
        this.f24398u = getIntent().getIntExtra("type_id", 0);
        findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClassifyActivity.this.m6603S0(view);
            }
        });
        AbstractC0579r m25198i = m25370m0().m25198i();
        m25198i.m25099b(R.id.frameLayout, TextUtils.isEmpty(stringExtra) ? ClassifyFragment.m7592S("", this.f24398u) : ClassifyFragment.m7592S(stringExtra, this.f24398u));
        m25198i.mo25093h();
        int i = this.f24398u;
        if (i == 1) {
            str = "热门视频";
        } else if (i == 2) {
            str = "最新片源";
        } else if (i != 3) {
            return;
        } else {
            str = "主编推荐";
        }
        m15548P0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public /* synthetic */ void m6603S0(View view) {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (C6565c.m5149p(this)) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_classify);
        m15552L0(findViewById(R.id.toolbar));
        m6605Q0();
    }
}
