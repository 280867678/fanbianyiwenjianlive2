package com.hex.wanshiwu.v2.nidongde.model;

import com.chad.library.adapter.base.entity.SectionEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommonIndexSectionModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel */
/* loaded from: classes2.dex */
public final class CommonIndexSectionModel implements SectionEntity {

    /* renamed from: a */
    public final boolean f31009a;
    @NotNull

    /* renamed from: b */
    public final Object f31010b;

    public CommonIndexSectionModel(boolean z, @NotNull Object data) {
        Intrinsics.m3923c(data, "data");
        this.f31009a = z;
        this.f31010b = data;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    /* renamed from: a */
    public int mo11903a() {
        return SectionEntity.DefaultImpls.m31872a(this);
    }

    @Override // com.chad.library.adapter.base.entity.SectionEntity
    /* renamed from: b */
    public boolean mo11902b() {
        return this.f31009a;
    }

    @NotNull
    /* renamed from: c */
    public final Object m11901c() {
        return this.f31010b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonIndexSectionModel)) {
            return false;
        }
        CommonIndexSectionModel commonIndexSectionModel = (CommonIndexSectionModel) obj;
        return mo11902b() == commonIndexSectionModel.mo11902b() && Intrinsics.m3933a(this.f31010b, commonIndexSectionModel.f31010b);
    }

    public int hashCode() {
        boolean b = mo11902b();
        if (b) {
            b = true;
        }
        int i = b ? 1 : 0;
        int i2 = b ? 1 : 0;
        return (i * 31) + this.f31010b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommonIndexSectionModel(isHeader=" + mo11902b() + ", data=" + this.f31010b + ')';
    }
}
