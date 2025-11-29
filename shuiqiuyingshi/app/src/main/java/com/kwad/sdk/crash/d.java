package com.kwad.sdk.crash;

import android.content.Context;
import android.os.SystemClock;
import com.kwad.sdk.crash.b;
import com.kwad.sdk.crash.model.message.ExceptionMessage;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.crash.a.b f3559a;

    /* renamed from: b  reason: collision with root package name */
    private b f3560b;
    private long c;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final d f3561a = new d((byte) 0);
    }

    private d() {
        this.f3559a = new com.kwad.sdk.crash.a.b();
        this.f3560b = new b.a().a();
    }

    /* synthetic */ d(byte b2) {
        this();
    }

    public static d a() {
        return a.f3561a;
    }

    public final void a(int i, ExceptionMessage exceptionMessage) {
        e a2 = this.f3560b.a();
        if (a2 != null) {
            a2.a(i, exceptionMessage);
        }
    }

    public final void a(b bVar) {
        this.f3560b = bVar;
        this.c = SystemClock.elapsedRealtime();
        this.f3559a.a(bVar.d, bVar.e);
    }

    public final String[] b() {
        return this.f3559a.a();
    }

    public final String[] c() {
        return this.f3559a.b();
    }

    public final String d() {
        return this.f3560b.f3553a.f3577a;
    }

    public final String e() {
        return this.f3560b.f3553a.f3578b;
    }

    public final int f() {
        return this.f3560b.f3553a.f;
    }

    public final Context g() {
        return this.f3560b.j;
    }

    public final g h() {
        return this.f3560b.c;
    }

    public final long i() {
        return SystemClock.elapsedRealtime() - this.c;
    }

    public final boolean j() {
        return this.f3560b.b();
    }
}
