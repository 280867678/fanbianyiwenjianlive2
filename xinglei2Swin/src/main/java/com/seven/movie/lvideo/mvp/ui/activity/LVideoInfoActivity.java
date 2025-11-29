package com.seven.movie.lvideo.mvp.ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVideoInfoComponent;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$View;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoPresenter;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoDetaiFragment;

@Route(path = "/little_video/LVideoInfoActivity")
public class LVideoInfoActivity extends HLWBaseActivity<LVideoInfoPresenter> implements LVideoInfoContract$View {
    @BindView(2131427490)
    LinearLayout content;
    LVideoDetaiFragment detaiFragment;
    @BindView(2131427651)
    ImageView imgBack;

    protected int getLayoutId() {
        return R.layout.fragment_lvideo_info;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public void initWidget() {
        super.initWidget();
        getSupportFragmentManager();
        Intent intent = getIntent();
        this.detaiFragment = new LVideoDetaiFragment();
        this.detaiFragment.setArguments(intent.getExtras());
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.content, this.detaiFragment);
        beginTransaction.show(this.detaiFragment);
        beginTransaction.commit();
    }

    @OnClick({2131427651})
    public void onClick(View view) {
        if (view.getId() == R.id.img_back) {
            onBackPressed();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.detaiFragment.onRelease();
    }
}
