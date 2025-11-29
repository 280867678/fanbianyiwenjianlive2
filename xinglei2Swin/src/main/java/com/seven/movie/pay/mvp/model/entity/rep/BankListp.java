package com.seven.movie.pay.mvp.model.entity.rep;

import com.seven.movie.commonservice.pay.bean.BankInfop;
import java.util.List;

public class BankListp {
    private List<BankInfop> bankList;

    public List<BankInfop> getBankList() {
        return this.bankList;
    }

    public void setBankList(List<BankInfop> list) {
        this.bankList = list;
    }
}
