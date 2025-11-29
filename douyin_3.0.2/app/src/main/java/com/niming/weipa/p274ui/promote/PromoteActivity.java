package com.niming.weipa.p274ui.promote;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;

/* renamed from: com.niming.weipa.ui.promote.PromoteActivity */
/* loaded from: classes2.dex */
public class PromoteActivity extends BaseActivity {
    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_promote;
    }

    /* renamed from: a */
    public static void m7133a(Context context) {
        context.startActivity(new Intent(context, PromoteActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        getSupportFragmentManager().mo33999a().m33850a(R.id.container, PromoteParentFragment.m7132s(), PromoteParentFragment.class.getSimpleName()).mo33825h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }
}
