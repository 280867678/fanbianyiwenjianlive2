package com.one.cucumber.entity;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class GameBean implements Serializable {
    public static final int GAME_TYPE_6 = 6;
    private ADBean adBean;
    private String agGameType;
    private String appid;
    private int bgGameCls;
    private int buyuGameType;
    private String contHeight;
    private String contWidth;
    private String content;
    private String desc;
    private int direction = 1;
    private String distrId;
    private int gameClsId;
    private int gameCorp;
    private String gameId;
    private String gameLink;
    private String gameName;
    private String gamePath;
    private int gameType;
    private String gmtCreate;
    private String gmtModified;
    private String h5GameLink;
    private String iconUrl;

    /* renamed from: id */
    private int f29511id;
    private boolean isMore;
    private int isRecommend;
    private int msgType;
    private int orderNum;
    private String picUrl;
    private String platform;
    private String programId;
    private String roundPicUrl;
    private String secretKey;
    private int startType;
    private int state;
    private int type;
    private String zipFileUrl;

    public String getAgGameType() {
        return this.agGameType;
    }

    public void setAgGameType(String str) {
        this.agGameType = str;
    }

    public int getDirection() {
        return this.direction;
    }

    public void setDirection(int i) {
        this.direction = i;
    }

    public int getGameCorp() {
        return this.gameCorp;
    }

    public void setGameCorp(int i) {
        this.gameCorp = i;
    }

    public int getBgGameCls() {
        return this.bgGameCls;
    }

    public void setBgGameCls(int i) {
        this.bgGameCls = i;
    }

    public int getBuyuGameType() {
        return this.buyuGameType;
    }

    public void setBuyuGameType(int i) {
        this.buyuGameType = i;
    }

    public String getH5GameLink() {
        return this.h5GameLink;
    }

    public void setH5GameLink(String str) {
        this.h5GameLink = str;
    }

    public String getGamePath() {
        return this.gamePath;
    }

    public void setGamePath(String str) {
        this.gamePath = str;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public String getDistrId() {
        return this.distrId;
    }

    public void setDistrId(String str) {
        this.distrId = str;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getGameId() {
        return this.gameId;
    }

    public void setGameId(String str) {
        this.gameId = str;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getGmtModified() {
        return this.gmtModified;
    }

    public void setGmtModified(String str) {
        this.gmtModified = str;
    }

    public int getIsRecommend() {
        return this.isRecommend;
    }

    public void setIsRecommend(int i) {
        this.isRecommend = i;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public String getRoundPicUrl() {
        return this.roundPicUrl;
    }

    public void setRoundPicUrl(String str) {
        this.roundPicUrl = str;
    }

    public int getStartType() {
        return this.startType;
    }

    public void setStartType(int i) {
        this.startType = i;
    }

    public int getGameClsId() {
        return this.gameClsId;
    }

    public void setGameClsId(int i) {
        this.gameClsId = i;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public GameBean(boolean z) {
        this.isMore = z;
    }

    public GameBean() {
    }

    public boolean isMore() {
        return this.isMore;
    }

    public void setMore(boolean z) {
        this.isMore = z;
    }

    public int getContHeight() {
        try {
            return Integer.parseInt(this.contHeight);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void setContHeight(String str) {
        this.contHeight = str;
    }

    public int getContWidth() {
        try {
            return Integer.parseInt(this.contWidth);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void setContWidth(String str) {
        this.contWidth = str;
    }

    public ADBean getAdBean() {
        return this.adBean;
    }

    public void setAdBean(ADBean aDBean) {
        this.adBean = aDBean;
    }

    public int getGameType() {
        return this.gameType;
    }

    public void setGameType(int i) {
        this.gameType = i;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public String getGameName() {
        return this.gameName;
    }

    public void setGameName(String str) {
        this.gameName = str;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public String getGameLink() {
        return this.gameLink;
    }

    public void setGameLink(String str) {
        this.gameLink = str;
    }

    public String getZipFileUrl() {
        return this.zipFileUrl;
    }

    public void setZipFileUrl(String str) {
        this.zipFileUrl = str;
    }

    public String getAppid() {
        return this.appid;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public int getId() {
        return this.f29511id;
    }

    public void setId(int i) {
        this.f29511id = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getProgramId() {
        return this.programId;
    }

    public void setProgramId(String str) {
        this.programId = str;
    }

    public boolean isWaliGameCenter() {
        if (isWaliGame()) {
            return TextUtils.isEmpty(this.gameId) || this.gameId.equals("0");
        }
        return false;
    }

    public boolean isWaliGame() {
        return 6 == this.gameCorp;
    }
}
