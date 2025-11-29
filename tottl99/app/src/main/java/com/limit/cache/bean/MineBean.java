package com.limit.cache.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MineBean implements MultiItemEntity {
    private final int drawableRes;
    private final int groupType;
    private final String name;
    private final int type;

    public MineBean(String str, int i, int i2, int i3) {
        C7234l.m30617e(str, "name");
        this.name = str;
        this.type = i;
        this.drawableRes = i2;
        this.groupType = i3;
    }

    public static /* synthetic */ MineBean copy$default(MineBean mineBean, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = mineBean.name;
        }
        if ((i4 & 2) != 0) {
            i = mineBean.type;
        }
        if ((i4 & 4) != 0) {
            i2 = mineBean.drawableRes;
        }
        if ((i4 & 8) != 0) {
            i3 = mineBean.groupType;
        }
        return mineBean.copy(str, i, i2, i3);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.type;
    }

    public final int component3() {
        return this.drawableRes;
    }

    public final int component4() {
        return this.groupType;
    }

    public final MineBean copy(String str, int i, int i2, int i3) {
        C7234l.m30617e(str, "name");
        return new MineBean(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MineBean)) {
            return false;
        }
        MineBean mineBean = (MineBean) obj;
        return C7234l.m30613a(this.name, mineBean.name) && this.type == mineBean.type && this.drawableRes == mineBean.drawableRes && this.groupType == mineBean.groupType;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final int getGroupType() {
        return this.groupType;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.groupType;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.type) * 31) + this.drawableRes) * 31) + this.groupType;
    }

    public String toString() {
        return "MineBean(name=" + this.name + ", type=" + this.type + ", drawableRes=" + this.drawableRes + ", groupType=" + this.groupType + ')';
    }
}
