package cn.jpush.android.service;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p090aw.C0991e;

/* loaded from: classes.dex */
public class BActivity extends Activity {
    private static final String TAG = "BActivity";

    private void handleStart() {
        try {
            C0991e.m20604a(getApplicationContext(), getIntent() != null ? getIntent().getExtras() : null, 8);
        } catch (Throwable th) {
            C0972a.m20678b(TAG, "handle start error#" + th);
        }
        try {
            finish();
        } catch (Throwable th2) {
            C0972a.m20678b(TAG, "finish error#" + th2);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0972a.m20678b(TAG, "BActivity oncreate");
        handleStart();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C0972a.m20678b(TAG, "BActivity onNewIntent");
        handleStart();
    }
}
