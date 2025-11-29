package com.niming.weipa.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class AuthLoginDeviceModel implements Serializable {
    private AuthBean auth;
    private ConfigBean config;
    private SkipBean skip;
    private StartupBean startup;
    private List<Ad2> video_in;
    private List<Ad2> video_out;

    public List<Ad2> getVideo_out() {
        return this.video_out;
    }

    public void setVideo_out(List<Ad2> list) {
        this.video_out = list;
    }

    public List<Ad2> getVideo_in() {
        return this.video_in;
    }

    public void setVideo_in(List<Ad2> list) {
        this.video_in = list;
    }

    public SkipBean getSkip() {
        return this.skip;
    }

    public void setSkip(SkipBean skipBean) {
        this.skip = skipBean;
    }

    public AuthBean getAuth() {
        return this.auth;
    }

    public void setAuth(AuthBean authBean) {
        this.auth = authBean;
    }

    public StartupBean getStartup() {
        return this.startup;
    }

    public void setStartup(StartupBean startupBean) {
        this.startup = startupBean;
    }

    public ConfigBean getConfig() {
        return this.config;
    }

    public void setConfig(ConfigBean configBean) {
        this.config = configBean;
    }

    /* loaded from: classes2.dex */
    public static class AuthBean implements Serializable {
        private String expired_at;
        private String token;

        public String getToken() {
            return this.token;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public String getExpired_at() {
            return this.expired_at;
        }

        public void setExpired_at(String str) {
            this.expired_at = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class StartupBean implements Serializable {
        private String cover;
        private String created_at;
        private Object deleted_at;

        /* renamed from: id */
        private int f29282id;
        private String link;
        private String remark;
        private int status;
        private String updated_at;

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public int getId() {
            return this.f29282id;
        }

        public void setId(int i) {
            this.f29282id = i;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setRemark(String str) {
            this.remark = str;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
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

    /* loaded from: classes2.dex */
    public static class ConfigBean implements Serializable {
        private RuleBean rule;
        private SysBean sys;

        public RuleBean getRule() {
            return this.rule;
        }

        public void setRule(RuleBean ruleBean) {
            this.rule = ruleBean;
        }

        public SysBean getSys() {
            return this.sys;
        }

        public void setSys(SysBean sysBean) {
            this.sys = sysBean;
        }

        /* loaded from: classes2.dex */
        public static class RuleBean implements Serializable {
            @SerializedName("withdraw _fee")
            private String _$Withdraw_fee274;
            private String ad_skip;
            private String cheat_h5;
            private String coins_intro;
            private String coins_withdraw_h5;
            private String create_h5;
            private String feedback_type;
            private int floor_upload_limit;
            private String game_withdraw_h5;
            private String jsg_url;
            private String max_coins;
            private String min_coins;
            private String service_change;
            private float service_return_rate;
            private String shop_tips;
            private String short_ad_skip;
            private String video_all;
            private String vip_intro;
            private String withdraw_money;
            private String yuepa_h5;

            public String getGame_withdraw_h5() {
                return this.game_withdraw_h5;
            }

            public void setGame_withdraw_h5(String str) {
                this.game_withdraw_h5 = str;
            }

            public String getCheat_h5() {
                return this.cheat_h5;
            }

            public void setCheat_h5(String str) {
                this.cheat_h5 = str;
            }

            public String getCoins_withdraw_h5() {
                return this.coins_withdraw_h5;
            }

            public void setCoins_withdraw_h5(String str) {
                this.coins_withdraw_h5 = str;
            }

            public String getAd_skip() {
                return this.ad_skip;
            }

            public void setAd_skip(String str) {
                this.ad_skip = str;
            }

            public String getShort_ad_skip() {
                return this.short_ad_skip;
            }

            public void setShort_ad_skip(String str) {
                this.short_ad_skip = str;
            }

            public String getYuepa_h5() {
                return this.yuepa_h5;
            }

            public void setYuepa_h5(String str) {
                this.yuepa_h5 = str;
            }

            public String getCreate_h5() {
                return this.create_h5;
            }

            public void setCreate_h5(String str) {
                this.create_h5 = str;
            }

            public String getShop_tips() {
                return this.shop_tips;
            }

            public void setShop_tips(String str) {
                this.shop_tips = str;
            }

            public int getFloor_upload_limit() {
                return this.floor_upload_limit;
            }

            public void setFloor_upload_limit(int i) {
                this.floor_upload_limit = i;
            }

            public float getService_return_rate() {
                return this.service_return_rate;
            }

            public void setService_return_rate(float f) {
                this.service_return_rate = f;
            }

            public String getService_change() {
                return this.service_change;
            }

            public void setService_change(String str) {
                this.service_change = str;
            }

            public String getJsg_url() {
                return this.jsg_url;
            }

            public void setJsg_url(String str) {
                this.jsg_url = str;
            }

            public String getVideo_all() {
                return this.video_all;
            }

            public void setVideo_all(String str) {
                this.video_all = str;
            }

            public String get_$Withdraw_fee274() {
                return this._$Withdraw_fee274;
            }

            public void set_$Withdraw_fee274(String str) {
                this._$Withdraw_fee274 = str;
            }

            public String getWithdraw_money() {
                return this.withdraw_money;
            }

            public void setWithdraw_money(String str) {
                this.withdraw_money = str;
            }

            public String getMin_coins() {
                return this.min_coins;
            }

            public void setMin_coins(String str) {
                this.min_coins = str;
            }

            public String getMax_coins() {
                return this.max_coins;
            }

            public void setMax_coins(String str) {
                this.max_coins = str;
            }

            public String getVip_intro() {
                return this.vip_intro;
            }

            public void setVip_intro(String str) {
                this.vip_intro = str;
            }

            public String getCoins_intro() {
                return this.coins_intro;
            }

            public void setCoins_intro(String str) {
                this.coins_intro = str;
            }

            public String getFeedback_type() {
                return this.feedback_type;
            }

            public void setFeedback_type(String str) {
                this.feedback_type = str;
            }
        }

        /* loaded from: classes2.dex */
        public static class SysBean implements Serializable {
            private String app_notice;
            private String invite_h5;
            private String notice;
            private String request_referer;
            private String share_text;
            private String share_url;
            private String upload_url;

            public String getRequest_referer() {
                return this.request_referer;
            }

            public void setRequest_referer(String str) {
                this.request_referer = str;
            }

            public String getInvite_h5() {
                return this.invite_h5;
            }

            public void setInvite_h5(String str) {
                this.invite_h5 = str;
            }

            public String getApp_notice() {
                return this.app_notice;
            }

            public void setApp_notice(String str) {
                this.app_notice = str;
            }

            public String getNotice() {
                return this.notice;
            }

            public void setNotice(String str) {
                this.notice = str;
            }

            public String getUpload_url() {
                return this.upload_url;
            }

            public void setUpload_url(String str) {
                this.upload_url = str;
            }

            public String getShare_text() {
                return this.share_text;
            }

            public void setShare_text(String str) {
                this.share_text = str;
            }

            public String getShare_url() {
                return this.share_url;
            }

            public void setShare_url(String str) {
                this.share_url = str;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class SkipBean implements Serializable {
        private int click;
        private String cover;
        private String created_at;
        private Object deleted_at;
        private String end_time;

        /* renamed from: id */
        private int f29281id;
        private String link;
        private String play;
        private String position;
        private int sort;
        private String start_time;
        private int status;
        private String title;
        private int type;
        private String updated_at;

        public int getId() {
            return this.f29281id;
        }

        public void setId(int i) {
            this.f29281id = i;
        }

        public String getPosition() {
            return this.position;
        }

        public void setPosition(String str) {
            this.position = str;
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

        public String getStart_time() {
            return this.start_time;
        }

        public void setStart_time(String str) {
            this.start_time = str;
        }

        public String getEnd_time() {
            return this.end_time;
        }

        public void setEnd_time(String str) {
            this.end_time = str;
        }

        public int getClick() {
            return this.click;
        }

        public void setClick(int i) {
            this.click = i;
        }

        public int getSort() {
            return this.sort;
        }

        public void setSort(int i) {
            this.sort = i;
        }

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public int getStatus() {
            return this.status;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getPlay() {
            return this.play;
        }

        public void setPlay(String str) {
            this.play = str;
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

        public String toString() {
            return "SkipBean{id=" + this.f29281id + ", position='" + this.position + "', title='" + this.title + "', cover='" + this.cover + "', start_time='" + this.start_time + "', end_time='" + this.end_time + "', click=" + this.click + ", sort=" + this.sort + ", link='" + this.link + "', status=" + this.status + ", type=" + this.type + ", play='" + this.play + "', created_at='" + this.created_at + "', updated_at='" + this.updated_at + "', deleted_at=" + this.deleted_at + '}';
        }
    }

    public String toString() {
        return "AuthLoginDeviceModel{auth=" + this.auth + ", startup=" + this.startup + ", config=" + this.config + ", skip=" + this.skip + '}';
    }
}
