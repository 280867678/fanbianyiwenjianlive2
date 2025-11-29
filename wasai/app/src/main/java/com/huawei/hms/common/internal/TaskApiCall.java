package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hmf.tasks.AbstractC3195a;
import com.huawei.hmf.tasks.C3211f;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.common.internal.m */
/* loaded from: classes.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {

    /* renamed from: a */
    private final String f15554a;

    /* renamed from: b */
    private final String f15555b;

    /* renamed from: d */
    private String f15557d;

    /* renamed from: e */
    private AbstractC3195a f15558e;

    /* renamed from: f */
    private int f15559f = 1;

    /* renamed from: c */
    private Parcelable f15556c = null;

    /* renamed from: a */
    protected abstract void mo8990a(ClientT clientt, ResponseErrorCode kVar, String str, C3211f<ResultT> fVar);

    @Deprecated
    /* renamed from: g */
    public int mo8988g() {
        return 30000000;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.f15554a = str;
        this.f15555b = str2;
        this.f15557d = str3;
    }

    /* renamed from: a */
    public AbstractC3195a m9052a() {
        return this.f15558e;
    }

    /* renamed from: b */
    public String m9051b() {
        return this.f15554a;
    }

    /* renamed from: c */
    public String m9049c() {
        return this.f15557d;
    }

    /* renamed from: d */
    public String m9048d() {
        return this.f15555b;
    }

    /* renamed from: e */
    public Parcelable m9047e() {
        return this.f15556c;
    }

    /* renamed from: f */
    public int m9046f() {
        return this.f15559f;
    }

    /* renamed from: b */
    public final void m9050b(ClientT clientt, ResponseErrorCode kVar, String str, C3211f<ResultT> fVar) {
        AbstractC3195a aVar = this.f15558e;
        if (aVar == null || !aVar.m9447a()) {
            mo8990a(clientt, kVar, str, fVar);
            return;
        }
        HMSLog.m7977b("TaskApiCall", "This Task has been canceled, uri:" + this.f15554a + ", transactionId:" + this.f15557d);
    }
}
