package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJActorModel */
/* loaded from: classes.dex */
public final class XJActorModel {
    private final String age;
    private final String avatar;
    private final String cup;
    private final String itemcount;
    private final String spid;
    private final String spname;

    public XJActorModel(String str, String str2, String str3, String str4, String str5, String str6) {
        C5964j.m2153e(str, "spid");
        C5964j.m2153e(str2, "spname");
        C5964j.m2153e(str3, "itemcount");
        C5964j.m2153e(str4, "avatar");
        C5964j.m2153e(str5, "cup");
        C5964j.m2153e(str6, "age");
        this.spid = str;
        this.spname = str2;
        this.itemcount = str3;
        this.avatar = str4;
        this.cup = str5;
        this.age = str6;
    }

    public static /* synthetic */ XJActorModel copy$default(XJActorModel xJActorModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJActorModel.spid;
        }
        if ((i & 2) != 0) {
            str2 = xJActorModel.spname;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = xJActorModel.itemcount;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = xJActorModel.avatar;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = xJActorModel.cup;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = xJActorModel.age;
        }
        return xJActorModel.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.spid;
    }

    public final String component2() {
        return this.spname;
    }

    public final String component3() {
        return this.itemcount;
    }

    public final String component4() {
        return this.avatar;
    }

    public final String component5() {
        return this.cup;
    }

    public final String component6() {
        return this.age;
    }

    public final XJActorModel copy(String str, String str2, String str3, String str4, String str5, String str6) {
        C5964j.m2153e(str, "spid");
        C5964j.m2153e(str2, "spname");
        C5964j.m2153e(str3, "itemcount");
        C5964j.m2153e(str4, "avatar");
        C5964j.m2153e(str5, "cup");
        C5964j.m2153e(str6, "age");
        return new XJActorModel(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJActorModel)) {
            return false;
        }
        XJActorModel xJActorModel = (XJActorModel) obj;
        return C5964j.m2157a(this.spid, xJActorModel.spid) && C5964j.m2157a(this.spname, xJActorModel.spname) && C5964j.m2157a(this.itemcount, xJActorModel.itemcount) && C5964j.m2157a(this.avatar, xJActorModel.avatar) && C5964j.m2157a(this.cup, xJActorModel.cup) && C5964j.m2157a(this.age, xJActorModel.age);
    }

    public final String getAge() {
        return this.age;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCup() {
        return this.cup;
    }

    public final String getItemcount() {
        return this.itemcount;
    }

    public final String getSpid() {
        return this.spid;
    }

    public final String getSpname() {
        return this.spname;
    }

    public int hashCode() {
        return this.age.hashCode() + outline.m3647S(this.cup, outline.m3647S(this.avatar, outline.m3647S(this.itemcount, outline.m3647S(this.spname, this.spid.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJActorModel(spid=");
        T.append(this.spid);
        T.append(", spname=");
        T.append(this.spname);
        T.append(", itemcount=");
        T.append(this.itemcount);
        T.append(", avatar=");
        T.append(this.avatar);
        T.append(", cup=");
        T.append(this.cup);
        T.append(", age=");
        return outline.m3654L(T, this.age, ')');
    }
}
