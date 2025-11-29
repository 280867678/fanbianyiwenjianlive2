package com.seven.movie.home.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/HomeContentPresenter$loginGame$1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/GameLoginp;", "onFail", "", "msg", "", "onSuccess", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeContentPresenter$loginGame$$inlined$let$lambda$1 implements NetModelCallback<GameLoginp> {
    final /* synthetic */ int $platformId;
    final /* synthetic */ HomeContentPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    HomeContentPresenter$loginGame$$inlined$let$lambda$1(int i, HomeContentPresenter homeContentPresenter) {
        this.$platformId = i;
        this.this$0 = homeContentPresenter;
    }

    public void onSuccess(@Nullable GameLoginp gameLoginp) {
        PopupWindowService popupWindowService = this.this$0.getPopupWindowService();
        if (popupWindowService != null) {
            popupWindowService.hiddenLoading();
        }
        if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            String str = null;
            stringBuilder.append(gameLoginp != null ? gameLoginp.getAppId() : null);
            stringBuilder.append("?");
            if (gameLoginp != null) {
                str = gameLoginp.getParams();
            }
            stringBuilder.append(str);
            gameLoginp = stringBuilder.toString();
            SessionManager.getDefault().putCommonCache(ApiConstant.GAME_PLATFORMID, this.$platformId);
            StartActivityUtils.gameApplets(gameLoginp);
            return;
        }
        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
    }

    public void onFail(@Nullable String str) {
        PopupWindowService popupWindowService = this.this$0.getPopupWindowService();
        if (popupWindowService != null) {
            popupWindowService.hiddenLoading();
        }
        if (str != null) {
            ToastUtils.showShort(str);
        }
    }
}
