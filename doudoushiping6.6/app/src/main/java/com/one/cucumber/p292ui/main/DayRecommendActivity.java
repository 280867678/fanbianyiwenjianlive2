package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* renamed from: com.one.cucumber.ui.main.DayRecommendActivity */
/* loaded from: classes4.dex */
public class DayRecommendActivity extends BaseActivity {
    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_day_recommend;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
    }
}
