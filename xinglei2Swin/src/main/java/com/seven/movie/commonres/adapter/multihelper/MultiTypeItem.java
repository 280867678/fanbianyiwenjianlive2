package com.seven.movie.commonres.adapter.multihelper;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0013\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u0015¢\u0006\u0002\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0018\u001a\u00020\u0012J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "", "itemType", "", "data", "groutCount", "(ILjava/lang/Object;I)V", "getGroutCount", "()I", "setGroutCount", "(I)V", "getItemType", "setItemType", "component1", "component2", "component3", "copy", "equals", "", "other", "getData", "T", "()Ljava/lang/Object;", "hashCode", "isGroupFirstItem", "toString", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MultiTypeItem {
    private Object data;
    private int groutCount;
    private int itemType;

    public MultiTypeItem() {
        this(0, null, 0, 7, null);
    }

    private final Object component2() {
        return this.data;
    }

    public static /* synthetic */ MultiTypeItem copy$default(MultiTypeItem multiTypeItem, int i, Object obj, int i2, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i = multiTypeItem.itemType;
        }
        if ((i3 & 2) != 0) {
            obj = multiTypeItem.data;
        }
        if ((i3 & 4) != 0) {
            i2 = multiTypeItem.groutCount;
        }
        return multiTypeItem.copy(i, obj, i2);
    }

    public final int component1() {
        return this.itemType;
    }

    public final int component3() {
        return this.groutCount;
    }

    @NotNull
    public final MultiTypeItem copy(int i, @Nullable Object obj, int i2) {
        return new MultiTypeItem(i, obj, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof MultiTypeItem) {
                MultiTypeItem multiTypeItem = (MultiTypeItem) obj;
                if (this.itemType == multiTypeItem.itemType && Intrinsics.areEqual(this.data, multiTypeItem.data) && this.groutCount == multiTypeItem.groutCount) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.itemType * 31;
        Object obj = this.data;
        return ((i + (obj != null ? obj.hashCode() : 0)) * 31) + this.groutCount;
    }

    public MultiTypeItem(int i, @Nullable Object obj, int i2) {
        this.itemType = i;
        this.data = obj;
        this.groutCount = i2;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public /* synthetic */ MultiTypeItem(int i, Object obj, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != null) {
            i = 1;
        }
        if ((i3 & 2) != null) {
            obj = null;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        this(i, obj, i2);
    }

    public final int getGroutCount() {
        return this.groutCount;
    }

    public final void setGroutCount(int i) {
        this.groutCount = i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MultiTypeItem(itemType=");
        stringBuilder.append(this.itemType);
        stringBuilder.append(", data=");
        stringBuilder.append(this.data);
        stringBuilder.append(", groutCount=");
        stringBuilder.append(this.groutCount);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    @Nullable
    public final <T> T getData() {
        return this.data;
    }

    public final boolean isGroupFirstItem() {
        return this.groutCount == 1;
    }
}
