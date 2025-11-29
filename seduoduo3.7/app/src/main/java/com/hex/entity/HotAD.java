package com.hex.entity;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotAD.kt */
/* loaded from: classes2.dex */
public final class HotAD {
    public final int disabled;
    @NotNull
    public final String href;
    @NotNull
    public final String icon;
    @NotNull
    public final String title;

    public HotAD(@NotNull String title, @NotNull String href, @NotNull String icon, int i) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(icon, "icon");
        this.title = title;
        this.href = href;
        this.icon = icon;
        this.disabled = i;
    }

    public static /* synthetic */ HotAD copy$default(HotAD hotAD, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hotAD.title;
        }
        if ((i2 & 2) != 0) {
            str2 = hotAD.href;
        }
        if ((i2 & 4) != 0) {
            str3 = hotAD.icon;
        }
        if ((i2 & 8) != 0) {
            i = hotAD.disabled;
        }
        return hotAD.copy(str, str2, str3, i);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.href;
    }

    @NotNull
    public final String component3() {
        return this.icon;
    }

    public final int component4() {
        return this.disabled;
    }

    @NotNull
    public final HotAD copy(@NotNull String title, @NotNull String href, @NotNull String icon, int i) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(icon, "icon");
        return new HotAD(title, href, icon, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotAD)) {
            return false;
        }
        HotAD hotAD = (HotAD) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) hotAD.title) && Intrinsics.m3933a((Object) this.href, (Object) hotAD.href) && Intrinsics.m3933a((Object) this.icon, (Object) hotAD.icon) && this.disabled == hotAD.disabled;
    }

    public final int getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final String getHref() {
        return this.href;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.disabled).hashCode();
        return (((((this.title.hashCode() * 31) + this.href.hashCode()) * 31) + this.icon.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "HotAD(title=" + this.title + ", href=" + this.href + ", icon=" + this.icon + ", disabled=" + this.disabled + ')';
    }
}
