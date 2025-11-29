package com.seven.movie.pay.mvp.model.data;

import com.seven.movie.commonservice.pay.bean.req.AccountRecordq;
import java.util.ArrayList;
import java.util.List;

public class AccountRequestBuilder {
    private int currentPage = 1;
    private Integer incomeType;
    private boolean isRefresh;
    private boolean isShowLoading;
    private boolean isTimeFilter;
    private List<Integer> mMonthList;
    private Integer month = null;

    public boolean isTimeFilter() {
        return this.isTimeFilter;
    }

    public AccountRequestBuilder setTimeFilter(boolean z) {
        this.isTimeFilter = z;
        return this;
    }

    public AccountRequestBuilder setCurrentPage(int i) {
        this.currentPage = i;
        return this;
    }

    public AccountRequestBuilder setMonthList(List<Integer> list) {
        this.mMonthList = list;
        return this;
    }

    public AccountRequestBuilder setMonth(Integer num) {
        this.month = num;
        return this;
    }

    public AccountRequestBuilder setIncomeType(Integer num) {
        this.incomeType = num;
        return this;
    }

    public AccountRequestBuilder setRefresh(boolean z) {
        this.isRefresh = z;
        return this;
    }

    public AccountRequestBuilder setShowLoading(boolean z) {
        this.isShowLoading = z;
        return this;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public List<Integer> getMonthList() {
        return this.mMonthList;
    }

    public Integer getMonth() {
        return this.month;
    }

    public Integer getIncomeType() {
        return this.incomeType;
    }

    public boolean isRefresh() {
        return this.isRefresh;
    }

    public boolean isShowLoading() {
        return this.isShowLoading;
    }

    public AccountRecordq build() {
        AccountRecordq accountRecordq = new AccountRecordq();
        if (this.isRefresh) {
            this.currentPage = 1;
        }
        if (this.isTimeFilter) {
            accountRecordq.setMonth(this.month);
        } else {
            accountRecordq.setMonth(null);
        }
        Integer num = this.incomeType;
        if (num == null || num.intValue() == -1) {
            accountRecordq.setIncomeType(null);
        } else {
            accountRecordq.setIncomeType(this.incomeType);
        }
        return accountRecordq;
    }

    public void clearData() {
        this.currentPage = 1;
        this.mMonthList = new ArrayList();
        this.month = null;
        this.incomeType = null;
        this.isRefresh = true;
        this.isShowLoading = true;
        this.isTimeFilter = false;
    }
}
