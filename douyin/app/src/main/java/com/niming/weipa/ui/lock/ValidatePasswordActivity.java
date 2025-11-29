package com.niming.weipa.ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.niming.framework.b.i;
import com.niming.weipa.base.BaseActivity;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ValidatePasswordActivity extends BaseActivity {
    public static final int r0 = 1;
    public static final int s0 = 2;
    public static final int t0 = 42;
    public static final int u0 = 43;
    private View o0;
    private int p0;
    private boolean q0;

    public static void a(Activity activity, int i) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        activity.startActivityForResult(intent, 42);
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.hp_activity_validate_gesture_password;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.p0 = getIntent().getIntExtra("type", 1);
        this.q0 = getIntent().getBooleanExtra("isClosePassword", false);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.o0 = findViewById(R.id.rl_root);
        i.a(this.activity);
        i.b(this.activity);
        i.c(this.activity, this.o0);
        if (this.p0 == 1) {
            a(b.c(this.q0));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.q0) {
            super.onBackPressed();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        setResult(43);
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Log.d("stateless", "onNewIntent");
        super.onNewIntent(intent);
    }

    public static void a(Activity activity, int i, boolean z) {
        Intent intent = new Intent(activity, ValidatePasswordActivity.class);
        intent.putExtra("type", i);
        intent.putExtra("isClosePassword", z);
        activity.startActivityForResult(intent, 42);
    }

    public void a(Fragment fragment) {
        getSupportFragmentManager().a().b(R.id.container, fragment, fragment.getClass().getSimpleName()).f();
    }
}
