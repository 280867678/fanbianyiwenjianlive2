package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.os.Bundle;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.one.tomato.entity.GameTaskItem;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment;
import com.one.tomato.mvp.p080ui.game.adapter.GameTaskItemAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTaskItemFragment */
/* compiled from: GameTaskItemFragment.kt */
public final class GameTaskItemFragment extends MvpBaseRecyclerViewFragment<IBaseView, MvpBasePresenter<IBaseView>, GameTaskItemAdapter, GameTaskItem.Task> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private String tabType = "";

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_item_game_task;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void loadMore() {
    }

    @Override // android.support.p002v4.app.Fragment, com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void refresh() {
    }

    /* renamed from: com.one.tomato.mvp.ui.game.view.GameTaskItemFragment$Companion */
    /* compiled from: GameTaskItemFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GameTaskItemFragment getInstance(String str) {
            Intrinsics.checkParameterIsNotNull(str, "tabType");
            GameTaskItemFragment gameTaskItemFragment = new GameTaskItemFragment();
            Bundle bundle = new Bundle();
            bundle.putString("tabType", str);
            gameTaskItemFragment.setArguments(bundle);
            return gameTaskItemFragment;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment, com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("tabType");
            Intrinsics.checkExpressionValueIsNotNull(string, "arguments!!.getString(\"tabType\")");
            this.tabType = string;
            super.initView();
            SmartRefreshLayout refreshLayout = getRefreshLayout();
            if (refreshLayout != null) {
                refreshLayout.setEnableRefresh(false);
                return;
            }
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        refresh();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewFragment
    public GameTaskItemAdapter createAdapter() {
        Context mContext = getMContext();
        if (mContext != null) {
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                return new GameTaskItemAdapter(mContext, recyclerView, this.tabType);
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public final void setData(ArrayList<GameTaskItem.Task> arrayList) {
        updateData(arrayList);
        GameTaskItemAdapter gameTaskItemAdapter = (GameTaskItemAdapter) getAdapter();
        if (gameTaskItemAdapter != null) {
            gameTaskItemAdapter.loadMoreEnd();
        }
    }
}
