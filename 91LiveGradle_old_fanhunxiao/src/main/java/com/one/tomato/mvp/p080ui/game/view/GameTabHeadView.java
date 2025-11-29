package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.RegisterGiftBean;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.game.adapter.GameRecentAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView */
/* compiled from: GameTabHeadView.kt */
public final class GameTabHeadView extends RelativeLayout {
    private HashMap _$_findViewCache;
    private GameRecentAdapter adapter;
    private RegisterGiftBean registerGift;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public GameTabHeadView(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.game_head_view, this);
        initView();
    }

    private final void initView() {
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_wallet);
        if (textView != null) {
            textView.setOnClickListener(new GameTabHeadView$initView$1(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_exchange);
        if (textView2 != null) {
            textView2.setOnClickListener(new GameTabHeadView$initView$2(this));
        }
        this.adapter = new GameRecentAdapter(getContext(), (RecyclerView) _$_findCachedViewById(R$id.recycler_view_recent));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_recent);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_recent);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        GameRecentAdapter gameRecentAdapter = this.adapter;
        if (gameRecentAdapter != null) {
            gameRecentAdapter.setOnItemClickListener(new GameTabHeadView$initView$3(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_gift);
        if (textView3 != null) {
            textView3.setOnClickListener(new GameTabHeadView$initView$4(this));
        }
        initGame();
        refreshLogin();
    }

    public final void refreshLogin() {
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        if (userInfo.getUserType() == 2) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.text_gift);
            if (textView != null) {
                textView.setVisibility(8);
            }
            requestRegisterGift();
            return;
        }
        this.registerGift = null;
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_gift);
        if (textView2 != null) {
            textView2.setText(AppUtil.getString(R.string.game_register_gift_3));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_gift);
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
    }

    private final void initGame() {
        ArrayList<SubGamesBean> gameBean = GameUtils.INSTANCE.getGameBean();
        if (gameBean.size() > 0) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_recent);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_recent);
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            GameRecentAdapter gameRecentAdapter = this.adapter;
            if (gameRecentAdapter != null) {
                gameRecentAdapter.setNewData(gameBean);
            }
            GameRecentAdapter gameRecentAdapter2 = this.adapter;
            if (gameRecentAdapter2 != null) {
                gameRecentAdapter2.setEnableLoadMore(false);
            }
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.text_delete);
        if (imageView != null) {
            imageView.setOnClickListener(new GameTabHeadView$initGame$1(this));
        }
    }

    private final void requestRegisterGift() {
        ApiImplService.Companion.getApiImplService().requestRegisterGift(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new GameTabHeadView$requestRegisterGift$1(this));
    }
}
