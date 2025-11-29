package com.alexii.j2v8debugger;

import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\t\u0010\n\u001a\u00020\u0005HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/alexii/j2v8debugger/Location;", "", "scriptId", "", "lineNumber", "", "columnNumber", "(Ljava/lang/String;II)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class Location {
    @JsonProperty
    @JvmField
    public final int columnNumber;
    @JsonProperty
    @JvmField
    public final int lineNumber;
    @JsonProperty
    @NotNull
    @JvmField
    public final String scriptId;

    public static /* synthetic */ Location copy$default(Location location, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = location.scriptId;
        }
        if ((i3 & 2) != 0) {
            i = location.lineNumber;
        }
        if ((i3 & 4) != 0) {
            i2 = location.columnNumber;
        }
        return location.copy(str, i, i2);
    }

    @NotNull
    public final String component1() {
        return this.scriptId;
    }

    public final int component2() {
        return this.lineNumber;
    }

    public final int component3() {
        return this.columnNumber;
    }

    @NotNull
    public final Location copy(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "scriptId");
        return new Location(str, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof Location) {
                Location location = (Location) obj;
                if (Intrinsics.areEqual(this.scriptId, location.scriptId) && this.lineNumber == location.lineNumber && this.columnNumber == location.columnNumber) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.scriptId;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.lineNumber) * 31) + this.columnNumber;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Location(scriptId=");
        stringBuilder.append(this.scriptId);
        stringBuilder.append(", lineNumber=");
        stringBuilder.append(this.lineNumber);
        stringBuilder.append(", columnNumber=");
        stringBuilder.append(this.columnNumber);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public Location(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "scriptId");
        this.scriptId = str;
        this.lineNumber = i;
        this.columnNumber = i2;
    }
}
