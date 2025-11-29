package com;

import arm.w9;
import java.util.Queue;

/* compiled from: ۢۖۢۖۖۖۖۖۖۢۢۖۖۖۢۖۢۖۖۖۖۢۢۢۖۖۢۖۢۖ */
/* renamed from: com.ki */
/* loaded from: classes6.dex */
public abstract class AbstractC8012ki<T extends w9> {

    /* renamed from: a */
    public final Queue<T> f26152a = C12065tH.m31490a(20);

    /* renamed from: a */
    public abstract T m43623a();

    /* renamed from: a */
    public void m43622a(T t) {
        if (this.f26152a.size() < 20) {
            this.f26152a.offer(t);
        }
    }

    /* renamed from: b */
    public T m43621b() {
        AbstractC11202oz poll = this.f26152a.poll();
        return poll == null ? m43623a() : poll;
    }
}
