package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import com.one.tomato.entity.MineItem;
import com.one.tomato.mvp.p080ui.download.view.VideoDownloadActivity;
import com.one.tomato.mvp.p080ui.mine.adapter.MineGridAdapter;
import com.one.tomato.p083ui.income.IncomeCenterActivity;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.p083ui.recharge.RechargeExGameActivity;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$initMineGridAdapter$1 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$initMineGridAdapter$1 implements MineGridAdapter.MineGridAdapterListener {
    final /* synthetic */ MineTabFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MineTabFragment$initMineGridAdapter$1(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    @Override // com.one.tomato.mvp.p080ui.mine.adapter.MineGridAdapter.MineGridAdapterListener
    public void onItemClick(int i) {
        String str;
        MineItem mineItem = (MineItem) MineTabFragment.access$getMineGridAdapter$p(this.this$0).getItem(i);
        if (mineItem != null) {
            str = mineItem.tag;
        } else {
            str = null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1184259671:
                    if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                        IncomeCenterActivity.Companion companion = IncomeCenterActivity.Companion;
                        Context context = this.this$0.getMContext();
                        if (context != null) {
                            companion.startActivity(context);
                            return;
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        return;
                    }
                case -806191449:
                    if (str.equals("recharge")) {
                        RechargeActivity.Companion companion2 = RechargeActivity.Companion;
                        Context context2 = this.this$0.getMContext();
                        if (context2 != null) {
                            companion2.startActivity(context2);
                            return;
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        return;
                    }
                case 3322092:
                    if (str.equals("live")) {
                        TomatoLiveSDKUtils.getSingleton().startMyLiveActivity(this.this$0.getMContext());
                        return;
                    }
                    return;
                case 94416770:
                    if (str.equals("cache")) {
                        VideoDownloadActivity.Companion companion3 = VideoDownloadActivity.Companion;
                        Context context3 = this.this$0.getMContext();
                        if (context3 != null) {
                            companion3.startActivity(context3);
                            return;
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        return;
                    }
                case 1989774883:
                    if (str.equals("exchange")) {
                        RechargeExGameActivity.Companion companion4 = RechargeExGameActivity.Companion;
                        Context context4 = this.this$0.getMContext();
                        if (context4 != null) {
                            companion4.startActivity(context4);
                            return;
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        return;
                    }
                default:
                    return;
            }
        }
    }
}
