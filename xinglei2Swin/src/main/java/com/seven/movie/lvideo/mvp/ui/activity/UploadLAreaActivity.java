package com.seven.movie.lvideo.mvp.ui.activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUploadLAreaComponent;
import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract$View;
import com.seven.movie.lvideo.mvp.presenter.UploadLAreaPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter.VideoGridInset;

@Route(path = "/little_video/UploadLAreaActivity")
public class UploadLAreaActivity extends HLWBasePageActivity<UploadLAreaPresenter> implements UploadLAreaContract$View {
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerUploadLAreaComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_upload_larea;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(SessionManager.getDefault().getSessionBrand().isVideoUpFlag() ? "用户上传专区" : "大师典藏专区");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this, 2) {
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset(2, 2, this));
    }

    protected void initWidget() {
        super.initWidget();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("还没有视频\n快去拍摄精彩视频上传吧！"));
        }
    }
}
