package com.seven.movie.user.mvp.contract;

import android.graphics.Bitmap;
import android.text.SpannableString;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface PromotionVipContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<UserInfop>> getUserInfo();

        Observable<BaseRep<Sharep>> queryShareAddr(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void hiddenDialog();

        void showGetInvitationInfo(SpannableString spannableString, SpannableString spannableString2);

        void showInvitationCode(String str);

        void showLoadingDialog();

        void showNoInvitationInterest(String str);

        void showNormalInvitationInterest(int i);

        void showQrCode(Bitmap bitmap);

        void showShareInterest(String str);

        void showVipInvitationInterest(int i, String str, int i2);
    }
}
