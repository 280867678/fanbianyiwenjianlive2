package com.huawei.hms.support.api;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.support.api.p337a.ApiClient;
import com.huawei.hms.support.api.p337a.Status;

/* renamed from: com.huawei.hms.support.api.b */
/* loaded from: classes.dex */
public class ResolvePendingResult<T extends IMessageEntity> extends PendingResultImpl<ResolveResult<T>, T> {
    protected ResolvePendingResult(ApiClient bVar, String str, IMessageEntity bVar2, Class<T> cls) {
        super(bVar, str, bVar2, cls);
    }

    /* renamed from: a */
    public static <R extends IMessageEntity> ResolvePendingResult<R> m8034a(ApiClient bVar, String str, IMessageEntity bVar2, Class<R> cls) {
        return new ResolvePendingResult<>(bVar, str, bVar2, cls);
    }

    /* renamed from: b */
    public ResolveResult<T> mo8027a(T t) {
        ResolveResult<T> cVar = new ResolveResult<>(t);
        cVar.m8045a(new Status(0));
        return cVar;
    }
}
