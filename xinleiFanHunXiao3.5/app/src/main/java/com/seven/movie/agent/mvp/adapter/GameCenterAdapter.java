package com.seven.movie.agent.mvp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class GameCenterAdapter extends HLWBaseAdapter<GameCenterListp, HLWBaseViewHolder> {
    private GameAdAdapter mGameAdAdapter;
    private GameAdapter mGameAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    private OnChildItemClickListener mOnChildItemClickListener;
    private RecyclerView mRvList;

    /* loaded from: classes9.dex */
    public interface OnChildItemClickListener {
        void getGameData(Gamep gamep);

        void getGameGifts(GameGiftp gameGiftp);
    }

    public GameCenterAdapter() {
        super(C3715R.C3722layout.item_game_center);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, GameCenterListp gameCenterListp) {
        hLWBaseViewHolder.setText(C3715R.C3720id.tv_name, gameCenterListp.getBookmarkName());
        if (StringUtils.emptyString(gameCenterListp.getPlatformCode()).equals(Gamep.GAME_AD)) {
            initRecyclerViewAd(hLWBaseViewHolder, gameCenterListp);
        } else {
            initRecyclerView(hLWBaseViewHolder, gameCenterListp);
        }
    }

    public void setOnChildItemClickListener(OnChildItemClickListener onChildItemClickListener) {
        this.mOnChildItemClickListener = onChildItemClickListener;
    }

    public void initRecyclerView(HLWBaseViewHolder hLWBaseViewHolder, GameCenterListp gameCenterListp) {
        this.mGameAdapter = new GameAdapter();
        this.mLayoutManager = new GridLayoutManager(this.mContext, 2) { // from class: com.seven.movie.agent.mvp.adapter.GameCenterAdapter.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvList = (RecyclerView) hLWBaseViewHolder.getView(C3715R.C3720id.rv_game);
        this.mRvList.setHasFixedSize(true);
        this.mRvList.setLayoutManager(this.mLayoutManager);
        this.mRvList.setAdapter(this.mGameAdapter);
        this.mGameAdapter.bindToRecyclerView(this.mRvList);
        this.mGameAdapter.setBookMarkType(gameCenterListp.getBookmarkType());
        if (gameCenterListp.getGames() == null || gameCenterListp.getGames().size() <= 0) {
            this.mGameAdapter.setNewData(new ArrayList());
        } else {
            this.mGameAdapter.setNewData(gameCenterListp.getGames());
        }
        this.mGameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.adapter.GameCenterAdapter.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (GameCenterAdapter.this.mOnChildItemClickListener != null) {
                    GameCenterAdapter.this.mOnChildItemClickListener.getGameData(((GameAdapter) baseQuickAdapter).getData().get(i));
                }
            }
        });
    }

    public void initRecyclerViewAd(HLWBaseViewHolder hLWBaseViewHolder, GameCenterListp gameCenterListp) {
        this.mGameAdAdapter = new GameAdAdapter();
        this.mLayoutManager = new LinearLayoutManager(this.mContext) { // from class: com.seven.movie.agent.mvp.adapter.GameCenterAdapter.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvList = (RecyclerView) hLWBaseViewHolder.getView(C3715R.C3720id.rv_game);
        this.mRvList.setHasFixedSize(true);
        this.mRvList.setLayoutManager(this.mLayoutManager);
        this.mRvList.setAdapter(this.mGameAdAdapter);
        this.mGameAdAdapter.bindToRecyclerView(this.mRvList);
        boolean z = false;
        if (gameCenterListp.getGameGiftp() == null || gameCenterListp.getGameGiftp().size() <= 0) {
            this.mGameAdAdapter.setNewData(new ArrayList());
        } else {
            this.mGameAdAdapter.setNewData(getGameGifts(gameCenterListp.getGameGiftp()));
            if (gameCenterListp.getGameGiftp().size() > 0) {
                z = true;
            }
        }
        this.mGameAdAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.adapter.GameCenterAdapter.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (GameCenterAdapter.this.mOnChildItemClickListener != null) {
                    GameCenterAdapter.this.mOnChildItemClickListener.getGameGifts(((GameAdAdapter) baseQuickAdapter).getData().get(i));
                }
            }
        });
        if (z) {
            this.mGameAdAdapter.addFooterView(getFootView());
        }
    }

    public View getFootView() {
        View inflate = LayoutInflater.from(this.mContext).inflate(C3715R.C3722layout.item_game_foot_view, (ViewGroup) null, false);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this.mContext, 32.0f));
        inflate.setLayoutParams(layoutParams);
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 8.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(this.mContext, 6.0f);
        layoutParams.setMargins(dpToPixel, dpToPixel2, dpToPixel, dpToPixel2);
        inflate.setOnClickListener($$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s.INSTANCE);
        return inflate;
    }

    public List<GameGiftp> getGameGifts(List<GameGiftp> list) {
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            arrayList.add(list.get(i));
        }
        return arrayList;
    }
}
