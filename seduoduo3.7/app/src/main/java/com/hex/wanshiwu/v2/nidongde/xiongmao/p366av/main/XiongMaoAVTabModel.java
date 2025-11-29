package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.main;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoAVTabType.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.main.XiongMaoAVTabModel */
/* loaded from: classes2.dex */
public final class XiongMaoAVTabModel {
    @NotNull

    /* renamed from: a */
    public final XiongMaoAVTabType f31891a;
    @NotNull

    /* renamed from: b */
    public final String f31892b;
    @NotNull

    /* renamed from: c */
    public final String f31893c;

    public XiongMaoAVTabModel(@NotNull XiongMaoAVTabType type, @NotNull String name, @NotNull String params) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(params, "params");
        this.f31891a = type;
        this.f31892b = name;
        this.f31893c = params;
    }

    @NotNull
    /* renamed from: a */
    public final String m9974a() {
        return this.f31892b;
    }

    @NotNull
    /* renamed from: b */
    public final String m9973b() {
        return this.f31893c;
    }

    @NotNull
    /* renamed from: c */
    public final XiongMaoAVTabType m9972c() {
        return this.f31891a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoAVTabModel)) {
            return false;
        }
        XiongMaoAVTabModel xiongMaoAVTabModel = (XiongMaoAVTabModel) obj;
        return this.f31891a == xiongMaoAVTabModel.f31891a && Intrinsics.m3933a((Object) this.f31892b, (Object) xiongMaoAVTabModel.f31892b) && Intrinsics.m3933a((Object) this.f31893c, (Object) xiongMaoAVTabModel.f31893c);
    }

    public int hashCode() {
        return (((this.f31891a.hashCode() * 31) + this.f31892b.hashCode()) * 31) + this.f31893c.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoAVTabModel(type=" + this.f31891a + ", name=" + this.f31892b + ", params=" + this.f31893c + ')';
    }
}
