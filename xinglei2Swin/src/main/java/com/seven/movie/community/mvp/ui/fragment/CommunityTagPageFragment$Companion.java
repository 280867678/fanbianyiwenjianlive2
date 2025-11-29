package com.seven.movie.community.mvp.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/ui/fragment/CommunityTagPageFragment$Companion;", "", "()V", "newInstance", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityTagPageFragment;", "tagId", "", "tagType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityTagPageFragment$Companion {
    private CommunityTagPageFragment$Companion() {
    }

    @NotNull
    public final CommunityTagPageFragment newInstance(int i, int i2) {
        Fragment communityTagPageFragment = new CommunityTagPageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(CommunityTagPagePresenter.TAG_ID, i);
        bundle.putInt(CommunityTagPagePresenter.TAG_TYPE, i2);
        i = Unit.INSTANCE;
        communityTagPageFragment.setArguments(bundle);
        return communityTagPageFragment;
    }
}
