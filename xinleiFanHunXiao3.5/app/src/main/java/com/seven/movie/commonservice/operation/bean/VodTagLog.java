package com.seven.movie.commonservice.operation.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/commonservice/operation/bean/VodTagLog;", "", "id", "", "name", "", "(ILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class VodTagLog {

    /* renamed from: id */
    private int f1953id;
    @NotNull
    private String name;

    public static /* synthetic */ VodTagLog copy$default(VodTagLog vodTagLog, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = vodTagLog.f1953id;
        }
        if ((i2 & 2) != 0) {
            str = vodTagLog.name;
        }
        return vodTagLog.copy(i, str);
    }

    public final int component1() {
        return this.f1953id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final VodTagLog copy(int i, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new VodTagLog(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodTagLog)) {
            return false;
        }
        VodTagLog vodTagLog = (VodTagLog) obj;
        return this.f1953id == vodTagLog.f1953id && Intrinsics.areEqual(this.name, vodTagLog.name);
    }

    public int hashCode() {
        int i = this.f1953id * 31;
        String str = this.name;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VodTagLog(id=" + this.f1953id + ", name=" + this.name + ")";
    }

    public VodTagLog(int i, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1953id = i;
        this.name = name;
    }

    public final int getId() {
        return this.f1953id;
    }

    public final void setId(int i) {
        this.f1953id = i;
    }

    public /* synthetic */ VodTagLog(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
