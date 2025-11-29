package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.content.Context;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaHotCompilationDetailActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.CinemaHomeAdapter */
/* compiled from: CinemaHomeAdapter.kt */
public final class CinemaHomeAdapter extends BaseRecyclerViewAdapter<CinemaBean> {
    public CinemaHomeAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_hot_compilation, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CinemaBean cinemaBean) {
        String str;
        super.convert(baseViewHolder, (Object) cinemaBean);
        ArrayList<PostList> arrayList = null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_title) : null;
        RecyclerView recyclerView = baseViewHolder != null ? (RecyclerView) baseViewHolder.getView(R.id.recycler_view_hot) : null;
        if (textView != null) {
            if (cinemaBean == null || (str = cinemaBean.getAlbumName()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        }
        CinemaHotDetailAdapter cinemaHotDetailAdapter = new CinemaHotDetailAdapter(this.mContext, recyclerView);
        if (recyclerView != null) {
            recyclerView.setAdapter(cinemaHotDetailAdapter);
        }
        if (cinemaBean != null) {
            arrayList = cinemaBean.getMovies();
        }
        cinemaHotDetailAdapter.setNewData(arrayList);
        cinemaHotDetailAdapter.setEnableLoadMore(false);
        if (baseViewHolder != null) {
            baseViewHolder.addOnClickListener(R.id.text_more);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        String str;
        super.onRecyclerItemChildClick(baseQuickAdapter, view, i);
        Object obj = null;
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.text_more) {
            if (baseQuickAdapter != null) {
                obj = baseQuickAdapter.getItem(i);
            }
            CinemaBean cinemaBean = (CinemaBean) obj;
            CinemaHotCompilationDetailActivity.Companion companion = CinemaHotCompilationDetailActivity.Companion;
            Context context = this.mContext;
            int id = cinemaBean != null ? cinemaBean.getId() : 0;
            if (cinemaBean == null || (str = cinemaBean.getAlbumName()) == null) {
                str = "";
            }
            companion.startAct(context, id, str);
        }
    }
}
