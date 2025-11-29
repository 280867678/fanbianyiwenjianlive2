package com.lxj.easyadapter;

import b.b.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemDelegateManager.kt */
/* loaded from: classes2.dex */
public final class d<T> {

    /* renamed from: a  reason: collision with root package name */
    private j<c<T>> f8028a = new j<>();

    public final int a() {
        return this.f8028a.e();
    }

    @NotNull
    public final c<T> b(int i) {
        c<T> c2 = this.f8028a.c(i);
        if (c2 == null) {
            Intrinsics.throwNpe();
        }
        return c2;
    }

    @NotNull
    public final d<T> c(@NotNull c<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        int b2 = this.f8028a.b((j<c<T>>) delegate);
        if (b2 >= 0) {
            this.f8028a.g(b2);
        }
        return this;
    }

    @NotNull
    public final d<T> a(@NotNull c<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.f8028a.c(this.f8028a.e(), delegate);
        return this;
    }

    public final int b(@NotNull c<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        return this.f8028a.b((j<c<T>>) itemViewDelegate);
    }

    @NotNull
    public final d<T> c(int i) {
        int d2 = this.f8028a.d(i);
        if (d2 >= 0) {
            this.f8028a.g(d2);
        }
        return this;
    }

    @NotNull
    public final d<T> a(int i, @NotNull c<T> delegate) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        if (this.f8028a.c(i) == null) {
            this.f8028a.c(i, delegate);
            return this;
        }
        throw new IllegalArgumentException("An ItemDelegate is already registered for the viewType = " + i + ". Already registered ItemDelegate is " + this.f8028a.c(i));
    }

    public final int a(T t, int i) {
        for (int e = this.f8028a.e() - 1; e >= 0; e--) {
            if (this.f8028a.h(e).a(t, i)) {
                return this.f8028a.e(e);
            }
        }
        throw new IllegalArgumentException("No ItemDelegate added that matches position=" + i + " in data source");
    }

    public final void a(@NotNull f holder, T t, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        int e = this.f8028a.e();
        for (int i2 = 0; i2 < e; i2++) {
            c<T> h = this.f8028a.h(i2);
            if (h.a(t, i)) {
                h.a(holder, t, i);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemDelegateManager added that matches position=" + i + " in data source");
    }

    public final int a(int i) {
        return b(i).a();
    }
}
