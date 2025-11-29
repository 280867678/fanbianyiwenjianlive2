package com.seven.movie.p084im.mvp.model.entity.rep;

import com.facebook.common.util.UriUtil;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\t\n\u0002\bD\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 c2\u00020\u0001:\u0001cB£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0018HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003JÍ\u0001\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010_\u001a\u0004\u0018\u00010\u0005J\t\u0010`\u001a\u00020\u0003HÖ\u0001J\u0006\u0010a\u001a\u00020]J\t\u0010b\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u0010!R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010\u001dR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010!R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001b\"\u0004\bE\u0010\u001dR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001b\"\u0004\bG\u0010\u001d¨\u0006d"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "", "brandId", "", UriUtil.LOCAL_CONTENT_SCHEME, "", "coverPath", "dimension", "duration", "imgs", "", "objId", "qaCfId", "qaId", "qaName", "questionDesc", "rotate", "upId", "version", "vodPath", "vodSize", "workStatus", "qaCfName", "gmtCreate", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IILjava/lang/String;J)V", "getBrandId", "()I", "setBrandId", "(I)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getCoverPath", "setCoverPath", "getDimension", "setDimension", "getDuration", "setDuration", "getGmtCreate", "()J", "setGmtCreate", "(J)V", "getImgs", "()Ljava/util/List;", "setImgs", "(Ljava/util/List;)V", "getObjId", "setObjId", "getQaCfId", "setQaCfId", "getQaCfName", "setQaCfName", "getQaId", "setQaId", "getQaName", "setQaName", "getQuestionDesc", "setQuestionDesc", "getRotate", "setRotate", "getUpId", "setUpId", "getVersion", "setVersion", "getVodPath", "setVodPath", "getVodSize", "setVodSize", "getWorkStatus", "setWorkStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", ApiConstant.SEARCH_RESULT.OTHER, "getQuestionDescData", "hashCode", "isExpiredOrder", "toString", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo */
/* loaded from: classes13.dex */
public final class IMOrderInfo {
    public static final Companion Companion = new Companion(null);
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
    public final IMOrderInfo copy(int i, @NotNull String content, @NotNull String coverPath, @NotNull String dimension, int i2, @NotNull List<String> imgs, @NotNull String objId, int i3, int i4, @NotNull String qaName, @NotNull String questionDesc, int i5, int i6, int i7, @NotNull String vodPath, int i8, int i9, @NotNull String qaCfName, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        Intrinsics.checkNotNullParameter(imgs, "imgs");
        Intrinsics.checkNotNullParameter(objId, "objId");
        Intrinsics.checkNotNullParameter(qaName, "qaName");
        Intrinsics.checkNotNullParameter(questionDesc, "questionDesc");
        Intrinsics.checkNotNullParameter(vodPath, "vodPath");
        Intrinsics.checkNotNullParameter(qaCfName, "qaCfName");
        return new IMOrderInfo(i, content, coverPath, dimension, i2, imgs, objId, i3, i4, qaName, questionDesc, i5, i6, i7, vodPath, i8, i9, qaCfName, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMOrderInfo)) {
            return false;
        }
        IMOrderInfo iMOrderInfo = (IMOrderInfo) obj;
        return this.brandId == iMOrderInfo.brandId && Intrinsics.areEqual(this.content, iMOrderInfo.content) && Intrinsics.areEqual(this.coverPath, iMOrderInfo.coverPath) && Intrinsics.areEqual(this.dimension, iMOrderInfo.dimension) && this.duration == iMOrderInfo.duration && Intrinsics.areEqual(this.imgs, iMOrderInfo.imgs) && Intrinsics.areEqual(this.objId, iMOrderInfo.objId) && this.qaCfId == iMOrderInfo.qaCfId && this.qaId == iMOrderInfo.qaId && Intrinsics.areEqual(this.qaName, iMOrderInfo.qaName) && Intrinsics.areEqual(this.questionDesc, iMOrderInfo.questionDesc) && this.rotate == iMOrderInfo.rotate && this.upId == iMOrderInfo.upId && this.version == iMOrderInfo.version && Intrinsics.areEqual(this.vodPath, iMOrderInfo.vodPath) && this.vodSize == iMOrderInfo.vodSize && this.workStatus == iMOrderInfo.workStatus && Intrinsics.areEqual(this.qaCfName, iMOrderInfo.qaCfName) && this.gmtCreate == iMOrderInfo.gmtCreate;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        hashCode = Integer.valueOf(this.brandId).hashCode();
        int i = hashCode * 31;
        String str = this.content;
        int i2 = 0;
        int hashCode11 = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.coverPath;
        int hashCode12 = (hashCode11 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.dimension;
        int hashCode13 = str3 != null ? str3.hashCode() : 0;
        hashCode2 = Integer.valueOf(this.duration).hashCode();
        int i3 = (((hashCode12 + hashCode13) * 31) + hashCode2) * 31;
        List<String> list = this.imgs;
        int hashCode14 = (i3 + (list != null ? list.hashCode() : 0)) * 31;
        String str4 = this.objId;
        int hashCode15 = str4 != null ? str4.hashCode() : 0;
        hashCode3 = Integer.valueOf(this.qaCfId).hashCode();
        hashCode4 = Integer.valueOf(this.qaId).hashCode();
        int i4 = (((((hashCode14 + hashCode15) * 31) + hashCode3) * 31) + hashCode4) * 31;
        String str5 = this.qaName;
        int hashCode16 = (i4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.questionDesc;
        int hashCode17 = str6 != null ? str6.hashCode() : 0;
        hashCode5 = Integer.valueOf(this.rotate).hashCode();
        hashCode6 = Integer.valueOf(this.upId).hashCode();
        hashCode7 = Integer.valueOf(this.version).hashCode();
        int i5 = (((((((hashCode16 + hashCode17) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31;
        String str7 = this.vodPath;
        int hashCode18 = str7 != null ? str7.hashCode() : 0;
        hashCode8 = Integer.valueOf(this.vodSize).hashCode();
        hashCode9 = Integer.valueOf(this.workStatus).hashCode();
        int i6 = (((((i5 + hashCode18) * 31) + hashCode8) * 31) + hashCode9) * 31;
        String str8 = this.qaCfName;
        if (str8 != null) {
            i2 = str8.hashCode();
        }
        hashCode10 = Long.valueOf(this.gmtCreate).hashCode();
        return ((i6 + i2) * 31) + hashCode10;
    }

    @NotNull
    public String toString() {
        return "IMOrderInfo(brandId=" + this.brandId + ", content=" + this.content + ", coverPath=" + this.coverPath + ", dimension=" + this.dimension + ", duration=" + this.duration + ", imgs=" + this.imgs + ", objId=" + this.objId + ", qaCfId=" + this.qaCfId + ", qaId=" + this.qaId + ", qaName=" + this.qaName + ", questionDesc=" + this.questionDesc + ", rotate=" + this.rotate + ", upId=" + this.upId + ", version=" + this.version + ", vodPath=" + this.vodPath + ", vodSize=" + this.vodSize + ", workStatus=" + this.workStatus + ", qaCfName=" + this.qaCfName + ", gmtCreate=" + this.gmtCreate + ")";
    }

    public IMOrderInfo(int i, @NotNull String content, @NotNull String coverPath, @NotNull String dimension, int i2, @NotNull List<String> imgs, @NotNull String objId, int i3, int i4, @NotNull String qaName, @NotNull String questionDesc, int i5, int i6, int i7, @NotNull String vodPath, int i8, int i9, @NotNull String qaCfName, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        Intrinsics.checkNotNullParameter(imgs, "imgs");
        Intrinsics.checkNotNullParameter(objId, "objId");
        Intrinsics.checkNotNullParameter(qaName, "qaName");
        Intrinsics.checkNotNullParameter(questionDesc, "questionDesc");
        Intrinsics.checkNotNullParameter(vodPath, "vodPath");
        Intrinsics.checkNotNullParameter(qaCfName, "qaCfName");
        this.brandId = i;
        this.content = content;
        this.coverPath = coverPath;
        this.dimension = dimension;
        this.duration = i2;
        this.imgs = imgs;
        this.objId = objId;
        this.qaCfId = i3;
        this.qaId = i4;
        this.qaName = qaName;
        this.questionDesc = questionDesc;
        this.rotate = i5;
        this.upId = i6;
        this.version = i7;
        this.vodPath = vodPath;
        this.vodSize = i8;
        this.workStatus = i9;
        this.qaCfName = qaCfName;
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo$Companion;", "", "()V", "WORK_STATUS_ACCEPT", "", "WORK_STATUS_DEV", "WORK_STATUS_FINISH", "WORK_STATUS_MOUNT", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final String getQuestionDescData() {
        if (this.questionDesc.length() <= 50) {
            return this.questionDesc;
        }
        StringBuilder sb = new StringBuilder();
        String str = this.questionDesc;
        if (str != null) {
            String substring = str.substring(0, 50);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(substring);
            sb.append("...");
            return sb.toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final boolean isExpiredOrder() {
        return Math.abs(TimesUtils.differentDays(new Date(this.gmtCreate), new Date())) > 7;
    }
}
