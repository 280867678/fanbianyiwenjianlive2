package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class b<T> {

    /* renamed from: a  reason: collision with root package name */
    private T f3174a;

    /* renamed from: b  reason: collision with root package name */
    private String f3175b;
    private T c;

    public b(String str, T t) {
        this(str, t, t);
    }

    private b(String str, T t, T t2) {
        this.f3175b = str;
        this.c = t;
        this.f3174a = t2;
        com.kwad.sdk.core.config.b.a(this);
    }

    public final String a() {
        return this.f3175b;
    }

    public abstract void a(SharedPreferences.Editor editor);

    public abstract void a(SharedPreferences sharedPreferences);

    public final void a(T t) {
        this.c = t;
    }

    public abstract void a(JSONObject jSONObject);

    public T b() {
        return this.c;
    }

    public final T c() {
        return this.f3174a;
    }
}
