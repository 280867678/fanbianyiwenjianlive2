package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.adapter.PlayerSettingAdapter;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerUserLineView */
/* loaded from: classes3.dex */
public class PlayerUserLineView extends BasePlayerDialogView<List> {
    private PopupWindowService mPopupWindowService;
    private PlayerSettingAdapter playerSettingAdapter;
    private RecyclerView recyclerView;
    private String videoUrl;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerUserLineView$IChangeLineCallback */
    /* loaded from: classes3.dex */
    public interface IChangeLineCallback extends PlayerDialogCallback {
        void changeCDN();

        void changeIPFS();

        void changeNormalLine();

        void changeSVipLine();

        void changeVipLine();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public PlayerUserLineView(Context context) {
        super(context);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return C5255R.C5262layout.view_video_clarity_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(C5255R.C5260id.recycler_view);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        initData();
    }

    public void initRecyclerView(String str) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.playerSettingAdapter = new PlayerSettingAdapter();
        this.recyclerView.setAdapter(this.playerSettingAdapter);
        this.playerSettingAdapter.sethOnItemClickListener(new HLWBaseAdapter.HOnItemClickListener<PlayerUserLine>() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerUserLineView.1
            public void onItemClick(View view, PlayerUserLine playerUserLine) {
                PlayerDialogCallback playerDialogCallback;
                for (PlayerUserLine playerUserLine2 : PlayerUserLineView.this.playerSettingAdapter.getData()) {
                    if (playerUserLine2.getItemSelect() && playerUserLine2.getItemId() == playerUserLine.getItemId()) {
                        return;
                    }
                }
                int itemId = playerUserLine.getItemId();
                if (itemId == 0) {
                    PlayerDialogCallback playerDialogCallback2 = PlayerUserLineView.this.playerDialogCallback;
                    if (playerDialogCallback2 != null) {
                        ((IChangeLineCallback) playerDialogCallback2).changeNormalLine();
                    }
                } else if (itemId != 1) {
                    if (itemId != 2) {
                        if (itemId == 3) {
                            PlayerDialogCallback playerDialogCallback3 = PlayerUserLineView.this.playerDialogCallback;
                            if (playerDialogCallback3 != null) {
                                ((IChangeLineCallback) playerDialogCallback3).changeIPFS();
                            }
                        } else if (itemId == 4 && (playerDialogCallback = PlayerUserLineView.this.playerDialogCallback) != null) {
                            ((IChangeLineCallback) playerDialogCallback).changeCDN();
                        }
                    } else if (SessionManager.getDefault().isSVIP() || SessionManager.getDefault().isSSVIP()) {
                        PlayerDialogCallback playerDialogCallback4 = PlayerUserLineView.this.playerDialogCallback;
                        if (playerDialogCallback4 != null) {
                            ((IChangeLineCallback) playerDialogCallback4).changeSVipLine();
                        }
                    } else {
                        PlayerUserLineView.this.mPopupWindowService.svipLineDialog(PlayerUserLineView.this.mContext);
                        return;
                    }
                } else if (!SessionManager.getDefault().isFreePlayPermissions()) {
                    PlayerUserLineView.this.mPopupWindowService.vipLineDialog(PlayerUserLineView.this.mContext);
                    return;
                } else {
                    PlayerDialogCallback playerDialogCallback5 = PlayerUserLineView.this.playerDialogCallback;
                    if (playerDialogCallback5 != null) {
                        ((IChangeLineCallback) playerDialogCallback5).changeVipLine();
                    }
                }
                CacheManager.INSTANCE.selectPlayerUserLine(playerUserLine.getItemId());
            }
        });
        this.playerSettingAdapter.setNewData(CacheManager.INSTANCE.fetchPlayerUserLine(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initData() {
        super.initData();
    }
}
