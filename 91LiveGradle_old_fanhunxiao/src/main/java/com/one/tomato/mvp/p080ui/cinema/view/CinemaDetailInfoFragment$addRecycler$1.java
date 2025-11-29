package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PostList;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$addRecycler$1 */
/* compiled from: CinemaDetailInfoFragment.kt */
public final class CinemaDetailInfoFragment$addRecycler$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ CinemaDetailInfoFragment this$0;

    CinemaDetailInfoFragment$addRecycler$1(CinemaDetailInfoFragment cinemaDetailInfoFragment) {
        this.this$0 = cinemaDetailInfoFragment;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        PostList postList = (PostList) (baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null);
        CinemaDetailActivity.Companion.startAct(this.this$0.getMContext(), postList != null ? postList.getId() : 0);
    }
}
