package e.c.a.k;

import me.pzyhe.gdlrup.R;

/* compiled from: PayUtil.java */
/* loaded from: classes.dex */
public class w {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1858665652:
                if (str.equals("bankcard")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1414960566:
                if (str.equals("alipay")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -791770330:
                if (str.equals("wechat")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 92750597:
                if (str.equals("agent")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return R.mipmap.icon_alipay;
        }
        if (c2 == 1) {
            return R.mipmap.icon_wechat_pay;
        }
        if (c2 == 2) {
            return R.mipmap.icon_union;
        }
        if (c2 != 3) {
            return -1;
        }
        return R.mipmap.icon_agent_pay;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String b(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1858665652:
                if (str.equals("bankcard")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1414960566:
                if (str.equals("alipay")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -791770330:
                if (str.equals("wechat")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 92750597:
                if (str.equals("agent")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return n.a((int) R.string.coin_pay_ali);
        }
        if (c2 == 1) {
            return n.a((int) R.string.coin_pay_wx);
        }
        if (c2 == 2) {
            return n.a((int) R.string.coin_pay_union_pay);
        }
        if (c2 != 3) {
            return n.a((int) R.string.str_unknown);
        }
        return n.a((int) R.string.coin_pay_agent_pay);
    }

    public static String c(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 3569) {
            if (str.equals("pa")) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 3570) {
            if (str.equals("pb")) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode == 3575) {
            if (str.equals("pg")) {
                c2 = 5;
            }
            c2 = 65535;
        } else if (hashCode == 3576) {
            if (str.equals("ph")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode != 3590) {
            if (hashCode == 3591 && str.equals("pw")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("pv")) {
                c2 = 4;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return n.a((int) R.string.coin_pay_ali);
        }
        if (c2 == 1) {
            return n.a((int) R.string.coin_pay_wx);
        }
        if (c2 == 2) {
            return n.a((int) R.string.coin_pay_hua_bei);
        }
        if (c2 == 3) {
            return n.a((int) R.string.coin_pay_union_pay);
        }
        if (c2 == 4) {
            return n.a((int) R.string.coin_pay_visa);
        }
        if (c2 != 5) {
            return n.a((int) R.string.str_unknown);
        }
        return n.a((int) R.string.coin_pay_agent);
    }

    public static int d(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 3569) {
            if (str.equals("pa")) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 3570) {
            if (str.equals("pb")) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode == 3575) {
            if (str.equals("pg")) {
                c2 = 5;
            }
            c2 = 65535;
        } else if (hashCode == 3576) {
            if (str.equals("ph")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode != 3590) {
            if (hashCode == 3591 && str.equals("pw")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("pv")) {
                c2 = 4;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return R.mipmap.icon_alipay;
        }
        if (c2 == 1) {
            return R.mipmap.icon_wechat_pay;
        }
        if (c2 == 2) {
            return R.mipmap.icon_hua_bei;
        }
        if (c2 == 3) {
            return R.mipmap.icon_union;
        }
        if (c2 == 4) {
            return R.mipmap.icon_visa;
        }
        if (c2 != 5) {
            return -1;
        }
        return R.mipmap.icon_agent_pay;
    }

    public static String a(int i2) {
        if (i2 == 0) {
            return n.a((int) R.string.pay_unpaid);
        }
        if (i2 == 99) {
            return n.a((int) R.string.pay_fail);
        }
        if (i2 == 2) {
            return n.a((int) R.string.pay_paying);
        }
        if (i2 != 3) {
            return n.a((int) R.string.pay_unknown_status);
        }
        return n.a((int) R.string.pay_success);
    }
}
