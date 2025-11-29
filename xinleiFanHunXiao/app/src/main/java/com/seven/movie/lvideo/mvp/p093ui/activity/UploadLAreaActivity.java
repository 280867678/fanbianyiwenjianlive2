package com.seven.movie.lvideo.mvp.p093ui.activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.BaseCardAdapter;
import com.seven.movie.lvideo.mvp.presenter.UploadLAreaPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerUploadLAreaComponent;

@Route(path = RouterHub.LVideo.LVIDEO_UPLOADLAREA_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UploadLAreaActivity */
/* loaded from: classes14.dex */
public class UploadLAreaActivity extends HLWBasePageActivity<UploadLAreaPresenter> implements UploadLAreaContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerUploadLAreaComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4721R.C4728layout.activity_upload_larea;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(SessionManager.getDefault().getSessionBrand().isVideoUpFlag() ? "用户上传专区" : "大师典藏专区");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this, 2) { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadLAreaActivity.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new BaseCardAdapter.VideoGridInset(2, 2, this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4089Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("还没有视频\n快去拍摄精彩视频上传吧！"));
        }
    }
}
