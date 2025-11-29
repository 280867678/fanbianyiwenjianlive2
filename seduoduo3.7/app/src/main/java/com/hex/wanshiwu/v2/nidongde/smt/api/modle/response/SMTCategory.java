package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTCategory */
/* loaded from: classes2.dex */
public final class SMTCategory {
    public final int cat_id;
    @Nullable
    public final List<SMTVideo> list;
    @NotNull
    public final String name;
    @NotNull
    public final String type;

    public SMTCategory(@NotNull String name, @NotNull String type, @Nullable List<SMTVideo> list, int i) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(type, "type");
        this.name = name;
        this.type = type;
        this.list = list;
        this.cat_id = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTCategory copy$default(SMTCategory sMTCategory, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sMTCategory.name;
        }
        if ((i2 & 2) != 0) {
            str2 = sMTCategory.type;
        }
        if ((i2 & 4) != 0) {
            list = sMTCategory.list;
        }
        if ((i2 & 8) != 0) {
            i = sMTCategory.cat_id;
        }
        return sMTCategory.copy(str, str2, list, i);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final List<SMTVideo> component3() {
        return this.list;
    }

    public final int component4() {
        return this.cat_id;
    }

    @NotNull
    public final SMTCategory copy(@NotNull String name, @NotNull String type, @Nullable List<SMTVideo> list, int i) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(type, "type");
        return new SMTCategory(name, type, list, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTCategory)) {
            return false;
        }
        SMTCategory sMTCategory = (SMTCategory) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) sMTCategory.name) && Intrinsics.m3933a((Object) this.type, (Object) sMTCategory.type) && Intrinsics.m3933a(this.list, sMTCategory.list) && this.cat_id == sMTCategory.cat_id;
    }

    public final int getCat_id() {
        return this.cat_id;
    }

    @Nullable
    public final List<SMTVideo> getList() {
        return this.list;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.name.hashCode() * 31) + this.type.hashCode()) * 31;
        List<SMTVideo> list = this.list;
        int hashCode3 = list == null ? 0 : list.hashCode();
        hashCode = Integer.valueOf(this.cat_id).hashCode();
        return ((hashCode2 + hashCode3) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "SMTCategory(name=" + this.name + ", type=" + this.type + ", list=" + this.list + ", cat_id=" + this.cat_id + ')';
    }

    public /* synthetic */ SMTCategory(String str, String str2, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, list, (i2 & 8) != 0 ? 0 : i);
    }
}
