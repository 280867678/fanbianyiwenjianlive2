package com.hex.wanshiwu.v2.nidongde.madou.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDFetchVideoPlayUrlRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDFetchVideoPlayUrlRequest */
/* loaded from: classes2.dex */
public final class MDFetchVideoPlayUrlRequest extends MDCommonRequest {
    public final int type;
    public final int vod_id;

    public /* synthetic */ MDFetchVideoPlayUrlRequest(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 1 : i2);
    }

    public static /* synthetic */ MDFetchVideoPlayUrlRequest copy$default(MDFetchVideoPlayUrlRequest mDFetchVideoPlayUrlRequest, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mDFetchVideoPlayUrlRequest.vod_id;
        }
        if ((i3 & 2) != 0) {
            i2 = mDFetchVideoPlayUrlRequest.type;
        }
        return mDFetchVideoPlayUrlRequest.copy(i, i2);
    }

    public final int component1() {
        return this.vod_id;
    }

    public final int component2() {
        return this.type;
    }

    @NotNull
    public final MDFetchVideoPlayUrlRequest copy(int i, int i2) {
        return new MDFetchVideoPlayUrlRequest(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFetchVideoPlayUrlRequest)) {
            return false;
        }
        MDFetchVideoPlayUrlRequest mDFetchVideoPlayUrlRequest = (MDFetchVideoPlayUrlRequest) obj;
        return this.vod_id == mDFetchVideoPlayUrlRequest.vod_id && this.type == mDFetchVideoPlayUrlRequest.type;
    }

    public final int getType() {
        return this.type;
    }

    public final int getVod_id() {
        return this.vod_id;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.vod_id).hashCode();
        hashCode2 = Integer.valueOf(this.type).hashCode();
        return (hashCode * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "MDFetchVideoPlayUrlRequest(vod_id=" + this.vod_id + ", type=" + this.type + ')';
    }

    public MDFetchVideoPlayUrlRequest(int i, int i2) {
        super(null, null, null, null, 15, null);
        this.vod_id = i;
        this.type = i2;
    }
}
