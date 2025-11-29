package com.niming.weipa.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;

@Keep
/* loaded from: classes2.dex */
public class VideoInfo2 implements Serializable {
    public static int AD_MODEL = 3;
    public static int LONG_VIDEO_MODEL = 1;
    public static int SEARCH_MODEL = 2;
    public static int SHORT_VIDEO_MODEL;
    private Ad2 ad2;
    private List<CategoryBean> category;
    private int coins;
    private int comment;
    private String cover;
    private String created_at;
    private String deleted_at;
    private int duration;
    private int from;
    private int hot;

    /* renamed from: id */
    private int f29339id;
    private boolean isAd;
    private boolean isHiddenAvatar;
    private int is_free;
    private int is_long;
    private List<Keyword> keywordList;
    private int like;

    /* renamed from: mu */
    private String f29340mu;
    private int play;
    private String smu;
    private int status;
    private String title;
    private int type;
    private String uid;
    private String updated_at;
    private UserBean user;

    public int getPlay() {
        return this.play;
    }

    public void setPlay(int i) {
        this.play = i;
    }

    public int getHot() {
        return this.hot;
    }

    public void setHot(int i) {
        this.hot = i;
    }

    public List<Keyword> getKeywordList() {
        return this.keywordList;
    }

    public void setKeywordList(List<Keyword> list) {
        this.keywordList = list;
    }

    public Ad2 getAd2() {
        return this.ad2;
    }

    public void setAd2(Ad2 ad2) {
        this.ad2 = ad2;
    }

    public boolean isAd() {
        return this.isAd;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getIs_long() {
        return this.is_long;
    }

    public void setIs_long(int i) {
        this.is_long = i;
    }

    public boolean isHiddenAvatar() {
        return this.isHiddenAvatar;
    }

    public void setHiddenAvatar(boolean z) {
        this.isHiddenAvatar = z;
    }

    public int getDuration() {
        return this.duration * 1000;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getId() {
        return this.f29339id;
    }

    public void setId(int i) {
        this.f29339id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public String getSmu() {
        return this.smu;
    }

    public void setSmu(String str) {
        this.smu = str;
    }

    public String getMu() {
        return this.f29340mu;
    }

    public void setMu(String str) {
        this.f29340mu = str;
    }

    public int getLike() {
        return this.like;
    }

    public void setLike(int i) {
        this.like = i;
    }

    public int getComment() {
        return this.comment;
    }

    public void setComment(int i) {
        this.comment = i;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public int getIs_free() {
        return this.is_free;
    }

    public void setIs_free(int i) {
        this.is_free = i;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    public String getDeleted_at() {
        return this.deleted_at;
    }

    public void setDeleted_at(String str) {
        this.deleted_at = str;
    }

    public UserBean getUser() {
        return this.user;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }

    public List<CategoryBean> getCategory() {
        return this.category;
    }

    public void setCategory(List<CategoryBean> list) {
        this.category = list;
    }

    /* loaded from: classes2.dex */
    public static class UserBean implements Serializable {
        private String avatar;
        private String code;
        private String nick;

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public String getNick() {
            return this.nick;
        }

        public void setNick(String str) {
            this.nick = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class CategoryBean implements Serializable {
        private String title;
        private int type_id;

        public int getType_id() {
            return this.type_id;
        }

        public void setType_id(int i) {
            this.type_id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class Keyword implements Serializable {
        private String keyword;

        public String getKeyword() {
            return this.keyword;
        }

        public void setKeyword(String str) {
            this.keyword = str;
        }
    }
}
