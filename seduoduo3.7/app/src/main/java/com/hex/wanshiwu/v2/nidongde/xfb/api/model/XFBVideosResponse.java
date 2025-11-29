package com.hex.wanshiwu.v2.nidongde.xfb.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XFBVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideosResponse */
/* loaded from: classes2.dex */
public final class XFBVideosResponse {
    @NotNull
    public final List<XFBVideo> data;

    public XFBVideosResponse(@NotNull List<XFBVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XFBVideosResponse copy$default(XFBVideosResponse xFBVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xFBVideosResponse.data;
        }
        return xFBVideosResponse.copy(list);
    }

    @NotNull
    public final List<XFBVideo> component1() {
        return this.data;
    }

    @NotNull
    public final XFBVideosResponse copy(@NotNull List<XFBVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new XFBVideosResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XFBVideosResponse) && Intrinsics.m3933a(this.data, ((XFBVideosResponse) obj).data);
    }

    @NotNull
    public final List<XFBVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "XFBVideosResponse(data=" + this.data + ')';
    }
}
