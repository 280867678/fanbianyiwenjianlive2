package com.seven.movie.common.utils;

import androidx.core.app.NotificationCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class JcUtils {
    public static HashMap<String, Object> getJcBaseData(int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        hashMap.put("httpHost", StringUtils.emptyString(channelInfo.getToadAgentDomain()));
        hashMap.put("imHost", StringUtils.emptyString(channelInfo.getToadAgentImDomain()));
        if (i == 1 && channelInfo.getToadFeedbackConfig() != null) {
            hashMap.put("appFlag", StringUtils.emptyString(channelInfo.getToadFeedbackConfig().getToadAppFlag()));
            hashMap.put("apiKey", StringUtils.emptyString(channelInfo.getToadFeedbackConfig().getToadApiKey()));
            hashMap.put("secretKey", StringUtils.emptyString(channelInfo.getToadFeedbackConfig().getToadSecretKey()));
            hashMap.put("title", "在线客服");
        } else if (i == 3 && channelInfo.getToadPushCusConfig() != null) {
            hashMap.put("appFlag", StringUtils.emptyString(channelInfo.getToadPushCusConfig().getToadAppFlag()));
            hashMap.put("apiKey", StringUtils.emptyString(channelInfo.getToadPushCusConfig().getToadApiKey()));
            hashMap.put("secretKey", StringUtils.emptyString(channelInfo.getToadPushCusConfig().getToadSecretKey()));
            hashMap.put("title", "在线客服");
        } else if (i != 6 || channelInfo.getPrivilegeToadConfigVo() == null) {
            hashMap.put("appFlag", StringUtils.emptyString(channelInfo.getToadAppFlag()));
            hashMap.put("apiKey", StringUtils.emptyString(channelInfo.getToadApiKey()));
            hashMap.put("secretKey", StringUtils.emptyString(channelInfo.getToadSecretKey()));
            hashMap.put("title", "在线客服");
        } else {
            hashMap.put("httpHost", StringUtils.emptyString(channelInfo.getPrivilegeToadConfigVo().getToadAgentDomain()));
            hashMap.put("imHost", StringUtils.emptyString(channelInfo.getPrivilegeToadConfigVo().getToadAgentImDomain()));
            hashMap.put("appFlag", StringUtils.emptyString(channelInfo.getPrivilegeToadConfigVo().getToadAppFlag()));
            hashMap.put("apiKey", StringUtils.emptyString(channelInfo.getPrivilegeToadConfigVo().getToadApiKey()));
            hashMap.put("secretKey", StringUtils.emptyString(channelInfo.getPrivilegeToadConfigVo().getToadSecretKey()));
            hashMap.put("title", "在线客服");
        }
        hashMap.put("thirdUserName", SessionManager.getDefault().getId() + "_" + StringUtils.emptyString(sessionUser.getCellphone()));
        StringBuilder sb = new StringBuilder();
        sb.append(sessionUser.getUserId());
        sb.append("");
        hashMap.put("thirdUserId", sb.toString());
        hashMap.put("forWhat", "mall");
        hashMap.put("nickname", StringUtils.emptyString(sessionUser.getNickName()));
        hashMap.put("level", "1");
        hashMap.put("channelId", ClientIdentity.getDefault().getPackageId());
        hashMap.put("hideBackButton", "false");
        return hashMap;
    }

    public static HashMap<String, Object> setJcOrderList() {
        HashMap<String, Object> jcBaseData = getJcBaseData(2);
        jcBaseData.put("action", "orderList");
        return jcBaseData;
    }

    public static HashMap<String, Object> setJcBuyGoods(String str, int i) {
        HashMap<String, Object> jcBaseData = getJcBaseData(2);
        jcBaseData.put("action", "addOrder");
        jcBaseData.put("skuId", str);
        return jcBaseData;
    }

    public static HashMap<String, Object> setJcBuyWallet(String str, int i) {
        HashMap<String, Object> jcBaseData = getJcBaseData(2);
        jcBaseData.put("action", "addOrder");
        jcBaseData.put("skuId", str);
        jcBaseData.put("buyNum", Integer.valueOf(i));
        return jcBaseData;
    }

    public static HashMap<String, Object> getJcService(int i) {
        HashMap<String, Object> jcBaseData = getJcBaseData(i);
        jcBaseData.put("forWhat", "help");
        jcBaseData.put("action", NotificationCompat.CATEGORY_SERVICE);
        jcBaseData.put("sourceCodeValue", Integer.valueOf(i));
        return jcBaseData;
    }
}
