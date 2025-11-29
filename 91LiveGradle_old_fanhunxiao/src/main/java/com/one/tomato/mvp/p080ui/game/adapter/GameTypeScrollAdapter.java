package com.one.tomato.mvp.p080ui.game.adapter;

import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.GameTypeData;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.totfq.liverr.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameTypeScrollAdapter */
/* compiled from: GameTypeScrollAdapter.kt */
public final class GameTypeScrollAdapter extends BaseQuickAdapter<GameTypeData, BaseViewHolder> {
    private Functions<Unit> callDeleteItem;

    public GameTypeScrollAdapter() {
        super((int) R.layout.game_type_all_item);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GameTypeData gameTypeData) {
        String str;
        ArrayList<SubGamesBean> arrayList = null;
        RecyclerView recyclerView = baseViewHolder != null ? (RecyclerView) baseViewHolder.getView(R.id.recycler_view) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_title) : null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image_delete) : null;
        if (textView != null) {
            if (gameTypeData == null || (str = gameTypeData.getAdName()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(this.mContext);
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_14);
        builder.setVerticalSpan(R.dimen.dimen_14);
        GridItemDecoration build = builder.build();
        if ((recyclerView != null ? recyclerView.getItemDecorationCount() : 0) <= 0 && recyclerView != null) {
            recyclerView.addItemDecoration(build);
        }
        GameTypeAllSubAdapter gameTypeAllSubAdapter = new GameTypeAllSubAdapter(this.mContext, recyclerView);
        if (Intrinsics.areEqual(gameTypeData != null ? gameTypeData.getAdLogoType() : null, "1")) {
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
            }
        } else if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(gameTypeAllSubAdapter);
        }
        if (gameTypeData != null) {
            arrayList = gameTypeData.getSubGames();
        }
        gameTypeAllSubAdapter.setNewData(arrayList);
        gameTypeAllSubAdapter.setEnableLoadMore(false);
        gameTypeAllSubAdapter.setOnItemClickListener(new GameTypeScrollAdapter$convert$1(this));
        if (imageView != null) {
            imageView.setOnClickListener(new GameTypeScrollAdapter$convert$2(this, gameTypeData));
        }
    }
}
