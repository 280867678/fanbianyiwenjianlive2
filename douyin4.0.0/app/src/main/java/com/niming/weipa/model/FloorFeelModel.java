package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class FloorFeelModel {
    private String _id;
    private List<String> comment_image;
    private String comment_msg;
    private int comment_status;
    private String created_at;
    private FloorInfoBean floor_info;
    private int floor_post_id;
    private String order_sn;
    private String time_string;
    private String user_code;
    private UserInfoBean user_info;

    public String get_id() {
        return this._id;
    }

    public void set_id(String str) {
        this._id = str;
    }

    public String getOrder_sn() {
        return this.order_sn;
    }

    public void setOrder_sn(String str) {
        this.order_sn = str;
    }

    public String getUser_code() {
        return this.user_code;
    }

    public void setUser_code(String str) {
        this.user_code = str;
    }

    public int getFloor_post_id() {
        return this.floor_post_id;
    }

    public void setFloor_post_id(int i) {
        this.floor_post_id = i;
    }

    public String getComment_msg() {
        return this.comment_msg;
    }

    public void setComment_msg(String str) {
        this.comment_msg = str;
    }

    public int getComment_status() {
        return this.comment_status;
    }

    public void setComment_status(int i) {
        this.comment_status = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public UserInfoBean getUser_info() {
        return this.user_info;
    }

    public void setUser_info(UserInfoBean userInfoBean) {
        this.user_info = userInfoBean;
    }

    public FloorInfoBean getFloor_info() {
        return this.floor_info;
    }

    public void setFloor_info(FloorInfoBean floorInfoBean) {
        this.floor_info = floorInfoBean;
    }

    public String getTime_string() {
        return this.time_string;
    }

    public void setTime_string(String str) {
        this.time_string = str;
    }

    public List<String> getComment_image() {
        return this.comment_image;
    }

    public void setComment_image(List<String> list) {
        this.comment_image = list;
    }

    /* loaded from: classes2.dex */
    public static class UserInfoBean {
        private String avatar;
        private String code;
        private String nick;
        private int rank_type;
        private String rank_type_str;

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

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public int getRank_type() {
            return this.rank_type;
        }

        public void setRank_type(int i) {
            this.rank_type = i;
        }

        public String getRank_type_str() {
            return this.rank_type_str;
        }

        public void setRank_type_str(String str) {
            this.rank_type_str = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class FloorInfoBean {
        private String city;
        private String cover;

        /* renamed from: id */
        private int f29295id;
        private String province;
        private List<String> serving_money;
        private String title;
        private String video;

        public int getId() {
            return this.f29295id;
        }

        public void setId(int i) {
            this.f29295id = i;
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

        public String getVideo() {
            return this.video;
        }

        public void setVideo(String str) {
            this.video = str;
        }

        public String getProvince() {
            return this.province;
        }

        public void setProvince(String str) {
            this.province = str;
        }

        public String getCity() {
            return this.city;
        }

        public void setCity(String str) {
            this.city = str;
        }

        public List<String> getServing_money() {
            return this.serving_money;
        }

        public void setServing_money(List<String> list) {
            this.serving_money = list;
        }
    }
}
