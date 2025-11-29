package com.hex.wanshiwu.v2.nidongde.tom.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideo */
/* loaded from: classes2.dex */
public final class TomVideo {

    /* renamed from: id */
    public final int f31458id;
    @Nullable
    public final String onlinepath;
    @NotNull
    public final String title;
    @NotNull
    public final String titlepic;

    public TomVideo(int i, @NotNull String title, @NotNull String titlepic, @Nullable String str) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(titlepic, "titlepic");
        this.f31458id = i;
        this.title = title;
        this.titlepic = titlepic;
        this.onlinepath = str;
    }

    public static /* synthetic */ TomVideo copy$default(TomVideo tomVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tomVideo.f31458id;
        }
        if ((i2 & 2) != 0) {
            str = tomVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = tomVideo.titlepic;
        }
        if ((i2 & 8) != 0) {
            str3 = tomVideo.onlinepath;
        }
        return tomVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f31458id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.titlepic;
    }

    @Nullable
    public final String component4() {
        return this.onlinepath;
    }

    @NotNull
    public final TomVideo copy(int i, @NotNull String title, @NotNull String titlepic, @Nullable String str) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(titlepic, "titlepic");
        return new TomVideo(i, title, titlepic, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomVideo)) {
            return false;
        }
        TomVideo tomVideo = (TomVideo) obj;
        return this.f31458id == tomVideo.f31458id && Intrinsics.m3933a((Object) this.title, (Object) tomVideo.title) && Intrinsics.m3933a((Object) this.titlepic, (Object) tomVideo.titlepic) && Intrinsics.m3933a((Object) this.onlinepath, (Object) tomVideo.onlinepath);
    }

    public final int getId() {
        return this.f31458id;
    }

    @Nullable
    public final String getOnlinepath() {
        return this.onlinepath;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitlepic() {
        return this.titlepic;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31458id).hashCode();
        int hashCode2 = ((((hashCode * 31) + this.title.hashCode()) * 31) + this.titlepic.hashCode()) * 31;
        String str = this.onlinepath;
        return hashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TomVideo(id=" + this.f31458id + ", title=" + this.title + ", titlepic=" + this.titlepic + ", onlinepath=" + ((Object) this.onlinepath) + ')';
    }
}
