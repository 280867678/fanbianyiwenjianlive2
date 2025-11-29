package com.seven.movie.community.mvp.ui.activity;

import com.seven.movie.community.mvp.ui.fragment.CommunityFragment$ExpendCallBack;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityHomeActivity$initWidget$1", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityFragment$ExpendCallBack;", "callExpend", "", "isExpend", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityHomeActivity$initWidget$1 implements CommunityFragment$ExpendCallBack {
    final /* synthetic */ CommunityHomeActivity this$0;

    CommunityHomeActivity$initWidget$1(CommunityHomeActivity communityHomeActivity) {
        this.this$0 = communityHomeActivity;
    }

    public void callExpend(boolean z) {
        this.this$0.configStatus(z);
    }
}
