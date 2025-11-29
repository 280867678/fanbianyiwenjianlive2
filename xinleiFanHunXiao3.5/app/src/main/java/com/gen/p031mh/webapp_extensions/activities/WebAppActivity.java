package com.gen.p031mh.webapp_extensions.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.p031mh.webapp_extensions.C1989R;
import com.gen.p031mh.webapp_extensions.IActivityConfig;
import com.gen.p031mh.webapp_extensions.fragments.MainFragment;
import com.gen.p031mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.p031mh.webapp_extensions.listener.ErrorEventListener;
import com.gen.p031mh.webapp_extensions.utils.DeviceUtils;
import com.gen.p031mh.webapp_extensions.utils.Tool;
import com.gen.p031mh.webapps.listener.IErrorInfo;
import com.gen.p031mh.webapps.listener.OnBackPressedListener;
import com.gen.p031mh.webapps.utils.Logger;
import com.gen.p031mh.webapps.utils.WACrypto;
import com.gyf.immersionbar.ImmersionBar;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.activities.WebAppActivity */
/* loaded from: classes7.dex */
public class WebAppActivity extends AppCompatActivity implements IActivityConfig {
    public static final String AEM = "is_use_aem";
    public static final String APP_ID_KEY = "appID";
    public static final String CLOSE_BUTTON_HIDDEN = "close_button_hidden";
    public static final String CONTAINER_ID = "container_id";
    public static final String DEFAULT_ID_KEY = "defaultID";
    public static final String DEFAULT_PATH_KEY = "defaultsPath";
    public static final String FRAGMENT_CLASS_KEY = "FragmentClass";
    public static final String INIT_PARAMS = "initParams";
    public static final String IS_ON_LINE = "is_on_line";
    public static final String ON_LINE_CONFIG = "on_line_config";
    public static final String ON_LINE_COVER = "on_line_cover";
    public static final String ON_LINE_CRYPTO = "on_line_crypto";
    public static final String WINDOW_FEATURE = "window_feature";
    public static final String WORK_PATH_KEY = "workPath";

    /* renamed from: e */
    ErrorEventListener f1100e = new ErrorEventListener() { // from class: com.gen.mh.webapp_extensions.activities.WebAppActivity.2
        @Override // com.gen.p031mh.webapp_extensions.listener.ErrorEventListener
        public void onErrorEvent(IErrorInfo iErrorInfo) {
            Logger.m1536e("error list" + iErrorInfo.getMessage());
        }
    };
    WebAppFragment fragment;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Map map;
        requestWindowFeature(1);
        Intent intent = getIntent();
        if (intent.hasExtra("on_line_config") && (map = (Map) intent.getSerializableExtra("on_line_config")) != null && map.containsKey("window")) {
            Map map2 = (Map) map.get("window");
            if (map2.containsKey("pageOrientation")) {
                Tool.checkOrientation(map2.get("pageOrientation").toString(), this);
            }
        }
        super.onCreate(bundle);
        Logger.m1533i("ScreenHeight", "WebAppActivity height = " + DeviceUtils.getScreenHeight(this));
        Logger.m1533i("ScreenWidth", "WebAppActivity Width = " + DeviceUtils.getScreenWidth(this));
        setContentView(C1989R.C1994layout.web_sdk_app_activity);
        if (intent != null && intent.hasExtra(FRAGMENT_CLASS_KEY)) {
            try {
                this.fragment = (WebAppFragment) Class.forName(intent.getStringExtra(FRAGMENT_CLASS_KEY)).newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.fragment == null) {
            this.fragment = new MainFragment();
        }
        this.fragment.setOnBackPressedListener(new OnBackPressedListener() { // from class: com.gen.mh.webapp_extensions.activities.WebAppActivity.1
            @Override // com.gen.p031mh.webapps.listener.OnBackPressedListener
            public void onPressed() {
                try {
                    WebAppActivity.super.onBackPressed();
                } catch (Exception unused) {
                }
            }
        });
        if (intent != null) {
            if (intent.hasExtra("is_on_line")) {
                this.fragment.setOnline(intent.getBooleanExtra("is_on_line", false));
            }
            if (intent.hasExtra(ON_LINE_CRYPTO)) {
                this.fragment.setOnLineCrypto((WACrypto) intent.getSerializableExtra(ON_LINE_CRYPTO));
            }
            if (intent.hasExtra("on_line_config")) {
                this.fragment.setOnlineConfig((Map) intent.getSerializableExtra("on_line_config"));
            }
            if (intent.hasExtra(ON_LINE_COVER)) {
                this.fragment.setOnlineCover((Map) intent.getSerializableExtra(ON_LINE_COVER));
            }
            if (intent.hasExtra(AEM)) {
                this.fragment.setAem(intent.getBooleanExtra(AEM, false));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt(CONTAINER_ID, C1989R.C1993id.main_container);
            if (intent.hasExtra("webapp_opener_id")) {
                bundle2.putInt("webapp_opener_id", intent.getIntExtra("webapp_opener_id", -1));
            }
            this.fragment.setArguments(bundle2);
            if (intent.hasExtra(DEFAULT_PATH_KEY)) {
                this.fragment.setDefaultsPath(intent.getStringExtra(DEFAULT_PATH_KEY));
                this.fragment.setLocalDefaults(true);
            }
            if (intent.hasExtra(WORK_PATH_KEY)) {
                this.fragment.setWorkPath(intent.getStringExtra(WORK_PATH_KEY));
            }
            if (intent.hasExtra(APP_ID_KEY)) {
                this.fragment.setAppID(intent.getStringExtra(APP_ID_KEY));
            }
            if (intent.hasExtra(DEFAULT_ID_KEY)) {
                this.fragment.setDefaultsID(intent.getStringExtra(DEFAULT_ID_KEY));
            }
            if (intent.hasExtra(INIT_PARAMS)) {
                this.fragment.setInitParams((HashMap) intent.getSerializableExtra(INIT_PARAMS));
            }
            if (intent.hasExtra(CLOSE_BUTTON_HIDDEN)) {
                this.fragment.setCloseButtonHidden(intent.getBooleanExtra(CLOSE_BUTTON_HIDDEN, false));
            }
            getWindow().clearFlags(1024);
            ImmersionBar.with(this).statusBarDarkFont(true).init();
            if (intent.hasExtra(WINDOW_FEATURE)) {
                checkConfig(intent.getIntExtra(WINDOW_FEATURE, 0));
            }
        }
        getSupportFragmentManager().beginTransaction().add(C1989R.C1993id.main_container, this.fragment).commitAllowingStateLoss();
    }

    public void addEventListener() {
        WebAppFragment webAppFragment = this.fragment;
        if (webAppFragment != null) {
            webAppFragment.addEventListener(this.f1100e);
        }
    }

    public void removeEventListener() {
        WebAppFragment webAppFragment = this.fragment;
        if (webAppFragment != null) {
            webAppFragment.removeEventListener(this.f1100e);
        }
    }

    @Override // com.gen.p031mh.webapp_extensions.IActivityConfig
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
                ImmersionBar.with(this).statusBarDarkFont(false).init();
            } else if ((i & 32) != 0) {
                ImmersionBar.with(this).statusBarDarkFont(true).init();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Tool.getTopFragment(getSupportFragmentManager()).onBackPressed();
    }
}
