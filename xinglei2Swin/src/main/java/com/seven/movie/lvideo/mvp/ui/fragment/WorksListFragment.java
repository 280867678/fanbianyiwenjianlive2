package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.SearchBtnView;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.search.service.SearchListener;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerWorksListComponent;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$View;
import com.seven.movie.lvideo.mvp.presenter.WorksListPresenter;
import org.jetbrains.annotations.NotNull;

public class WorksListFragment extends HLWBasePageFragment<WorksListPresenter> implements WorksListContract$View {
    @BindView(2131427628)
    HEditListView helvEditView;
    private boolean isOldTop;
    private int position = 0;
    private RefreshTotalNumListener refreshListener;
    @BindView(2131428127)
    LinearLayout rlContent;
    @BindView(2131428221)
    SearchBtnView searchBtnView;
    private String searchText = "";
    @BindView(2131428648)
    TextView tvUpdata;
    int type;

    public void setData(@Nullable Object obj) {
        if (obj != null) {
        }
    }

    public static WorksListFragment newInstance() {
        Fragment worksListFragment = new WorksListFragment();
        worksListFragment.setArguments(new Bundle());
        return worksListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerWorksListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_works_list, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        this.tvUpdata.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (StartActivityUtils.isLogin() != null) {
                    ((WorksListPresenter) WorksListFragment.this.mPresenter).uploadConfig();
                }
            }
        });
        int i = 8;
        this.ptrRecyclerView.clipPaddingTop(8);
        TextView textView = this.tvUpdata;
        if (SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
            i = 0;
        }
        textView.setVisibility(i);
        this.searchBtnView.setListener(new SearchListener() {
            public void searchText(@NotNull String str) {
                WorksListFragment.this.searchText = str;
                ((WorksListPresenter) WorksListFragment.this.mPresenter).searchText(str);
            }

            public void searchEmpty() {
                ((WorksListPresenter) WorksListFragment.this.mPresenter).searchText("");
            }
        });
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setStatusAndTop(boolean z, boolean z2) {
        if (z2 && this.type == 0) {
            this.isOldTop = true;
            ((WorksListPresenter) this.mPresenter).setTop(true);
            this.tvUpdata.setVisibility(8);
        } else if (z2 || this.type || !this.isOldTop) {
            if (z) {
                this.helvEditView.showEdit();
            } else {
                this.helvEditView.cancelEdit();
            }
            if (z) {
                this.tvUpdata.setVisibility(8);
            } else if (SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
                this.tvUpdata.setVisibility(0);
            } else {
                this.tvUpdata.setVisibility(8);
            }
        } else {
            this.isOldTop = false;
            ((WorksListPresenter) this.mPresenter).setTop(false);
            if (SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
                this.tvUpdata.setVisibility(0);
            } else {
                this.tvUpdata.setVisibility(8);
            }
        }
    }

    public int getDataSize() {
        return this.mAdapter.getData().size();
    }

    public void refreshList() {
        ((WorksListPresenter) this.mPresenter).refreshList();
    }

    public void setEditOperation(IEditOperation iEditOperation) {
        if (iEditOperation != null) {
            this.helvEditView.setEditOperation(iEditOperation);
        }
    }

    public void showDeleteSuccess() {
        this.helvEditView.showEdit();
    }

    public void showItemSelectState() {
        this.helvEditView.showSelectView();
    }

    public RefreshTotalNumListener getRefreshTotalNumListener() {
        return this.refreshListener;
    }

    public void showSearchText() {
        this.searchBtnView.setVisibility(0);
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            int i = this.type;
            if (i == 0) {
                holder.withData(new LoadEntity("您还没有作品"));
            } else if (i == 1) {
                holder.withData(new LoadEntity("您还没有待审核的视频"));
            } else if (getArguments().getInt("video_type") == 1) {
                this.mGloadingHolder.withData(new LoadEntity("当前无下架长视频"));
            } else {
                this.mGloadingHolder.withData(new LoadEntity("当前无下架短视频"));
            }
        }
    }

    public void setRefreshListener(RefreshTotalNumListener refreshTotalNumListener) {
        this.refreshListener = refreshTotalNumListener;
    }
}
