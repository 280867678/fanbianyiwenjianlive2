package com.wasai.apk.activity;

import android.content.Intent;
import android.view.View;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class PhoneNaviActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_phone_navi_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.phone_navi);
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.phone_huawei /* 2131297050 */:
                startActivity(new Intent(getApplicationContext(), PhoneHuaweiActivity.class));
                return;
            case R.id.phone_meizu /* 2131297051 */:
                startActivity(new Intent(getApplicationContext(), PhoneMeizuActivity.class));
                return;
            case R.id.phone_oppo /* 2131297052 */:
                startActivity(new Intent(getApplicationContext(), PhoneOppoActivity.class));
                return;
            case R.id.phone_rl /* 2131297053 */:
            case R.id.phone_tv /* 2131297054 */:
            default:
                return;
            case R.id.phone_vivo /* 2131297055 */:
                startActivity(new Intent(getApplicationContext(), PhoneVivoActivity.class));
                return;
            case R.id.phone_xiaomi /* 2131297056 */:
                startActivity(new Intent(getApplicationContext(), PhoneXiaomiActivity.class));
                return;
        }
    }
}
