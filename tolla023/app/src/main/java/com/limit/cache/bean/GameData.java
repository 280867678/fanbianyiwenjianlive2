package com.limit.cache.bean;

import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class GameData {
    private final int icon;
    private final int icon_select;
    private final String name;
    private final List<Integer> subGameList;

    public GameData(int i, int i2, String str, List<Integer> list) {
        C7603l.m1980e(str, "name");
        this.icon = i;
        this.icon_select = i2;
        this.name = str;
        this.subGameList = list;
    }

    public /* synthetic */ GameData(int i, int i2, String str, List list, int i3, C7598g c7598g) {
        this(i, i2, str, (i3 & 8) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GameData copy$default(GameData gameData, int i, int i2, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = gameData.icon;
        }
        if ((i3 & 2) != 0) {
            i2 = gameData.icon_select;
        }
        if ((i3 & 4) != 0) {
            str = gameData.name;
        }
        if ((i3 & 8) != 0) {
            list = gameData.subGameList;
        }
        return gameData.copy(i, i2, str, list);
    }

    public final int component1() {
        return this.icon;
    }

    public final int component2() {
        return this.icon_select;
    }

    public final String component3() {
        return this.name;
    }

    public final List<Integer> component4() {
        return this.subGameList;
    }

    public final GameData copy(int i, int i2, String str, List<Integer> list) {
        C7603l.m1980e(str, "name");
        return new GameData(i, i2, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameData)) {
            return false;
        }
        GameData gameData = (GameData) obj;
        return this.icon == gameData.icon && this.icon_select == gameData.icon_select && C7603l.m1984a(this.name, gameData.name) && C7603l.m1984a(this.subGameList, gameData.subGameList);
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getIcon_select() {
        return this.icon_select;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Integer> getSubGameList() {
        return this.subGameList;
    }

    public int hashCode() {
        int hashCode = ((((this.icon * 31) + this.icon_select) * 31) + this.name.hashCode()) * 31;
        List<Integer> list = this.subGameList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "GameData(icon=" + this.icon + ", icon_select=" + this.icon_select + ", name=" + this.name + ", subGameList=" + this.subGameList + ')';
    }
}
