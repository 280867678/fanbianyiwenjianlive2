package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class MyFollowActivity extends BaseActivity {
    public static void start(Context context, String str, int i) {
        Intent intent = new Intent(context, MyFollowActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_follow);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(getIntent().getStringExtra("title"));
    }
}
