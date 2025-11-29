package com.limit.cache.bean;

import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.PromoLink;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.config.WinEntity;
import java.io.Serializable;
import java.util.List;
import p063c.p089d.p090a.p092k.C1432c;

/* loaded from: classes.dex */
public class ConfigEntity implements Serializable {
    private CategoryHome categoryV2;
    private String chat_ws_url;
    private AppVersion checkVesrion;
    private int disk_show_status;
    private HostEntity getHost;
    private C1432c init_loading_tips;
    private String km_sport_url;
    private VideoCornerMaker movie_Subscript;
    private List<Banner> movie_play_adv;
    private SystemPlacard msgHome;
    private List<SystemPlacard> msgHomeList;
    private String payqq;
    private PromoLink promo_link;
    private List<Advertisment> start_page;
    private String video_url;
    private List<MyVipEntity.MyVipInfoEntity> vip_info;
    private WinEntity wintick;

    /* loaded from: classes.dex */
    public static class CategoryHome implements Serializable {
        private List<Category> list;

        public List<Category> getList() {
            return this.list;
        }

        public void setList(List<Category> list) {
            this.list = list;
        }
    }

    /* loaded from: classes.dex */
    public static class VideoCornerMaker implements Serializable {
        private int movie_show_free;
        private int movie_show_type;

        public int getMovie_show_free() {
            return this.movie_show_free;
        }

        public int getMovie_show_type() {
            return this.movie_show_type;
        }

        public void setMovie_show_free(int i) {
            this.movie_show_free = i;
        }

        public void setMovie_show_type(int i) {
            this.movie_show_type = i;
        }
    }

    public CategoryHome getCategoryV2() {
        return this.categoryV2;
    }

    public String getChat_ws_url() {
        return this.chat_ws_url;
    }

    public AppVersion getCheckVesrion() {
        return this.checkVesrion;
    }

    public int getDisk_show_status() {
        return this.disk_show_status;
    }

    public HostEntity getGetHost() {
        return this.getHost;
    }

    public CategoryHome getHomeCategory() {
        return this.categoryV2;
    }

    public C1432c getInit_loading_tips() {
        return this.init_loading_tips;
    }

    public String getKm_sport_url() {
        return this.km_sport_url;
    }

    public VideoCornerMaker getMovie_Subscript() {
        return this.movie_Subscript;
    }

    public List<Banner> getMovie_play_adv() {
        return this.movie_play_adv;
    }

    public SystemPlacard getMsgHome() {
        return this.msgHome;
    }

    public List<SystemPlacard> getMsgHomeList() {
        return this.msgHomeList;
    }

    public String getPayqq() {
        return this.payqq;
    }

    public PromoLink getPromo_link() {
        return this.promo_link;
    }

    public List<Advertisment> getStart_page() {
        return this.start_page;
    }

    public String getVideo_url() {
        return this.video_url;
    }

    public List<MyVipEntity.MyVipInfoEntity> getVip_info() {
        return this.vip_info;
    }

    public WinEntity getWintick() {
        return this.wintick;
    }

    public void setCategoryV2(CategoryHome categoryHome) {
        this.categoryV2 = categoryHome;
    }

    public void setChat_ws_url(String str) {
        this.chat_ws_url = str;
    }

    public void setCheckVesrion(AppVersion appVersion) {
        this.checkVesrion = appVersion;
    }

    public void setDisk_show_status(int i) {
        this.disk_show_status = i;
    }

    public void setGetHost(HostEntity hostEntity) {
        this.getHost = hostEntity;
    }

    public void setHomeCategory(CategoryHome categoryHome) {
        this.categoryV2 = categoryHome;
    }

    public void setInit_loading_tips(C1432c c1432c) {
        this.init_loading_tips = c1432c;
    }

    public void setKm_sport_url(String str) {
        this.km_sport_url = str;
    }

    public void setMovie_Subscript(VideoCornerMaker videoCornerMaker) {
        this.movie_Subscript = videoCornerMaker;
    }

    public void setMovie_play_adv(List<Banner> list) {
        this.movie_play_adv = list;
    }

    public void setMsgHome(SystemPlacard systemPlacard) {
        this.msgHome = systemPlacard;
    }

    public void setMsgHomeList(List<SystemPlacard> list) {
        this.msgHomeList = list;
    }

    public void setPayqq(String str) {
        this.payqq = str;
    }

    public void setPromo_link(PromoLink promoLink) {
        this.promo_link = promoLink;
    }

    public void setStart_page(List<Advertisment> list) {
        this.start_page = list;
    }

    public void setVideo_url(String str) {
        this.video_url = str;
    }

    public void setVip_info(List<MyVipEntity.MyVipInfoEntity> list) {
        this.vip_info = list;
    }

    public void setWintick(WinEntity winEntity) {
        this.wintick = winEntity;
    }
}
