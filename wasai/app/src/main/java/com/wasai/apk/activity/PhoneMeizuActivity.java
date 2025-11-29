package com.wasai.apk.activity;

import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class PhoneMeizuActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_phone_meizu_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.meizu_des_one);
    }
}
