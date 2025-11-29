package com.seven.movie.lvideo.mvp.presenter;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.video.ipfs.IPFSManager;
import java.util.List;

class BaseLVideoPresenter$6 implements OnSelect {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ LVideoPageView val$videoPageView;

    BaseLVideoPresenter$6(BaseLVideoPresenter baseLVideoPresenter, LVideoPageView lVideoPageView) {
        this.this$0 = baseLVideoPresenter;
        this.val$videoPageView = lVideoPageView;
    }

    public void select(int i) {
        String str = "";
        if (StringUtils.isNotEmpty(str)) {
            LVideoPageView lVideoPageView = this.val$videoPageView;
            if (lVideoPageView != null) {
                LVideoView lVideoView = lVideoPageView.mLVideoView;
                if (lVideoView != null) {
                    str = lVideoView.getOriginUrl();
                }
            }
        }
        List fetchPlayerUserLine = CacheManager.INSTANCE.fetchPlayerUserLine(str);
        if (fetchPlayerUserLine.size() != i) {
            PlayerUserLine playerUserLine = (PlayerUserLine) fetchPlayerUserLine.get(i);
            int itemId = playerUserLine.getItemId();
            if (itemId == 3) {
                IPFSManager.getInstance().changeIpfs();
            } else if (itemId == 4) {
                IPFSManager.getInstance().changeCdn(str);
            }
            this.val$videoPageView.changeUserLine(playerUserLine.getItemId());
            CacheManager.INSTANCE.selectPlayerUserLine(playerUserLine.getItemId());
        }
    }
}
