package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;
import timber.log.Timber;

public class VipChatWeb extends Plugin {
    private VipChatBean vipChatBean;

    public VipChatWeb() {
        super("vipChatWeb");
    }

    public void setVipChatBean(VipChatBean vipChatBean) {
        this.vipChatBean = vipChatBean;
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getName());
        stringBuilder.append(" string======\n");
        stringBuilder.append(str);
        Timber.w(stringBuilder.toString(), new Object[0]);
        str = new HashMap();
        str.put("userId", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        str.put("avatarUrl", "");
        str.put("nickName", SessionManager.getDefault().getSessionUser().getNickName());
        String str2 = "proxyCustomerUrl";
        String str3 = "merchantToken";
        String str4 = "merchantId";
        if (this.vipChatBean.getType() == 1) {
            str.put(str4, ChannelInfoMgr.getMerchantId());
            str.put(str3, ChannelInfoMgr.getMerchantToken());
            str.put(str2, ChannelInfoMgr.getProxyCustomerUrl());
        } else {
            str.put(str4, SessionManager.getDefault().getAgentMerchantId());
            str.put(str3, SessionManager.getDefault().getAgentMerchantToken());
            str.put(str2, SessionManager.getDefault().getAgentApiDomain());
        }
        str.put("chatUrlKey", this.vipChatBean.getChatUrl());
        str.put("comment", this.vipChatBean.getComment());
        str.put("evaluationState", Integer.valueOf(this.vipChatBean.getEvaluationState()));
        str.put("moneyKey", this.vipChatBean.getMoney());
        str.put("orderIdKey", this.vipChatBean.getOrderId());
        str.put("uploadApiKey", this.vipChatBean.getUploadApi());
        str.put("uploadURLKey", this.vipChatBean.getUploadUrl());
        pluginCallback.response(str);
    }
}
