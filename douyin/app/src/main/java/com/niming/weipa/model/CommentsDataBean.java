package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class CommentsDataBean implements Serializable {
    private String _id;
    private String comment_msg;
    private int comment_status;
    private int content_id;
    private String created_at;
    private int is_author;
    private String time_string;
    private String user_code;
    private UserInfoBeanX user_info;

    /* loaded from: classes2.dex */
    public static class UserInfoBeanX implements Serializable {
        private String avatar;
        private String code;
        private String nick;
        private int rank_type;
        private String rank_type_str;

        public String getAvatar() {
            return this.avatar;
        }

        public String getCode() {
            return this.code;
        }

        public String getNick() {
            return this.nick;
        }

        public int getRank_type() {
            return this.rank_type;
        }

        public String getRank_type_str() {
            return this.rank_type_str;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setNick(String str) {
            this.nick = str;
        }

        public void setRank_type(int i) {
            this.rank_type = i;
        }

        public void setRank_type_str(String str) {
            this.rank_type_str = str;
        }
    }

    public String getComment_msg() {
        return this.comment_msg;
    }

    public int getComment_status() {
        return this.comment_status;
    }

    public int getContent_id() {
        return this.content_id;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public int getIs_author() {
        return this.is_author;
    }

    public String getTime_string() {
        return this.time_string;
    }

    public String getUser_code() {
        return this.user_code;
    }

    public UserInfoBeanX getUser_info() {
        return this.user_info;
    }

    public String get_id() {
        return this._id;
    }

    public void setComment_msg(String str) {
        this.comment_msg = str;
    }

    public void setComment_status(int i) {
        this.comment_status = i;
    }

    public void setContent_id(int i) {
        this.content_id = i;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public void setIs_author(int i) {
        this.is_author = i;
    }

    public void setTime_string(String str) {
        this.time_string = str;
    }

    public void setUser_code(String str) {
        this.user_code = str;
    }

    public void setUser_info(UserInfoBeanX userInfoBeanX) {
        this.user_info = userInfoBeanX;
    }

    public void set_id(String str) {
        this._id = str;
    }
}
