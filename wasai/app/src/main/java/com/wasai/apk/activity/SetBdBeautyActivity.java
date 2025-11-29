package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class SetBdBeautyActivity extends BaseActivity {
    @BindView
    ConstraintLayout mContentFl;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_set_beauty_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
    }

    private void delayShow() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.SetBdBeautyActivity.1
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 10L);
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.finish_iv) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
