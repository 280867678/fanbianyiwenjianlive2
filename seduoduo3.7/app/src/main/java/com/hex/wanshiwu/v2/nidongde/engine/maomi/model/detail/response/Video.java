package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Video.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.Video */
/* loaded from: classes2.dex */
public final class Video {
    @NotNull
    public final String down;
    @NotNull
    public final String file;

    /* renamed from: id */
    public final int f29638id;
    public final int is_vip;
    public final int item_id;
    public final int type;

    public Video(@NotNull String down, @NotNull String file, int i, int i2, int i3, int i4) {
        Intrinsics.m3923c(down, "down");
        Intrinsics.m3923c(file, "file");
        this.down = down;
        this.file = file;
        this.f29638id = i;
        this.is_vip = i2;
        this.item_id = i3;
        this.type = i4;
    }

    public static /* synthetic */ Video copy$default(Video video, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = video.down;
        }
        if ((i5 & 2) != 0) {
            str2 = video.file;
        }
        String str3 = str2;
        if ((i5 & 4) != 0) {
            i = video.f29638id;
        }
        int i6 = i;
        if ((i5 & 8) != 0) {
            i2 = video.is_vip;
        }
        int i7 = i2;
        if ((i5 & 16) != 0) {
            i3 = video.item_id;
        }
        int i8 = i3;
        if ((i5 & 32) != 0) {
            i4 = video.type;
        }
        return video.copy(str, str3, i6, i7, i8, i4);
    }

    @NotNull
    public final String component1() {
        return this.down;
    }

    @NotNull
    public final String component2() {
        return this.file;
    }

    public final int component3() {
        return this.f29638id;
    }

    public final int component4() {
        return this.is_vip;
    }

    public final int component5() {
        return this.item_id;
    }

    public final int component6() {
        return this.type;
    }

    @NotNull
    public final Video copy(@NotNull String down, @NotNull String file, int i, int i2, int i3, int i4) {
        Intrinsics.m3923c(down, "down");
        Intrinsics.m3923c(file, "file");
        return new Video(down, file, i, i2, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return Intrinsics.m3933a((Object) this.down, (Object) video.down) && Intrinsics.m3933a((Object) this.file, (Object) video.file) && this.f29638id == video.f29638id && this.is_vip == video.is_vip && this.item_id == video.item_id && this.type == video.type;
    }

    @NotNull
    public final String getDown() {
        return this.down;
    }

    @NotNull
    public final String getFile() {
        return this.file;
    }

    public final int getId() {
        return this.f29638id;
    }

    public final int getItem_id() {
        return this.item_id;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.f29638id).hashCode();
        hashCode2 = Integer.valueOf(this.is_vip).hashCode();
        hashCode3 = Integer.valueOf(this.item_id).hashCode();
        hashCode4 = Integer.valueOf(this.type).hashCode();
        return (((((((((this.down.hashCode() * 31) + this.file.hashCode()) * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    @NotNull
    public String toString() {
        return "Video(down=" + this.down + ", file=" + this.file + ", id=" + this.f29638id + ", is_vip=" + this.is_vip + ", item_id=" + this.item_id + ", type=" + this.type + ')';
    }
}
