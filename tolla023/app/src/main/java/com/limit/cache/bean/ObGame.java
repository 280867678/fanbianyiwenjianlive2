package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class ObGame {
    private final String activity;
    private final String cacheTime;
    private final String expiredTime;
    private final String isCache;
    private final String url;

    public ObGame(String str, String str2, String str3, String str4, String str5) {
        C7603l.m1980e(str, "isCache");
        C7603l.m1980e(str2, "activity");
        C7603l.m1980e(str3, "expiredTime");
        C7603l.m1980e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str5, "cacheTime");
        this.isCache = str;
        this.activity = str2;
        this.expiredTime = str3;
        this.url = str4;
        this.cacheTime = str5;
    }

    public static /* synthetic */ ObGame copy$default(ObGame obGame, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = obGame.isCache;
        }
        if ((i & 2) != 0) {
            str2 = obGame.activity;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = obGame.expiredTime;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = obGame.url;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = obGame.cacheTime;
        }
        return obGame.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.isCache;
    }

    public final String component2() {
        return this.activity;
    }

    public final String component3() {
        return this.expiredTime;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.cacheTime;
    }

    public final ObGame copy(String str, String str2, String str3, String str4, String str5) {
        C7603l.m1980e(str, "isCache");
        C7603l.m1980e(str2, "activity");
        C7603l.m1980e(str3, "expiredTime");
        C7603l.m1980e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str5, "cacheTime");
        return new ObGame(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObGame)) {
            return false;
        }
        ObGame obGame = (ObGame) obj;
        return C7603l.m1984a(this.isCache, obGame.isCache) && C7603l.m1984a(this.activity, obGame.activity) && C7603l.m1984a(this.expiredTime, obGame.expiredTime) && C7603l.m1984a(this.url, obGame.url) && C7603l.m1984a(this.cacheTime, obGame.cacheTime);
    }

    public final String getActivity() {
        return this.activity;
    }

    public final String getCacheTime() {
        return this.cacheTime;
    }

    public final String getExpiredTime() {
        return this.expiredTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.isCache.hashCode() * 31) + this.activity.hashCode()) * 31) + this.expiredTime.hashCode()) * 31) + this.url.hashCode()) * 31) + this.cacheTime.hashCode();
    }

    public final String isCache() {
        return this.isCache;
    }

    public String toString() {
        return "ObGame(isCache=" + this.isCache + ", activity=" + this.activity + ", expiredTime=" + this.expiredTime + ", url=" + this.url + ", cacheTime=" + this.cacheTime + ')';
    }
}
