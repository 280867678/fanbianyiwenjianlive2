package com.seven.movie.commonres.loading;

import com.seven.movie.commonres.R;

/* loaded from: classes10.dex */
public class LoadEntity {
    public String emptyStr;
    public String emptyThemeStr;
    public String loadingTip;
    public int mBtnDesc;
    public int mEmptyMsg;
    public int mEmptyRes;
    public int status;

    public LoadEntity() {
    }

    public LoadEntity(String str) {
        this.emptyStr = str;
    }

    public LoadEntity(String str, String str2) {
        this.emptyStr = str2;
        this.emptyThemeStr = str;
    }

    public LoadEntity(int i, int i2, int i3) {
        this.mEmptyMsg = i;
        this.mEmptyRes = i2;
        this.mBtnDesc = i3;
    }

    public LoadEntity providerEmptyCollectFilm() {
        return new LoadEntity(R.string.load_empty_film, R.mipmap.empty_collect, R.string.loading_click_retry_film);
    }

    public LoadEntity providerEmptyMyPromotion() {
        return new LoadEntity(R.string.load_empty_promotion, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyIncome() {
        return new LoadEntity(R.string.income_empty, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyFriend() {
        return new LoadEntity(R.string.friend_empty, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptySearchResult() {
        return new LoadEntity(R.string.search_result_empty, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyExchangeCode() {
        return new LoadEntity(R.string.empty_exchange_code, R.mipmap.empty_data, R.string.empty_exchange_code_btn);
    }

    public LoadEntity providerEmptyExchangeCodeNotPromotion() {
        return new LoadEntity(R.string.empty_exchange_code, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyDownloading() {
        return new LoadEntity(R.string.empty_downloading, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyCollect() {
        return new LoadEntity(R.string.empty_collect, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyHistory() {
        return new LoadEntity(R.string.empty_history, R.mipmap.empty_data, 0);
    }

    public LoadEntity providerEmptyNewIncome() {
        return new LoadEntity(R.string.empty_income, R.mipmap.empty_data, 0);
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
