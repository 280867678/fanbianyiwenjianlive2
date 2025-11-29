package com.seven.movie.commondata.entity.rep;

import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;

/* loaded from: classes10.dex */
public class PosterInfo {
    public static final int COVER_TYPE_AVATAR = 4;
    public static final int COVER_TYPE_HORIZONTAL = 2;
    public static final int COVER_TYPE_ONLY_LARGE = 3;
    public static final int COVER_TYPE_VERTICAL = 1;
    public static final int HLW_AV = 1;
    public static final int HLW_CARTOON = 4;
    public static final int HLW_SVIDEO = 2;
    public static final int HLW_THIRD_LEVEL = 3;
    public static final int LONG_VIDEO_VIP = 2;
    public static final int PM_CARTOON = 23;
    public static final int PM_MOVIE = 21;
    public static final int PM_SVIDEO = 25;
    public static final int PM_TV = 22;
    public static final int PM_VARIETY = 24;
    private String alias;
    private int coverType;
    private String cup;
    private double doubanScore;
    private int duration;
    private int episodeState;
    private int episodeTotalCount;
    private int episodeUploadCount;
    private int favoritesCount;
    private String flowAdKey;
    private String focus;
    private String focusH;
    private Byte hasGif;

    /* renamed from: id */
    private int f1821id;
    private int isFree;
    private boolean isLike;
    private String lastPeriod;
    private String lastPlay;
    private int lastPosition;
    private int likeNum;
    private int moduleType;
    private String name;
    private int noLikeNum;
    private int orderNum;
    private int playNum;
    private int[] positions;
    private PosterGroupInfo posterGroupInfo;
    private String previewGif;
    private int rotate;
    private String title;
    private String topOneType;
    private int type;
    private String upAddr;
    private String upId;
    private String upName;
    private int upTime;
    private String upTimeStr;
    private String vodId;
    private VodImgRsBean vodImgRs;
    private int vodNum;
    private String yearBirth;

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public String getAlias() {
        return this.alias;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public String getLastPlay() {
        return this.lastPlay;
    }

    public void setLastPlay(String str) {
        this.lastPlay = str;
    }

    public int getLastPosition() {
        return this.lastPosition;
    }

    public void setLastPosition(int i) {
        this.lastPosition = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getUpAddr() {
        return this.upAddr;
    }

    public void setUpAddr(String str) {
        this.upAddr = str;
    }

    public String getUpId() {
        return this.upId;
    }

    public void setUpId(String str) {
        this.upId = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public String getUpTimeStr() {
        return this.upTimeStr;
    }

    public void setUpTimeStr(String str) {
        this.upTimeStr = str;
    }

    public String getVodId() {
        return this.vodId;
    }

    public void setVodId(String str) {
        this.vodId = str;
    }

    public Byte getHasGif() {
        return this.hasGif;
    }

    public boolean hasGif() {
        Byte b = this.hasGif;
        return b != null && b.byteValue() == 1;
    }

    public void setHasGif(Byte b) {
        this.hasGif = b;
    }

    public String getGoods() {
        if (this.favoritesCount <= 9999) {
            return this.favoritesCount + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = this.favoritesCount;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    public int getLikeNum() {
        return this.likeNum;
    }

    public void setLikeNum(int i) {
        this.likeNum = i;
    }

    public int getNoLikeNum() {
        return this.noLikeNum;
    }

    public void setNoLikeNum(int i) {
        this.noLikeNum = i;
    }

    public String getTopOneType() {
        return this.topOneType;
    }

    public void setTopOneType(String str) {
        this.topOneType = str;
    }

    public String getFocus() {
        return this.focus;
    }

    public void setFocus(String str) {
        this.focus = str;
    }

    public String getFocusH() {
        return this.focusH;
    }

    public void setFocusH(String str) {
        this.focusH = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public double getDoubanScore() {
        return this.doubanScore;
    }

    public void setDoubanScore(double d) {
        this.doubanScore = d;
    }

    public int getEpisodeState() {
        return this.episodeState;
    }

    public void setEpisodeState(int i) {
        this.episodeState = i;
    }

    public int getEpisodeTotalCount() {
        return this.episodeTotalCount;
    }

    public void setEpisodeTotalCount(int i) {
        this.episodeTotalCount = i;
    }

    public int getEpisodeUploadCount() {
        return this.episodeUploadCount;
    }

    public void setEpisodeUploadCount(int i) {
        this.episodeUploadCount = i;
    }

    public String getLastPeriod() {
        return this.lastPeriod;
    }

    public void setLastPeriod(String str) {
        this.lastPeriod = str;
    }

    public int getId() {
        return this.f1821id;
    }

    public void setId(int i) {
        this.f1821id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getUpTime() {
        return this.upTime;
    }

    public void setUpTime(int i) {
        this.upTime = i;
    }

    public int getCoverType() {
        return this.coverType;
    }

    public void setCoverType(int i) {
        this.coverType = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public String getPreviewGif() {
        return this.previewGif;
    }

    public void setPreviewGif(String str) {
        this.previewGif = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int isIsFree() {
        return this.isFree;
    }

    public boolean isFree() {
        return this.isFree == 2;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public String getFlowAdKey() {
        return this.flowAdKey;
    }

    public void setFlowAdKey(String str) {
        this.flowAdKey = str;
    }

    public String getCup() {
        return this.cup;
    }

    public void setCup(String str) {
        this.cup = str;
    }

    public boolean isLike() {
        return this.isLike;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public String getYearBirth() {
        return this.yearBirth;
    }

    public void setYearBirth(String str) {
        this.yearBirth = str;
    }

    public int getVodNum() {
        return this.vodNum;
    }

    public void setVodNum(int i) {
        this.vodNum = i;
    }

    public boolean isPaoMain() {
        int i = this.type;
        return i == 21 || i == 22 || i == 23 || i == 24 || i == 25;
    }

    public boolean isDBScore() {
        return this.type == 21;
    }

    public String getFilmTimeOrDoubanScoreOrTvNum() {
        if (!isPaoMain()) {
            return TimeUtils.stringForTime(this.duration * 1000);
        }
        int i = this.type;
        if (i == 21) {
            return MoneyUtils.getScore(this.doubanScore);
        }
        if (CommonUtils.isEpisode(i)) {
            return CommonUtils.getEpisodeTitle(this.type, this.episodeState, this.episodeUploadCount, this.lastPeriod);
        }
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public String getSubTitle() {
        String str;
        if (this.coverType == 1) {
            str = StringUtils.emptyString(this.focus);
        } else {
            str = StringUtils.emptyString(this.focusH);
        }
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        int i = this.playNum;
        if (i <= 9999) {
            return this.playNum + "次播放";
        }
        double d = i;
        Double.isNaN(d);
        return String.format("%.2f万次播放", Double.valueOf(d / 10000.0d));
    }

    public String getSubTitle(boolean z) {
        String str;
        if (this.coverType == 1) {
            str = StringUtils.emptyString(this.focus);
        } else {
            str = StringUtils.emptyString(this.focusH);
        }
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        if (!z) {
            return StringUtils.emptyString(this.topOneType);
        }
        int i = this.playNum;
        if (i <= 9999) {
            return this.playNum + "次播放";
        }
        double d = i;
        Double.isNaN(d);
        return String.format("%.2f万次播放", Double.valueOf(d / 10000.0d));
    }

    public String getStringPlayNum() {
        if (this.playNum <= 9999) {
            return this.playNum + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = this.playNum;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    /* loaded from: classes10.dex */
    public static class VodImgRsBean {
        private String cycleLarge;
        private String horizontalLarge;
        private String horizontalPath;
        private String verticalLarge;
        private String verticallyPath;

        public String getHorizontalPath() {
            return this.horizontalPath;
        }

        public void setHorizontalPath(String str) {
            this.horizontalPath = str;
        }

        public String getVerticallyPath() {
            return this.verticallyPath;
        }

        public void setVerticallyPath(String str) {
            this.verticallyPath = str;
        }

        public String getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(String str) {
            this.verticalLarge = str;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        public String getCycleLarge() {
            return this.cycleLarge;
        }

        public void setCycleLarge(String str) {
            this.cycleLarge = str;
        }
    }

    public String getPosterUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        int i = this.coverType;
        if (i == 1) {
            return vodImgRsBean.getVerticalLarge();
        }
        if (i == 2) {
            return vodImgRsBean.getHorizontalLarge();
        }
        if (i == 3) {
            return vodImgRsBean.getHorizontalLarge();
        }
        if (i != 4) {
            return vodImgRsBean.getHorizontalLarge();
        }
        return vodImgRsBean.getCycleLarge();
    }

    public String getLobelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        if (this.coverType != 1) {
            return vodImgRsBean.getHorizontalPath();
        }
        return vodImgRsBean.getVerticallyPath();
    }

    public PosterGroupInfo getPosterGroupInfo() {
        return this.posterGroupInfo;
    }

    public void setPosterGroupInfo(PosterGroupInfo posterGroupInfo) {
        this.posterGroupInfo = posterGroupInfo;
    }

    public int[] getPositions() {
        return this.positions;
    }

    public void setPositions(int[] iArr) {
        this.positions = iArr;
    }

    public String toString() {
        return "PosterInfo{title='" + this.title + "'}";
    }
}
