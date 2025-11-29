package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.entity.VipChatBean;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class VipChatWeb extends Plugin {
    private VipChatBean vipChatBean;

    public VipChatWeb() {
        super("vipChatWeb");
    }

    public void setVipChatBean(VipChatBean vipChatBean) {
        this.vipChatBean = vipChatBean;
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        hashMap.put("avatarUrl", "");
        hashMap.put("nickName", SessionManager.getDefault().getSessionUser().getNickName());
        if (this.vipChatBean.getType() == 1) {
            hashMap.put("merchantId", ChannelInfoMgr.getMerchantId());
            hashMap.put("merchantToken", ChannelInfoMgr.getMerchantToken());
            hashMap.put("proxyCustomerUrl", ChannelInfoMgr.getProxyCustomerUrl());
        } else {
            hashMap.put("merchantId", SessionManager.getDefault().getAgentMerchantId());
            hashMap.put("merchantToken", SessionManager.getDefault().getAgentMerchantToken());
            hashMap.put("proxyCustomerUrl", SessionManager.getDefault().getAgentApiDomain());
        }
        hashMap.put("chatUrlKey", this.vipChatBean.getChatUrl());
        hashMap.put("comment", this.vipChatBean.getComment());
        hashMap.put("evaluationState", Integer.valueOf(this.vipChatBean.getEvaluationState()));
        hashMap.put("moneyKey", this.vipChatBean.getMoney());
        hashMap.put("orderIdKey", this.vipChatBean.getOrderId());
        hashMap.put("uploadApiKey", this.vipChatBean.getUploadApi());
        hashMap.put("uploadURLKey", this.vipChatBean.getUploadUrl());
        pluginCallback.response(hashMap);
    }
}
