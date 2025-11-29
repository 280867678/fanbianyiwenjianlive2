package com.okdl.movie.download.p053de;

/* renamed from: com.okdl.movie.download.de.ProxyCacheStrategy */
/* loaded from: classes7.dex */
public class ProxyCacheStrategy {
    public static final int STRATEGY_TYPE_AUTHOR = 2;
    public static final int STRATEGY_TYPE_DEFAULT = 1;
    private ProxyAuthor proxyAuthor;
    private int serverDiffTime;
    private int strategyType = 1;
    private int uid;
    private String videoKey;

    public ProxyCacheStrategy(String str, int i, int i2) {
        this.videoKey = str;
        this.uid = i;
        this.serverDiffTime = i2;
        init();
    }

    private void init() {
        String str = this.videoKey;
        if (str == null || str.length() == 0 || "".equals(this.videoKey)) {
            this.strategyType = 1;
            return;
        }
        this.strategyType = 2;
        this.proxyAuthor = new ProxyAuthor();
    }

    private int getProxyStrategyType() {
        return this.strategyType;
    }

    public String getVideoUrl(String str) {
        int i = this.strategyType;
        return (i == 1 || i != 2) ? str : this.proxyAuthor.videoUrlAddParam(str, this.uid, this.serverDiffTime, this.videoKey);
    }
}
