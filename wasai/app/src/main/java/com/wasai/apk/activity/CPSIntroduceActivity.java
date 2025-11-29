package com.wasai.apk.activity;

import android.content.Intent;
import android.view.View;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class CPSIntroduceActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_cps_introduce_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.cps_intro);
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.apply_tv) {
            startActivity(new Intent(getApplicationContext(), ApplyCPSActivity.class));
            finish();
        }
    }
}
