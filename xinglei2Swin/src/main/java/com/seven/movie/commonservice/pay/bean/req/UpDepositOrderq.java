package com.seven.movie.commonservice.pay.bean.req;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/commonservice/pay/bean/req/UpDepositOrderq;", "", "orderId", "", "upPhoto", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getUpPhoto", "setUpPhoto", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class UpDepositOrderq {
    @Nullable
    private String orderId;
    @Nullable
    private String upPhoto;

    public UpDepositOrderq() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ UpDepositOrderq copy$default(UpDepositOrderq upDepositOrderq, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upDepositOrderq.orderId;
        }
        if ((i & 2) != 0) {
            str2 = upDepositOrderq.upPhoto;
        }
        return upDepositOrderq.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.orderId;
    }

    @Nullable
    public final String component2() {
        return this.upPhoto;
    }

    @NotNull
    public final UpDepositOrderq copy(@Nullable String str, @Nullable String str2) {
        return new UpDepositOrderq(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof UpDepositOrderq) {
                UpDepositOrderq upDepositOrderq = (UpDepositOrderq) obj;
                if (Intrinsics.areEqual(this.orderId, upDepositOrderq.orderId) && Intrinsics.areEqual(this.upPhoto, upDepositOrderq.upPhoto)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.orderId;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.upPhoto;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpDepositOrderq(orderId=");
        stringBuilder.append(this.orderId);
        stringBuilder.append(", upPhoto=");
        stringBuilder.append(this.upPhoto);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public UpDepositOrderq(@Nullable String str, @Nullable String str2) {
        this.orderId = str;
        this.upPhoto = str2;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public final void setOrderId(@Nullable String str) {
        this.orderId = str;
    }

    public /* synthetic */ UpDepositOrderq(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != null) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        this(str, str2);
    }

    @Nullable
    public final String getUpPhoto() {
        return this.upPhoto;
    }

    public final void setUpPhoto(@Nullable String str) {
        this.upPhoto = str;
    }
}
