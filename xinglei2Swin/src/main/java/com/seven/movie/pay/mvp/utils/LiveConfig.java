package com.seven.movie.pay.mvp.utils;

import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;

public class LiveConfig {
    public static LiveConfigResponse liveConfigResponse = new LiveConfigResponse();

    public static LiveConfigResponse getLiveConfig() {
        return liveConfigResponse;
    }

    public static void setLiveConfig(LiveConfigResponse liveConfigResponse) {
        liveConfigResponse = liveConfigResponse;
    }
}
