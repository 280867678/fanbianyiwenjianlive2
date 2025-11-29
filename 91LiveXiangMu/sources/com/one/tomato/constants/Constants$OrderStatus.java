package com.one.tomato.constants;

import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

/* loaded from: classes3.dex */
public enum Constants$OrderStatus {
    APPLY(0, AppUtil.getString(R.string.income_order_status_0)),
    CHECKED(1, AppUtil.getString(R.string.income_order_status_1)),
    UNCHECKED(2, AppUtil.getString(R.string.income_order_status_2)),
    HANDLE(3, AppUtil.getString(R.string.income_order_status_3)),
    CASH_SUCCESS(4, AppUtil.getString(R.string.income_order_status_4)),
    CASH_FAIL(5, AppUtil.getString(R.string.income_order_status_5)),
    PAYMENT_FAIL(6, AppUtil.getString(R.string.income_order_status_6));
    
    private final int key;
    private final String value;

    public int getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    Constants$OrderStatus(int i, String str) {
        this.key = i;
        this.value = str;
    }

    public static String getValueByKey(int i) {
        Constants$OrderStatus[] values = values();
        for (int i2 = 0; i2 < values.length; i2++) {
            if (values[i2].getKey() == i) {
                return values[i2].getValue();
            }
        }
        return "";
    }
}
