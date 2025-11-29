package com.seven.movie.smallweb.plugin;

import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.luck.picture.lib.config.PictureConfig;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.req.LoufengBean;
import java.util.HashMap;
import java.util.Map;

public class AppToolsPlugin extends Plugin {
    public static final String EXCHANGE = "exchange";
    public static final String PAYLIVE = "paylive";
    public static final String PAYORDER = "payorder";

    public AppToolsPlugin() {
        super("appTools");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        Map hashMap = new HashMap();
        String str2 = "success";
        if (map != null) {
            String str3 = PictureConfig.EXTRA_PAGE;
            if (map.get(str3) != null) {
                if (map.get(str3).equals(EXCHANGE)) {
                    str = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.GAME_PLATFORMID);
                    Bundle bundle = new Bundle();
                    bundle.putInt(ApiConstant.DATA, str);
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION, bundle);
                } else if (map.get(str3).equals(PAYLIVE)) {
                    StartActivityUtils.promotionWalletBuy();
                } else if (map.get(str3).equals(PAYORDER)) {
                    LoufengBean loufengBean = (LoufengBean) new Gson().fromJson((String) map.get("params"), LoufengBean.class);
                    if (loufengBean == null || loufengBean.getEtc() == null) {
                        ToastUtils.showShort("数据错误");
                    } else {
                        StartActivityUtils.loufengPay(loufengBean.getEtc().getOrder_name(), loufengBean.getWitkey_trade_no(), loufengBean.getPrice(), loufengBean.getEtc().getOrder_info());
                    }
                }
                hashMap.put(str2, Boolean.valueOf(true));
                pluginCallback.response(hashMap);
                return;
            }
        }
        hashMap.put(str2, Boolean.valueOf(null));
        pluginCallback.response(hashMap);
    }
}
