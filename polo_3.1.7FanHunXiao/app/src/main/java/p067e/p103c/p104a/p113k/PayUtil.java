package p067e.p103c.p104a.p113k;

import me.pzyhe.gdlrup.R;

/* renamed from: e.c.a.k.w */
/* loaded from: classes.dex */
public class PayUtil {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m9405a(String str) {
        char c;
        switch (str.hashCode()) {
            case -1858665652:
                if (str.equals("bankcard")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1414960566:
                if (str.equals("alipay")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -791770330:
                if (str.equals("wechat")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 92750597:
                if (str.equals("agent")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return R.mipmap.icon_alipay;
        }
        if (c == 1) {
            return R.mipmap.icon_wechat_pay;
        }
        if (c == 2) {
            return R.mipmap.icon_union;
        }
        if (c != 3) {
            return -1;
        }
        return R.mipmap.icon_agent_pay;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static String m9404b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1858665652:
                if (str.equals("bankcard")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1414960566:
                if (str.equals("alipay")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -791770330:
                if (str.equals("wechat")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 92750597:
                if (str.equals("agent")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_ali);
        }
        if (c == 1) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_wx);
        }
        if (c == 2) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_union_pay);
        }
        if (c != 3) {
            return CustomWordUtil.m9463a((int) R.string.str_unknown);
        }
        return CustomWordUtil.m9463a((int) R.string.coin_pay_agent_pay);
    }

    /* renamed from: c */
    public static String m9403c(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3569) {
            if (str.equals("pa")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 3570) {
            if (str.equals("pb")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 3575) {
            if (str.equals("pg")) {
                c = 5;
            }
            c = 65535;
        } else if (hashCode == 3576) {
            if (str.equals("ph")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 3590) {
            if (hashCode == 3591 && str.equals("pw")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("pv")) {
                c = 4;
            }
            c = 65535;
        }
        if (c == 0) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_ali);
        }
        if (c == 1) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_wx);
        }
        if (c == 2) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_hua_bei);
        }
        if (c == 3) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_union_pay);
        }
        if (c == 4) {
            return CustomWordUtil.m9463a((int) R.string.coin_pay_visa);
        }
        if (c != 5) {
            return CustomWordUtil.m9463a((int) R.string.str_unknown);
        }
        return CustomWordUtil.m9463a((int) R.string.coin_pay_agent);
    }

    /* renamed from: d */
    public static int m9402d(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3569) {
            if (str.equals("pa")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 3570) {
            if (str.equals("pb")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 3575) {
            if (str.equals("pg")) {
                c = 5;
            }
            c = 65535;
        } else if (hashCode == 3576) {
            if (str.equals("ph")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 3590) {
            if (hashCode == 3591 && str.equals("pw")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("pv")) {
                c = 4;
            }
            c = 65535;
        }
        if (c == 0) {
            return R.mipmap.icon_alipay;
        }
        if (c == 1) {
            return R.mipmap.icon_wechat_pay;
        }
        if (c == 2) {
            return R.mipmap.icon_hua_bei;
        }
        if (c == 3) {
            return R.mipmap.icon_union;
        }
        if (c == 4) {
            return R.mipmap.icon_visa;
        }
        if (c != 5) {
            return -1;
        }
        return R.mipmap.icon_agent_pay;
    }

    /* renamed from: a */
    public static String m9406a(int i) {
        if (i == 0) {
            return CustomWordUtil.m9463a((int) R.string.pay_unpaid);
        }
        if (i == 99) {
            return CustomWordUtil.m9463a((int) R.string.pay_fail);
        }
        if (i == 2) {
            return CustomWordUtil.m9463a((int) R.string.pay_paying);
        }
        if (i != 3) {
            return CustomWordUtil.m9463a((int) R.string.pay_unknown_status);
        }
        return CustomWordUtil.m9463a((int) R.string.pay_success);
    }
}
