package com.seven.movie.im.mvp.model.entity.rep;

import com.facebook.common.util.UriUtil;
import com.seven.movie.commonres.utils.TimesUtils;
import defpackage.C$r8$java8methods$utility$Integer$hashCode$II;
import defpackage.C$r8$java8methods$utility$Long$hashCode$IJ;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\t\n\u0002\bD\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u0000 c2\u00020\u0001:\u0001cB£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0018HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003JÍ\u0001\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010_\u001a\u0004\u0018\u00010\u0005J\t\u0010`\u001a\u00020\u0003HÖ\u0001J\u0006\u0010a\u001a\u00020]J\t\u0010b\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001a\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001a\u0010\f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001a\u0010\r\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R\u001a\u0010\u000f\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u0010!R\u001a\u0010\u0010\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010\u001dR\u001a\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\u001a\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010!R\u001a\u0010\u0014\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001b\"\u0004\bE\u0010\u001dR\u001a\u0010\u0015\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001b\"\u0004\bG\u0010\u001d¨\u0006d"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "", "brandId", "", "content", "", "coverPath", "dimension", "duration", "imgs", "", "objId", "qaCfId", "qaId", "qaName", "questionDesc", "rotate", "upId", "version", "vodPath", "vodSize", "workStatus", "qaCfName", "gmtCreate", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IILjava/lang/String;J)V", "getBrandId", "()I", "setBrandId", "(I)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getCoverPath", "setCoverPath", "getDimension", "setDimension", "getDuration", "setDuration", "getGmtCreate", "()J", "setGmtCreate", "(J)V", "getImgs", "()Ljava/util/List;", "setImgs", "(Ljava/util/List;)V", "getObjId", "setObjId", "getQaCfId", "setQaCfId", "getQaCfName", "setQaCfName", "getQaId", "setQaId", "getQaName", "setQaName", "getQuestionDesc", "setQuestionDesc", "getRotate", "setRotate", "getUpId", "setUpId", "getVersion", "setVersion", "getVodPath", "setVodPath", "getVodSize", "setVodSize", "getWorkStatus", "setWorkStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getQuestionDescData", "hashCode", "isExpiredOrder", "toString", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IMOrderInfo {
    public static final Companion Companion = new Companion();
    public static final int WORK_STATUS_ACCEPT = 1;
    public static final int WORK_STATUS_DEV = 2;
    public static final int WORK_STATUS_FINISH = 4;
    public static final int WORK_STATUS_MOUNT = 3;
    private int brandId;
    @NotNull
    private String content;
    @NotNull
    private String coverPath;
    @NotNull
    private String dimension;
    private int duration;
    private long gmtCreate;
    @NotNull
    private List<String> imgs;
    @NotNull
    private String objId;
    private int qaCfId;
    @NotNull
    private String qaCfName;
    private int qaId;
    @NotNull
    private String qaName;
    @NotNull
    private String questionDesc;
    private int rotate;
    private int upId;
    private int version;
    @NotNull
    private String vodPath;
    private int vodSize;
    private int workStatus;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo$Companion;", "", "()V", "WORK_STATUS_ACCEPT", "", "WORK_STATUS_DEV", "WORK_STATUS_FINISH", "WORK_STATUS_MOUNT", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    public static /* synthetic */ IMOrderInfo copy$default(IMOrderInfo iMOrderInfo, int i, String str, String str2, String str3, int i2, List list, String str4, int i3, int i4, String str5, String str6, int i5, int i6, int i7, String str7, int i8, int i9, String str8, long j, int i10, Object obj) {
        IMOrderInfo iMOrderInfo2 = iMOrderInfo;
        int i11 = i10;
        return iMOrderInfo.copy((i11 & 1) != 0 ? iMOrderInfo2.brandId : i, (i11 & 2) != 0 ? iMOrderInfo2.content : str, (i11 & 4) != 0 ? iMOrderInfo2.coverPath : str2, (i11 & 8) != 0 ? iMOrderInfo2.dimension : str3, (i11 & 16) != 0 ? iMOrderInfo2.duration : i2, (i11 & 32) != 0 ? iMOrderInfo2.imgs : list, (i11 & 64) != 0 ? iMOrderInfo2.objId : str4, (i11 & 128) != 0 ? iMOrderInfo2.qaCfId : i3, (i11 & 256) != 0 ? iMOrderInfo2.qaId : i4, (i11 & 512) != 0 ? iMOrderInfo2.qaName : str5, (i11 & 1024) != 0 ? iMOrderInfo2.questionDesc : str6, (i11 & 2048) != 0 ? iMOrderInfo2.rotate : i5, (i11 & 4096) != 0 ? iMOrderInfo2.upId : i6, (i11 & 8192) != 0 ? iMOrderInfo2.version : i7, (i11 & 16384) != 0 ? iMOrderInfo2.vodPath : str7, (i11 & 32768) != 0 ? iMOrderInfo2.vodSize : i8, (i11 & 65536) != 0 ? iMOrderInfo2.workStatus : i9, (i11 & 131072) != 0 ? iMOrderInfo2.qaCfName : str8, (i11 & 262144) != 0 ? iMOrderInfo2.gmtCreate : j);
    }

    public final int component1() {
        return this.brandId;
    }

    @NotNull
    public final String component10() {
        return this.qaName;
    }

    @NotNull
    public final String component11() {
        return this.questionDesc;
    }

    public final int component12() {
        return this.rotate;
    }

    public final int component13() {
        return this.upId;
    }

    public final int component14() {
        return this.version;
    }

    @NotNull
    public final String component15() {
        return this.vodPath;
    }

    public final int component16() {
        return this.vodSize;
    }

    public final int component17() {
        return this.workStatus;
    }

    @NotNull
    public final String component18() {
        return this.qaCfName;
    }

    public final long component19() {
        return this.gmtCreate;
    }

    @NotNull
    public final String component2() {
        return this.content;
    }

    @NotNull
    public final String component3() {
        return this.coverPath;
    }

    @NotNull
    public final String component4() {
        return this.dimension;
    }

    public final int component5() {
        return this.duration;
    }

    @NotNull
    public final List<String> component6() {
        return this.imgs;
    }

    @NotNull
    public final String component7() {
        return this.objId;
    }

    public final int component8() {
        return this.qaCfId;
    }

    public final int component9() {
        return this.qaId;
    }

    @NotNull
    public final IMOrderInfo copy(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull List<String> list, @NotNull String str4, int i3, int i4, @NotNull String str5, @NotNull String str6, int i5, int i6, int i7, @NotNull String str7, int i8, int i9, @NotNull String str8, long j) {
        int i10 = i;
        String str9 = str;
        String str10 = str2;
        String str11 = str3;
        int i11 = i2;
        List<String> list2 = list;
        String str12 = str4;
        int i12 = i3;
        int i13 = i4;
        String str13 = str5;
        String str14 = str6;
        int i14 = i5;
        int i15 = i6;
        int i16 = i7;
        String str15 = str7;
        int i17 = i8;
        int i18 = i9;
        String str16 = str8;
        long j2 = j;
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        Intrinsics.checkNotNullParameter(str2, "coverPath");
        Intrinsics.checkNotNullParameter(str3, "dimension");
        Intrinsics.checkNotNullParameter(list, "imgs");
        Intrinsics.checkNotNullParameter(str4, "objId");
        Intrinsics.checkNotNullParameter(str5, "qaName");
        Intrinsics.checkNotNullParameter(str6, "questionDesc");
        Intrinsics.checkNotNullParameter(str7, "vodPath");
        Intrinsics.checkNotNullParameter(str8, "qaCfName");
        return new IMOrderInfo(i, str9, str10, str11, i11, list2, str12, i12, i13, str13, str14, i14, i15, i16, str15, i17, i18, str16, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof IMOrderInfo) {
                IMOrderInfo iMOrderInfo = (IMOrderInfo) obj;
                if (this.brandId == iMOrderInfo.brandId && Intrinsics.areEqual(this.content, iMOrderInfo.content) && Intrinsics.areEqual(this.coverPath, iMOrderInfo.coverPath) && Intrinsics.areEqual(this.dimension, iMOrderInfo.dimension) && this.duration == iMOrderInfo.duration && Intrinsics.areEqual(this.imgs, iMOrderInfo.imgs) && Intrinsics.areEqual(this.objId, iMOrderInfo.objId) && this.qaCfId == iMOrderInfo.qaCfId && this.qaId == iMOrderInfo.qaId && Intrinsics.areEqual(this.qaName, iMOrderInfo.qaName) && Intrinsics.areEqual(this.questionDesc, iMOrderInfo.questionDesc) && this.rotate == iMOrderInfo.rotate && this.upId == iMOrderInfo.upId && this.version == iMOrderInfo.version && Intrinsics.areEqual(this.vodPath, iMOrderInfo.vodPath) && this.vodSize == iMOrderInfo.vodSize && this.workStatus == iMOrderInfo.workStatus && Intrinsics.areEqual(this.qaCfName, iMOrderInfo.qaCfName) && this.gmtCreate == iMOrderInfo.gmtCreate) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.brandId) * 31;
        String str = this.content;
        int i = 0;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.coverPath;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.dimension;
        hashCode = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.duration)) * 31;
        List list = this.imgs;
        hashCode = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        str = this.objId;
        hashCode = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.qaCfId)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.qaId)) * 31;
        str = this.qaName;
        hashCode = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        str = this.questionDesc;
        hashCode = (((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.rotate)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.upId)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.version)) * 31;
        str = this.vodPath;
        hashCode = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.vodSize)) * 31) + C$r8$java8methods$utility$Integer$hashCode$II.hashCode(this.workStatus)) * 31;
        str = this.qaCfName;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + C$r8$java8methods$utility$Long$hashCode$IJ.hashCode(this.gmtCreate);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IMOrderInfo(brandId=");
        stringBuilder.append(this.brandId);
        stringBuilder.append(", content=");
        stringBuilder.append(this.content);
        stringBuilder.append(", coverPath=");
        stringBuilder.append(this.coverPath);
        stringBuilder.append(", dimension=");
        stringBuilder.append(this.dimension);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", imgs=");
        stringBuilder.append(this.imgs);
        stringBuilder.append(", objId=");
        stringBuilder.append(this.objId);
        stringBuilder.append(", qaCfId=");
        stringBuilder.append(this.qaCfId);
        stringBuilder.append(", qaId=");
        stringBuilder.append(this.qaId);
        stringBuilder.append(", qaName=");
        stringBuilder.append(this.qaName);
        stringBuilder.append(", questionDesc=");
        stringBuilder.append(this.questionDesc);
        stringBuilder.append(", rotate=");
        stringBuilder.append(this.rotate);
        stringBuilder.append(", upId=");
        stringBuilder.append(this.upId);
        stringBuilder.append(", version=");
        stringBuilder.append(this.version);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(", vodSize=");
        stringBuilder.append(this.vodSize);
        stringBuilder.append(", workStatus=");
        stringBuilder.append(this.workStatus);
        stringBuilder.append(", qaCfName=");
        stringBuilder.append(this.qaCfName);
        stringBuilder.append(", gmtCreate=");
        stringBuilder.append(this.gmtCreate);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public IMOrderInfo(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull List<String> list, @NotNull String str4, int i3, int i4, @NotNull String str5, @NotNull String str6, int i5, int i6, int i7, @NotNull String str7, int i8, int i9, @NotNull String str8, long j) {
        String str9 = str;
        String str10 = str2;
        String str11 = str3;
        List<String> list2 = list;
        String str12 = str4;
        String str13 = str5;
        String str14 = str6;
        String str15 = str7;
        String str16 = str8;
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        Intrinsics.checkNotNullParameter(str2, "coverPath");
        Intrinsics.checkNotNullParameter(str3, "dimension");
        Intrinsics.checkNotNullParameter(list2, "imgs");
        Intrinsics.checkNotNullParameter(str12, "objId");
        Intrinsics.checkNotNullParameter(str13, "qaName");
        Intrinsics.checkNotNullParameter(str14, "questionDesc");
        Intrinsics.checkNotNullParameter(str15, "vodPath");
        Intrinsics.checkNotNullParameter(str16, "qaCfName");
        this.brandId = i;
        this.content = str9;
        this.coverPath = str10;
        this.dimension = str11;
        this.duration = i2;
        this.imgs = list2;
        this.objId = str12;
        this.qaCfId = i3;
        this.qaId = i4;
        this.qaName = str13;
        this.questionDesc = str14;
        this.rotate = i5;
        this.upId = i6;
        this.version = i7;
        this.vodPath = str15;
        this.vodSize = i8;
        this.workStatus = i9;
        this.qaCfName = str16;
        this.gmtCreate = j;
    }

    public final int getBrandId() {
        return this.brandId;
    }

    public final void setBrandId(int i) {
        this.brandId = i;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    @NotNull
    public final String getCoverPath() {
        return this.coverPath;
    }

    public final void setCoverPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    @NotNull
    public final String getDimension() {
        return this.dimension;
    }

    public final void setDimension(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dimension = str;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    @NotNull
    public final List<String> getImgs() {
        return this.imgs;
    }

    public final void setImgs(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imgs = list;
    }

    @NotNull
    public final String getObjId() {
        return this.objId;
    }

    public final void setObjId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.objId = str;
    }

    public final int getQaCfId() {
        return this.qaCfId;
    }

    public final void setQaCfId(int i) {
        this.qaCfId = i;
    }

    public final int getQaId() {
        return this.qaId;
    }

    public final void setQaId(int i) {
        this.qaId = i;
    }

    @NotNull
    public final String getQaName() {
        return this.qaName;
    }

    public final void setQaName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qaName = str;
    }

    @NotNull
    public final String getQuestionDesc() {
        return this.questionDesc;
    }

    public final void setQuestionDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionDesc = str;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final void setRotate(int i) {
        this.rotate = i;
    }

    public final int getUpId() {
        return this.upId;
    }

    public final void setUpId(int i) {
        this.upId = i;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    @NotNull
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vodPath = str;
    }

    public final int getVodSize() {
        return this.vodSize;
    }

    public final void setVodSize(int i) {
        this.vodSize = i;
    }

    public final int getWorkStatus() {
        return this.workStatus;
    }

    public final void setWorkStatus(int i) {
        this.workStatus = i;
    }

    @NotNull
    public final String getQaCfName() {
        return this.qaCfName;
    }

    public final void setQaCfName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qaCfName = str;
    }

    public final long getGmtCreate() {
        return this.gmtCreate;
    }

    public final void setGmtCreate(long j) {
        this.gmtCreate = j;
    }

    @Nullable
    public final String getQuestionDescData() {
        if (this.questionDesc.length() <= 50) {
            return this.questionDesc;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String str = this.questionDesc;
        if (str != null) {
            String substring = str.substring(0, 50);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            stringBuilder.append(substring);
            stringBuilder.append("...");
            return stringBuilder.toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final boolean isExpiredOrder() {
        return Math.abs(TimesUtils.differentDays(new Date(this.gmtCreate), new Date())) > 7;
    }
}
