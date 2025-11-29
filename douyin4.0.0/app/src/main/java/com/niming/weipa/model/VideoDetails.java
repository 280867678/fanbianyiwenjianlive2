package com.niming.weipa.model;

import com.niming.weipa.model.VideoInfo2;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoDetails {

    /* renamed from: ad */
    private List<Ad2> f29334ad;
    private AuthError auth_error;
    private List<VideoInfo2.CategoryBean> category;
    private int coins;
    private int comment;
    private CountDown countdown;
    private String cover;
    private String created_at;
    private String deleted_at;
    private int duration;
    private int from;
    private int hot;

    /* renamed from: id */
    private int f29335id;
    private int is_attention;
    private int is_free;
    private int is_like;
    private int is_long;
    private boolean is_open;
    private int like;

    /* renamed from: mu */
    private String f29336mu;
    private int play;
    private String smu;
    private int status;
    private String title;
    private int type;
    private String uid;
    private String updated_at;
    private VideoInfo2.UserBean user;
    private int vip_coins;

    public int getPlay() {
        return this.play;
    }

    public void setPlay(int i) {
        this.play = i;
    }

    public int getHot() {
        return this.hot;
    }

    public void setHot(int i) {
        this.hot = i;
    }

    public List<VideoInfo2.CategoryBean> getCategory() {
        return this.category;
    }

    public void setCategory(List<VideoInfo2.CategoryBean> list) {
        this.category = list;
    }

    public int getVip_coins() {
        return this.vip_coins;
    }

    public void setVip_coins(int i) {
        this.vip_coins = i;
    }

    public CountDown getCountdown() {
        return this.countdown;
    }

    public void setCountdown(CountDown countDown) {
        this.countdown = countDown;
    }

    public VideoInfo2.UserBean getUser() {
        return this.user;
    }

    public void setUser(VideoInfo2.UserBean userBean) {
        this.user = userBean;
    }

    public String getSmu() {
        return this.smu;
    }

    public void setSmu(String str) {
        this.smu = str;
    }

    public boolean isIs_open() {
        return this.is_open;
    }

    public void setIs_open(boolean z) {
        this.is_open = z;
    }

    public List<Ad2> getAd() {
        return this.f29334ad;
    }

    public void setAd(List<Ad2> list) {
        this.f29334ad = list;
    }

    public int getDuration() {
        return this.duration * 1000;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public boolean getIs_long() {
        return this.is_long == 1;
    }

    public void setIs_long(int i) {
        this.is_long = i;
    }

    public AuthError getAuth_error() {
        return this.auth_error;
    }

    public void setAuth_error(AuthError authError) {
        this.auth_error = authError;
    }

    public int getId() {
        return this.f29335id;
    }

    public void setId(int i) {
        this.f29335id = i;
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

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public String getMu() {
        return this.f29336mu;
    }

    public void setMu(String str) {
        this.f29336mu = str;
    }

    public int getLike() {
        return this.like;
    }

    public void setLike(int i) {
        this.like = i;
    }

    public int getComment() {
        return this.comment;
    }

    public void setComment(int i) {
        this.comment = i;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public int getIs_free() {
        return this.is_free;
    }

    public void setIs_free(int i) {
        this.is_free = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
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

    public String getDeleted_at() {
        return this.deleted_at;
    }

    public void setDeleted_at(String str) {
        this.deleted_at = str;
    }

    public boolean getIs_like() {
        return this.is_like == 1;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public boolean getIs_attention() {
        return this.is_attention == 1;
    }

    public void setIs_attention(int i) {
        this.is_attention = i;
    }

    /* loaded from: classes2.dex */
    public static class AuthError {
        private String info;
        private int key;

        public int getKey() {
            return this.key;
        }

        public void setKey(int i) {
            this.key = i;
        }

        public String getInfo() {
            return this.info;
        }

        public void setInfo(String str) {
            this.info = str;
        }
    }
}
