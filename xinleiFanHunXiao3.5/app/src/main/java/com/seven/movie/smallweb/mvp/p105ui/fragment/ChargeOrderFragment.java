package com.seven.movie.smallweb.mvp.p105ui.fragment;

import android.os.Bundle;
import android.view.View;
import com.gen.p031mh.webapp_extensions.fragments.MainFragment;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.smallweb.C5533R;
import com.seven.movie.smallweb.mvp.model.entity.ApiCall;
import com.seven.movie.smallweb.mvp.model.entity.ApiCallBack;
import com.seven.movie.smallweb.mvp.model.entity.MyHandler;
import com.seven.movie.smallweb.plugin.VipChatWeb;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.seven.movie.smallweb.mvp.ui.fragment.ChargeOrderFragment */
/* loaded from: classes4.dex */
public class ChargeOrderFragment extends BaseWebFragment {
    private VipChatWeb vipChatWeb;
    private boolean isLoaded = false;
    ApiCallBack apiCallBack = new ApiCallBack() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.ChargeOrderFragment.1
        @Override // com.seven.movie.smallweb.mvp.model.entity.ApiCallBack
        public void onClose() {
            ChargeOrderFragment.this.lambda$null$3$WebViewLaunchFragment();
        }

        @Override // com.seven.movie.smallweb.mvp.model.entity.ApiCallBack
        public void onExchange() {
            ChargeOrderFragment chargeOrderFragment = ChargeOrderFragment.this;
            View.OnClickListener onClickListener = chargeOrderFragment.onQuotaClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(chargeOrderFragment.getContentView());
            }
        }
    };
    View.OnClickListener onQuotaClickListener = new View.OnClickListener() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.ChargeOrderFragment.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.GAME_PLATFORMID);
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.DATA, commonIntegerCache);
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION, bundle);
        }
    };

    @Override // com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment, com.gen.p031mh.webapp_extensions.fragments.MainFragment, com.gen.p031mh.webapp_extensions.fragments.WebAppFragment, com.gen.p031mh.webapps.WebViewLaunchFragment, com.gen.p031mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        super.initializerPlugins();
        if (this.vipChatWeb == null) {
            this.vipChatWeb = new VipChatWeb();
        }
        registerPlugin(this.vipChatWeb);
    }

    public void setVipChatWeb(VipChatBean vipChatBean) {
        if (this.vipChatWeb == null) {
            this.vipChatWeb = new VipChatWeb();
        }
        this.vipChatWeb.setVipChatBean(vipChatBean);
    }

    @Override // com.gen.p031mh.webapps.WebViewLaunchFragment, com.gen.p031mh.webapps.listener.IWebFragmentController, com.gen.p031mh.webapps.listener.PageLoadFinishListener
    public void onLoadPageFinish(String str) {
        super.onLoadPageFinish(str);
        if (!this.isLoaded) {
            this.isLoaded = true;
            getController().addJavascriptInterface(new MyHandler(this.apiCallBack), "MyHandler");
            if (!isUseApi()) {
                getController().addJavascriptInterface(new ApiCall(this.apiCallBack), HBaseModel.cacheApiKey);
            }
        }
    }

    public void initMenuClick() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        hashMap.put("src", Integer.valueOf(C5533R.C5537drawable.close));
        hashMap.put("key", "close");
        arrayList.add(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("src", Integer.valueOf(C5533R.C5537drawable.game_btn_refresh));
        hashMap2.put("key", MainFragment.RELOAD);
        arrayList.add(hashMap2);
        HashMap hashMap3 = new HashMap();
        hashMap3.put("src", Integer.valueOf(C5533R.C5537drawable.game_btn_exchange));
        hashMap3.put("onClick", this.onQuotaClickListener);
        arrayList.add(hashMap3);
        MainFragment.setMenuIconDatas(arrayList);
    }
}
