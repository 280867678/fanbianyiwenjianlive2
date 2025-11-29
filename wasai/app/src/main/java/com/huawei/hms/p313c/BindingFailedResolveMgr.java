package com.huawei.hms.p313c;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huawei.hms.c.l */
/* loaded from: classes.dex */
class BindingFailedResolveMgr {

    /* renamed from: a */
    static final BindingFailedResolveMgr f15457a = new BindingFailedResolveMgr();

    /* renamed from: b */
    List<Activity> f15458b = new ArrayList(1);

    BindingFailedResolveMgr() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m9203a(Activity activity) {
        for (Activity activity2 : this.f15458b) {
            if (!(activity2 == null || activity2 == activity || activity2.isFinishing())) {
                activity2.finish();
            }
        }
        this.f15458b.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m9202b(Activity activity) {
        this.f15458b.remove(activity);
    }
}
