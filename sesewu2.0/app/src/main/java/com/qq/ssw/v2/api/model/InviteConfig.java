package com.qq.ssw.v2.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: InviteConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.InviteConfig */
/* loaded from: classes.dex */
public final class InviteConfig {
    private final List<GiftCard> codeList;
    private final int codeSize;
    private final int feedUser;
    private final String inviteCode;
    private final int inviteCount;
    private final String inviteStr1;
    private final String inviteStr2;
    private final String inviteStr3;
    private final String inviteStr4;
    private final String inviteStr5;
    private final int isForever;

    public InviteConfig(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, int i3, int i4, List<GiftCard> list) {
        C5964j.m2153e(str, "inviteCode");
        C5964j.m2153e(str2, "inviteStr1");
        C5964j.m2153e(str3, "inviteStr2");
        C5964j.m2153e(str4, "inviteStr3");
        C5964j.m2153e(str5, "inviteStr4");
        C5964j.m2153e(str6, "inviteStr5");
        this.inviteCode = str;
        this.isForever = i;
        this.feedUser = i2;
        this.inviteStr1 = str2;
        this.inviteStr2 = str3;
        this.inviteStr3 = str4;
        this.inviteStr4 = str5;
        this.inviteStr5 = str6;
        this.inviteCount = i3;
        this.codeSize = i4;
        this.codeList = list;
    }

    public final String component1() {
        return this.inviteCode;
    }

    public final int component10() {
        return this.codeSize;
    }

    public final List<GiftCard> component11() {
        return this.codeList;
    }

    public final int component2() {
        return this.isForever;
    }

    public final int component3() {
        return this.feedUser;
    }

    public final String component4() {
        return this.inviteStr1;
    }

    public final String component5() {
        return this.inviteStr2;
    }

    public final String component6() {
        return this.inviteStr3;
    }

    public final String component7() {
        return this.inviteStr4;
    }

    public final String component8() {
        return this.inviteStr5;
    }

    public final int component9() {
        return this.inviteCount;
    }

    public final InviteConfig copy(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, int i3, int i4, List<GiftCard> list) {
        C5964j.m2153e(str, "inviteCode");
        C5964j.m2153e(str2, "inviteStr1");
        C5964j.m2153e(str3, "inviteStr2");
        C5964j.m2153e(str4, "inviteStr3");
        C5964j.m2153e(str5, "inviteStr4");
        C5964j.m2153e(str6, "inviteStr5");
        return new InviteConfig(str, i, i2, str2, str3, str4, str5, str6, i3, i4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InviteConfig)) {
            return false;
        }
        InviteConfig inviteConfig = (InviteConfig) obj;
        return C5964j.m2157a(this.inviteCode, inviteConfig.inviteCode) && this.isForever == inviteConfig.isForever && this.feedUser == inviteConfig.feedUser && C5964j.m2157a(this.inviteStr1, inviteConfig.inviteStr1) && C5964j.m2157a(this.inviteStr2, inviteConfig.inviteStr2) && C5964j.m2157a(this.inviteStr3, inviteConfig.inviteStr3) && C5964j.m2157a(this.inviteStr4, inviteConfig.inviteStr4) && C5964j.m2157a(this.inviteStr5, inviteConfig.inviteStr5) && this.inviteCount == inviteConfig.inviteCount && this.codeSize == inviteConfig.codeSize && C5964j.m2157a(this.codeList, inviteConfig.codeList);
    }

    public final List<GiftCard> getCodeList() {
        return this.codeList;
    }

    public final int getCodeSize() {
        return this.codeSize;
    }

    public final int getFeedUser() {
        return this.feedUser;
    }

    public final String getInviteCode() {
        return this.inviteCode;
    }

    public final int getInviteCount() {
        return this.inviteCount;
    }

    public final String getInviteStr1() {
        return this.inviteStr1;
    }

    public final String getInviteStr2() {
        return this.inviteStr2;
    }

    public final String getInviteStr3() {
        return this.inviteStr3;
    }

    public final String getInviteStr4() {
        return this.inviteStr4;
    }

    public final String getInviteStr5() {
        return this.inviteStr5;
    }

    public int hashCode() {
        int b = outline.m3637b(this.codeSize, outline.m3637b(this.inviteCount, outline.m3647S(this.inviteStr5, outline.m3647S(this.inviteStr4, outline.m3647S(this.inviteStr3, outline.m3647S(this.inviteStr2, outline.m3647S(this.inviteStr1, outline.m3637b(this.feedUser, outline.m3637b(this.isForever, this.inviteCode.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        List<GiftCard> list = this.codeList;
        return b + (list == null ? 0 : list.hashCode());
    }

    public final int isForever() {
        return this.isForever;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("InviteConfig(inviteCode=");
        T.append(this.inviteCode);
        T.append(", isForever=");
        T.append(this.isForever);
        T.append(", feedUser=");
        T.append(this.feedUser);
        T.append(", inviteStr1=");
        T.append(this.inviteStr1);
        T.append(", inviteStr2=");
        T.append(this.inviteStr2);
        T.append(", inviteStr3=");
        T.append(this.inviteStr3);
        T.append(", inviteStr4=");
        T.append(this.inviteStr4);
        T.append(", inviteStr5=");
        T.append(this.inviteStr5);
        T.append(", inviteCount=");
        T.append(this.inviteCount);
        T.append(", codeSize=");
        T.append(this.codeSize);
        T.append(", codeList=");
        return outline.m3651O(T, this.codeList, ')');
    }
}
