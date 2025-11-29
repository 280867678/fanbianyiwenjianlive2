package com.jakewharton.rxbinding2.internal;

import android.support.annotation.RestrictTo;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.Callable;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.jakewharton.rxbinding2.internal.a */
/* loaded from: classes4.dex */
public final class C7948a {

    /* renamed from: a */
    public static final Callable<Boolean> f25979a;

    /* renamed from: b */
    public static final AbstractC17784r<Object> f25980b;

    /* renamed from: c */
    private static final CallableC7949a f25981c = new CallableC7949a(true);

    static {
        CallableC7949a aVar = f25981c;
        f25979a = aVar;
        f25980b = aVar;
    }

    /* renamed from: com.jakewharton.rxbinding2.internal.a$a */
    /* loaded from: classes4.dex */
    private static final class CallableC7949a implements AbstractC17784r<Object>, Callable<Boolean> {

        /* renamed from: a */
        private final Boolean f25982a;

        CallableC7949a(Boolean bool) {
            this.f25982a = bool;
        }

        /* renamed from: a */
        public Boolean call() {
            return this.f25982a;
        }

        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(Object obj) throws Exception {
            return this.f25982a.booleanValue();
        }
    }

    private C7948a() {
        throw new AssertionError("No instances.");
    }
}
