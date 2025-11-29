package com.seven.movie.commonservice.pay.bean.rep;

import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.List;

/* loaded from: classes10.dex */
public class AccountDetailp {
    private List<AccountRecordDetailp> data;
    private String month;
    private int monthInt;
    private Long totalIn;
    private Long totalOut;

    public String getMonth() {
        return this.month;
    }

    public int getMonthInt() {
        return this.monthInt;
    }

    public void setMonthInt(int i) {
        this.monthInt = i;
    }

    public void setMonth(String str) {
        this.month = str;
    }

    public Long getTotalIn() {
        return this.totalIn;
    }

    public void setTotalIn(Long l) {
        this.totalIn = l;
    }

    public Long getTotalOut() {
        return this.totalOut;
    }

    public String getRealTotalOut() {
        return "支出：¥" + MoneyUtils.getRealMoneyCent(this.totalOut.longValue());
    }

    public String getRealTotalIn() {
        return "收入：¥" + MoneyUtils.getRealMoneyCent(this.totalIn.longValue());
    }

    public void setTotalOut(Long l) {
        this.totalOut = l;
    }

    public List<AccountRecordDetailp> getData() {
        return this.data;
    }

    public void setData(List<AccountRecordDetailp> list) {
        this.data = list;
    }
}
