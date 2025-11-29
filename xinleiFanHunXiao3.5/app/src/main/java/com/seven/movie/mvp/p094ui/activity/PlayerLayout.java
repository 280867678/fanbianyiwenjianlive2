package com.seven.movie.mvp.p094ui.activity;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.movie.hlww.R;
import com.seven.movie.commonsdk.utils.CrashUtils;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragmentNew;
import com.seven.movie.player.mvp.p099ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchLinearLayout;

/* renamed from: com.seven.movie.mvp.ui.activity.PlayerLayout */
/* loaded from: classes14.dex */
public class PlayerLayout {
    private View activityContainer;
    private FragmentActivity mActivity;
    private FragmentManager mFragmentManager;
    private DispatchLinearLayout playerContainer;

    public PlayerLayout(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
        this.mFragmentManager = fragmentActivity.getSupportFragmentManager();
        initPlayerPage();
    }

    private void initPlayerPage() {
        this.playerContainer = (DispatchLinearLayout) this.mActivity.findViewById(R.id.player_container);
        this.activityContainer = this.mActivity.findViewById(R.id.rl_activity_container);
        initPlayer();
    }

    public void initPlayer() {
        this.mActivity.findViewById(R.id.player_container).setOnClickListener($$Lambda$PlayerLayout$EREgt5x7h2f4SlTTbk6U6FcosA8.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initPlayer$0(View view) {
        if (PlayerPageManager.getInstance().getPlayerStatus() == 3) {
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(-1);
            PlayerPageManager.getInstance().fromMiniToNormal(addressInfoq);
        }
    }

    public void addPlayerView() {
        try {
            HPlayerFragmentNew hPlayerFragmentNew = new HPlayerFragmentNew();
            PlayerPageManager.getInstance().init(new PlayerSizeAnimationImpl(this.mActivity), hPlayerFragmentNew, this.playerContainer, this.activityContainer).setFragmentProvider(new FragmentProvider() { // from class: com.seven.movie.mvp.ui.activity.-$$Lambda$PlayerLayout$83djxOqLq4BfOO_XbD_K08gINVY
                @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.FragmentProvider
                public final FragmentManager provideFragment() {
                    return PlayerLayout.this.lambda$addPlayerView$1$PlayerLayout();
                }
            }).setPlayerStatus(0);
            this.mFragmentManager.beginTransaction().replace(R.id.player_container, hPlayerFragmentNew).commit();
        } catch (Exception e) {
            e.printStackTrace();
            CrashUtils.writeCrashContent(e.getMessage());
        }
    }

    public /* synthetic */ FragmentManager lambda$addPlayerView$1$PlayerLayout() {
        return this.mFragmentManager;
    }

    public void removePlayerView() {
        Fragment findFragmentById = this.mFragmentManager.findFragmentById(R.id.fragment_container);
        if (findFragmentById instanceof HPlayerFragmentNew) {
            this.mFragmentManager.beginTransaction().remove(findFragmentById).commit();
        }
    }
}
