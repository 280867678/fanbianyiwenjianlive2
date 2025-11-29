package com.one.tomato.constants;

import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

public enum Constants$IncomeStatus {
    INCOME(2, AppUtil.getString(R.string.income_type_in)),
    COST(1, AppUtil.getString(R.string.income_type_out));
    
    private final int key;
    private final String value;

    public int getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    private Constants$IncomeStatus(int i, String str) {
        this.key = i;
        this.value = str;
    }

    public static String getValueByKey(int i) {
        Constants$IncomeStatus[] values = values();
        for (int i2 = 0; i2 < values.length; i2++) {
            if (values[i2].getKey() == i) {
                return values[i2].getValue();
            }
        }
        return "";
    }
}
