package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.p113ui.activity.ShareAccessPrivilegeActivity;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ShareAccessPrivilegePresenter extends HLWBasePresenter<ShareAccessPrivilegeContract.Model, ShareAccessPrivilegeContract.View> {
    public static final int COPY_TYPE = 2;
    public static final int QR_TYPE = 1;

    @Inject
    public ShareAccessPrivilegePresenter(ShareAccessPrivilegeContract.Model model, ShareAccessPrivilegeContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ShareAccessPrivilegeActivity.class));
    }

    public void queryShareAddr(String str, final int i) {
        ((ShareAccessPrivilegeContract.Model) this.mModel).queryShareAddr(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Sharep>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.ShareAccessPrivilegePresenter.1
            public void onSuccessHandler(Sharep sharep) throws Exception {
                if (sharep != null) {
                    ((ShareAccessPrivilegeContract.View) ((BasePresenter) ShareAccessPrivilegePresenter.this).mRootView).shareUrl(StringUtils.emptyString(sharep.getShortAddr()), i);
                } else {
                    ((ShareAccessPrivilegeContract.View) ((BasePresenter) ShareAccessPrivilegePresenter.this).mRootView).showMessage("分享失败");
                }
            }
        });
    }
}
