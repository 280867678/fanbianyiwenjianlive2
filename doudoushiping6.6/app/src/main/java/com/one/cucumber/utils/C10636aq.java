package com.one.cucumber.utils;

import com.one.cucumber.C8607R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.utils.aq */
/* loaded from: classes4.dex */
public class C10636aq {

    /* renamed from: a */
    private static final Map<String, Integer> f36147a = new HashMap();

    private C10636aq() {
    }

    static {
        f36147a.put(String.valueOf(1), Integer.valueOf(C8607R.C8609drawable.vip_gray));
        f36147a.put(String.valueOf(2), Integer.valueOf(C8607R.C8609drawable.vip_blue));
        f36147a.put(String.valueOf(3), Integer.valueOf(C8607R.C8609drawable.vip_blue));
        f36147a.put(String.valueOf(4), Integer.valueOf(C8607R.C8609drawable.vip_crown));
        f36147a.put(String.valueOf(5), Integer.valueOf(C8607R.C8609drawable.vip_gray_select1));
        f36147a.put(String.valueOf(6), Integer.valueOf(C8607R.C8609drawable.vip_blue_selected1));
        f36147a.put(String.valueOf(7), Integer.valueOf(C8607R.C8609drawable.vip_blue_selected1));
        f36147a.put(String.valueOf(8), Integer.valueOf(C8607R.C8609drawable.vip_crown_selected1));
        f36147a.put(String.valueOf(10), Integer.valueOf(C8607R.C8609drawable.vip_two));
        f36147a.put(String.valueOf(14), Integer.valueOf(C8607R.C8609drawable.vip_two_selected));
        f36147a.put(String.valueOf(9), Integer.valueOf(C8607R.C8609drawable.vip_gray_select1));
        f36147a.put(String.valueOf(99), Integer.valueOf(C8607R.C8609drawable.vip_svip));
    }

    /* renamed from: a */
    public static int m36544a(int i) {
        if (f36147a.containsKey(String.valueOf(i))) {
            return f36147a.get(String.valueOf(i)).intValue();
        }
        return 0;
    }

    /* renamed from: b */
    public static int m36543b(int i) {
        if (i == 1) {
            return C8607R.C8609drawable.card_vip_months;
        }
        if (i == 2 || i == 3) {
            return C8607R.C8609drawable.card_vip_seasons;
        }
        if (i == 4) {
            return C8607R.C8609drawable.card_vip_years;
        }
        if (i != 10) {
            return C8607R.C8609drawable.card_default;
        }
        return C8607R.C8609drawable.card_vip_two;
    }

    /* renamed from: c */
    public static int m36542c(int i) {
        if (i == 1) {
            return C8607R.C8609drawable.badge1_getting_started;
        }
        if (i == 2) {
            return C8607R.C8609drawable.badge1_advanced;
        }
        if (i == 3) {
            return C8607R.C8609drawable.badge1_talent;
        }
        if (i == 4) {
            return C8607R.C8609drawable.badge1_expert;
        }
        if (i != 5) {
            return 0;
        }
        return C8607R.C8609drawable.badge1_professor;
    }
}
