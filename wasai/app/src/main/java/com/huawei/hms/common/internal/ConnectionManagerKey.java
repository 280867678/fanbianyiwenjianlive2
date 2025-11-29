package com.huawei.hms.common.internal;

import android.content.Context;
import com.huawei.hms.p313c.Api;
import com.huawei.hms.p313c.Api.AbstractC3231a;

/* renamed from: com.huawei.hms.common.internal.e */
/* loaded from: classes.dex */
public class ConnectionManagerKey<TOption extends Api.AbstractC3231a> {

    /* renamed from: a */
    private final Api<TOption> f15504a;

    /* renamed from: b */
    private final TOption f15505b;

    /* renamed from: c */
    private final boolean f15506c = false;

    /* renamed from: d */
    private final int f15507d;

    /* renamed from: e */
    private final String f15508e;

    /* renamed from: f */
    private final Context f15509f;

    private ConnectionManagerKey(Context context, Api<TOption> aVar, TOption toption, String str) {
        this.f15509f = context;
        this.f15504a = aVar;
        this.f15505b = toption;
        this.f15507d = Objects.m9094a(this.f15509f, this.f15504a, this.f15505b);
        this.f15508e = str;
    }

    /* renamed from: a */
    public static <TOption extends Api.AbstractC3231a> ConnectionManagerKey<TOption> m9129a(Context context, Api<TOption> aVar, TOption toption, String str) {
        return new ConnectionManagerKey<>(context, aVar, toption, str);
    }

    public final int hashCode() {
        return this.f15507d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionManagerKey)) {
            return false;
        }
        ConnectionManagerKey eVar = (ConnectionManagerKey) obj;
        return this.f15506c == eVar.f15506c && Objects.m9095a(this.f15504a, eVar.f15504a) && Objects.m9095a(this.f15505b, eVar.f15505b) && Objects.m9095a(this.f15508e, eVar.f15508e) && Objects.m9095a(this.f15509f, eVar.f15509f);
    }
}
