package com.limit.cache.p348ui.fragment.game;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.basics.frame.base.BaseFragment;
import com.p490wr.p491xf0493707.R;
import org.greenrobot.eventbus.C8162c;

/* renamed from: com.limit.cache.ui.fragment.game.GameWebFragment */
/* loaded from: classes.dex */
public class GameWebFragment extends BaseFragment {
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_game_web, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C8162c.m177c().m164p(this);
    }
}
