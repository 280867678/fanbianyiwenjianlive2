package com.seven.movie.player.app.service;

import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.p069ad.service.PlayerBizService;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.player.mvp.p099ui.widget.viewer.PlayerViewerPopupView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(name = "播放业务接口", path = RouterHub.PlayerComponent.PLAYER_BIZ_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/player/app/service/PlayerBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "()V", "showPlayerViewer", "", "videoUrl", "", "coverView", "Landroid/widget/ImageView;", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class PlayerBizServiceImpl extends HBizService implements PlayerBizService {
    @Override // com.seven.movie.commonservice.p069ad.service.PlayerBizService
    public void showPlayerViewer(@NotNull String videoUrl, @NotNull final ImageView coverView) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        PlayerManager.getInstance().onRelease();
        ArrayList arrayList = new ArrayList();
        arrayList.add(videoUrl);
        new XPopup.Builder(coverView.getContext()).dismissOnBackPressed(true).dismissOnTouchOutside(true).popupType(PopupType.ImageViewer).asCustom(new PlayerViewerPopupView(coverView.getContext()).setSrcView(coverView, 0).setImageUrls(arrayList).isInfinite(false).isShowPlaceholder(false).setPlaceholderColor(-1).setPlaceholderStrokeColor(-1).setPlaceholderRadius(-1).isShowSaveButton(false).setSrcViewUpdateListener(new OnSrcViewUpdateListener() { // from class: com.seven.movie.player.app.service.PlayerBizServiceImpl$showPlayerViewer$popupView$1
            @Override // com.lxj.xpopup.interfaces.OnSrcViewUpdateListener
            public final void onSrcViewUpdate(@NotNull ImageViewerPopupView popupView, int i) {
                Intrinsics.checkNotNullParameter(popupView, "popupView");
                popupView.updateSrcView(coverView);
            }
        })).show();
    }
}
