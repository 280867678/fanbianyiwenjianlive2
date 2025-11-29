package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SheetFolder {

    /* renamed from: id */
    private String f23129id;
    private boolean isCheck;
    private String title;
    private String video_id;
    private int video_num;

    public SheetFolder(String str, String str2, int i, boolean z, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "title");
        C7603l.m1980e(str3, "video_id");
        this.f23129id = str;
        this.title = str2;
        this.video_num = i;
        this.isCheck = z;
        this.video_id = str3;
    }

    public static /* synthetic */ SheetFolder copy$default(SheetFolder sheetFolder, String str, String str2, int i, boolean z, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sheetFolder.f23129id;
        }
        if ((i2 & 2) != 0) {
            str2 = sheetFolder.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            i = sheetFolder.video_num;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = sheetFolder.isCheck;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            str3 = sheetFolder.video_id;
        }
        return sheetFolder.copy(str, str4, i3, z2, str3);
    }

    public final String component1() {
        return this.f23129id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.video_num;
    }

    public final boolean component4() {
        return this.isCheck;
    }

    public final String component5() {
        return this.video_id;
    }

    public final SheetFolder copy(String str, String str2, int i, boolean z, String str3) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "title");
        C7603l.m1980e(str3, "video_id");
        return new SheetFolder(str, str2, i, z, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SheetFolder)) {
            return false;
        }
        SheetFolder sheetFolder = (SheetFolder) obj;
        return C7603l.m1984a(this.f23129id, sheetFolder.f23129id) && C7603l.m1984a(this.title, sheetFolder.title) && this.video_num == sheetFolder.video_num && this.isCheck == sheetFolder.isCheck && C7603l.m1984a(this.video_id, sheetFolder.video_id);
    }

    public final String getId() {
        return this.f23129id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final int getVideo_num() {
        return this.video_num;
    }

    public int hashCode() {
        int hashCode = ((((this.f23129id.hashCode() * 31) + this.title.hashCode()) * 31) + this.video_num) * 31;
        boolean z = this.isCheck;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((hashCode + i) * 31) + this.video_id.hashCode();
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final void setCheck(boolean z) {
        this.isCheck = z;
    }

    public final void setId(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.f23129id = str;
    }

    public final void setTitle(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.title = str;
    }

    public final void setVideo_id(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.video_id = str;
    }

    public final void setVideo_num(int i) {
        this.video_num = i;
    }

    public String toString() {
        return "SheetFolder(id=" + this.f23129id + ", title=" + this.title + ", video_num=" + this.video_num + ", isCheck=" + this.isCheck + ", video_id=" + this.video_id + ')';
    }
}
