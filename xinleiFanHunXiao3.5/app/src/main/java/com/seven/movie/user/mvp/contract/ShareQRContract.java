package com.seven.movie.user.mvp.contract;

import android.graphics.Bitmap;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface ShareQRContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Sharep>> queryShareAddr(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void copyUrl(String str);

        void showNormalInfo();

        void showPromotinInfo();

        void showQRBitmap(Bitmap bitmap);
    }
}
