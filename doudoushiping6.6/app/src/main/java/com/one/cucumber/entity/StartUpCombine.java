package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes3.dex */
public class StartUpCombine {
    private List<NewVersionBean> newVersion;
    private ParamListBean paramList;
    private PatchData patchData;
    private List<StartPageAdBean> startPageAd;

    public PatchData getPatchData() {
        return this.patchData;
    }

    public void setPatchData(PatchData patchData) {
        this.patchData = patchData;
    }

    public ParamListBean getParamList() {
        if (this.paramList == null) {
            this.paramList = new ParamListBean();
        }
        return this.paramList;
    }

    public void setParamList(ParamListBean paramListBean) {
        this.paramList = paramListBean;
    }

    public List<StartPageAdBean> getStartPageAd() {
        return this.startPageAd;
    }

    public void setStartPageAd(List<StartPageAdBean> list) {
        this.startPageAd = list;
    }

    public List<NewVersionBean> getNewVersion() {
        return this.newVersion;
    }

    public void setNewVersion(List<NewVersionBean> list) {
        this.newVersion = list;
    }

    /* loaded from: classes4.dex */
    public static class ParamListBean {
        private String accessKey;
        private String agent_domain;
        private String agent_merchant;
        private String agent_token;
        private String banner_game_link;
        private String bucketName;
        private String ccAddress;
        private String ccSwitch;
        private String check_key;
        private String endpoint;
        private String home_website;
        private int isFilter;
        private String is_show_game;
        private Object is_show_store_down;
        private String kaijiang_second;
        private int online_pay_show_first;
        private String potato_url;
        private String secretKey;
        private String share_content;
        private int share_switch;
        private int switch_discuz_show;
        private int switch_discuz_talk;
        private String switch_promo;
        private int switch_regist_name;
        private Object switch_show_score;
        private String taitan_key;
        private String taitan_secret;
        private String taitan_url;
        private int watch_advert;
        private int watch_default;
        private int watch_invited;
        private int watch_phone;
        private int watch_register;
        private int watch_saveQRcode;
        private String zhongjiang_second;

        public String getKaijiang_second() {
            return this.kaijiang_second;
        }

        public void setKaijiang_second(String str) {
            this.kaijiang_second = str;
        }

        public String getZhongjiang_second() {
            return this.zhongjiang_second;
        }

        public void setZhongjiang_second(String str) {
            this.zhongjiang_second = str;
        }

        public int getShare_switch() {
            return this.share_switch;
        }

        public void setShare_switch(int i) {
            this.share_switch = i;
        }

        public String getCheck_key() {
            return this.check_key;
        }

        public void setCheck_key(String str) {
            this.check_key = str;
        }

        public String getTaitan_key() {
            return this.taitan_key;
        }

        public void setTaitan_key(String str) {
            this.taitan_key = str;
        }

        public String getBucketName() {
            return this.bucketName;
        }

        public void setBucketName(String str) {
            this.bucketName = str;
        }

        public int getSwitch_regist_name() {
            return this.switch_regist_name;
        }

        public void setSwitch_regist_name(int i) {
            this.switch_regist_name = i;
        }

        public String getAgent_token() {
            return this.agent_token;
        }

        public void setAgent_token(String str) {
            this.agent_token = str;
        }

        public int getWatch_phone() {
            return this.watch_phone;
        }

        public void setWatch_phone(int i) {
            this.watch_phone = i;
        }

        public String getCcSwitch() {
            return this.ccSwitch;
        }

        public void setCcSwitch(String str) {
            this.ccSwitch = str;
        }

        public int getSwitch_discuz_talk() {
            return this.switch_discuz_talk;
        }

        public void setSwitch_discuz_talk(int i) {
            this.switch_discuz_talk = i;
        }

        public String getTaitan_url() {
            return this.taitan_url;
        }

        public void setTaitan_url(String str) {
            this.taitan_url = str;
        }

        public String getSwitch_promo() {
            return this.switch_promo;
        }

        public void setSwitch_promo(String str) {
            this.switch_promo = str;
        }

        public String getEndpoint() {
            return this.endpoint;
        }

        public void setEndpoint(String str) {
            this.endpoint = str;
        }

        public int getWatch_register() {
            return this.watch_register;
        }

        public void setWatch_register(int i) {
            this.watch_register = i;
        }

        public String getHome_website() {
            return this.home_website;
        }

        public void setHome_website(String str) {
            this.home_website = str;
        }

        public Object getSwitch_show_score() {
            return this.switch_show_score;
        }

        public void setSwitch_show_score(Object obj) {
            this.switch_show_score = obj;
        }

        public String getPotato_url() {
            return this.potato_url;
        }

        public void setPotato_url(String str) {
            this.potato_url = str;
        }

        public int getSwitch_discuz_show() {
            return this.switch_discuz_show;
        }

        public void setSwitch_discuz_show(int i) {
            this.switch_discuz_show = i;
        }

        public String getAgent_domain() {
            return this.agent_domain;
        }

        public void setAgent_domain(String str) {
            this.agent_domain = str;
        }

        public int getWatch_default() {
            return this.watch_default;
        }

        public void setWatch_default(int i) {
            this.watch_default = i;
        }

        public int getWatch_invited() {
            return this.watch_invited;
        }

        public void setWatch_invited(int i) {
            this.watch_invited = i;
        }

        public String getSecretKey() {
            return this.secretKey;
        }

        public void setSecretKey(String str) {
            this.secretKey = str;
        }

        public int getWatch_advert() {
            return this.watch_advert;
        }

        public void setWatch_advert(int i) {
            this.watch_advert = i;
        }

        public int getWatch_saveQRcode() {
            return this.watch_saveQRcode;
        }

        public void setWatch_saveQRcode(int i) {
            this.watch_saveQRcode = i;
        }

        public String getAgent_merchant() {
            return this.agent_merchant;
        }

        public void setAgent_merchant(String str) {
            this.agent_merchant = str;
        }

        public String getCcAddress() {
            return this.ccAddress;
        }

        public void setCcAddress(String str) {
            this.ccAddress = str;
        }

        public String getShare_content() {
            return this.share_content;
        }

        public void setShare_content(String str) {
            this.share_content = str;
        }

        public Object getIs_show_store_down() {
            return this.is_show_store_down;
        }

        public void setIs_show_store_down(Object obj) {
            this.is_show_store_down = obj;
        }

        public String getAccessKey() {
            return this.accessKey;
        }

        public void setAccessKey(String str) {
            this.accessKey = str;
        }

        public int getIsFilter() {
            return this.isFilter;
        }

        public void setIsFilter(int i) {
            this.isFilter = i;
        }

        public String getTaitan_secret() {
            return this.taitan_secret;
        }

        public void setTaitan_secret(String str) {
            this.taitan_secret = str;
        }

        public int getOnline_pay_show_first() {
            return this.online_pay_show_first;
        }

        public void setOnline_pay_show_first(int i) {
            this.online_pay_show_first = i;
        }

        public String getIs_show_game() {
            return this.is_show_game;
        }

        public void setIs_show_game(String str) {
            this.is_show_game = str;
        }

        public String getBanner_game_link() {
            return this.banner_game_link;
        }

        public void setBanner_game_link(String str) {
            this.banner_game_link = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class StartPageAdBean {
        private String adName;
        private int adWeight;
        private int browserFlag;
        private List<CfgAdRslDtoListBean> cfgAdRslDtoList;
        private int downloadFlag;

        /* renamed from: id */
        private int f29555id;
        private String linkAddr;
        private int showSec;
        private String thumbnail;

        public int getAdWeight() {
            return this.adWeight;
        }

        public void setAdWeight(int i) {
            this.adWeight = i;
        }

        public String getAdName() {
            return this.adName;
        }

        public void setAdName(String str) {
            this.adName = str;
        }

        public int getBrowserFlag() {
            return this.browserFlag;
        }

        public void setBrowserFlag(int i) {
            this.browserFlag = i;
        }

        public int getDownloadFlag() {
            return this.downloadFlag;
        }

        public void setDownloadFlag(int i) {
            this.downloadFlag = i;
        }

        public int getId() {
            return this.f29555id;
        }

        public void setId(int i) {
            this.f29555id = i;
        }

        public String getLinkAddr() {
            return this.linkAddr;
        }

        public void setLinkAddr(String str) {
            this.linkAddr = str;
        }

        public int getShowSec() {
            return this.showSec;
        }

        public void setShowSec(int i) {
            this.showSec = i;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }

        public List<CfgAdRslDtoListBean> getCfgAdRslDtoList() {
            return this.cfgAdRslDtoList;
        }

        public void setCfgAdRslDtoList(List<CfgAdRslDtoListBean> list) {
            this.cfgAdRslDtoList = list;
        }

        /* loaded from: classes4.dex */
        public static class CfgAdRslDtoListBean {
            private int adId;
            private String resolution;
            private String thumbnail;

            public int getAdId() {
                return this.adId;
            }

            public void setAdId(int i) {
                this.adId = i;
            }

            public String getResolution() {
                return this.resolution;
            }

            public void setResolution(String str) {
                this.resolution = str;
            }

            public String getThumbnail() {
                return this.thumbnail;
            }

            public void setThumbnail(String str) {
                this.thumbnail = str;
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class NewVersionBean {
        private Object appId;
        private String appLink;
        private String detail;
        private String extrViewMsg;
        private int extrViewNumber;
        private Object gmtCreate;
        private Object gmtModified;
        private String pkgAddress;
        private String pkgName;
        private String pkgSize;
        private Object publishType;
        private int state;
        private String version;
        private Object viewIsEffective;

        public Object getAppId() {
            return this.appId;
        }

        public void setAppId(Object obj) {
            this.appId = obj;
        }

        public String getAppLink() {
            return this.appLink;
        }

        public void setAppLink(String str) {
            this.appLink = str;
        }

        public String getDetail() {
            return this.detail;
        }

        public void setDetail(String str) {
            this.detail = str;
        }

        public String getExtrViewMsg() {
            return this.extrViewMsg;
        }

        public void setExtrViewMsg(String str) {
            this.extrViewMsg = str;
        }

        public int getExtrViewNumber() {
            return this.extrViewNumber;
        }

        public void setExtrViewNumber(int i) {
            this.extrViewNumber = i;
        }

        public Object getGmtCreate() {
            return this.gmtCreate;
        }

        public void setGmtCreate(Object obj) {
            this.gmtCreate = obj;
        }

        public Object getGmtModified() {
            return this.gmtModified;
        }

        public void setGmtModified(Object obj) {
            this.gmtModified = obj;
        }

        public String getPkgAddress() {
            return this.pkgAddress;
        }

        public void setPkgAddress(String str) {
            this.pkgAddress = str;
        }

        public String getPkgName() {
            return this.pkgName;
        }

        public void setPkgName(String str) {
            this.pkgName = str;
        }

        public String getPkgSize() {
            return this.pkgSize;
        }

        public void setPkgSize(String str) {
            this.pkgSize = str;
        }

        public Object getPublishType() {
            return this.publishType;
        }

        public void setPublishType(Object obj) {
            this.publishType = obj;
        }

        public int getState() {
            return this.state;
        }

        public void setState(int i) {
            this.state = i;
        }

        public String getVersion() {
            return this.version;
        }

        public void setVersion(String str) {
            this.version = str;
        }

        public Object getViewIsEffective() {
            return this.viewIsEffective;
        }

        public void setViewIsEffective(Object obj) {
            this.viewIsEffective = obj;
        }
    }

    /* loaded from: classes4.dex */
    public static class PatchData {
        private int isCancel = -1;
        private int patchCode;
        private String patchLink;

        public String getPatchLink() {
            return this.patchLink;
        }

        public void setPatchLink(String str) {
            this.patchLink = str;
        }

        public int getIsCancel() {
            return this.isCancel;
        }

        public void setIsCancel(int i) {
            this.isCancel = i;
        }

        public int getPatchCode() {
            return this.patchCode;
        }

        public void setPatchCode(int i) {
            this.patchCode = i;
        }
    }
}
