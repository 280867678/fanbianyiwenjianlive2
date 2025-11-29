package com.dhh.websocket;

import android.annotation.SuppressLint;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: com.dhh.websocket.i */
/* loaded from: classes2.dex */
public abstract class AbstractC4525i<T> extends AbstractC4524h {

    /* renamed from: c */
    private static final Gson f13183c = new Gson();

    /* renamed from: b */
    protected Type f13184b;

    /* renamed from: a */
    protected abstract void m55465a(T t);

    public AbstractC4525i() {
        m55462e();
    }

    /* renamed from: e */
    private void m55462e() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            this.f13184b = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
            return;
        }
        throw new RuntimeException("No generics found!");
    }

    @Override // com.dhh.websocket.AbstractC4524h
    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    protected void mo55464a(String str) {
        AbstractC18590z.m15369a(str).m15073u(new AbstractC17774h<String, T>() { // from class: com.dhh.websocket.i.2
            /* renamed from: a */
            public T apply(String str2) throws Exception {
                try {
                    return (T) AbstractC4525i.f13183c.fromJson(str2, AbstractC4525i.this.f13184b);
                } catch (JsonSyntaxException unused) {
                    return (T) AbstractC4525i.f13183c.fromJson((String) AbstractC4525i.f13183c.fromJson(str2, (Class<Object>) String.class), AbstractC4525i.this.f13184b);
                }
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j((AbstractC17773g<T>) new AbstractC17773g<T>() { // from class: com.dhh.websocket.i.1
            @Override // io.reactivex.p468c.AbstractC17773g
            public void accept(T t) throws Exception {
                AbstractC4525i.this.m55465a((AbstractC4525i) t);
            }
        });
    }
}
