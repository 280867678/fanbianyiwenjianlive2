package com.seven.movie.player.mvp.ui.fragment;

import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.mvp.ui.adapter.PlayerGameAdapter.GameListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HPlayerFragmentNew$BLh9sF_W7GYdVXiovhHFml_DeFA implements GameListener {
    private final /* synthetic */ HPlayerFragmentNew f$0;

    public /* synthetic */ -$$Lambda$HPlayerFragmentNew$BLh9sF_W7GYdVXiovhHFml_DeFA(HPlayerFragmentNew hPlayerFragmentNew) {
        this.f$0 = hPlayerFragmentNew;
    }

    public final void getGameData(Gamep gamep, int i) {
        this.f$0.lambda$initRecyclerView$0$HPlayerFragmentNew(gamep, i);
    }
}
