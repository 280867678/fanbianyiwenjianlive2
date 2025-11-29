package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJLangVoiceModel */
/* loaded from: classes2.dex */
public final class XJLangVoiceModel {
    public final int keyid;
    @NotNull
    public final String value;

    public XJLangVoiceModel(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        this.keyid = i;
        this.value = value;
    }

    public static /* synthetic */ XJLangVoiceModel copy$default(XJLangVoiceModel xJLangVoiceModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJLangVoiceModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJLangVoiceModel.value;
        }
        return xJLangVoiceModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final XJLangVoiceModel copy(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        return new XJLangVoiceModel(i, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJLangVoiceModel)) {
            return false;
        }
        XJLangVoiceModel xJLangVoiceModel = (XJLangVoiceModel) obj;
        return this.keyid == xJLangVoiceModel.keyid && Intrinsics.m3933a((Object) this.value, (Object) xJLangVoiceModel.value);
    }

    public final int getKeyid() {
        return this.keyid;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.keyid).hashCode();
        return (hashCode * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJLangVoiceModel(keyid=" + this.keyid + ", value=" + this.value + ')';
    }
}
