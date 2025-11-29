package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.MyPromotionAdapter;
import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.model.MypromotionModel;
import com.seven.movie.user.mvp.p113ui.activity.MypromotionActivity;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class MypromotionPresenter extends HLWBasePagePresenter<MypromotionContract.Model, MypromotionContract.View, Promotionp> {
    @Inject
    public MypromotionPresenter(MypromotionModel mypromotionModel, MypromotionContract.View view) {
        super(mypromotionModel, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public HLWBaseAdapter providerAdapter() {
        return new MyPromotionAdapter(C5753R.C5760layout.item_my_promotion);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable<BaseRep<List<Promotionp>>> exePageRequest() {
        return ((MypromotionContract.Model) this.mModel).getPromotionInfo(this.mPageEngine.getmPage());
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, MypromotionActivity.class));
    }
}
