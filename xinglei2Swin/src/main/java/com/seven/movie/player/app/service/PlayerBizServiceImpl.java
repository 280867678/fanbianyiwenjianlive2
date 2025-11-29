package com.seven.movie.player.app.service;

import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.lxj.xpopup.XPopup.Builder;
import com.lxj.xpopup.enums.PopupType;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.player.mvp.ui.widget.viewer.PlayerViewerPopupView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/seven/movie/player/app/service/PlayerBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "()V", "showPlayerViewer", "", "videoUrl", "", "coverView", "Landroid/widget/ImageView;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "播放业务接口", path = "/player/service/PlayerBizService")
public final class PlayerBizServiceImpl extends HBizService implements PlayerBizService {
    public void showPlayerViewer(@NotNull String str, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(str, "videoUrl");
        Intrinsics.checkNotNullParameter(imageView, "coverView");
        PlayerManager.getInstance().onRelease();
        List arrayList = new ArrayList();
        arrayList.add(str);
        str = new PlayerViewerPopupView(imageView.getContext()).setSrcView(imageView, 0).setImageUrls(arrayList).isInfinite(false).isShowPlaceholder(false).setPlaceholderColor(-1).setPlaceholderStrokeColor(-1).setPlaceholderRadius(-1).isShowSaveButton(false).setSrcViewUpdateListener(new PlayerBizServiceImpl$showPlayerViewer$popupView$1(imageView));
        Builder builder = new Builder(imageView.getContext());
        imageView = Boolean.valueOf(true);
        builder.dismissOnBackPressed(imageView).dismissOnTouchOutside(imageView).popupType(PopupType.ImageViewer).asCustom(str).show();
    }
}
