package com.seven.movie.commonservice.content.bean;

import com.seven.movie.commonservice.actress.bean.PActress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/commonservice/content/bean/McnInfop;", "", "headImgPath", "", "objId", "", "objName", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeadImgPath", "()Ljava/lang/String;", "setHeadImgPath", "(Ljava/lang/String;)V", "getObjId", "()I", "setObjId", "(I)V", "getObjName", "setObjName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toPActress", "Lcom/seven/movie/commonservice/actress/bean/PActress;", "moduleType", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class McnInfop {
    @Nullable
    private String headImgPath;
    private int objId;
    @Nullable
    private String objName;

    public McnInfop() {
        this(null, 0, null, 7, null);
    }

    public static /* synthetic */ McnInfop copy$default(McnInfop mcnInfop, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mcnInfop.headImgPath;
        }
        if ((i2 & 2) != 0) {
            i = mcnInfop.objId;
        }
        if ((i2 & 4) != 0) {
            str2 = mcnInfop.objName;
        }
        return mcnInfop.copy(str, i, str2);
    }

    @Nullable
    public final String component1() {
        return this.headImgPath;
    }

    public final int component2() {
        return this.objId;
    }

    @Nullable
    public final String component3() {
        return this.objName;
    }

    @NotNull
    public final McnInfop copy(@Nullable String str, int i, @Nullable String str2) {
        return new McnInfop(str, i, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof McnInfop) {
                McnInfop mcnInfop = (McnInfop) obj;
                if (Intrinsics.areEqual(this.headImgPath, mcnInfop.headImgPath) && this.objId == mcnInfop.objId && Intrinsics.areEqual(this.objName, mcnInfop.objName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.headImgPath;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.objId) * 31;
        String str2 = this.objName;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("McnInfop(headImgPath=");
        stringBuilder.append(this.headImgPath);
        stringBuilder.append(", objId=");
        stringBuilder.append(this.objId);
        stringBuilder.append(", objName=");
        stringBuilder.append(this.objName);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public McnInfop(@Nullable String str, int i, @Nullable String str2) {
        this.headImgPath = str;
        this.objId = i;
        this.objName = str2;
    }

    @Nullable
    public final String getHeadImgPath() {
        return this.headImgPath;
    }

    public final void setHeadImgPath(@Nullable String str) {
        this.headImgPath = str;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    public /* synthetic */ McnInfop(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != null) {
            str = null;
        }
        if ((i2 & 2) != null) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        this(str, i, str2);
    }

    @Nullable
    public final String getObjName() {
        return this.objName;
    }

    public final void setObjName(@Nullable String str) {
        this.objName = str;
    }

    @NotNull
    public final PActress toPActress(int i) {
        PActress pActress = new PActress();
        pActress.setHeadImg(this.headImgPath);
        pActress.setId(this.objId);
        pActress.setName(this.objName);
        pActress.setModuleType(i);
        return pActress;
    }
}
