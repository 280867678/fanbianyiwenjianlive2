package com.one.tomato.mvp.ui.game.view;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.entity.RegisterGiftBean;
import com.one.tomato.entity.db.SubGamesBean;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.game.adapter.GameRecentAdapter;
import com.one.tomato.mvp.ui.login.view.RegisterActivity;
import com.one.tomato.ui.recharge.RechargeActivity;
import com.one.tomato.ui.recharge.RechargeExGameActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameTabHeadView.kt */
/* loaded from: classes3.dex */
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
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RechargeActivity.Companion companion = RechargeActivity.Companion;
                    Context context = GameTabHeadView.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    companion.startActivity(context);
                }
            });
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_exchange);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RechargeExGameActivity.Companion companion = RechargeExGameActivity.Companion;
                    Context context = GameTabHeadView.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    companion.startActivity(context);
                }
            });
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
            gameRecentAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$3
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> adapter, View view, int i) {
                    Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
                    if (valueOf == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (AppUtil.isFastClick(valueOf.intValue(), 3000)) {
                        ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
                        Object obj = adapter.getData().get(i);
                        if (obj != null) {
                            SubGamesBean subGamesBean = (SubGamesBean) obj;
                            String adType = subGamesBean.getAdType();
                            if (adType != null && adType.hashCode() == 55 && adType.equals("7")) {
                                ArrayList arrayList = new ArrayList();
                                List<Object> data = adapter.getData();
                                if (data != null) {
                                    Iterator it2 = ((ArrayList) data).iterator();
                                    while (it2.hasNext()) {
                                        SubGamesBean its = (SubGamesBean) it2.next();
                                        Intrinsics.checkExpressionValueIsNotNull(its, "its");
                                        its.setSelector(false);
                                        if (Intrinsics.areEqual(its.getAdType(), "7")) {
                                            if (Intrinsics.areEqual(its.getAdGameId(), subGamesBean.getAdGameId())) {
                                                its.setSelector(true);
                                            }
                                            arrayList.add(its);
                                        }
                                    }
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.one.tomato.entity.db.SubGamesBean> /* = java.util.ArrayList<com.one.tomato.entity.db.SubGamesBean> */");
                            }
                            GameUtils gameUtils = GameUtils.INSTANCE;
                            Context context = GameTabHeadView.this.getContext();
                            Intrinsics.checkExpressionValueIsNotNull(context, "context");
                            gameUtils.clickGame(context, subGamesBean);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.db.SubGamesBean");
                    }
                }
            });
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_gift);
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RegisterGiftBean registerGiftBean;
                    RegisterGiftBean registerGiftBean2;
                    registerGiftBean = GameTabHeadView.this.registerGift;
                    if (registerGiftBean == null) {
                        RegisterActivity.Companion companion = RegisterActivity.Companion;
                        Context context = GameTabHeadView.this.getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        companion.startActivity(context);
                    }
                    registerGiftBean2 = GameTabHeadView.this.registerGift;
                    if (registerGiftBean2 != null && registerGiftBean2.isCanGetMoney()) {
                        ToastUtil.showCenterToast("进入游戏后自动发放");
                    }
                }
            });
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
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initGame$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) GameTabHeadView.this._$_findCachedViewById(R$id.relate_recent);
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(8);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) GameTabHeadView.this._$_findCachedViewById(R$id.recycler_view_recent);
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                    GameUtils.INSTANCE.deleteGameBean();
                }
            });
        }
    }

    private final void requestRegisterGift() {
        ApiImplService.Companion.getApiImplService().requestRegisterGift(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<RegisterGiftBean>() { // from class: com.one.tomato.mvp.ui.game.view.GameTabHeadView$requestRegisterGift$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(RegisterGiftBean registerGiftBean) {
                if (registerGiftBean == null || !registerGiftBean.isCanGetMoney()) {
                    TextView textView = (TextView) GameTabHeadView.this._$_findCachedViewById(R$id.text_gift);
                    if (textView != null) {
                        textView.setVisibility(8);
                        return;
                    }
                    return;
                }
                GameTabHeadView.this.registerGift = registerGiftBean;
                TextView textView2 = (TextView) GameTabHeadView.this._$_findCachedViewById(R$id.text_gift);
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = (TextView) GameTabHeadView.this._$_findCachedViewById(R$id.text_gift);
                if (textView3 != null) {
                    textView3.setText(AppUtil.getString(R.string.game_gift));
                }
            }
        });
    }
}
