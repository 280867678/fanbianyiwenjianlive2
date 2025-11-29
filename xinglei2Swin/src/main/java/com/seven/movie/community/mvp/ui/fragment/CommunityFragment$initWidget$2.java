package com.seven.movie.community.mvp.ui.fragment;

import androidx.appcompat.widget.Toolbar;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.material.appbar.AppBarLayout;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener;
import com.seven.movie.commonservice.community.listener.AppBarStateChangeListener.State;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/community/mvp/ui/fragment/CommunityFragment$initWidget$2", "Lcom/seven/movie/commonservice/community/listener/AppBarStateChangeListener;", "onStateChanged", "", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "state", "Lcom/seven/movie/commonservice/community/listener/AppBarStateChangeListener$State;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityFragment$initWidget$2 extends AppBarStateChangeListener {
    final /* synthetic */ CommunityFragment this$0;

    CommunityFragment$initWidget$2(CommunityFragment communityFragment) {
        this.this$0 = communityFragment;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull State state) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        Intrinsics.checkNotNullParameter(state, TransferTable.COLUMN_STATE);
        Toolbar toolbar = (Toolbar) this.this$0._$_findCachedViewById(R.id.toolbar_title);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar_title");
        if (toolbar.getVisibility() != null) {
            return;
        }
        if (CommunityFragment$WhenMappings.$EnumSwitchMapping$0[state.ordinal()] != 1) {
            this.this$0.setExpend(true);
            this.this$0.configStatus();
            return;
        }
        this.this$0.setExpend(null);
        this.this$0.configStatus();
    }
}
