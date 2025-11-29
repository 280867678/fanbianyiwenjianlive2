package com.seven.movie.live.mvp.model.entity.rep;

import com.common.use.util.EncodeUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes13.dex */
public class ChannalInfo {
    private String channel;
    private String token;

    public String getGameName() {
        return this.channel + "&app_name=" + EncodeUtils.urlEncode(EncodeUtils.urlEncode(SessionManager.getDefault().getSessionBrand().getName()));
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
