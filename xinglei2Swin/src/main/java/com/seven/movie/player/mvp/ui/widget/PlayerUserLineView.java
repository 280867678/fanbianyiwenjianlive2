package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter$HOnItemClickListener;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.PlayerSettingAdapter;
import java.util.List;

public class PlayerUserLineView extends BasePlayerDialogView<List> {
    private PopupWindowService mPopupWindowService;
    private PlayerSettingAdapter playerSettingAdapter;
    private RecyclerView recyclerView;
    private String videoUrl;

    public interface IChangeLineCallback extends PlayerDialogCallback {
        void changeCDN();

        void changeIPFS();

        void changeNormalLine();

        void changeSVipLine();

        void changeVipLine();
    }

    public void onClick(View view) {
    }

    public PlayerUserLineView(Context context) {
        super(context);
    }

    protected int getViewForRes() {
        return R.layout.view_video_clarity_layout;
    }

    protected void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R.id.recycler_view);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        initData();
    }

    public void initRecyclerView(String str) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.playerSettingAdapter = new PlayerSettingAdapter();
        this.recyclerView.setAdapter(this.playerSettingAdapter);
        this.playerSettingAdapter.sethOnItemClickListener(new HLWBaseAdapter$HOnItemClickListener<PlayerUserLine>() {
            public void onItemClick(View view, PlayerUserLine playerUserLine) {
                for (PlayerUserLine playerUserLine2 : PlayerUserLineView.this.playerSettingAdapter.getData()) {
                    if (playerUserLine2.getItemSelect() && playerUserLine2.getItemId() == playerUserLine.getItemId()) {
                        return;
                    }
                }
                view = playerUserLine.getItemId();
                if (view == null) {
                    view = PlayerUserLineView.this.playerDialogCallback;
                    if (view != null) {
                        ((IChangeLineCallback) view).changeNormalLine();
                    }
                } else if (view != 1) {
                    if (view != 2) {
                        if (view == 3) {
                            view = PlayerUserLineView.this.playerDialogCallback;
                            if (view != null) {
                                ((IChangeLineCallback) view).changeIPFS();
                            }
                        } else if (view == 4) {
                            view = PlayerUserLineView.this.playerDialogCallback;
                            if (view != null) {
                                ((IChangeLineCallback) view).changeCDN();
                            }
                        }
                    } else if (SessionManager.getDefault().isSVIP() == null && SessionManager.getDefault().isSSVIP() == null) {
                        PlayerUserLineView.this.mPopupWindowService.svipLineDialog(PlayerUserLineView.this.mContext);
                        return;
                    } else {
                        view = PlayerUserLineView.this.playerDialogCallback;
                        if (view != null) {
                            ((IChangeLineCallback) view).changeSVipLine();
                        }
                    }
                } else if (SessionManager.getDefault().isFreePlayPermissions() == null) {
                    PlayerUserLineView.this.mPopupWindowService.vipLineDialog(PlayerUserLineView.this.mContext);
                    return;
                } else {
                    view = PlayerUserLineView.this.playerDialogCallback;
                    if (view != null) {
                        ((IChangeLineCallback) view).changeVipLine();
                    }
                }
                CacheManager.INSTANCE.selectPlayerUserLine(playerUserLine.getItemId());
            }
        });
        this.playerSettingAdapter.setNewData(CacheManager.INSTANCE.fetchPlayerUserLine(str));
    }

    protected void initData() {
        super.initData();
    }
}
