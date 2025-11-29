package com.limit.cache.bean;

import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SheetFolderList {
    private final List<SheetFolder> list;

    public SheetFolderList(List<SheetFolder> list) {
        C7603l.m1980e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SheetFolderList copy$default(SheetFolderList sheetFolderList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sheetFolderList.list;
        }
        return sheetFolderList.copy(list);
    }

    public final List<SheetFolder> component1() {
        return this.list;
    }

    public final SheetFolderList copy(List<SheetFolder> list) {
        C7603l.m1980e(list, "list");
        return new SheetFolderList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SheetFolderList) && C7603l.m1984a(this.list, ((SheetFolderList) obj).list);
    }

    public final List<SheetFolder> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "SheetFolderList(list=" + this.list + ')';
    }
}
