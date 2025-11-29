package com.one.tomato.mvp.p080ui.game.adapter;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameTypeScrollAdapter$convert$1 */
/* compiled from: GameTypeScrollAdapter.kt */
final class GameTypeScrollAdapter$convert$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ GameTypeScrollAdapter this$0;

    GameTypeScrollAdapter$convert$1(GameTypeScrollAdapter gameTypeScrollAdapter) {
        this.this$0 = gameTypeScrollAdapter;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
            throw null;
        } else if (AppUtil.isFastClick(valueOf.intValue(), 3000)) {
            ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
        } else {
            Intrinsics.checkExpressionValueIsNotNull(baseQuickAdapter, "adapter");
            Object obj = baseQuickAdapter.getData().get(i);
            if (obj != null) {
                SubGamesBean subGamesBean = (SubGamesBean) obj;
                GameUtils.INSTANCE.saveGameBean(subGamesBean);
                String adType = subGamesBean.getAdType();
                if (adType != null && adType.hashCode() == 55 && adType.equals("7")) {
                    ArrayList arrayList = new ArrayList();
                    List<Object> data = baseQuickAdapter.getData();
                    if (data != null) {
                        Iterator it = ((ArrayList) data).iterator();
                        while (it.hasNext()) {
                            SubGamesBean subGamesBean2 = (SubGamesBean) it.next();
                            Intrinsics.checkExpressionValueIsNotNull(subGamesBean2, "its");
                            subGamesBean2.setSelector(false);
                            if (Intrinsics.areEqual(subGamesBean2.getAdType(), "7")) {
                                if (Intrinsics.areEqual(subGamesBean2.getAdGameId(), subGamesBean.getAdGameId())) {
                                    subGamesBean2.setSelector(true);
                                }
                                arrayList.add(subGamesBean2);
                            }
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.one.tomato.entity.db.SubGamesBean> /* = java.util.ArrayList<com.one.tomato.entity.db.SubGamesBean> */");
                }
                GameUtils gameUtils = GameUtils.INSTANCE;
                Context access$getMContext$p = GameTypeScrollAdapter.access$getMContext$p(this.this$0);
                Intrinsics.checkExpressionValueIsNotNull(access$getMContext$p, "mContext");
                gameUtils.clickGame(access$getMContext$p, subGamesBean);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.db.SubGamesBean");
        }
    }
}
