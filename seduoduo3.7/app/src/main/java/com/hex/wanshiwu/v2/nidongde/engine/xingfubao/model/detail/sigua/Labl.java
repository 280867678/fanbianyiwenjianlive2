package com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Labl.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua.Labl */
/* loaded from: classes2.dex */
public final class Labl {

    /* renamed from: id */
    public final int f29690id;
    @NotNull
    public final String name;

    public Labl(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f29690id = i;
        this.name = name;
    }

    public static /* synthetic */ Labl copy$default(Labl labl, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = labl.f29690id;
        }
        if ((i2 & 2) != 0) {
            str = labl.name;
        }
        return labl.copy(i, str);
    }

    public final int component1() {
        return this.f29690id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final Labl copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new Labl(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Labl)) {
            return false;
        }
        Labl labl = (Labl) obj;
        return this.f29690id == labl.f29690id && Intrinsics.m3933a((Object) this.name, (Object) labl.name);
    }

    public final int getId() {
        return this.f29690id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29690id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "Labl(id=" + this.f29690id + ", name=" + this.name + ')';
    }
}
