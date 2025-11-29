package com.seven.movie.user.mvp.model;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.List;

/* loaded from: classes.dex */
public interface IMyView extends IView {
    void checkVideo(SessionUser sessionUser);

    void setAdData(List<PBootADs> list);

    void setDialogMoney(String str);

    void setMoney(double d);

    void showAdView(boolean z);

    void showLauncherPasswordRed(boolean z);

    void showMessageRed(boolean z);

    void showNomalLoginHead(SessionUser sessionUser);

    void showPromotionHead(SessionUser sessionUser);

    void showSSVipLoginHead(SessionUser sessionUser);

    void showSVipLoginHead(SessionUser sessionUser);

    void showShutPromotionHead(SessionUser sessionUser);

    void showTouristLoginHead(SessionUser sessionUser);

    void showTouristSSVIPLoginHead(SessionUser sessionUser);

    void showTouristSVIPLoginHead(SessionUser sessionUser);

    void showTouristVIPLoginHead(SessionUser sessionUser);

    void showVipLoginHead(SessionUser sessionUser);
}
