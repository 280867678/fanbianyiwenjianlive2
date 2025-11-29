package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class UserInfo2 implements Serializable {
    private String account_qrcode_content;
    private String avatar;
    private String balance;
    private String bill;
    private String bind_mobile;
    private int buy_floor_count;
    private int buy_image_count;
    private int buy_long_count;
    private int buy_short_count;
    private String code;
    private int coins;
    private int fans;
    private int flow;
    private int gender;
    private String has_parent;
    private String intro;
    private int invite;
    private String is_vip;
    private int like;
    private int like_floor_count;
    private int like_image_count;
    private int like_long_count;
    private int like_short_count;
    private String nick;
    private String play_num_notice;
    private int video_long_count;
    private int video_short_count;

    public int getLike_image_count() {
        return this.like_image_count;
    }

    public void setLike_image_count(int i) {
        this.like_image_count = i;
    }

    public int getLike_floor_count() {
        return this.like_floor_count;
    }

    public void setLike_floor_count(int i) {
        this.like_floor_count = i;
    }

    public int getBuy_image_count() {
        return this.buy_image_count;
    }

    public void setBuy_image_count(int i) {
        this.buy_image_count = i;
    }

    public int getBuy_floor_count() {
        return this.buy_floor_count;
    }

    public void setBuy_floor_count(int i) {
        this.buy_floor_count = i;
    }

    public String getBill() {
        return this.bill;
    }

    public void setBill(String str) {
        this.bill = str;
    }

    public String getBalance() {
        return this.balance;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public int getVideo_long_count() {
        return this.video_long_count;
    }

    public void setVideo_long_count(int i) {
        this.video_long_count = i;
    }

    public int getVideo_short_count() {
        return this.video_short_count;
    }

    public void setVideo_short_count(int i) {
        this.video_short_count = i;
    }

    public int getLike_short_count() {
        return this.like_short_count;
    }

    public void setLike_short_count(int i) {
        this.like_short_count = i;
    }

    public int getLike_long_count() {
        return this.like_long_count;
    }

    public void setLike_long_count(int i) {
        this.like_long_count = i;
    }

    public int getBuy_short_count() {
        return this.buy_short_count;
    }

    public void setBuy_short_count(int i) {
        this.buy_short_count = i;
    }

    public int getBuy_long_count() {
        return this.buy_long_count;
    }

    public void setBuy_long_count(int i) {
        this.buy_long_count = i;
    }

    public int getLike() {
        return this.like;
    }

    public void setLike(int i) {
        this.like = i;
    }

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

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public boolean getIs_vip() {
        return this.is_vip.equals("y") || this.is_vip.equals("true");
    }

    public void setIs_vip(String str) {
        this.is_vip = str;
    }

    public String getPlay_num_notice() {
        return this.play_num_notice;
    }

    public void setPlay_num_notice(String str) {
        this.play_num_notice = str;
    }

    public String getBind_mobile() {
        return this.bind_mobile;
    }

    public void setBind_mobile(String str) {
        this.bind_mobile = str;
    }

    public int getFlow() {
        return this.flow;
    }

    public void setFlow(int i) {
        this.flow = i;
    }

    public int getFans() {
        return this.fans;
    }

    public void setFans(int i) {
        this.fans = i;
    }

    public int getInvite() {
        return this.invite;
    }

    public void setInvite(int i) {
        this.invite = i;
    }

    public boolean getHas_parent() {
        return this.has_parent.equals("y") || this.has_parent.equals("true");
    }

    public void setHas_parent(String str) {
        this.has_parent = str;
    }

    public String getAccount_qrcode_content() {
        return this.account_qrcode_content;
    }

    public void setAccount_qrcode_content(String str) {
        this.account_qrcode_content = str;
    }

    /* loaded from: classes2.dex */
    public static class ServiceLinkBean implements Serializable {
        private String created_at;
        private Object deleted_at;
        private String icon;

        /* renamed from: id */
        private int f27055id;
        private int sort;
        private String title;
        private String updated_at;
        private String url;

        public int getId() {
            return this.f27055id;
        }

        public void setId(int i) {
            this.f27055id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String getIcon() {
            return this.icon;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public int getSort() {
            return this.sort;
        }

        public void setSort(int i) {
            this.sort = i;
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

        public Object getDeleted_at() {
            return this.deleted_at;
        }

        public void setDeleted_at(Object obj) {
            this.deleted_at = obj;
        }
    }
}
