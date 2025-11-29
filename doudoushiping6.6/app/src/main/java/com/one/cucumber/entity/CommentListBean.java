package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class CommentListBean {
    private String createTime;
    private int firstId;
    private boolean hasAuthor;
    private int iAmUped;
    private String icon;

    /* renamed from: id */
    private int f29495id;
    private int isExpired;
    private int isMcn;
    private int isOfficial;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private int movId;
    private String movName;
    private String msg;
    private String nickName;
    private List<ReplysBean> replys;
    private int secondId;
    private int secondUserId;
    private int sex;
    private String strTime;
    private String strUpCnt;
    private int subCnt;
    private String thumbnail;
    private int upCnt;
    private long userId;
    private int vipLogo;

    public boolean isHasAuthor() {
        return this.hasAuthor;
    }

    public void setHasAuthor(boolean z) {
        this.hasAuthor = z;
    }

    public int getVipLogo() {
        return this.vipLogo;
    }

    public void setVipLogo(int i) {
        this.vipLogo = i;
    }

    public int getId() {
        return this.f29495id;
    }

    public void setId(int i) {
        this.f29495id = i;
    }

    public int getMovId() {
        return this.movId;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public int getiAmUped() {
        return this.iAmUped;
    }

    public void setiAmUped(int i) {
        this.iAmUped = i;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public int getFirstId() {
        return this.firstId;
    }

    public void setFirstId(int i) {
        this.firstId = i;
    }

    public int getSecondId() {
        return this.secondId;
    }

    public void setSecondId(int i) {
        this.secondId = i;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public int getSex() {
        return this.sex;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public String getStrTime() {
        return this.strTime;
    }

    public void setStrTime(String str) {
        this.strTime = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getUpCnt() {
        return this.upCnt;
    }

    public void setUpCnt(int i) {
        this.upCnt = i;
    }

    public String getStrUpCnt() {
        return this.strUpCnt;
    }

    public void setStrUpCnt(String str) {
        this.strUpCnt = str;
    }

    public int getIAmUped() {
        return this.iAmUped;
    }

    public void setIAmUped(int i) {
        this.iAmUped = i;
    }

    public int getSubCnt() {
        return this.subCnt;
    }

    public void setSubCnt(int i) {
        this.subCnt = i;
    }

    public List<ReplysBean> getReplys() {
        return this.replys;
    }

    public void setReplys(List<ReplysBean> list) {
        this.replys = list;
    }

    public int getSecondUserId() {
        return this.secondUserId;
    }

    public void setSecondUserId(int i) {
        this.secondUserId = i;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public int getIsExpired() {
        return this.isExpired;
    }

    public void setIsExpired(int i) {
        this.isExpired = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public void setIsZhubo(int i) {
        this.isZhubo = i;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    /* loaded from: classes4.dex */
    public static class ReplysBean {
        private int firstId;
        private boolean hasAuthor;
        private int iAmUped;
        private String icon;

        /* renamed from: id */
        private int f29496id;
        private int isExpired;
        private int isMcn;
        private int isOfficial;
        private int isUper;
        private int isWanghong;
        private int isZhenren;
        private int isZhubo;
        private int movId;
        private String msg;
        private String nickName;
        private int secondId;
        private String secondNickName;
        private int sex;
        private String strTime;
        private String strUpCnt;
        private int upCnt;
        private long userId;
        private int vipLogo;

        public int getIsOfficial() {
            return this.isOfficial;
        }

        public boolean isHasAuthor() {
            return this.hasAuthor;
        }

        public int getVipLogo() {
            return this.vipLogo;
        }

        public void setVipLogo(int i) {
            this.vipLogo = i;
        }

        public int getId() {
            return this.f29496id;
        }

        public void setId(int i) {
            this.f29496id = i;
        }

        public int getMovId() {
            return this.movId;
        }

        public void setMovId(int i) {
            this.movId = i;
        }

        public int getFirstId() {
            return this.firstId;
        }

        public void setFirstId(int i) {
            this.firstId = i;
        }

        public int getSecondId() {
            return this.secondId;
        }

        public void setSecondId(int i) {
            this.secondId = i;
        }

        public String getSecondNickName() {
            return this.secondNickName;
        }

        public void setSecondNickName(String str) {
            this.secondNickName = str;
        }

        public long getUserId() {
            return this.userId;
        }

        public void setUserId(long j) {
            this.userId = j;
        }

        public String getIcon() {
            return this.icon;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public String getNickName() {
            return this.nickName;
        }

        public void setNickName(String str) {
            this.nickName = str;
        }

        public int getSex() {
            return this.sex;
        }

        public void setSex(int i) {
            this.sex = i;
        }

        public String getStrTime() {
            return this.strTime;
        }

        public void setStrTime(String str) {
            this.strTime = str;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public int getUpCnt() {
            return this.upCnt;
        }

        public void setUpCnt(int i) {
            this.upCnt = i;
        }

        public String getStrUpCnt() {
            return this.strUpCnt;
        }

        public void setStrUpCnt(String str) {
            this.strUpCnt = str;
        }

        public int getIAmUped() {
            return this.iAmUped;
        }

        public void setIAmUped(int i) {
            this.iAmUped = i;
        }

        public int getIsExpired() {
            return this.isExpired;
        }

        public void setIsExpired(int i) {
            this.isExpired = i;
        }

        public int getIsUper() {
            return this.isUper;
        }

        public void setIsUper(int i) {
            this.isUper = i;
        }

        public int getIsWanghong() {
            return this.isWanghong;
        }

        public void setIsWanghong(int i) {
            this.isWanghong = i;
        }

        public int getIsMcn() {
            return this.isMcn;
        }

        public void setIsMcn(int i) {
            this.isMcn = i;
        }

        public int getIsZhenren() {
            return this.isZhenren;
        }

        public void setIsZhenren(int i) {
            this.isZhenren = i;
        }

        public void setHasAuthor(boolean z) {
            this.hasAuthor = z;
        }

        public int getIsZhubo() {
            return this.isZhubo;
        }

        public void setIsZhubo(int i) {
            this.isZhubo = i;
        }

        public void setIsOfficial(int i) {
            this.isOfficial = i;
        }
    }
}
