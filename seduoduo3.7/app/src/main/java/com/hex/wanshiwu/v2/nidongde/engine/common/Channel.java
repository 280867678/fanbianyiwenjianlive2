package com.hex.wanshiwu.v2.nidongde.engine.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.common.Channel */
/* loaded from: classes2.dex */
public final class Channel {
    @NotNull

    /* renamed from: a */
    public final String f29600a;
    @NotNull

    /* renamed from: b */
    public final String f29601b;

    public Channel(@NotNull String title, @NotNull String path) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(path, "path");
        this.f29600a = title;
        this.f29601b = path;
    }

    @NotNull
    /* renamed from: a */
    public final String m13795a() {
        return this.f29601b;
    }

    @NotNull
    /* renamed from: b */
    public final String m13794b() {
        return this.f29600a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channel)) {
            return false;
        }
        Channel channel = (Channel) obj;
        return Intrinsics.m3933a((Object) this.f29600a, (Object) channel.f29600a) && Intrinsics.m3933a((Object) this.f29601b, (Object) channel.f29601b);
    }

    public int hashCode() {
        return (this.f29600a.hashCode() * 31) + this.f29601b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Channel(title=" + this.f29600a + ", path=" + this.f29601b + ')';
    }
}
