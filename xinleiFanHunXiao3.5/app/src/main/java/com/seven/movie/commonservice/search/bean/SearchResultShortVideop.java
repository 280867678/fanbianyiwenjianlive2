package com.seven.movie.commonservice.search.bean;

import com.alipay.sdk.widget.C1065j;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/commonservice/search/bean/SearchResultShortVideop;", "", "()V", "likeCount", "", "getLikeCount", "()I", "setLikeCount", "(I)V", ApiConstant.PRICE, "getPrice", "setPrice", "title", "", "getTitle", "()Ljava/lang/String;", C1065j.f695d, "(Ljava/lang/String;)V", "upBrandId", "getUpBrandId", "setUpBrandId", "vodImgRs", "Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;", "getVodImgRs", "()Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;", "setVodImgRs", "(Lcom/seven/movie/commonservice/content/bean/VodImgRsBean;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SearchResultShortVideop {
    private int likeCount;
    private int price;
    @Nullable
    private String title;
    private int upBrandId;
    @Nullable
    private VodImgRsBean vodImgRs;

    public final int getLikeCount() {
        return this.likeCount;
    }

    public final void setLikeCount(int i) {
        this.likeCount = i;
    }

    public final int getPrice() {
        return this.price;
    }

    public final void setPrice(int i) {
        this.price = i;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final int getUpBrandId() {
        return this.upBrandId;
    }

    public final void setUpBrandId(int i) {
        this.upBrandId = i;
    }

    @Nullable
    public final VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public final void setVodImgRs(@Nullable VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }
}
