package com.seven.movie.commonres.entity;

import com.common.use.util.StringUtils;

/* loaded from: classes10.dex */
public class MyListBean {
    public static final int STATUS_APPLAY_MOVIE = 5;
    public static final int STATUS_BUY = 3;
    public static final int STATUS_CACHE = 0;
    public static final int STATUS_CREATOR = 6;
    public static final int STATUS_FEED_BACK_GAME = 306;
    public static final int STATUS_FEED_BACK_LIVE = 305;
    public static final int STATUS_FEED_BACK_MOVIE = 301;
    public static final int STATUS_FEED_BACK_OTHER = 307;
    public static final int STATUS_FEED_BACK_PROMOTION = 303;
    public static final int STATUS_FEED_BACK_RECHARGE = 300;
    public static final int STATUS_FEED_BACK_UPLOAD = 302;
    public static final int STATUS_FEED_BACK_WITHDRAW = 304;
    public static final int STATUS_GAME = 100;
    public static final int STATUS_GROUP = 7;
    public static final int STATUS_IDENTIFY_CARD = 106;
    public static final int STATUS_LIKE = 2;
    public static final int STATUS_LIVE = 103;
    public static final int STATUS_LOU_FENG = 104;
    public static final int STATUS_MAKE_MONEY = 105;
    public static final int STATUS_MOST_FANS = 203;
    public static final int STATUS_MOST_LOCAL_TYCOON = 202;
    public static final int STATUS_MOST_MAKE_MONEY = 201;
    public static final int STATUS_MOST_POPULARITY = 204;
    public static final int STATUS_PLAY_RECORD = 1;
    public static final int STATUS_PROMOTION = 101;
    public static final int STATUS_PROXY = 102;
    public static final int STATUS_WORKS = 4;
    private String name;
    private int resId;
    private boolean showItem = true;
    private int type;

    public boolean isShowItem() {
        return this.showItem;
    }

    public void setShowItem(boolean z) {
        this.showItem = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getResId() {
        return this.resId;
    }

    public void setResId(int i) {
        this.resId = i;
    }

    public String getName() {
        return StringUtils.emptyString(this.name);
    }

    public void setName(String str) {
        this.name = str;
    }
}
