package com.seven.movie.commonservice.wallet.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("用户");
        stringBuilder.append(StringUtils.emptyString(this.phone));
        stringBuilder.append("  推广");
        stringBuilder.append(StringUtils.emptyString(this.gameName));
        stringBuilder.append("  提现分红");
        stringBuilder.append(MoneyUtils.getRealIntMoney((double) this.money));
        return stringBuilder.toString();
    }
}
