package com.seven.movie.agent.mvp.adapter.provider;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.GameAdapter;
import com.seven.movie.agent.mvp.adapter.provider.GameCenterProvider;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0004J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\nJ\b\u0010\u0019\u001a\u00020\u0012H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/agent/mvp/adapter/provider/GameCenterProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/agent/mvp/model/req/MultiTypeData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mGameAdapter", "Lcom/seven/movie/agent/mvp/adapter/GameAdapter;", "mLayoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "mOnChildItemClickListener", "Lcom/seven/movie/agent/mvp/adapter/provider/GameCenterProvider$OnChildItemClickListener;", "mRvList", "Landroidx/recyclerview/widget/RecyclerView;", "convert", "", "holder", "data", "positoin", "", "initRecyclerView", "gameCenterp", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", TtmlNode.TAG_LAYOUT, "setOnChildItemClickListener", "onChildItemClickListener", "viewType", "OnChildItemClickListener", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class GameCenterProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    private GameAdapter mGameAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    private OnChildItemClickListener mOnChildItemClickListener;
    private RecyclerView mRvList;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/agent/mvp/adapter/provider/GameCenterProvider$OnChildItemClickListener;", "", "getGameData", "", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface OnChildItemClickListener {
        void getGameData(@NotNull Gamep gamep);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 5;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_game_center;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull MultiTypeData data, int i) {
        GameAdapter gameAdapter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getData() instanceof GameCenterListp) {
            Object data2 = data.getData();
            if (data2 != null) {
                GameCenterListp gameCenterListp = (GameCenterListp) data2;
                holder.setText(C3715R.C3720id.tv_name, gameCenterListp.getBookmarkName());
                initRecyclerView(holder, gameCenterListp);
                if (gameCenterListp.getGames() != null) {
                    List<Gamep> games = gameCenterListp.getGames();
                    if ((games != null ? games.size() : 0) > 0) {
                        GameAdapter gameAdapter2 = this.mGameAdapter;
                        if (gameAdapter2 != null) {
                            gameAdapter2.setNewData(gameCenterListp.getGames());
                        }
                        gameAdapter = this.mGameAdapter;
                        if (gameAdapter == null) {
                            gameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.adapter.provider.GameCenterProvider$convert$1
                                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i2) {
                                    GameCenterProvider.OnChildItemClickListener onChildItemClickListener;
                                    onChildItemClickListener = GameCenterProvider.this.mOnChildItemClickListener;
                                    if (onChildItemClickListener == null) {
                                        return;
                                    }
                                    if (baseQuickAdapter != null) {
                                        Gamep gamep = ((GameAdapter) baseQuickAdapter).getData().get(i2);
                                        Intrinsics.checkNotNullExpressionValue(gamep, "(baseQuickAdapter as GameAdapter).data[position]");
                                        onChildItemClickListener.getGameData(gamep);
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.agent.mvp.adapter.GameAdapter");
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                GameAdapter gameAdapter3 = this.mGameAdapter;
                if (gameAdapter3 != null) {
                    gameAdapter3.setNewData(new ArrayList());
                }
                gameAdapter = this.mGameAdapter;
                if (gameAdapter == null) {
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.GameCenterListp");
            }
        }
    }

    public final void setOnChildItemClickListener(@NotNull OnChildItemClickListener onChildItemClickListener) {
        Intrinsics.checkNotNullParameter(onChildItemClickListener, "onChildItemClickListener");
        this.mOnChildItemClickListener = onChildItemClickListener;
    }

    public final void initRecyclerView(@NotNull HLWBaseViewHolder holder, @NotNull GameCenterListp gameCenterp) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(gameCenterp, "gameCenterp");
        this.mGameAdapter = new GameAdapter();
        final Context context = this.mContext;
        this.mLayoutManager = new GridLayoutManager(context, 2) { // from class: com.seven.movie.agent.mvp.adapter.provider.GameCenterProvider$initRecyclerView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvList = (RecyclerView) holder.getView(C3715R.C3720id.rv_game);
        RecyclerView recyclerView = this.mRvList;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        RecyclerView recyclerView2 = this.mRvList;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.mLayoutManager);
        }
        RecyclerView recyclerView3 = this.mRvList;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mGameAdapter);
        }
        GameAdapter gameAdapter = this.mGameAdapter;
        if (gameAdapter != null) {
            gameAdapter.bindToRecyclerView(this.mRvList);
        }
        GameAdapter gameAdapter2 = this.mGameAdapter;
        if (gameAdapter2 != null) {
            gameAdapter2.setBookMarkType(gameCenterp.getBookmarkType());
        }
    }
}
