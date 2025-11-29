package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityPageFragment;", "int", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPageFragment$Companion {
    private CommunityPageFragment$Companion() {
    }

    @NotNull
    public final CommunityPageFragment newInstance(int i) {
        Fragment communityPageFragment = new CommunityPageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(CommunityPagePresenter.DATA, i);
        i = Unit.INSTANCE;
        communityPageFragment.setArguments(bundle);
        return communityPageFragment;
    }
}
