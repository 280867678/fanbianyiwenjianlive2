package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoSingleVideoFragment;

@Route(path = RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVideoSingleVideoActivity */
/* loaded from: classes14.dex */
public class LVideoSingleVideoActivity extends HLWBaseActivity {
    private FragmentManager mFragmentManager;
    private LVideoSingleVideoFragment mLVideoSingleVideoFragment;
    private LinearLayout mLlFragment;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_single_video;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        Intent intent = getIntent();
        this.mLlFragment = (LinearLayout) findViewById(C4717R.C4722id.ll_fragment);
        this.mLVideoSingleVideoFragment = new LVideoSingleVideoFragment();
        this.mLVideoSingleVideoFragment.setArguments(intent.getExtras());
        this.mFragmentManager = getSupportFragmentManager();
        FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
        beginTransaction.add(C4717R.C4722id.ll_fragment, this.mLVideoSingleVideoFragment);
        beginTransaction.show(this.mLVideoSingleVideoFragment);
        beginTransaction.commitAllowingStateLoss();
    }

    @OnClick({2131427651})
    public void onClick(View view) {
        if (view.getId() == C4717R.C4722id.img_back) {
            onBackPressed();
        }
    }
}
