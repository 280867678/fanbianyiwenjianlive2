package com.one.tomato.constants;

import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

/* loaded from: classes3.dex */
public enum Constants$IncomeTypePlant {
    INCOME(2, AppUtil.getString(R.string.income_detail_type_in)),
    COST(1, AppUtil.getString(R.string.income_detail_type_out)),
    MINUS_MONEY(3, AppUtil.getString(R.string.income_minus_money)),
    ADD_MONEY(4, AppUtil.getString(R.string.income_add_money));
    
    private final int key;
    private final String value;

    public int getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    Constants$IncomeTypePlant(int i, String str) {
        this.key = i;
        this.value = str;
    }

    public static String getValueByKey(int i) {
        Constants$IncomeTypePlant[] values = values();
        for (int i2 = 0; i2 < values.length; i2++) {
            if (values[i2].getKey() == i) {
                return values[i2].getValue();
            }
        }
        return "";
    }
}
