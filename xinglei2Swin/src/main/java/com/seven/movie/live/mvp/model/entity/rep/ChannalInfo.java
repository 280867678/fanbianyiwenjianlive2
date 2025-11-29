package com.seven.movie.live.mvp.model.entity.rep;

import com.common.use.util.EncodeUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class ChannalInfo {
    private String channel;
    private String token;

    public String getGameName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.channel);
        stringBuilder.append("&app_name=");
        stringBuilder.append(EncodeUtils.urlEncode(EncodeUtils.urlEncode(SessionManager.getDefault().getSessionBrand().getName())));
        return stringBuilder.toString();
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
