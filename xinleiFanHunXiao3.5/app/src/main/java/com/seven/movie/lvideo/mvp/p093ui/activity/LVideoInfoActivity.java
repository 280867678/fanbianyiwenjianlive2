package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoDetaiFragment;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVideoInfoComponent;

@Route(path = RouterHub.LVideo.LVIDEO_INFO_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity */
/* loaded from: classes14.dex */
public class LVideoInfoActivity extends HLWBaseActivity<LVideoInfoPresenter> implements LVideoInfoContract.View {
    @BindView(2131427490)
    LinearLayout content;
    LVideoDetaiFragment detaiFragment;
    @BindView(2131427651)
    ImageView imgBack;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.fragment_lvideo_info;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        getSupportFragmentManager();
        Intent intent = getIntent();
        this.detaiFragment = new LVideoDetaiFragment();
        this.detaiFragment.setArguments(intent.getExtras());
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(C4717R.C4722id.content, this.detaiFragment);
        beginTransaction.show(this.detaiFragment);
        beginTransaction.commit();
    }

    @OnClick({2131427651})
    public void onClick(View view) {
        if (view.getId() == C4717R.C4722id.img_back) {
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.detaiFragment.onRelease();
    }
}
