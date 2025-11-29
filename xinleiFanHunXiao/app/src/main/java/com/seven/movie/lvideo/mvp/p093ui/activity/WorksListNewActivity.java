package com.seven.movie.lvideo.mvp.p093ui.activity;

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
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.p051ms.banner.view.BannerViewPager;
import com.seven.movie.common.base.EditorBaseFragment;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.UploadView;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TopSetListener;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLVideoWorksFragment;
import com.seven.movie.lvideo.mvp.presenter.WorksListNewPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerWorksListNewComponent;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.LVideo.LVIDEO_WORKS_NEW_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity */
/* loaded from: classes2.dex */
public class WorksListNewActivity extends HLWBaseActivity<WorksListNewPresenter> implements WorksListNewContract.View {
    @BindView(2131427699)
    ImageView ivBack;
    private HistoryFragmentAdapter mNormalFragmentAdapter;
    private PopupWindowService popupWindowService;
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
    private boolean isEdit = false;
    private int position = 0;
    private String longSearchText = "";
    private String shortSearchText = "";

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWorksListNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ImmersionBar.with(this).statusBarView(this.vStatus).statusBarDarkFont(true, 0.2f).init();
        this.viewpager.setScrollable(false);
        initUploadView();
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.-$$Lambda$WorksListNewActivity$NR8SyKrv4TZfX-c4qVA6y9AEJ8Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorksListNewActivity.this.lambda$initWidget$0$WorksListNewActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initWidget$0$WorksListNewActivity(View view) {
        onLeftTitleClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((WorksListNewPresenter) this.mPresenter).initIntent(intent);
        this.position = ((WorksListNewPresenter) this.mPresenter).getCurrentPosition();
        this.viewpager.setCurrentItem(this.position);
        EventBus.getDefault().post(Boolean.valueOf(((WorksListNewPresenter) this.mPresenter).isShortVideo()), EventBusHub.JUMP_TO_REVIEW);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.fragment_works_list_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void setViewPager(List<Fragment> list, String[] strArr) {
        this.mNormalFragmentAdapter = new HistoryFragmentAdapter(getSupportFragmentManager(), list, strArr);
        this.viewpager.setAdapter(this.mNormalFragmentAdapter);
        this.smLayout.setViewPager(this.viewpager);
        this.viewpager.setOffscreenPageLimit(3);
        if (list.size() > 1) {
            this.position = ((WorksListNewPresenter) this.mPresenter).getCurrentPosition();
            this.viewpager.setCurrentItem(this.position);
        }
        this.smLayout.setOnTabClickListener(new SmartTabLayout.OnTabClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity.1
            @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.OnTabClickListener
            public void onTabClicked(int i) {
                WorksListNewActivity.this.position = i;
                WorksListNewActivity.this.setStatus(false, false);
            }
        });
    }

    public void initUploadView() {
        this.upView.setOnUploadClickListener(new UploadView.UploadListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity.2
            @Override // com.seven.movie.commonres.widget.UploadView.UploadListener
            public void cancelUpload() {
                ((WorksListNewPresenter) ((BaseActivity) WorksListNewActivity.this).mPresenter).cancelUpload();
            }

            @Override // com.seven.movie.commonres.widget.UploadView.UploadListener
            public void retryUpload() {
                ((WorksListNewPresenter) ((BaseActivity) WorksListNewActivity.this).mPresenter).retryUpload();
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void setData(UploadTask uploadTask) {
        showUploadView(true);
        this.upView.setData(uploadTask);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void setBarProgress(int i) {
        this.upView.setProgress(i);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void setSuccess() {
        showUploadView(false);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void showUploadView(boolean z) {
        this.upView.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public BannerViewPager getBannerViewPager() {
        return this.viewpager;
    }

    @OnClick({2131428459})
    public void onClick(View view) {
        if (view.getId() == C4721R.C4726id.tv_edit && getDataSize() != 0 && !showSetTop()) {
            this.isEdit = !this.isEdit;
            setStatus(this.isEdit, false);
        }
    }

    public boolean showSetTop() {
        int i = this.position;
        if ((i != 0 && i != 1) || getPosition() != 0 || this.isEdit) {
            return false;
        }
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        this.popupWindowService.topSetView(this, this.tvEdit, new C48923());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.lvideo.mvp.ui.activity.WorksListNewActivity$3 */
    /* loaded from: classes14.dex */
    public class C48923 implements TopSetListener {
        C48923() {
        }

        @Override // com.seven.movie.commonservice.dialog.service.TopSetListener
        public void onDelete() {
            WorksListNewActivity worksListNewActivity = WorksListNewActivity.this;
            worksListNewActivity.isEdit = !worksListNewActivity.isEdit;
            WorksListNewActivity worksListNewActivity2 = WorksListNewActivity.this;
            worksListNewActivity2.setStatus(worksListNewActivity2.isEdit, false);
        }

        @Override // com.seven.movie.commonservice.dialog.service.TopSetListener
        public void onSetTop() {
            if (!SessionManager.getDefault().isSVIPUP()) {
                WorksListNewActivity.this.popupWindowService.centerPopupChoose(WorksListNewActivity.this, "成为【超级VIP】即可置顶视频", "去购买", $$Lambda$WorksListNewActivity$3$RzMdj88SezXpzFBmO00B3Kb_vr4.INSTANCE, "取消", null);
                return;
            }
            WorksListNewActivity worksListNewActivity = WorksListNewActivity.this;
            worksListNewActivity.isEdit = !worksListNewActivity.isEdit;
            WorksListNewActivity worksListNewActivity2 = WorksListNewActivity.this;
            worksListNewActivity2.setStatus(worksListNewActivity2.isEdit, true);
        }
    }

    public int getDataSize() {
        Fragment fragment = ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        if (fragment instanceof MyLVideoWorksFragment) {
            return ((MyLVideoWorksFragment) fragment).getDataSize();
        }
        if (fragment instanceof EditorBaseFragment) {
            return ((EditorBaseFragment) fragment).getDataSize();
        }
        return 0;
    }

    public int getPosition() {
        Fragment fragment = ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        if (fragment instanceof MyLVideoWorksFragment) {
            return ((MyLVideoWorksFragment) fragment).getPosition();
        }
        return 1;
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListNewContract.View
    public void setStatus(boolean z, boolean z2) {
        this.isEdit = z;
        if (this.isEdit) {
            this.tvEdit.setText("取消");
            showUploadView(false);
        } else {
            this.tvEdit.setText("编辑");
            showUploadView(((WorksListNewPresenter) this.mPresenter).isShowUploadView());
        }
        Fragment fragment = ((WorksListNewPresenter) this.mPresenter).getFragments().get(this.position);
        if (fragment instanceof MyLVideoWorksFragment) {
            ((MyLVideoWorksFragment) fragment).setStatusAndTop(this.isEdit, z2);
        } else if (fragment instanceof EditorBaseFragment) {
            ((EditorBaseFragment) fragment).setData(Boolean.valueOf(this.isEdit));
        }
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public void setTitleEditState(int i) {
        if (this.position == i && getDataSize() == 0) {
            setStatus(false, false);
        }
    }
}
