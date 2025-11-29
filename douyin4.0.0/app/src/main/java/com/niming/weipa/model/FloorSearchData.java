package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class FloorSearchData {

    /* renamed from: ad */
    private List<Ad2> f29298ad;
    private List<LoufenModel> shop;

    public List<Ad2> getAd() {
        return this.f29298ad;
    }

    public void setAd(List<Ad2> list) {
        this.f29298ad = list;
    }

    public List<LoufenModel> getShop() {
        return this.shop;
    }

    public void setShop(List<LoufenModel> list) {
        this.shop = list;
    }

    /* loaded from: classes2.dex */
    public static class ShopBean {
        private String code;
        private String contact;
        private String created_at;
        private String deposit_money;

        /* renamed from: id */
        private int f29299id;
        private int like_count;
        private int mm_count;
        private String serving_area;
        private String serving_intro;
        private int sort;
        private int status;
        private String top_mm_id;
        private TopMmInfoBean top_mm_info;
        private int type;
        private String updated_at;

        public int getId() {
            return this.f29299id;
        }

        public void setId(int i) {
            this.f29299id = i;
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

        public TopMmInfoBean getTop_mm_info() {
            return this.top_mm_info;
        }

        public void setTop_mm_info(TopMmInfoBean topMmInfoBean) {
            this.top_mm_info = topMmInfoBean;
        }

        /* loaded from: classes2.dex */
        public static class TopMmInfoBean {
            private String cover;

            /* renamed from: id */
            private int f29300id;
            private String video;

            public int getId() {
                return this.f29300id;
            }

            public void setId(int i) {
                this.f29300id = i;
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
        }

        /* loaded from: classes2.dex */
        public static class UserInfo {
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
    }
}
