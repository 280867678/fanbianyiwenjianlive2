package com.zhy.p455a.p456a.p458b;

import p054c.Call;
import p054c.Request;
import p054c.Response;

/* compiled from: Callback.java */
/* renamed from: com.zhy.a.a.b.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6804a<T> {
    public static AbstractC6804a CALLBACK_DEFAULT = new AbstractC6804a() { // from class: com.zhy.a.a.b.a.1
        @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
        public void onError(Call eVar, Exception exc, int i) {
        }

        @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
        public void onResponse(Object obj, int i) {
        }

        @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
        public Object parseNetworkResponse(Response acVar, int i) throws Exception {
            return null;
        }
    };

    public void inProgress(float f, long j, int i) {
    }

    public void onAfter(int i) {
    }

    public void onBefore(Request aaVar, int i) {
    }

    public abstract void onError(Call eVar, Exception exc, int i);

    public abstract void onResponse(T t, int i);

    public abstract T parseNetworkResponse(Response acVar, int i) throws Exception;

    public boolean validateReponse(Response acVar, int i) {
        return acVar.m21171c();
    }
}
