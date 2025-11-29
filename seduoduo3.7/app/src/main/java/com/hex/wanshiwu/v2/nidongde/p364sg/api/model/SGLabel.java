package com.hex.wanshiwu.v2.nidongde.p364sg.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.model.SGLabel */
/* loaded from: classes2.dex */
public final class SGLabel {

    /* renamed from: id */
    public final int f31222id;
    @NotNull
    public final String name;

    public SGLabel(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f31222id = i;
        this.name = name;
    }

    public static /* synthetic */ SGLabel copy$default(SGLabel sGLabel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGLabel.f31222id;
        }
        if ((i2 & 2) != 0) {
            str = sGLabel.name;
        }
        return sGLabel.copy(i, str);
    }

    public final int component1() {
        return this.f31222id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final SGLabel copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new SGLabel(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGLabel)) {
            return false;
        }
        SGLabel sGLabel = (SGLabel) obj;
        return this.f31222id == sGLabel.f31222id && Intrinsics.m3933a((Object) this.name, (Object) sGLabel.name);
    }

    public final int getId() {
        return this.f31222id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31222id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGLabel(id=" + this.f31222id + ", name=" + this.name + ')';
    }
}
