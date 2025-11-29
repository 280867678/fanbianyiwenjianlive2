package com.lxj.xpopup;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.niming.weipa.model.PayType;
import java.util.List;

@Keep
/* loaded from: classes2.dex */
public class PhotosInfoModel {
    private int all_count;
    private int coins;
    private String cover;
    private String free_count;

    /* renamed from: id */
    private int f25559id;
    private List<String> images;
    private int is_free_all;
    private int is_like;
    private int like_count;
    private int paytype;
    private String source_images_type;
    private String source_title;
    private int status;

    public int getId() {
        return this.f25559id;
    }

    public void setId(int i) {
        this.f25559id = i;
    }

    public String getSource_title() {
        return this.source_title;
    }

    public void setSource_title(String str) {
        this.source_title = str;
    }

    public String getSource_images_type() {
        return this.source_images_type;
    }

    public void setSource_images_type(String str) {
        this.source_images_type = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getPaytype() {
        return this.paytype;
    }

    public void setPaytype(int i) {
        this.paytype = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public int getIs_free_all() {
        return this.is_free_all;
    }

    public void setIs_free_all(int i) {
        this.is_free_all = i;
    }

    public String getFree_count() {
        if (TextUtils.isEmpty(this.free_count)) {
            this.free_count = PayType.TYPE_DAICONG;
        }
        return this.free_count;
    }

    public void setFree_count(String str) {
        this.free_count = str;
    }

    public int getAll_count() {
        return this.all_count;
    }

    public void setAll_count(int i) {
        this.all_count = i;
    }

    public List<String> getImages() {
        return this.images;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }
}
