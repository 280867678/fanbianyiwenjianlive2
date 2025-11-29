package com.seven.movie.commonservice.pay.bean.rep;

import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.List;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("支出：¥");
        stringBuilder.append(MoneyUtils.getRealMoneyCent(this.totalOut.longValue()));
        return stringBuilder.toString();
    }

    public String getRealTotalIn() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("收入：¥");
        stringBuilder.append(MoneyUtils.getRealMoneyCent(this.totalIn.longValue()));
        return stringBuilder.toString();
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
