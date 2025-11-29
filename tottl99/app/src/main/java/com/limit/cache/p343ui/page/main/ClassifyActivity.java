package com.limit.cache.p343ui.page.main;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p343ui.fragment.ClassifyFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;

/* renamed from: com.limit.cache.ui.page.main.ClassifyActivity */
/* loaded from: classes.dex */
public class ClassifyActivity extends BaseActivity {

    /* renamed from: u */
    private int f21634u;

    /* renamed from: G0 */
    private void m25402G0() {
        String str;
        String stringExtra = getIntent().getStringExtra("category_id");
        this.f21634u = getIntent().getIntExtra("type_id", 0);
        findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClassifyActivity.this.mo21451I0(view);
            }
        });
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        mo3359i.mo3469b(R.id.frameLayout, TextUtils.isEmpty(stringExtra) ? ClassifyFragment.m24545N("", this.f21634u) : ClassifyFragment.m24545N(stringExtra, this.f21634u));
        mo3359i.mo3233h();
        int i = this.f21634u;
        if (i == 1) {
            str = "热门视频";
        } else if (i == 2) {
            str = "最新片源";
        } else if (i != 3) {
            return;
        } else {
            str = "主编推荐";
        }
        mo12190F0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public /* synthetic */ void mo21451I0(View view) {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (C6196c.m26993p(this)) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_classify);
        mo12187B0(findViewById(R.id.toolbar));
        m25402G0();
    }
}
