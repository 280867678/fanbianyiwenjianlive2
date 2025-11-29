package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.PromotionLevelPanelView;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.PromotionShareActivity_ViewBinding */
/* loaded from: classes6.dex */
public class PromotionShareActivity_ViewBinding implements Unbinder {
    private PromotionShareActivity target;

    @UiThread
    public PromotionShareActivity_ViewBinding(PromotionShareActivity promotionShareActivity) {
        this(promotionShareActivity, promotionShareActivity.getWindow().getDecorView());
    }

    @UiThread
    public PromotionShareActivity_ViewBinding(PromotionShareActivity promotionShareActivity, View view) {
        this.target = promotionShareActivity;
        promotionShareActivity.sbUserTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5753R.C5758id.sb_user_title, "field 'sbUserTitle'", StatusBar.class);
        promotionShareActivity.tvUserTipsPerson = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_tips_person, "field 'tvUserTipsPerson'", TextView.class);
        promotionShareActivity.pvUserView = (PromotionLevelPanelView) Utils.findRequiredViewAsType(view, C5753R.C5758id.pv_user_view, "field 'pvUserView'", PromotionLevelPanelView.class);
        promotionShareActivity.rvUserTask = (RecyclerView) Utils.findRequiredViewAsType(view, C5753R.C5758id.rv_user_task, "field 'rvUserTask'", RecyclerView.class);
        promotionShareActivity.llUserDayTask = (LinearLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.ll_user_day_task, "field 'llUserDayTask'", LinearLayout.class);
        promotionShareActivity.rvUserFunction = (RecyclerView) Utils.findRequiredViewAsType(view, C5753R.C5758id.rv_user_function, "field 'rvUserFunction'", RecyclerView.class);
        promotionShareActivity.svUserPromotion = (NestedScrollView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_user_promotion, "field 'svUserPromotion'", NestedScrollView.class);
        promotionShareActivity.ivCopyLink = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.iv_copy_link, "field 'ivCopyLink'", TextView.class);
        promotionShareActivity.ivScanCode = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.iv_scan_code, "field 'ivScanCode'", TextView.class);
        promotionShareActivity.llUserTask = (LinearLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.ll_user_task, "field 'llUserTask'", LinearLayout.class);
        promotionShareActivity.mTvWatchMax = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_watch_max, "field 'mTvWatchMax'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PromotionShareActivity promotionShareActivity = this.target;
        if (promotionShareActivity != null) {
            this.target = null;
            promotionShareActivity.sbUserTitle = null;
            promotionShareActivity.tvUserTipsPerson = null;
            promotionShareActivity.pvUserView = null;
            promotionShareActivity.rvUserTask = null;
            promotionShareActivity.llUserDayTask = null;
            promotionShareActivity.rvUserFunction = null;
            promotionShareActivity.svUserPromotion = null;
            promotionShareActivity.ivCopyLink = null;
            promotionShareActivity.ivScanCode = null;
            promotionShareActivity.llUserTask = null;
            promotionShareActivity.mTvWatchMax = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
