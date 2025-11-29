package com.wasai.apk.activity;

import android.os.Bundle;
import android.support.p036v7.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.wasai.apk.R;
import com.wasai.apk.view.banner.ScrollBanner;

/* loaded from: classes2.dex */
public class TestActivity extends AppCompatActivity {
    @BindView
    ScrollBanner banner;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.test);
        ButterKnife.m21584a(this);
        this.banner.m3593a();
    }
}
