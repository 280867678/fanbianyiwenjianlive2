package com.hex.wanshiwu.v2.util;

import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.util.RouterUtil;

/* renamed from: com.hex.wanshiwu.v2.util.AccountUtil */
/* loaded from: classes2.dex */
public class AccountUtil {
    /* renamed from: a */
    public static boolean m8929a() {
        Account c = AccountRepo.m9074b().m9072c();
        if (c == null) {
            return false;
        }
        return !c.userName.equals("") && !c.password.equals("") && RouterUtil.f28741e != null;
    }

    /* renamed from: b */
    public static boolean m8928b() {
        Account c = AccountRepo.m9074b().m9072c();
        if (c == null) {
            return false;
        }
        return !c.userName.equals("") && !c.password.equals("");
    }
}
