package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class ShopInfoModel implements Serializable {

    /* renamed from: ad */
    private List<Ad2> f29325ad;
    private int comment_count;
    private List<CommentsDataBean> comments_data;
    private int is_like;
    private int is_look_contact;
    private List<MmCitydataBean> mm_citydata;
    private ShopInfoBean shop_info;
    private TopMmInfoBean top_mm_info;
    private UserInfoBean user_info;

    public ShopInfoBean getShop_info() {
        return this.shop_info;
    }

    public void setShop_info(ShopInfoBean shopInfoBean) {
        this.shop_info = shopInfoBean;
    }

    public UserInfoBean getUser_info() {
        return this.user_info;
    }

    public void setUser_info(UserInfoBean userInfoBean) {
        this.user_info = userInfoBean;
    }

    public TopMmInfoBean getTop_mm_info() {
        return this.top_mm_info;
    }

    public void setTop_mm_info(TopMmInfoBean topMmInfoBean) {
        this.top_mm_info = topMmInfoBean;
    }

    public int getComment_count() {
        return this.comment_count;
    }

    public void setComment_count(int i) {
        this.comment_count = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public int getIs_look_contact() {
        return this.is_look_contact;
    }

    public void setIs_look_contact(int i) {
        this.is_look_contact = i;
    }

    public List<Ad2> getAd() {
        return this.f29325ad;
    }

    public void setAd(List<Ad2> list) {
        this.f29325ad = list;
    }

    public List<MmCitydataBean> getMm_citydata() {
        return this.mm_citydata;
    }

    public void setMm_citydata(List<MmCitydataBean> list) {
        this.mm_citydata = list;
    }

    public List<CommentsDataBean> getComments_data() {
        return this.comments_data;
    }

    public void setComments_data(List<CommentsDataBean> list) {
        this.comments_data = list;
    }

    /* loaded from: classes2.dex */
    public static class ShopInfoBean implements Serializable {
        private String code;
        private String contact;
        private String created_at;
        private String deposit_money;

        /* renamed from: id */
        private int f29326id;
        private int like_count;
        private int mm_count;
        private String serving_area;
        private String serving_intro;
        private int sort;
        private int status;
        private String top_mm_id;
        private int type;
        private String updated_at;

        public int getId() {
            return this.f29326id;
        }

        public void setId(int i) {
            this.f29326id = i;
        }

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getContact() {
            return this.contact;
        }

        public void setContact(String str) {
            this.contact = str;
        }

        public String getServing_intro() {
            return this.serving_intro;
        }

        public void setServing_intro(String str) {
            this.serving_intro = str;
        }

        public String getServing_area() {
            return this.serving_area;
        }

        public void setServing_area(String str) {
            this.serving_area = str;
        }

        public int getLike_count() {
            return this.like_count;
        }

        public void setLike_count(int i) {
            this.like_count = i;
        }

        public int getMm_count() {
            return this.mm_count;
        }

        public void setMm_count(int i) {
            this.mm_count = i;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public String getTop_mm_id() {
            return this.top_mm_id;
        }

        public void setTop_mm_id(String str) {
            this.top_mm_id = str;
        }

        public int getSort() {
            return this.sort;
        }

        public void setSort(int i) {
            this.sort = i;
        }

        public String getDeposit_money() {
            return this.deposit_money;
        }

        public void setDeposit_money(String str) {
            this.deposit_money = str;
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
    }

    /* loaded from: classes2.dex */
    public static class UserInfoBean implements Serializable {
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
    public static class TopMmInfoBean implements Serializable {
        private String city;
        private String code;
        private String cover;
        private String created_at;

        /* renamed from: id */
        private int f29327id;
        private List<String> images;
        private int is_top;
        private String province;
        private String title;
        private String updated_at;
        private String video;

        public int getId() {
            return this.f29327id;
        }

        public void setId(int i) {
            this.f29327id = i;
        }

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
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

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getVideo() {
            return this.video;
        }

        public void setVideo(String str) {
            this.video = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public int getIs_top() {
            return this.is_top;
        }

        public void setIs_top(int i) {
            this.is_top = i;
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

        public List<String> getImages() {
            return this.images;
        }

        public void setImages(List<String> list) {
            this.images = list;
        }
    }

    /* loaded from: classes2.dex */
    public static class MmCitydataBean implements Serializable {
        private String province;
        private List<SonCityBean> son_city;

        public String getProvince() {
            return this.province;
        }

        public void setProvince(String str) {
            this.province = str;
        }

        public List<SonCityBean> getSon_city() {
            return this.son_city;
        }

        public void setSon_city(List<SonCityBean> list) {
            this.son_city = list;
        }

        /* loaded from: classes2.dex */
        public static class SonCityBean {
            private String city;

            public String getCity() {
                return this.city;
            }

            public void setCity(String str) {
                this.city = str;
            }
        }
    }
}
