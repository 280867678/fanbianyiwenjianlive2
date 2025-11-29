package com.seven.movie.agent.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.PromoteFriendAdapter;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.model.rep.PromotionFriendp;
import com.seven.movie.agent.mvp.p063ui.activity.PromoteFriendNewActivity;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class PromoteFriendNewPresenter extends HLWBasePagePresenter<PromoteFriendNewContract.Model, PromoteFriendNewContract.View, List<PromotionFriendp>> {
    private PromoteFriendAdapter mPromoteFriendAdapter;

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, PromoteFriendNewActivity.class));
    }

    @Inject
    public PromoteFriendNewPresenter(PromoteFriendNewContract.Model model, PromoteFriendNewContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mPromoteFriendAdapter = new PromoteFriendAdapter(C3715R.C3722layout.item_new_friend);
        this.mPromoteFriendAdapter.setOnPromoteListener(new PromoteFriendAdapter.OnPromoteListener() { // from class: com.seven.movie.agent.mvp.presenter.-$$Lambda$PromoteFriendNewPresenter$9kpwaObxEComPFU8AYacj2xF0fI
            @Override // com.seven.movie.agent.mvp.adapter.PromoteFriendAdapter.OnPromoteListener
            public final void onPromoteItem(int i) {
                PromoteFriendNewPresenter.this.lambda$providerAdapter$0$PromoteFriendNewPresenter(i);
            }
        });
        return this.mPromoteFriendAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$PromoteFriendNewPresenter(int i) {
        sendPromotion(this.mPromoteFriendAdapter.getData().get(i).getUserId(), i);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((PromoteFriendNewContract.Model) this.mModel).getPromotionFriends(this.mPageEngine.getmPage());
    }

    public void sendPromotion(int i, final int i2) {
        ((PromoteFriendNewContract.Model) this.mModel).getSendPromotion(i + "").compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.PromoteFriendNewPresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ((PromoteFriendNewContract.View) ((BasePresenter) PromoteFriendNewPresenter.this).mRootView).showMessage("发送成功");
                ((PromoteFriendNewContract.View) ((BasePresenter) PromoteFriendNewPresenter.this).mRootView).setSuccess(i2);
            }
        });
    }

    public PromoteFriendAdapter getPromoteFriendAdapter() {
        return this.mPromoteFriendAdapter;
    }
}
