package com.seven.movie.commonres.utils.data;

import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;

/* loaded from: classes10.dex */
public class ShareDataHelper {
    private static ShareDataHelper shareDataHelper;
    private LoadingDialog mLoadingDialog;
    private WalletModelService mWalletModelService;

    public static ShareDataHelper getInstance() {
        if (shareDataHelper == null) {
            shareDataHelper = new ShareDataHelper();
        }
        return shareDataHelper;
    }

    public void initRequest() {
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    }

    public void queryShareAddr(String str, boolean z) {
        if (z) {
            initLoading();
            this.mLoadingDialog.showDialog();
        }
        this.mWalletModelService.queryShareAddr($$Lambda$ShareDataHelper$P1DKr6wXT3115Z7oa5dKMBjE5m4.INSTANCE, str, new NetModelCallback<Sharep>() { // from class: com.seven.movie.commonres.utils.data.ShareDataHelper.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(Sharep sharep) {
                if (sharep != null) {
                    CopyUtils.copyText(AppManager.getAppManager().getTopActivity(), ShareUtils.getShareContent(sharep.getShortAddr()), "复制成功，快去分享给好友吧！");
                } else {
                    ToastUtils.showShort("分享失败");
                }
                if (ShareDataHelper.this.mLoadingDialog != null) {
                    ShareDataHelper.this.mLoadingDialog.hiddenDialog();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str2) {
                if (ShareDataHelper.this.mLoadingDialog != null) {
                    ShareDataHelper.this.mLoadingDialog.hiddenDialog();
                }
            }
        });
    }

    public void initLoading() {
        this.mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
    }
}
