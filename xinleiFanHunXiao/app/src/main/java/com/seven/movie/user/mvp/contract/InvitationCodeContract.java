package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.entity.ResgisterShowq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import io.reactivex.Observable;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public interface InvitationCodeContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<ResgisterShowq>> getBindInfo(String str);

        Observable<BaseRep<UserInfop>> getUserInfo();

        Observable<BaseRep<Loginp>> registerPhone(Registerq registerq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        String getCode();

        void registerFailure();

        void setDialogText(String str);

        void setEditTextEnable(boolean z);

        void setHint(String str);

        void setInvatationCodeText(String str);

        void setSuccess(ArrayList<ResgisterShowq> arrayList);

        void setTipsText(CharSequence charSequence);
    }
}
