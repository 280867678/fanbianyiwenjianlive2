package com.wasai.openlive.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.openlive.p443c.PrefManager;
import com.wasai.openlive.p444ui.ResolutionAdapter;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class SettingsActivity extends BaseActivity {
    private static final int DEFAULT_SPAN = 3;
    private RecyclerView.AbstractC0657h mItemDecoration = new RecyclerView.AbstractC0657h() { // from class: com.wasai.openlive.activities.SettingsActivity.1
        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
            rect.top = SettingsActivity.this.mItemPadding;
            rect.bottom = SettingsActivity.this.mItemPadding;
            rect.left = SettingsActivity.this.mItemPadding;
            rect.right = SettingsActivity.this.mItemPadding;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition < 3) {
                rect.top = 0;
            }
            int i = childAdapterPosition % 3;
            if (i == 0) {
                rect.left = 0;
            } else if (i == 2) {
                rect.right = 0;
            }
        }
    };
    private int mItemPadding;
    private TextView mMirrorEncodeText;
    private TextView mMirrorLocalText;
    private TextView mMirrorRemoteText;
    private SharedPreferences mPref;
    private ResolutionAdapter mResolutionAdapter;
    private TextView mVideoStatCheck;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return null;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_settings);
        this.mPref = PrefManager.m3267a(getApplicationContext());
        initUI();
    }

    private void initUI() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.resolution_list);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.mResolutionAdapter = new ResolutionAdapter(this, config().m3330a());
        recyclerView.setAdapter(this.mResolutionAdapter);
        recyclerView.addItemDecoration(this.mItemDecoration);
        this.mItemPadding = getResources().getDimensionPixelSize(R.dimen.setting_resolution_item_padding);
        this.mVideoStatCheck = (TextView) findViewById(R.id.setting_stats_checkbox);
        this.mVideoStatCheck.setActivated(config().m3325c());
        this.mMirrorLocalText = (TextView) findViewById(R.id.setting_mirror_local_value);
        resetText(this.mMirrorLocalText, config().m3323d());
        this.mMirrorRemoteText = (TextView) findViewById(R.id.setting_mirror_remote_value);
        resetText(this.mMirrorRemoteText, config().m3321e());
        this.mMirrorEncodeText = (TextView) findViewById(R.id.setting_mirror_encode_value);
        resetText(this.mMirrorEncodeText, config().m3320f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetText(TextView textView, int i) {
        if (textView != null) {
            textView.setText(getResources().getStringArray(R.array.mirror_modes)[i]);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onGlobalLayoutCompleted() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.role_title_layout);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.height += this.mStatusBarHeight;
        relativeLayout.setLayoutParams(layoutParams);
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        onBackArrowPressed(null);
    }

    public void onBackArrowPressed(View view) {
        saveResolution();
        saveShowStats();
        finish();
    }

    private void saveResolution() {
        int a = this.mResolutionAdapter.m3257a();
        config().m3329a(a);
        this.mPref.edit().putInt("pref_profile_index", a).apply();
    }

    private void saveShowStats() {
        config().m3328a(this.mVideoStatCheck.isActivated());
        this.mPref.edit().putBoolean("pref_enable_stats", this.mVideoStatCheck.isActivated()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveVideoMirrorMode(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 450771847) {
                if (hashCode != 887711098) {
                    if (hashCode == 1251876778 && str.equals("pref_mirror_remote")) {
                        c = 1;
                    }
                } else if (str.equals("pref_mirror_encode")) {
                    c = 2;
                }
            } else if (str.equals("pref_mirror_local")) {
                c = 0;
            }
            switch (c) {
                case 0:
                    config().m3326b(i);
                    break;
                case 1:
                    config().m3324c(i);
                    break;
                case 2:
                    config().m3322d(i);
                    break;
            }
            this.mPref.edit().putInt(str, i).apply();
        }
    }

    public void onStatsChecked(View view) {
        view.setActivated(!view.isActivated());
        statsManager().m3276a(view.isActivated());
    }

    public void onClick(View view) {
        TextView textView;
        int id = view.getId();
        String str = null;
        if (id == R.id.setting_mirror_encode_view) {
            str = "pref_mirror_encode";
            textView = this.mMirrorEncodeText;
        } else if (id == R.id.setting_mirror_local_view) {
            str = "pref_mirror_local";
            textView = this.mMirrorLocalText;
        } else if (id != R.id.setting_mirror_remote_view) {
            textView = null;
        } else {
            str = "pref_mirror_remote";
            textView = this.mMirrorRemoteText;
        }
        if (textView != null) {
            showDialog(str, textView);
        }
    }

    private void showDialog(final String str, final TextView textView) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String[] stringArray = getResources().getStringArray(R.array.mirror_modes);
        builder.setSingleChoiceItems(stringArray, Arrays.asList(stringArray).indexOf(textView.getText().toString()), new DialogInterface.OnClickListener() { // from class: com.wasai.openlive.activities.SettingsActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.this.saveVideoMirrorMode(str, i);
                SettingsActivity.this.resetText(textView, i);
                dialogInterface.dismiss();
            }
        });
        builder.create().show();
    }
}
