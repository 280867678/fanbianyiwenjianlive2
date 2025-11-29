package com.gen.p172mh.webapp_extensions.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.app.AppCompatActivity;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.IActivityConfig;
import com.gen.p172mh.webapp_extensions.fragments.MainFragment;
import com.gen.p172mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.p172mh.webapp_extensions.listener.ErrorEventListener;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.utils.C5463j;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.OnBackPressedListener;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.WACrypto;
import com.gyf.immersionbar.C7532h;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.activities.WebAppActivity */
/* loaded from: classes2.dex */
public class WebAppActivity extends AppCompatActivity implements IActivityConfig {
    public static final String APP_ID_KEY = "appID";
    public static final String CLOSE_BUTTON_HIDDEN = "close_button_hidden";
    public static final String CONTAINER_ID = "container_id";
    public static final String DEFAULT_ID_KEY = "defaultID";
    public static final String DEFAULT_PATH_KEY = "defaultsPath";
    public static final String FRAGMENT_CLASS_KEY = "FragmentClass";
    public static final String INIT_PARAMS = "initParams";
    public static final String IS_ON_LINE = "is_on_line";
    public static final String ON_LINE_CONFIG = "on_line_config";
    public static final String ON_LINE_CRYPTO = "on_line_crypto";
    public static final String WINDOW_FEATURE = "window_feature";
    public static final String WORK_PATH_KEY = "workPath";

    /* renamed from: a */
    WebAppFragment f15530a;

    /* renamed from: b */
    ErrorEventListener f15531b = new ErrorEventListener() { // from class: com.gen.mh.webapp_extensions.activities.WebAppActivity.2
        @Override // com.gen.p172mh.webapp_extensions.listener.ErrorEventListener
        public void onErrorEvent(IErrorInfo iErrorInfo) {
            Logger.m51443e("error list" + iErrorInfo.getMessage());
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        Map map;
        requestWindowFeature(1);
        Intent intent = getIntent();
        if (intent.hasExtra(ON_LINE_CONFIG) && (map = (Map) intent.getSerializableExtra(ON_LINE_CONFIG)) != null && map.containsKey("window")) {
            Map map2 = (Map) map.get("window");
            if (map2.containsKey("pageOrientation")) {
                C5463j.m52070a(map2.get("pageOrientation").toString(), this);
            }
        }
        super.onCreate(bundle);
        Logger.m51440i("ScreenHeight", "WebAppActivity height = " + C5450c.m52103b((Context) this));
        Logger.m51440i("ScreenWidth", "WebAppActivity Width = " + C5450c.m52102c(this));
        setContentView(C5201R.C5205layout.web_sdk_app_activity);
        if (intent != null && intent.hasExtra(FRAGMENT_CLASS_KEY)) {
            try {
                this.f15530a = (WebAppFragment) Class.forName(intent.getStringExtra(FRAGMENT_CLASS_KEY)).newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f15530a == null) {
            this.f15530a = new MainFragment();
        }
        this.f15530a.setOnBackPressedListener(new OnBackPressedListener() { // from class: com.gen.mh.webapp_extensions.activities.WebAppActivity.1
            @Override // com.gen.p172mh.webapps.listener.OnBackPressedListener
            public void onPressed() {
                WebAppActivity.super.onBackPressed();
            }
        });
        if (intent != null) {
            if (intent.hasExtra(IS_ON_LINE)) {
                this.f15530a.setOnline(intent.getBooleanExtra(IS_ON_LINE, false));
            }
            if (intent.hasExtra(ON_LINE_CRYPTO)) {
                this.f15530a.setOnLineCrypto((WACrypto) intent.getSerializableExtra(ON_LINE_CRYPTO));
            }
            if (intent.hasExtra(ON_LINE_CONFIG)) {
                this.f15530a.setOnlineConfig((Map) intent.getSerializableExtra(ON_LINE_CONFIG));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt(CONTAINER_ID, C5201R.C5204id.main_container);
            if (intent.hasExtra("webapp_opener_id")) {
                bundle2.putInt("webapp_opener_id", intent.getIntExtra("webapp_opener_id", -1));
            }
            this.f15530a.setArguments(bundle2);
            if (intent.hasExtra(DEFAULT_PATH_KEY)) {
                this.f15530a.setDefaultsPath(intent.getStringExtra(DEFAULT_PATH_KEY));
                this.f15530a.setLocalDefaults(true);
            }
            if (intent.hasExtra(WORK_PATH_KEY)) {
                this.f15530a.setWorkPath(intent.getStringExtra(WORK_PATH_KEY));
            }
            if (intent.hasExtra(APP_ID_KEY)) {
                this.f15530a.setAppID(intent.getStringExtra(APP_ID_KEY));
            }
            if (intent.hasExtra(DEFAULT_ID_KEY)) {
                this.f15530a.setDefaultsID(intent.getStringExtra(DEFAULT_ID_KEY));
            }
            if (intent.hasExtra(INIT_PARAMS)) {
                this.f15530a.setInitParams((HashMap) intent.getSerializableExtra(INIT_PARAMS));
            }
            if (intent.hasExtra(CLOSE_BUTTON_HIDDEN)) {
                this.f15530a.setCloseButtonHidden(intent.getBooleanExtra(CLOSE_BUTTON_HIDDEN, false));
            }
            getWindow().clearFlags(1024);
            C7532h.m44793a(this).m44711e(true).m44709f();
            if (intent.hasExtra(WINDOW_FEATURE)) {
                checkConfig(intent.getIntExtra(WINDOW_FEATURE, 0));
            }
        }
        getSupportFragmentManager().beginTransaction().add(C5201R.C5204id.main_container, this.f15530a).commitAllowingStateLoss();
    }

    public void addEventListener() {
        WebAppFragment webAppFragment = this.f15530a;
        if (webAppFragment != null) {
            webAppFragment.addEventListener(this.f15531b);
        }
    }

    public void removeEventListener() {
        WebAppFragment webAppFragment = this.f15530a;
        if (webAppFragment != null) {
            webAppFragment.removeEventListener(this.f15531b);
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.IActivityConfig
    public void checkConfig(int i) {
        if (i != 0) {
            if ((i & 1) != 0) {
                getWindow().setFlags(1024, 1024);
            } else if ((i & 2) != 0) {
                getWindow().clearFlags(1024);
            }
            if ((i & 4) != 0) {
                setRequestedOrientation(1);
            } else if ((i & 8) != 0) {
                setRequestedOrientation(0);
            }
            if ((i & 16) != 0) {
                C7532h.m44793a(this).m44711e(false).m44709f();
            } else if ((i & 32) != 0) {
                C7532h.m44793a(this).m44711e(true).m44709f();
            }
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        C5463j.m52069b(getSupportFragmentManager()).onBackPressed();
    }
}
