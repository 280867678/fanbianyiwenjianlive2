package com.limit.cache.bean;

import com.basics.frame.bean.Level;
import java.util.List;

/* loaded from: classes.dex */
public class PromoDetail {
    private String account;
    private String avatar;

    /* renamed from: id */
    private int f23113id;
    private int is_avatar;
    private int is_nick_name;
    private int is_save_qrcode;
    private int is_sex;
    private int is_today_click_adv;
    private int is_visitor;
    private Level level;
    private int level_id;
    private String mobile;
    private String nick_name;
    private Promo promo;
    private String promo_code;
    private String promo_qrcode;
    private String re_today_cache_times;
    private String re_today_view_times;
    private String reg_promo_code;
    private int sex;
    private int status;
    private String today_cache_times;
    private String today_view_times;
    private String token;

    /* loaded from: classes.dex */
    public static class Promo {
        private int bind_phone_view_times;
        private int click_adv_view_times;
        private List<PromoLevel> level;
        private int mobile_reg_view_times;
        private int reg_promo_view_times;
        private int save_promo_qrcode_view_times;
        private int username_reg_view_times;

        public int getBind_phone_view_times() {
            return this.bind_phone_view_times;
        }

        public int getClick_adv_view_times() {
            return this.click_adv_view_times;
        }

        public List<PromoLevel> getLevel() {
            return this.level;
        }

        public int getMobile_reg_view_times() {
            return this.mobile_reg_view_times;
        }

        public int getReg_promo_view_times() {
            return this.reg_promo_view_times;
        }

        /* renamed from: getSave_promo_qrcode_view_times */
        public int m8470x21553501() {
            return this.save_promo_qrcode_view_times;
        }

        public int getUsername_reg_view_times() {
            return this.username_reg_view_times;
        }

        public void setBind_phone_view_times(int i) {
            this.bind_phone_view_times = i;
        }

        public void setClick_adv_view_times(int i) {
            this.click_adv_view_times = i;
        }

        public void setLevel(List<PromoLevel> list) {
            this.level = list;
        }

        public void setMobile_reg_view_times(int i) {
            this.mobile_reg_view_times = i;
        }

        public void setReg_promo_view_times(int i) {
            this.reg_promo_view_times = i;
        }

        /* renamed from: setSave_promo_qrcode_view_times */
        public void m8469x1c3e980d(int i) {
            this.save_promo_qrcode_view_times = i;
        }

        public void setUsername_reg_view_times(int i) {
            this.username_reg_view_times = i;
        }
    }

    /* loaded from: classes.dex */
    public static class PromoLevel {
        private String code;
        private int day_cache_times;
        private String day_view_times;
        private int grade;
        private String icon;
        private int promo_limit;
        private String title;

        public String getCode() {
            return this.code;
        }

        public int getDay_cache_times() {
            return this.day_cache_times;
        }

        public String getDay_view_times() {
            return this.day_view_times;
        }

        public int getGrade() {
            return this.grade;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getPromo_limit() {
            return this.promo_limit;
        }

        public String getTitle() {
            return this.title;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setDay_cache_times(int i) {
            this.day_cache_times = i;
        }

        public void setDay_view_times(String str) {
            this.day_view_times = str;
        }

        public void setGrade(int i) {
            this.grade = i;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setPromo_limit(int i) {
            this.promo_limit = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public String getAccount() {
        return this.account;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getId() {
        return this.f23113id;
    }

    public int getIs_avatar() {
        return this.is_avatar;
    }

    public int getIs_nick_name() {
        return this.is_nick_name;
    }

    public int getIs_save_qrcode() {
        return this.is_save_qrcode;
    }

    public int getIs_sex() {
        return this.is_sex;
    }

    public int getIs_today_click_adv() {
        return this.is_today_click_adv;
    }

    public int getIs_visitor() {
        return this.is_visitor;
    }

    public Level getLevel() {
        return this.level;
    }

    public int getLevel_id() {
        return this.level_id;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getNick_name() {
        return this.nick_name;
    }

    public Promo getPromo() {
        return this.promo;
    }

    public String getPromo_code() {
        return this.promo_code;
    }

    public String getPromo_qrcode() {
        return this.promo_qrcode;
    }

    public String getRe_today_cache_times() {
        return this.re_today_cache_times;
    }

    public String getRe_today_view_times() {
        return this.re_today_view_times;
    }

    public String getReg_promo_code() {
        return this.reg_promo_code;
    }

    public int getSex() {
        return this.sex;
    }

    public int getStatus() {
        return this.status;
    }

    public String getToday_cache_times() {
        return this.today_cache_times;
    }

    public String getToday_view_times() {
        return this.today_view_times;
    }

    public String getToken() {
        return this.token;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setId(int i) {
        this.f23113id = i;
    }

    public void setIs_avatar(int i) {
        this.is_avatar = i;
    }

    public void setIs_nick_name(int i) {
        this.is_nick_name = i;
    }

    public void setIs_save_qrcode(int i) {
        this.is_save_qrcode = i;
    }

    public void setIs_sex(int i) {
        this.is_sex = i;
    }

    public void setIs_today_click_adv(int i) {
        this.is_today_click_adv = i;
    }

    public void setIs_visitor(int i) {
        this.is_visitor = i;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setLevel_id(int i) {
        this.level_id = i;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setNick_name(String str) {
        this.nick_name = str;
    }

    public void setPromo(Promo promo) {
        this.promo = promo;
    }

    public void setPromo_code(String str) {
        this.promo_code = str;
    }

    public void setPromo_qrcode(String str) {
        this.promo_qrcode = str;
    }

    public void setRe_today_cache_times(String str) {
        this.re_today_cache_times = str;
    }

    public void setRe_today_view_times(String str) {
        this.re_today_view_times = str;
    }

    public void setReg_promo_code(String str) {
        this.reg_promo_code = str;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setToday_cache_times(String str) {
        this.today_cache_times = str;
    }

    public void setToday_view_times(String str) {
        this.today_view_times = str;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
