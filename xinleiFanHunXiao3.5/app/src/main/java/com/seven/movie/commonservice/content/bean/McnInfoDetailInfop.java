package com.seven.movie.commonservice.content.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003JS\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010¨\u0006/"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/McnInfoDetailInfop;", "", "fansNum", "", "headImgPath", "", "isLike", "", "objId", "objName", "vipType", "workNum", "(ILjava/lang/String;ZILjava/lang/String;II)V", "getFansNum", "()I", "setFansNum", "(I)V", "getHeadImgPath", "()Ljava/lang/String;", "setHeadImgPath", "(Ljava/lang/String;)V", "()Z", "setLike", "(Z)V", "getObjId", "setObjId", "getObjName", "setObjName", "getVipType", "setVipType", "getWorkNum", "setWorkNum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", ApiConstant.SEARCH_RESULT.OTHER, "getFansNewNum", "getUpStatus", "hashCode", "toString", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class McnInfoDetailInfop {
    public static final Companion Companion = new Companion(null);
    public static final int NORMAL = 1;
    public static final int SSVIP = 4;
    public static final int SVIP = 3;
    public static final int VIP = 2;
    private int fansNum;
    @Nullable
    private String headImgPath;
    private boolean isLike;
    private int objId;
    @Nullable
    private String objName;
    private int vipType;
    private int workNum;

    public static /* synthetic */ McnInfoDetailInfop copy$default(McnInfoDetailInfop mcnInfoDetailInfop, int i, String str, boolean z, int i2, String str2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = mcnInfoDetailInfop.fansNum;
        }
        if ((i5 & 2) != 0) {
            str = mcnInfoDetailInfop.headImgPath;
        }
        if ((i5 & 4) != 0) {
            z = mcnInfoDetailInfop.isLike;
        }
        if ((i5 & 8) != 0) {
            i2 = mcnInfoDetailInfop.objId;
        }
        if ((i5 & 16) != 0) {
            str2 = mcnInfoDetailInfop.objName;
        }
        if ((i5 & 32) != 0) {
            i3 = mcnInfoDetailInfop.vipType;
        }
        if ((i5 & 64) != 0) {
            i4 = mcnInfoDetailInfop.workNum;
        }
        return mcnInfoDetailInfop.copy(i, str, z, i2, str2, i3, i4);
    }

    public final int component1() {
        return this.fansNum;
    }

    @Nullable
    public final String component2() {
        return this.headImgPath;
    }

    public final boolean component3() {
        return this.isLike;
    }

    public final int component4() {
        return this.objId;
    }

    @Nullable
    public final String component5() {
        return this.objName;
    }

    public final int component6() {
        return this.vipType;
    }

    public final int component7() {
        return this.workNum;
    }

    @NotNull
    public final McnInfoDetailInfop copy(int i, @Nullable String str, boolean z, int i2, @Nullable String str2, int i3, int i4) {
        return new McnInfoDetailInfop(i, str, z, i2, str2, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof McnInfoDetailInfop)) {
            return false;
        }
        McnInfoDetailInfop mcnInfoDetailInfop = (McnInfoDetailInfop) obj;
        return this.fansNum == mcnInfoDetailInfop.fansNum && Intrinsics.areEqual(this.headImgPath, mcnInfoDetailInfop.headImgPath) && this.isLike == mcnInfoDetailInfop.isLike && this.objId == mcnInfoDetailInfop.objId && Intrinsics.areEqual(this.objName, mcnInfoDetailInfop.objName) && this.vipType == mcnInfoDetailInfop.vipType && this.workNum == mcnInfoDetailInfop.workNum;
    }

    public int hashCode() {
        int i = this.fansNum * 31;
        String str = this.headImgPath;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.isLike;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (((hashCode + i3) * 31) + this.objId) * 31;
        String str2 = this.objName;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((((i5 + i2) * 31) + this.vipType) * 31) + this.workNum;
    }

    @NotNull
    public String toString() {
        return "McnInfoDetailInfop(fansNum=" + this.fansNum + ", headImgPath=" + this.headImgPath + ", isLike=" + this.isLike + ", objId=" + this.objId + ", objName=" + this.objName + ", vipType=" + this.vipType + ", workNum=" + this.workNum + ")";
    }

    public McnInfoDetailInfop(int i, @Nullable String str, boolean z, int i2, @Nullable String str2, int i3, int i4) {
        this.fansNum = i;
        this.headImgPath = str;
        this.isLike = z;
        this.objId = i2;
        this.objName = str2;
        this.vipType = i3;
        this.workNum = i4;
    }

    public final int getFansNum() {
        return this.fansNum;
    }

    public final void setFansNum(int i) {
        this.fansNum = i;
    }

    @Nullable
    public final String getHeadImgPath() {
        return this.headImgPath;
    }

    public final void setHeadImgPath(@Nullable String str) {
        this.headImgPath = str;
    }

    public final boolean isLike() {
        return this.isLike;
    }

    public final void setLike(boolean z) {
        this.isLike = z;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    @Nullable
    public final String getObjName() {
        return this.objName;
    }

    public final void setObjName(@Nullable String str) {
        this.objName = str;
    }

    public final int getVipType() {
        return this.vipType;
    }

    public final void setVipType(int i) {
        this.vipType = i;
    }

    public /* synthetic */ McnInfoDetailInfop(int i, String str, boolean z, int i2, String str2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? null : str, z, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? null : str2, i3, (i5 & 64) != 0 ? 0 : i4);
    }

    public final int getWorkNum() {
        return this.workNum;
    }

    public final void setWorkNum(int i) {
        this.workNum = i;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/McnInfoDetailInfop$Companion;", "", "()V", "NORMAL", "", "SSVIP", "SVIP", "VIP", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final String getFansNewNum() {
        int i = this.fansNum;
        if (i <= 9999) {
            return String.valueOf(i);
        }
        StringBuilder sb = new StringBuilder();
        double d = this.fansNum;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    public final int getUpStatus() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }
}
