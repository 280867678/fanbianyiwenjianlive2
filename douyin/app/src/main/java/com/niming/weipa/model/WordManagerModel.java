package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class WordManagerModel {
    public static final int ALREADY_PASSED = 1;
    public static final int IN_THE_REVIEW = 0;
    public static final int LOCAL = 3;
    public static final int NOT_PASSED = 2;
    private int buy_video_count;
    private List<CategoryBean> category;
    private int check;
    private int coins;
    private String cover;
    private String created_at;
    private int duration;
    private int from;
    private int id;
    private int is_free;
    private int is_long;
    private int is_open;
    private int like;
    private int play;
    private PostWork postWork;
    private String smu;
    private String title;
    private String uid;
    private UserBean user;

    /* loaded from: classes2.dex */
    public static class CategoryBean {
        private String title;
        private int type_id;

        public String getTitle() {
            return this.title;
        }

        public int getType_id() {
            return this.type_id;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType_id(int i) {
            this.type_id = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class UserBean {
        private String avatar;
        private String code;
        private String cover;
        private String nick;

        public String getAvatar() {
            return this.avatar;
        }

        public String getCode() {
            return this.code;
        }

        public String getCover() {
            return this.cover;
        }

        public String getNick() {
            return this.nick;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public void setNick(String str) {
            this.nick = str;
        }
    }

    public int getBuy_video_count() {
        return this.buy_video_count;
    }

    public List<CategoryBean> getCategory() {
        return this.category;
    }

    public int getCheck() {
        return this.check;
    }

    public int getCoins() {
        return this.coins;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getFrom() {
        return this.from;
    }

    public int getId() {
        return this.id;
    }

    public int getIs_free() {
        return this.is_free;
    }

    public int getIs_long() {
        return this.is_long;
    }

    public int getIs_open() {
        return this.is_open;
    }

    public int getLike() {
        return this.like;
    }

    public int getPlay() {
        return this.play;
    }

    public PostWork getPostWork() {
        return this.postWork;
    }

    public String getSmu() {
        return this.smu;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUid() {
        return this.uid;
    }

    public UserBean getUser() {
        return this.user;
    }

    public void setBuy_video_count(int i) {
        this.buy_video_count = i;
    }

    public void setCategory(List<CategoryBean> list) {
        this.category = list;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIs_free(int i) {
        this.is_free = i;
    }

    public void setIs_long(int i) {
        this.is_long = i;
    }

    public void setIs_open(int i) {
        this.is_open = i;
    }

    public void setLike(int i) {
        this.like = i;
    }

    public void setPlay(int i) {
        this.play = i;
    }

    public void setPostWork(PostWork postWork) {
        this.postWork = postWork;
    }

    public void setSmu(String str) {
        this.smu = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }
}
