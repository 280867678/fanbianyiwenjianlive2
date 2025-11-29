package com.seven.movie.commonservice.wallet.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class GameMarqueep {
    private String gameName;
    private int money;
    private String phone;
    private long requestTime;
    private long time;

    public String getGameName() {
        return this.gameName;
    }

    public void setGameName(String str) {
        this.gameName = str;
    }

    public int getMoney() {
        return this.money;
    }

    public void setMoney(int i) {
        this.money = i;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public long getRequestTime() {
        return this.requestTime;
    }

    public void setRequestTime(long j) {
        this.requestTime = j;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String getMarqueeData() {
        return "用户" + StringUtils.emptyString(this.phone) + "  推广" + StringUtils.emptyString(this.gameName) + "  提现分红" + MoneyUtils.getRealIntMoney(this.money);
    }
}
