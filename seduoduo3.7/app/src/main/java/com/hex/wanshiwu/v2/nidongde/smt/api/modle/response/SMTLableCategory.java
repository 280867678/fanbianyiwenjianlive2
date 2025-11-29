package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTLabel */
/* loaded from: classes2.dex */
public final class SMTLableCategory {
    @NotNull
    public final String label;
    @NotNull
    public final String value;

    public SMTLableCategory(@NotNull String label, @NotNull String value) {
        Intrinsics.m3923c(label, "label");
        Intrinsics.m3923c(value, "value");
        this.label = label;
        this.value = value;
    }

    public static /* synthetic */ SMTLableCategory copy$default(SMTLableCategory sMTLabel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sMTLabel.label;
        }
        if ((i & 2) != 0) {
            str2 = sMTLabel.value;
        }
        return sMTLabel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.label;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final SMTLableCategory copy(@NotNull String label, @NotNull String value) {
        Intrinsics.m3923c(label, "label");
        Intrinsics.m3923c(value, "value");
        return new SMTLableCategory(label, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTLableCategory)) {
            return false;
        }
        SMTLableCategory sMTLabel = (SMTLableCategory) obj;
        return Intrinsics.m3933a((Object) this.label, (Object) sMTLabel.label) && Intrinsics.m3933a((Object) this.value, (Object) sMTLabel.value);
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTLabel(label=" + this.label + ", value=" + this.value + ')';
    }
}
