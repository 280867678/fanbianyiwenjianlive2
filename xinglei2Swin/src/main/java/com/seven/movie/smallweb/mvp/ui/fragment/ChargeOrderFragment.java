package com.seven.movie.smallweb.mvp.ui.fragment;

import android.view.View.OnClickListener;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.smallweb.R;
import com.seven.movie.smallweb.mvp.model.entity.ApiCall;
import com.seven.movie.smallweb.mvp.model.entity.ApiCallBack;
import com.seven.movie.smallweb.mvp.model.entity.MyHandler;
import com.seven.movie.smallweb.plugin.VipChatWeb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChargeOrderFragment extends BaseWebFragment {
    ApiCallBack apiCallBack = new ChargeOrderFragment$1(this);
    private boolean isLoaded = false;
    OnClickListener onQuotaClickListener = new ChargeOrderFragment$2(this);
    private VipChatWeb vipChatWeb;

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

    public void onLoadPageFinish(String str) {
        super.onLoadPageFinish(str);
        if (this.isLoaded == null) {
            this.isLoaded = true;
            getController().addJavascriptInterface(new MyHandler(this.apiCallBack), "MyHandler");
            if (isUseApi() == null) {
                getController().addJavascriptInterface(new ApiCall(this.apiCallBack), HBaseModel.cacheApiKey);
            }
        }
    }

    public void initMenuClick() {
        List arrayList = new ArrayList();
        Map hashMap = new HashMap();
        String str = "src";
        hashMap.put(str, Integer.valueOf(R.drawable.close));
        String str2 = "key";
        hashMap.put(str2, "close");
        arrayList.add(hashMap);
        hashMap = new HashMap();
        hashMap.put(str, Integer.valueOf(R.drawable.game_btn_refresh));
        hashMap.put(str2, MainFragment.RELOAD);
        arrayList.add(hashMap);
        hashMap = new HashMap();
        hashMap.put(str, Integer.valueOf(R.drawable.game_btn_exchange));
        hashMap.put("onClick", this.onQuotaClickListener);
        arrayList.add(hashMap);
        MainFragment.setMenuIconDatas(arrayList);
    }
}
