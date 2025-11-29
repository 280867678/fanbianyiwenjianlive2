package com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.p356sp;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MeiMengConfigModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.sp.MeiMengConfigModel */
/* loaded from: classes2.dex */
public final class MeiMengConfigModel {
    @NotNull
    public final String deviceId;
    public final long time;
    @NotNull
    public final String token;
    @NotNull
    public final String userId;

    public MeiMengConfigModel() {
        this(null, null, null, 0L, 15, null);
    }

    public MeiMengConfigModel(@NotNull String deviceId, @NotNull String token, @NotNull String userId, long j) {
        Intrinsics.m3923c(deviceId, "deviceId");
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(userId, "userId");
        this.deviceId = deviceId;
        this.token = token;
        this.userId = userId;
        this.time = j;
    }

    public static /* synthetic */ MeiMengConfigModel copy$default(MeiMengConfigModel meiMengConfigModel, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = meiMengConfigModel.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = meiMengConfigModel.token;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = meiMengConfigModel.userId;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = meiMengConfigModel.time;
        }
        return meiMengConfigModel.copy(str, str4, str5, j);
    }

    @NotNull
    public final String component1() {
        return this.deviceId;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final String component3() {
        return this.userId;
    }

    public final long component4() {
        return this.time;
    }

    @NotNull
    public final MeiMengConfigModel copy(@NotNull String deviceId, @NotNull String token, @NotNull String userId, long j) {
        Intrinsics.m3923c(deviceId, "deviceId");
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(userId, "userId");
        return new MeiMengConfigModel(deviceId, token, userId, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeiMengConfigModel)) {
            return false;
        }
        MeiMengConfigModel meiMengConfigModel = (MeiMengConfigModel) obj;
        return Intrinsics.m3933a((Object) this.deviceId, (Object) meiMengConfigModel.deviceId) && Intrinsics.m3933a((Object) this.token, (Object) meiMengConfigModel.token) && Intrinsics.m3933a((Object) this.userId, (Object) meiMengConfigModel.userId) && this.time == meiMengConfigModel.time;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Long.valueOf(this.time).hashCode();
        return (((((this.deviceId.hashCode() * 31) + this.token.hashCode()) * 31) + this.userId.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "MeiMengConfigModel(deviceId=" + this.deviceId + ", token=" + this.token + ", userId=" + this.userId + ", time=" + this.time + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ MeiMengConfigModel(java.lang.String r3, java.lang.String r4, java.lang.String r5, long r6, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r2 = this;
            r9 = r8 & 1
            java.lang.String r0 = ""
            if (r9 == 0) goto L8
            r9 = r0
            goto L9
        L8:
            r9 = r3
        L9:
            r3 = r8 & 2
            if (r3 == 0) goto Lf
            r1 = r0
            goto L10
        Lf:
            r1 = r4
        L10:
            r3 = r8 & 4
            if (r3 == 0) goto L15
            goto L16
        L15:
            r0 = r5
        L16:
            r3 = r8 & 8
            if (r3 == 0) goto L1c
            r6 = 0
        L1c:
            r7 = r6
            r3 = r2
            r4 = r9
            r5 = r1
            r6 = r0
            r3.<init>(r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.engine.meimeng.model.p356sp.MeiMengConfigModel.<init>(java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
