package com.limit.cache.bean;

import java.util.List;

/* loaded from: classes.dex */
public class MoviesComment {
    private String avatar;
    private String content;
    private String create_time;

    /* renamed from: id */
    private int f20686id;
    private int is_super_vip;
    private int is_up;
    private int is_vip;
    private String nick_name;
    private List<Reply> replys;
    private int replys_num;
    private int sex;
    private int up_num;

    /* loaded from: classes.dex */
    public static class Reply {
        private String content;

        /* renamed from: id */
        private int f20687id;
        private String nick_name;

        public String getContent() {
            return this.content;
        }

        public int getId() {
            return this.f20687id;
        }

        public String getNick_name() {
            return this.nick_name;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setId(int i) {
            this.f20687id = i;
        }

        public void setNick_name(String str) {
            this.nick_name = str;
        }
    }

    public MoviesComment(String str) {
        this.content = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreate_time() {
        return this.create_time;
    }

    public int getId() {
        return this.f20686id;
    }

    public int getIs_super_vip() {
        return this.is_super_vip;
    }

    public int getIs_up() {
        return this.is_up;
    }

    public int getIs_vip() {
        return this.is_vip;
    }

    public String getNick_name() {
        return this.nick_name;
    }

    public List<Reply> getReplys() {
        return this.replys;
    }

    public int getReplys_num() {
        return this.replys_num;
    }

    public int getSex() {
        return this.sex;
    }

    public int getUp_num() {
        return this.up_num;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreate_time(String str) {
        this.create_time = str;
    }

    public void setId(int i) {
        this.f20686id = i;
    }

    public void setIs_super_vip(int i) {
        this.is_super_vip = i;
    }

    public void setIs_up(int i) {
        this.is_up = i;
    }

    public void setIs_vip(int i) {
        this.is_vip = i;
    }

    public void setNick_name(String str) {
        this.nick_name = str;
    }

    public void setReplys(List<Reply> list) {
        this.replys = list;
    }

    public void setReplys_num(int i) {
        this.replys_num = i;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public void setUp_num(int i) {
        this.up_num = i;
    }
}
