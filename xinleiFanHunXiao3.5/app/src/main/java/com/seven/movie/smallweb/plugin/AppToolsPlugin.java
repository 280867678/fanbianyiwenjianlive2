package com.seven.movie.smallweb.plugin;

import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.utils.Logger;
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

/* loaded from: classes4.dex */
public class AppToolsPlugin extends Plugin {
    public static final String EXCHANGE = "exchange";
    public static final String PAYLIVE = "paylive";
    public static final String PAYORDER = "payorder";

    public AppToolsPlugin() {
        super("appTools");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1534i(str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map == null || map.get(PictureConfig.EXTRA_PAGE) == null) {
            hashMap.put("success", false);
            pluginCallback.response(hashMap);
            return;
        }
        if (map.get(PictureConfig.EXTRA_PAGE).equals(EXCHANGE)) {
            int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.GAME_PLATFORMID);
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.DATA, commonIntegerCache);
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION, bundle);
        } else if (map.get(PictureConfig.EXTRA_PAGE).equals(PAYLIVE)) {
            StartActivityUtils.promotionWalletBuy();
        } else if (map.get(PictureConfig.EXTRA_PAGE).equals(PAYORDER)) {
            LoufengBean loufengBean = (LoufengBean) new Gson().fromJson((String) map.get("params"), (Class<Object>) LoufengBean.class);
            if (loufengBean == null || loufengBean.getEtc() == null) {
                ToastUtils.showShort("数据错误");
            } else {
                StartActivityUtils.loufengPay(loufengBean.getEtc().getOrder_name(), loufengBean.getWitkey_trade_no(), loufengBean.getPrice(), loufengBean.getEtc().getOrder_info());
            }
        }
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }
}
