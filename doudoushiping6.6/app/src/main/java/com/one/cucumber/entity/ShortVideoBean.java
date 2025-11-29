package com.one.cucumber.entity;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ShortVideoBean implements Serializable {
    private int attentionStatus;
    private int commentCnt;
    private String cover;
    private int favorCnt;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29551id;
    private String inviteCode;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String movDesc;
    private String movName;
    private int movPackageId;
    private int orignalPrice;
    private String tag;
    private String uploaderName;
    private String video;
    private int vipPrice;

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getFavorCnt() {
        return this.favorCnt;
    }

    public void setFavorCnt(int i) {
        this.favorCnt = i;
    }

    public int getId() {
        return this.f29551id;
    }

    public void setId(int i) {
        this.f29551id = i;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getVideo() {
        return this.video;
    }

    public void setVideo(String str) {
        this.video = str;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public String getUploaderName() {
        return this.uploaderName;
    }

    public void setUploaderName(String str) {
        this.uploaderName = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getAttentionStatus() {
        return this.attentionStatus;
    }

    public void setAttentionStatus(int i) {
        this.attentionStatus = i;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public int getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(int i) {
        this.vipPrice = i;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public List<TagBean> getTags() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.tag)) {
            return arrayList;
        }
        try {
            return (List) new Gson().fromJson(this.tag, new TypeToken<List<TagBean>>() { // from class: com.one.cucumber.entity.ShortVideoBean.1
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
