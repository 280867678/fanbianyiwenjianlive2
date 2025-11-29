package com.one.tomato.mvp.p080ui.game.view;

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

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$3 */
/* compiled from: GameTabHeadView.kt */
public final class GameTabHeadView$initView$3 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ GameTabHeadView this$0;

    GameTabHeadView$initView$3(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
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
                Context context = this.this$0.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                gameUtils.clickGame(context, subGamesBean);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.db.SubGamesBean");
        }
    }
}
