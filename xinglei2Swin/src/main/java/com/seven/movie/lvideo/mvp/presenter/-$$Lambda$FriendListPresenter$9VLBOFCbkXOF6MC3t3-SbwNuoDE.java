package com.seven.movie.lvideo.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FriendListPresenter$9VLBOFCbkXOF6MC3t3-SbwNuoDE implements BaseQuickAdapter$OnItemChildClickListener {
    private final /* synthetic */ FriendListPresenter f$0;

    public /* synthetic */ -$$Lambda$FriendListPresenter$9VLBOFCbkXOF6MC3t3-SbwNuoDE(FriendListPresenter friendListPresenter) {
        this.f$0 = friendListPresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f$0.lambda$initOnClick$0$FriendListPresenter(baseQuickAdapter, view, i);
    }
}
