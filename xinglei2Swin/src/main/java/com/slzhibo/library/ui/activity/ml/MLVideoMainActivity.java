package com.slzhibo.library.ui.activity.ml;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLCallingAllEntity;
import com.slzhibo.library.model.MLRTCEntity;
import com.slzhibo.library.ui.fragment.ml.MLEvaluateFragment;
import com.slzhibo.library.ui.fragment.ml.MLVideoCallInOutFragment;
import com.slzhibo.library.ui.fragment.ml.MLVideoCallingFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LiveEventBus;

public class MLVideoMainActivity extends BaseActivity {
    public static final String ACTION_BACK_PRESSED = "actionBackPressed";
    public static final String ACTION_FINISH = "actionFinish";
    public static final String ACTIVITY_ACTION_KEY = "MLVideoMainActivity_action_key";
    public static final String FRAGMENT_ACTION_KEY = "MLVideoMainActivity_key_observe_fragment";
    public static final String FRAGMENT_ACTION_KEY_CALL_ANCHOR = "fragment_key_call_anchor";
    public static final String FRAGMENT_ACTION_KEY_EVALUATE = "fragment_key_evaluate";
    public static final String FRAGMENT_RTC_KEY = "fragment_rtc_key";
    private MLCallAnchorEntity callAnchorEntity;
    private int currentCallStatus = 2;

    protected BasePresenter createPresenter() {
        return null;
    }

    public static void startMLVideoMainActivity(Context context, int i, MLCallAnchorEntity mLCallAnchorEntity) {
        Intent intent = new Intent(context, MLVideoMainActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, i);
        intent.putExtra(ConstantUtils.RESULT_ITEM, mLCallAnchorEntity);
        context.startActivity(intent);
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_video_main_activity;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(false).init();
    }

    public void initView(Bundle bundle) {
        initCallData(getIntent());
        observeFragmentEvent();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initCallData(intent);
    }

    private void initCallData(Intent intent) {
        if (intent != null) {
            this.currentCallStatus = intent.getIntExtra(ConstantUtils.RESULT_FLAG, 2);
            this.callAnchorEntity = (MLCallAnchorEntity) intent.getParcelableExtra(ConstantUtils.RESULT_ITEM);
            showFragment(MLVideoCallInOutFragment.newInstance(this.currentCallStatus, this.callAnchorEntity));
        }
    }

    private void observeFragmentEvent() {
        LiveEventBus.get().with(FRAGMENT_ACTION_KEY, String.class).observe(this, new -$$Lambda$MLVideoMainActivity$DmdGQ3GCjBorgk9mkURFFyH1liA());
        LiveEventBus.get().with(FRAGMENT_ACTION_KEY_CALL_ANCHOR, MLCallAnchorEntity.class).observe(this, new -$$Lambda$MLVideoMainActivity$E6okbRQ4UaomiZ4qQJg1gwEp-4g());
        LiveEventBus.get().with(FRAGMENT_RTC_KEY, MLRTCEntity.class).observe(this, new -$$Lambda$MLVideoMainActivity$QJ4hYRa0tCEjdh0xefs2UUc7wBI());
        LiveEventBus.get().with(FRAGMENT_ACTION_KEY_EVALUATE, MLCallAnchorEntity.class).observe(this, new -$$Lambda$MLVideoMainActivity$zSqIpYBQD4c7iac-8S_r4Zp1bSg());
    }

    public /* synthetic */ void lambda$observeFragmentEvent$0$MLVideoMainActivity(String str) {
        if (str.hashCode() == 1125643881) {
            if (str.equals(ACTION_FINISH) != null) {
                str = null;
                if (str != null) {
                    finish();
                }
            }
        }
        str = -1;
        if (str != null) {
            finish();
        }
    }

    public /* synthetic */ void lambda$observeFragmentEvent$1$MLVideoMainActivity(MLCallAnchorEntity mLCallAnchorEntity) {
        showFragment(MLVideoCallInOutFragment.newInstance(2, mLCallAnchorEntity));
    }

    public /* synthetic */ void lambda$observeFragmentEvent$2$MLVideoMainActivity(MLRTCEntity mLRTCEntity) {
        showFragment(MLVideoCallingFragment.newInstance(this.currentCallStatus, new MLCallingAllEntity(mLRTCEntity, this.callAnchorEntity)));
    }

    public /* synthetic */ void lambda$observeFragmentEvent$3$MLVideoMainActivity(MLCallAnchorEntity mLCallAnchorEntity) {
        this.mImmersionBar.statusBarDarkFont(true).keyboardEnable(true).init();
        showFragment(MLEvaluateFragment.newInstance(mLCallAnchorEntity));
    }

    public void showFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fl_root, fragment).setReorderingAllowed(true).commit();
    }

    public void onBackPressed() {
        LiveEventBus.get().with(ACTIVITY_ACTION_KEY, String.class).postValue(ACTION_BACK_PRESSED);
    }
}
