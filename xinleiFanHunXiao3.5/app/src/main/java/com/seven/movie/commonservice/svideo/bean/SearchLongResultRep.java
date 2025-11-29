package com.seven.movie.commonservice.svideo.bean;

import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010U\u001a\u0004\u0018\u00010#J\u0006\u0010V\u001a\u00020\u0004J\u0006\u0010W\u001a\u00020XR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014R\u001a\u0010+\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R\u001c\u0010.\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\u001e\u00101\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b2\u0010\f\"\u0004\b3\u0010\u000eR\u001a\u00104\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0006\"\u0004\b6\u0010\bR\u001a\u00107\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0012\"\u0004\b9\u0010\u0014R\u001e\u0010:\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b;\u0010\f\"\u0004\b<\u0010\u000eR\"\u0010=\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010%\"\u0004\bE\u0010'R\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010%\"\u0004\bN\u0010'R\u001a\u0010O\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0012\"\u0004\bQ\u0010\u0014R\u001c\u0010R\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010%\"\u0004\bT\u0010'¨\u0006Y"}, m104d2 = {"Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "", "()V", "createFlag", "", "getCreateFlag", "()Z", "setCreateFlag", "(Z)V", "duration", "", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "favoritesCount", "getFavoritesCount", "()I", "setFavoritesCount", "(I)V", "id", "getId", "setId", "imgLocationType", "getImgLocationType", "setImgLocationType", "isErrorId", "setErrorId", "isFree", "setFree", "likeNum", "getLikeNum", "setLikeNum", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "noLikeNum", "getNoLikeNum", "setNoLikeNum", "playNum", "getPlayNum", "setPlayNum", "previewGif", "getPreviewGif", "setPreviewGif", ApiConstant.PRICE, "getPrice", "setPrice", "select", "getSelect", "setSelect", "totalPlayNum", "getTotalPlayNum", "setTotalPlayNum", "type", "getType", "setType", "typeNameList", "", "getTypeNameList", "()Ljava/util/List;", "setTypeNameList", "(Ljava/util/List;)V", "upName", "getUpName", "setUpName", "vodImgRs", "Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;", "getVodImgRs", "()Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;", "setVodImgRs", "(Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;)V", "vodIssuer", "getVodIssuer", "setVodIssuer", "vodLocationType", "getVodLocationType", "setVodLocationType", "vodNumber", "getVodNumber", "setVodNumber", "getLobelUrl", "isShowPrice", "toPVideoPage", "Lcom/seven/movie/commonservice/content/bean/PVideoPage;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SearchLongResultRep {
    private boolean createFlag;
    @Nullable
    private Integer duration;
    private int favoritesCount;
    @Nullable

    /* renamed from: id */
    private Integer f1958id;
    private int imgLocationType;
    private boolean isErrorId;
    private int isFree;
    private int likeNum;
    @Nullable
    private String name;
    private int noLikeNum;
    private int playNum;
    @Nullable
    private String previewGif;
    @Nullable
    private Integer price = 0;
    private boolean select;
    private int totalPlayNum;
    @Nullable
    private Integer type;
    @Nullable
    private List<String> typeNameList;
    @Nullable
    private String upName;
    @Nullable
    private VodImgRsBean vodImgRs;
    @Nullable
    private String vodIssuer;
    private int vodLocationType;
    @Nullable
    private String vodNumber;

    @Nullable
    public final Integer getId() {
        return this.f1958id;
    }

    public final void setId(@Nullable Integer num) {
        this.f1958id = num;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final Integer getType() {
        return this.type;
    }

    public final void setType(@Nullable Integer num) {
        this.type = num;
    }

    @Nullable
    public final VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public final void setVodImgRs(@Nullable VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    @Nullable
    public final String getPreviewGif() {
        return this.previewGif;
    }

    public final void setPreviewGif(@Nullable String str) {
        this.previewGif = str;
    }

    @Nullable
    public final List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public final void setTypeNameList(@Nullable List<String> list) {
        this.typeNameList = list;
    }

    @Nullable
    public final Integer getPrice() {
        return this.price;
    }

    public final void setPrice(@Nullable Integer num) {
        this.price = num;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final String getVodIssuer() {
        return this.vodIssuer;
    }

    public final void setVodIssuer(@Nullable String str) {
        this.vodIssuer = str;
    }

    @Nullable
    public final String getVodNumber() {
        return this.vodNumber;
    }

    public final void setVodNumber(@Nullable String str) {
        this.vodNumber = str;
    }

    @Nullable
    public final String getUpName() {
        return this.upName;
    }

    public final void setUpName(@Nullable String str) {
        this.upName = str;
    }

    public final int getPlayNum() {
        return this.playNum;
    }

    public final void setPlayNum(int i) {
        this.playNum = i;
    }

    public final int getLikeNum() {
        return this.likeNum;
    }

    public final void setLikeNum(int i) {
        this.likeNum = i;
    }

    public final int getNoLikeNum() {
        return this.noLikeNum;
    }

    public final void setNoLikeNum(int i) {
        this.noLikeNum = i;
    }

    public final int getFavoritesCount() {
        return this.favoritesCount;
    }

    public final void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public final boolean getCreateFlag() {
        return this.createFlag;
    }

    public final void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public final int isFree() {
        return this.isFree;
    }

    public final void setFree(int i) {
        this.isFree = i;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    public final int getImgLocationType() {
        return this.imgLocationType;
    }

    public final void setImgLocationType(int i) {
        this.imgLocationType = i;
    }

    public final int getVodLocationType() {
        return this.vodLocationType;
    }

    public final void setVodLocationType(int i) {
        this.vodLocationType = i;
    }

    public final int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public final void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public final boolean isErrorId() {
        return this.isErrorId;
    }

    public final void setErrorId(boolean z) {
        this.isErrorId = z;
    }

    @Nullable
    public final String getLobelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        if (vodImgRsBean != null) {
            return vodImgRsBean.getHorizontalPath();
        }
        return null;
    }

    @NotNull
    public final PVideoPage toPVideoPage() {
        PVideoPage pVideoPage = new PVideoPage();
        Integer num = this.f1958id;
        int i = 0;
        pVideoPage.setId(num != null ? num.intValue() : 0);
        pVideoPage.setName(this.name);
        pVideoPage.setType(this.type);
        pVideoPage.setPreviewGif(this.previewGif);
        pVideoPage.setTypeNameList(this.typeNameList);
        Integer num2 = this.price;
        pVideoPage.setPrice(num2 != null ? num2.intValue() : 0);
        Integer num3 = this.duration;
        if (num3 != null) {
            i = num3.intValue();
        }
        pVideoPage.setDuration(i);
        pVideoPage.setVodIssuer(this.vodIssuer);
        pVideoPage.setVodNumber(this.vodNumber);
        pVideoPage.setUpName(this.upName);
        pVideoPage.setPlayNum(this.playNum);
        pVideoPage.setLikeNum(this.likeNum);
        pVideoPage.setNoLikeNum(this.noLikeNum);
        pVideoPage.setFavoritesCount(this.favoritesCount);
        pVideoPage.setCreateFlag(this.createFlag);
        pVideoPage.setIsFree(this.isFree);
        pVideoPage.setSelect(this.select);
        pVideoPage.setVodImgRs(this.vodImgRs);
        return pVideoPage;
    }

    public final boolean isShowPrice() {
        if (this.isFree != 2) {
            return false;
        }
        Integer num = this.price;
        return (num != null ? num.intValue() : 0) > 0;
    }
}
