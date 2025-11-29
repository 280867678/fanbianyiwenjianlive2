package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.one.cucumber.entity.Discover;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class PayMovieBean extends Type implements MultiItemEntity, Serializable {
    public static final int DEFAULT = 1;
    public static final int NORMAL = 0;
    private AddressBean address;
    private PayAllCoversBean allCovers;
    private int clsId;
    private String cover;
    private String dizCnt;
    private boolean hasDownload;
    private boolean hasFavor;
    private String horizontal_large;
    private String horizontal_small;

    /* renamed from: id */
    private int f29535id;
    private int itemType;
    private String mins;
    private String movDesc;
    private List<PayMovieBean> movList;
    private String movName;
    private String movScore;
    private PayMovieSizeBean movSize;
    private String movSnOri;
    private String name;
    private int navId;
    private int playCnt;
    private String playCntStr;
    private List<Discover.RelTagNameBean> relTag;
    private int selectionType;
    private String selector;
    private String thumbnail;
    private String vertical_large;
    private String vertical_small;
    private int vipFlag;

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public int getClsId() {
        return this.clsId;
    }

    public void setClsId(int i) {
        this.clsId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getNavId() {
        return this.navId;
    }

    public void setNavId(int i) {
        this.navId = i;
    }

    public int getSelectionType() {
        return this.selectionType;
    }

    public void setSelectionType(int i) {
        this.selectionType = i;
    }

    public List<PayMovieBean> getMovList() {
        return this.movList;
    }

    public void setMovList(List<PayMovieBean> list) {
        this.movList = list;
    }

    public String getSelector() {
        return this.selector;
    }

    public void setSelector(String str) {
        this.selector = str;
    }

    public List<Discover.RelTagNameBean> getRelTag() {
        return this.relTag;
    }

    public void setRelTag(List<Discover.RelTagNameBean> list) {
        this.relTag = list;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public boolean isHasDownload() {
        return this.hasDownload;
    }

    public void setHasDownload(boolean z) {
        this.hasDownload = z;
    }

    public String getHorizontal_large() {
        return this.horizontal_large;
    }

    public void setHorizontal_large(String str) {
        this.horizontal_large = str;
    }

    public String getVertical_small() {
        return this.vertical_small;
    }

    public void setVertical_small(String str) {
        this.vertical_small = str;
    }

    public String getHorizontal_small() {
        return this.horizontal_small;
    }

    public void setHorizontal_small(String str) {
        this.horizontal_small = str;
    }

    public String getVertical_large() {
        return this.vertical_large;
    }

    public void setVertical_large(String str) {
        this.vertical_large = str;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public PayAllCoversBean getAllCovers() {
        return this.allCovers;
    }

    public void setAllCovers(PayAllCoversBean payAllCoversBean) {
        this.allCovers = payAllCoversBean;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getId() {
        return this.f29535id;
    }

    public void setId(int i) {
        this.f29535id = i;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public PayMovieSizeBean getMovSize() {
        return this.movSize;
    }

    public void setMovSize(PayMovieSizeBean payMovieSizeBean) {
        this.movSize = payMovieSizeBean;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public PayMovieBean(int i) {
        this.itemType = i;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public String getDizCnt() {
        return this.dizCnt;
    }

    public void setDizCnt(String str) {
        this.dizCnt = str;
    }
}
