package com.seven.movie.community.mvp.ui.activity;

import android.widget.ImageView;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.ImmersionBar;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener.State;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityTagDetailActivity$initWidget$1", "Lcom/seven/movie/commonservice/community/listener/AppBarStateChangeListener;", "onStateChanged", "", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "state", "Lcom/seven/movie/commonservice/community/listener/AppBarStateChangeListener$State;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityTagDetailActivity$initWidget$1 extends AppBarStateChangeListener {
    final /* synthetic */ CommunityTagDetailActivity this$0;

    CommunityTagDetailActivity$initWidget$1(CommunityTagDetailActivity communityTagDetailActivity) {
        this.this$0 = communityTagDetailActivity;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull State state) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        Intrinsics.checkNotNullParameter(state, TransferTable.COLUMN_STATE);
        if (CommunityTagDetailActivity$WhenMappings.$EnumSwitchMapping$0[state.ordinal()] != 1) {
            ((ImageView) this.this$0._$_findCachedViewById(R.id.iv_back)).setImageResource(R$mipmap.common_nav_back_white);
            this.this$0.changeViewVisible(8);
            ImmersionBar.with(this.this$0).statusBarDarkFont(false).init();
            return;
        }
        ((ImageView) this.this$0._$_findCachedViewById(R.id.iv_back)).setImageResource(R$mipmap.common_nav_back_black);
        this.this$0.changeViewVisible(0);
        ImmersionBar.with(this.this$0).statusBarDarkFont(true, 0.2f).init();
    }
}
