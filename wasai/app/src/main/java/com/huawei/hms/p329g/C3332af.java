package com.huawei.hms.p329g;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* renamed from: com.huawei.hms.g.af */
/* loaded from: classes.dex */
public class C3332af {

    /* renamed from: a */
    private static C3332af f15798a = new C3332af();

    /* renamed from: b */
    private boolean f15799b = false;

    /* renamed from: c */
    private Context f15800c = AbstractC3328ab.m8724j();

    private C3332af() {
    }

    /* renamed from: a */
    public static C3332af m8706a() {
        return f15798a;
    }

    @TargetApi(24)
    /* renamed from: b */
    public boolean m8705b() {
        boolean z;
        if (!this.f15799b) {
            if (this.f15800c == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                UserManager userManager = (UserManager) this.f15800c.getSystemService("user");
                if (userManager != null) {
                    z = userManager.isUserUnlocked();
                } else {
                    this.f15799b = false;
                }
            } else {
                z = true;
            }
            this.f15799b = z;
        }
        return this.f15799b;
    }
}
