package com.huawei.hms.p313c;

import com.huawei.hms.common.p314a.ConnectionPostProcessor;
import com.huawei.hms.p313c.Api.AbstractC3231a;
import java.util.List;

/* renamed from: com.huawei.hms.c.a */
/* loaded from: classes.dex */
public class Api<O extends AbstractC3231a> {

    /* renamed from: a */
    public List<ConnectionPostProcessor> f15395a;

    /* renamed from: b */
    private final String f15396b;

    /* renamed from: c */
    private final AbstractC3232b<O> f15397c = null;

    /* compiled from: Api.java */
    /* renamed from: com.huawei.hms.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3231a {
    }

    /* compiled from: Api.java */
    /* renamed from: com.huawei.hms.c.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3232b<O> {
    }

    public Api(String str) {
        this.f15396b = str;
    }

    /* renamed from: a */
    public String m9276a() {
        return this.f15396b;
    }

    /* renamed from: b */
    public List<ConnectionPostProcessor> m9275b() {
        return this.f15395a;
    }
}
