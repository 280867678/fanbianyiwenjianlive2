package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.ShareQRContract;
import com.seven.movie.user.mvp.p113ui.activity.ShareQRActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

@ActivityScope
/* loaded from: classes6.dex */
public class ShareQRPresenter extends HLWBasePresenter<ShareQRContract.Model, ShareQRContract.View> {
    public static final int COPY_TYPE = 2;
    public static final int QR_TYPE = 1;
    private boolean isPromotion = false;
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;

    @Inject
    public ShareQRPresenter(ShareQRContract.Model model, ShareQRContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.isPromotion = extras.getBoolean("type");
        }
        if (this.isPromotion) {
            ((ShareQRContract.View) this.mRootView).showPromotinInfo();
        } else {
            ((ShareQRContract.View) this.mRootView).showNormalInfo();
        }
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ShareQRActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ShareQRActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    public void queryShareAddr(String str, final int i) {
        ((ShareQRContract.Model) this.mModel).queryShareAddr(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Sharep>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.ShareQRPresenter.1
            public void onSuccessHandler(Sharep sharep) throws Exception {
                if (sharep != null) {
                    int i2 = i;
                    if (i2 == 1) {
                        ShareQRPresenter.this.setQRPic(StringUtils.emptyString(sharep.getShortAddr()));
                    } else if (i2 == 2) {
                        ShareQRPresenter.this.copyText(StringUtils.emptyString(sharep.getShortAddr()));
                    }
                    ((ShareQRContract.View) ((BasePresenter) ShareQRPresenter.this).mRootView).copyUrl(StringUtils.emptyString(sharep.getShortAddr()));
                    return;
                }
                ((ShareQRContract.View) ((BasePresenter) ShareQRPresenter.this).mRootView).showMessage("分享失败");
            }
        });
    }

    public void setQRPic(String str) {
        ((ShareQRContract.View) this.mRootView).showQRBitmap(QRCode.createQRCode(str, (int) DeviceUtils.dpToPixel(((ShareQRContract.View) this.mRootView).getHActivity(), 128.0f)));
    }

    public void copyText(String str) {
        CopyUtils.copyText(this.mApplication, str);
    }
}
