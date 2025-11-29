package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFNavInfo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFNavInfo */
/* loaded from: classes2.dex */
public final class AVFNavInfo {
    public final int classifyId;
    @NotNull
    public final String classifyTitle;
    public final int type;

    public AVFNavInfo(int i, @NotNull String classifyTitle, int i2) {
        Intrinsics.m3923c(classifyTitle, "classifyTitle");
        this.classifyId = i;
        this.classifyTitle = classifyTitle;
        this.type = i2;
    }

    public static /* synthetic */ AVFNavInfo copy$default(AVFNavInfo aVFNavInfo, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aVFNavInfo.classifyId;
        }
        if ((i3 & 2) != 0) {
            str = aVFNavInfo.classifyTitle;
        }
        if ((i3 & 4) != 0) {
            i2 = aVFNavInfo.type;
        }
        return aVFNavInfo.copy(i, str, i2);
    }

    public final int component1() {
        return this.classifyId;
    }

    @NotNull
    public final String component2() {
        return this.classifyTitle;
    }

    public final int component3() {
        return this.type;
    }

    @NotNull
    public final AVFNavInfo copy(int i, @NotNull String classifyTitle, int i2) {
        Intrinsics.m3923c(classifyTitle, "classifyTitle");
        return new AVFNavInfo(i, classifyTitle, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFNavInfo)) {
            return false;
        }
        AVFNavInfo aVFNavInfo = (AVFNavInfo) obj;
        return this.classifyId == aVFNavInfo.classifyId && Intrinsics.m3933a((Object) this.classifyTitle, (Object) aVFNavInfo.classifyTitle) && this.type == aVFNavInfo.type;
    }

    public final int getClassifyId() {
        return this.classifyId;
    }

    @NotNull
    public final String getClassifyTitle() {
        return this.classifyTitle;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.classifyId).hashCode();
        hashCode2 = Integer.valueOf(this.type).hashCode();
        return (((hashCode * 31) + this.classifyTitle.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "AVFNavInfo(classifyId=" + this.classifyId + ", classifyTitle=" + this.classifyTitle + ", type=" + this.type + ')';
    }
}
