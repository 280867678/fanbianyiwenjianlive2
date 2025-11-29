package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment$Companion;", "", "()V", "DATA_LIST", "", "newInstance", "Lcom/seven/movie/home/mvp/ui/fragment/HomeContentFragment;", "data", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeContentFragment$Companion {
    private HomeContentFragment$Companion() {
    }

    @NotNull
    public final HomeContentFragment newInstance(@NotNull HomePageTabRep homePageTabRep) {
        Intrinsics.checkNotNullParameter(homePageTabRep, "data");
        Fragment homeContentFragment = new HomeContentFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(HomeContentFragment.DATA_LIST, homePageTabRep);
        homeContentFragment.setArguments(bundle);
        return homeContentFragment;
    }
}
