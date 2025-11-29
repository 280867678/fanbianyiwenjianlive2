package com.one.cucumber.p292ui.pay.core;

import com.one.cucumber.C8607R;
import java.util.Locale;

/* renamed from: com.one.cucumber.ui.pay.core.PayChannel */
/* loaded from: classes4.dex */
public enum PayChannel {
    UNKNOWN(C8607R.mipmap.ic_launcher),
    BALANCE(C8607R.C8609drawable.ic_pay_channel_balance),
    ALIPAY(C8607R.C8609drawable.pay_icon_zfb),
    WX(C8607R.C8609drawable.pay_icon_wx),
    UNIONPAY(C8607R.C8609drawable.bankcard),
    CLOUDFLASHPAY(C8607R.C8609drawable.icon_cloud_flash_pay),
    PTPAY(C8607R.C8609drawable.potato_pay),
    KFPAY(C8607R.mipmap.ic_launcher);
    
    private final int logoResId;

    PayChannel(int i) {
        this.logoResId = i;
    }

    public int getLogoResId() {
        return this.logoResId;
    }

    public String lowerCaseName() {
        return name().toLowerCase();
    }

    /* renamed from: is */
    public boolean m38466is(String str) {
        if (this == UNKNOWN) {
            for (PayChannel payChannel : values()) {
                if (payChannel.m38466is(str)) {
                    return false;
                }
            }
            return true;
        }
        return name().equals(str == null ? "" : str.toUpperCase(Locale.ENGLISH));
    }

    public static PayChannel parse(String str) {
        try {
            return valueOf(str.toUpperCase(Locale.ENGLISH));
        } catch (Exception e) {
            e.printStackTrace();
            return UNKNOWN;
        }
    }
}
