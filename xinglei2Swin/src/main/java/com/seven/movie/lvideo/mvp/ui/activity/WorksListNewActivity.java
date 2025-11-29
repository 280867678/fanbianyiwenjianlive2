package com.seven.movie.lvideo.mvp.ui.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.ms.banner.view.BannerViewPager;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.UploadView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerWorksListNewComponent;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$View;
import com.seven.movie.lvideo.mvp.presenter.WorksListNewPresenter;
import com.seven.movie.lvideo.mvp.ui.fragment.MyLVideoWorksFragment;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = "/little_video/WorksListNewActivity")
public class WorksListNewActivity extends HLWBaseActivity<WorksListNewPresenter> implements WorksListNewContract$View {
    private boolean isEdit = false;
    @BindView(2131427699)
    ImageView ivBack;
    private String longSearchText;
    private HistoryFragmentAdapter mNormalFragmentAdapter;
    private PopupWindowService popupWindowService;
    private int position = 0;
    private String shortSearchText;
    @BindView(2131428233)
    SmartTabLayout smLayout;
    @BindView(2131428459)
    TextView tvEdit;
    @BindView(2131428681)
    UploadView upView;
    @BindView(2131428697)
    View vStatus;
    @BindView(2131428732)
    BannerViewPager viewpager;

    public WorksListNewActivity() {
        String str = "";
        this.longSearchText = str;
        this.shortSearchText = str;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWorksListNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(this.vStatus).statusBarDarkFont(true, 0.2f).init();
        this.viewpager.setScrollable(false);
        initUploadView();
        this.ivBack.setOnClickListener(new -$$Lambda$WorksListNewActivity$NR8SyKrv4TZfX-c4qVA6y9AEJ8Q(this));
    }

    public /* synthetic */ void lambda$initWidget$0$WorksListNewActivity(View view) {
        onLeftTitleClick();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((WorksListNewPresenter) this.mPresenter).initIntent(intent);
        this.position = ((WorksListNewPresenter) this.mPresenter).getCurrentPosition();
        this.viewpager.setCurrentItem(this.position);
        EventBus.getDefault().post(Boolean.valueOf(((WorksListNewPresenter) this.mPresenter).isShortVideo()), EventBusHub.JUMP_TO_REVIEW);
    }

    protected int getLayoutId() {
        return R.layout.fragment_works_list_new;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void setViewPager(List<Fragment> list, String[] strArr) {
        this.mNormalFragmentAdapter = new HistoryFragmentAdapter(getSupportFragmentManager(), list, strArr);
        this.viewpager.setAdapter(this.mNormalFragmentAdapter);
        this.smLayout.setViewPager(this.viewpager);
        this.viewpager.setOffscreenPageLimit(3);
        if (list.size() > 1) {
            this.position = ((WorksListNewPresenter) this.mPresenter).getCurrentPosition();
            this.viewpager.setCurrentItem(this.position);
        }
        this.smLayout.setOnTabClickListener(new WorksListNewActivity$1(this));
    }

    public void initUploadView() {
        this.upView.setOnUploadClickListener(new WorksListNewActivity$2(this));
    }

    public void setData(UploadTask uploadTask) {
        showUploadView(true);
        this.upView.setData(uploadTask);
    }

    public void setBarProgress(int i) {
        this.upView.setProgress(i);
    }

    public void setSuccess() {
        showUploadView(false);
    }

    public void showUploadView(boolean z) {
        this.upView.setVisibility(z ? false : true);
    }

    public BannerViewPager getBannerViewPager() {
        return this.viewpager;
    }

    @OnClick({2131428459})
    public void onClick(View view) {
        if (view.getId() == R.id.tv_edit && getDataSize() != null && showSetTop() == null) {
            this.isEdit ^= 1;
            setStatus(this.isEdit, false);
        }
    }

    public boolean showSetTop() {
        int i = this.position;
        if ((i != 0 && i != 1) || getPosition() != 0 || this.isEdit) {
            return false;
        }
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        this.popupWindowService.topSetView(this, this.tvEdit, new WorksListNewActivity$3(this));
        return true;
    }

    public int getDataSize() {
        Fragment fragment = (Fragment) ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        if (fragment instanceof MyLVideoWorksFragment) {
            return ((MyLVideoWorksFragment) fragment).getDataSize();
        }
        return fragment instanceof EditorBaseFragment ? ((EditorBaseFragment) fragment).getDataSize() : 0;
    }

    public int getPosition() {
        Fragment fragment = (Fragment) ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        return fragment instanceof MyLVideoWorksFragment ? ((MyLVideoWorksFragment) fragment).getPosition() : 1;
    }

    public void setStatus(boolean z, boolean z2) {
        this.isEdit = z;
        if (this.isEdit) {
            this.tvEdit.setText("取消");
            showUploadView(false);
        } else {
            this.tvEdit.setText("编辑");
            showUploadView(((WorksListNewPresenter) this.mPresenter).isShowUploadView());
        }
        Fragment fragment = (Fragment) ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        if (fragment instanceof MyLVideoWorksFragment) {
            ((MyLVideoWorksFragment) fragment).setStatusAndTop(this.isEdit, z2);
        } else if (fragment instanceof EditorBaseFragment) {
            ((EditorBaseFragment) fragment).setData(Boolean.valueOf(this.isEdit));
        }
    }

    @Subscriber(tag = "title_edit_change")
    public void setTitleEditState(int i) {
        if (this.position == i && getDataSize() == 0) {
            setStatus(false, false);
        }
    }
}
