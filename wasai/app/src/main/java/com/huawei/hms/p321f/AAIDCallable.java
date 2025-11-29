package com.huawei.hms.p321f;

import android.content.Context;
import com.huawei.hms.aaid.p308b.AAIDResult;
import java.util.concurrent.Callable;

/* renamed from: com.huawei.hms.f.i */
/* loaded from: classes.dex */
public class AAIDCallable implements Callable<AAIDResult> {

    /* renamed from: a */
    private Context f15644a;

    public AAIDCallable(Context context) {
        this.f15644a = context;
    }

    /* renamed from: a */
    public AAIDResult call() throws Exception {
        Context context = this.f15644a;
        if (context != null) {
            String b = AaidUtils.m8980b(context);
            AAIDResult aVar = new AAIDResult();
            aVar.m9322a(b);
            return aVar;
        }
        throw ErrorEnum.m9008a(ErrorEnum.ERROR_ARGUMENTS_INVALID);
    }
}
