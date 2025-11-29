package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Label.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.Label */
/* loaded from: classes2.dex */
public final class Label {

    /* renamed from: id */
    public final int f29637id;
    @NotNull
    public final String name;

    public Label(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f29637id = i;
        this.name = name;
    }

    public static /* synthetic */ Label copy$default(Label label, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = label.f29637id;
        }
        if ((i2 & 2) != 0) {
            str = label.name;
        }
        return label.copy(i, str);
    }

    public final int component1() {
        return this.f29637id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final Label copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new Label(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Label)) {
            return false;
        }
        Label label = (Label) obj;
        return this.f29637id == label.f29637id && Intrinsics.m3933a((Object) this.name, (Object) label.name);
    }

    public final int getId() {
        return this.f29637id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29637id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "Label(id=" + this.f29637id + ", name=" + this.name + ')';
    }
}
