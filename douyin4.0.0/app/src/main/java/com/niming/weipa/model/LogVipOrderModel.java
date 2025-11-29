package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class LogVipOrderModel implements Serializable {
    private int current_page;
    private List<DataBean> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private int per_page;
    private String prev_page_url;

    /* renamed from: to */
    private int f29309to;
    private int total;

    public int getCurrent_page() {
        return this.current_page;
    }

    public void setCurrent_page(int i) {
        this.current_page = i;
    }

    public String getFirst_page_url() {
        return this.first_page_url;
    }

    public void setFirst_page_url(String str) {
        this.first_page_url = str;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public void setLast_page(int i) {
        this.last_page = i;
    }

    public String getLast_page_url() {
        return this.last_page_url;
    }

    public void setLast_page_url(String str) {
        this.last_page_url = str;
    }

    public String getNext_page_url() {
        return this.next_page_url;
    }

    public void setNext_page_url(String str) {
        this.next_page_url = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public void setPer_page(int i) {
        this.per_page = i;
    }

    public String getPrev_page_url() {
        return this.prev_page_url;
    }

    public void setPrev_page_url(String str) {
        this.prev_page_url = str;
    }

    public int getTo() {
        return this.f29309to;
    }

    public void setTo(int i) {
        this.f29309to = i;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    /* loaded from: classes2.dex */
    public static class DataBean implements Serializable {
        private String created_at;

        /* renamed from: id */
        private int f29310id;
        private int is_user_proof;
        private String order_amount;
        private String order_sn;
        private int order_type;
        private String pay_time;
        private String pay_type;
        private String pay_url;
        private int payment_id;
        private String payment_name;
        private String payproof_imgs;
        private String real_amount;
        private int status;
        private String trade_no;
        private String updated_at;
        private String user_channel_id;
        private String user_code;
        private int user_id;
        private int user_parent_id;
        private int vip_days;
        private int vip_id;
        private String vip_title;

        public String getPay_url() {
            return this.pay_url;
        }

        public void setPay_url(String str) {
            this.pay_url = str;
        }

        public int getOrder_type() {
            return this.order_type;
        }

        public void setOrder_type(int i) {
            this.order_type = i;
        }

        public String getPay_type() {
            return this.pay_type;
        }

        public void setPay_type(String str) {
            this.pay_type = str;
        }

        public int getId() {
            return this.f29310id;
        }

        public void setId(int i) {
            this.f29310id = i;
        }

        public String getOrder_sn() {
            return this.order_sn;
        }

        public void setOrder_sn(String str) {
            this.order_sn = str;
        }

        public int getUser_id() {
            return this.user_id;
        }

        public void setUser_id(int i) {
            this.user_id = i;
        }

        public String getUser_code() {
            return this.user_code;
        }

        public void setUser_code(String str) {
            this.user_code = str;
        }

        public int getUser_parent_id() {
            return this.user_parent_id;
        }

        public void setUser_parent_id(int i) {
            this.user_parent_id = i;
        }

        public String getUser_channel_id() {
            return this.user_channel_id;
        }

        public void setUser_channel_id(String str) {
            this.user_channel_id = str;
        }

        public int getVip_id() {
            return this.vip_id;
        }

        public void setVip_id(int i) {
            this.vip_id = i;
        }

        public int getVip_days() {
            return this.vip_days;
        }

        public void setVip_days(int i) {
            this.vip_days = i;
        }

        public int getPayment_id() {
            return this.payment_id;
        }

        public void setPayment_id(int i) {
            this.payment_id = i;
        }

        public String getPayment_name() {
            return this.payment_name;
        }

        public void setPayment_name(String str) {
            this.payment_name = str;
        }

        public String getOrder_amount() {
            return this.order_amount;
        }

        public void setOrder_amount(String str) {
            this.order_amount = str;
        }

        public String getReal_amount() {
            return this.real_amount;
        }

        public void setReal_amount(String str) {
            this.real_amount = str;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public String getPay_time() {
            return this.pay_time;
        }

        public void setPay_time(String str) {
            this.pay_time = str;
        }

        public String getTrade_no() {
            return this.trade_no;
        }

        public void setTrade_no(String str) {
            this.trade_no = str;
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

        public boolean getIs_user_proof() {
            return this.is_user_proof == 1;
        }

        public void setIs_user_proof(int i) {
            this.is_user_proof = i;
        }

        public String getPayproof_imgs() {
            return this.payproof_imgs;
        }

        public void setPayproof_imgs(String str) {
            this.payproof_imgs = str;
        }

        public String getVip_title() {
            return this.vip_title;
        }

        public void setVip_title(String str) {
            this.vip_title = str;
        }
    }
}
