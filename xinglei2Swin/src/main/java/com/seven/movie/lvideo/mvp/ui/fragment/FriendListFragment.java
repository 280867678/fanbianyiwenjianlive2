package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerFriendListComponent;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$View;
import com.seven.movie.lvideo.mvp.presenter.FriendListPresenter;

public class FriendListFragment extends HLWBasePageFragment<FriendListPresenter> implements FriendListContract$View {
    int type;

    public void setData(@Nullable Object obj) {
    }

    public static FriendListFragment newInstance() {
        Fragment friendListFragment = new FriendListFragment();
        friendListFragment.setArguments(new Bundle());
        return friendListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerFriendListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public void setType(int i) {
        this.type = i;
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_friend_list, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity(this.type == 0 ? "还没有关注任何人" : "还没有粉丝"));
        }
    }
}
