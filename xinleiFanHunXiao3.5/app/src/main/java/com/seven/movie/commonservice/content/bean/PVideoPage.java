package com.seven.movie.commonservice.content.bean;

import android.text.TextUtils;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;

/* loaded from: classes10.dex */
public class PVideoPage {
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
    public static final int VIDEO_TYPE_AD = 1;
    public static final int VIDEO_TYPE_FILM = 2;
    public static final int VOD_IMG_HORIZONTAL = 1;
    public static final int VOD_IMG_HORIZONTAL_BIG = 3;
    public static final int VOD_IMG_VERTICAL = 2;
    private String alias;
    private PBootADs bootadsResult;
    private int buyIncomeTotal;
    private int buyPeopleTotal;
    private int canDownload;
    private int chineseSubtitle;
    private boolean createFlag;
    private double doubanScore;
    private int duration;
    private int episodeId;
    private List<VideoListBean> episodeList;
    private int episodeState;
    private List<VideoPageListBean> episodeTabList;
    private int episodeTotalCount;
    private int episodeUploadCount;
    private int favoritesCount;
    private List<FemaleListBean> femaleList;
    private String focus;
    private String focusH;
    private boolean gifPlaying;
    private boolean hasBuy;

    /* renamed from: id */
    private int f1930id;
    private int isFree;
    private boolean isLike;
    private int isMosaic;
    private boolean isSelect;
    private String issuerTime;
    private String lastPeriod;
    private String lastPlay;
    private int lastPosition;
    private int likeNum;
    private String name;
    private int noLikeNum;
    private int playNum;
    private String previewGif;
    private int price;
    private int rotate;
    private int showState;
    private int showType;
    private String topOneType;
    private int totalPlayNum;
    private Integer type;
    private List<TypeBean> typeList;
    private List<String> typeNameList;
    private String upAddr;
    private int upId;
    private UpInfop upIdInfo;
    private String upName;
    private int upTimeStr;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private int vodIssuerId;
    private String vodNumber;
    private String vodTags;

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public void setTypeNameList(List<String> list) {
        this.typeNameList = list;
    }

    public int getVodIssuerId() {
        return this.vodIssuerId;
    }

    public void setVodIssuerId(int i) {
        this.vodIssuerId = i;
    }

    public int getShowState() {
        return this.showState;
    }

    public void setShowState(int i) {
        this.showState = i;
    }

    public String getVodTags() {
        return this.vodTags;
    }

    public void setVodTags(String str) {
        this.vodTags = str;
    }

    public boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(boolean z) {
        this.hasBuy = z;
    }

    public int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public UpInfop getUpIdInfo() {
        return this.upIdInfo;
    }

    public void setUpIdInfo(UpInfop upInfop) {
        this.upIdInfo = upInfop;
    }

    public int getPrice() {
        return this.price;
    }

    public String getRealPrice() {
        return MoneyUtils.getRealMoneyCent(this.price);
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getBuyIncomeTotal() {
        return this.buyIncomeTotal;
    }

    public void setBuyIncomeTotal(int i) {
        this.buyIncomeTotal = i;
    }

    public int getBuyPeopleTotal() {
        return this.buyPeopleTotal;
    }

    public void setBuyPeopleTotal(int i) {
        this.buyPeopleTotal = i;
    }

    public int isCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public String getVodIssuerOrUpName() {
        if (!isVodIssuerOrUpName()) {
            return "";
        }
        UpInfop upInfop = this.upIdInfo;
        if (upInfop != null && !TextUtils.isEmpty(upInfop.getUpName())) {
            return this.upIdInfo.getUpName();
        }
        if (!TextUtils.isEmpty(this.vodIssuer) && !TextUtils.isEmpty(this.vodNumber)) {
            return this.vodIssuer + ConstantUtils.PLACEHOLDER_STR_TWO + this.vodNumber;
        } else if (!TextUtils.isEmpty(this.vodIssuer)) {
            return this.vodIssuer;
        } else {
            return !TextUtils.isEmpty(this.vodNumber) ? this.vodNumber : "";
        }
    }

    public boolean isVodIssuerOrUpName() {
        if (!TextUtils.isEmpty(this.vodIssuer)) {
            return true;
        }
        UpInfop upInfop = this.upIdInfo;
        if (upInfop != null) {
            return upInfop == null || !TextUtils.isEmpty(upInfop.getUpName());
        }
        return false;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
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

    public boolean isShowPrice() {
        return this.isFree == 2 && this.price > 0;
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

    public String getAlias() {
        return this.alias;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public List<VideoListBean> getEpisodeList() {
        return this.episodeList;
    }

    public void setEpisodeList(List<VideoListBean> list) {
        this.episodeList = list;
    }

    public List<TypeBean> getTypeList() {
        return this.typeList;
    }

    public List<VideoPageListBean> getEpisodeTabList() {
        return this.episodeTabList;
    }

    public void setEpisodeTabList(List<VideoPageListBean> list) {
        this.episodeTabList = list;
    }

    public void setTypeList(List<TypeBean> list) {
        this.typeList = list;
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

    public PVideoPage() {
    }

    public PVideoPage(int i) {
        this.f1930id = i;
    }

    public boolean hasChineseSubtitle() {
        return this.chineseSubtitle == 1;
    }

    public boolean isMoSaic() {
        return this.isMosaic == 2;
    }

    public String getFemaleNames() {
        if (ArrayUtils.isEmpty(this.femaleList)) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int size = this.femaleList.size();
        for (int i = 0; i < size; i++) {
            String name = this.femaleList.get(i).getName();
            if (StringUtils.isEmpty(name)) {
                stringBuffer.append("");
            } else {
                stringBuffer.append(name);
            }
            if (i < size - 1) {
                stringBuffer.append("、");
            }
        }
        return stringBuffer.toString();
    }

    public String getHorizontalLargeUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        String horizontalLarge = vodImgRsBean.getHorizontalLarge();
        return StringUtils.isEmpty(horizontalLarge) ? "" : horizontalLarge;
    }

    public String getVerticalLargeUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        String verticalLarge = vodImgRsBean.getVerticalLarge();
        return StringUtils.isEmpty(verticalLarge) ? "" : verticalLarge;
    }

    public String getHorizontalLabelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        String horizontalPath = vodImgRsBean.getHorizontalPath();
        return StringUtils.isEmpty(horizontalPath) ? "" : horizontalPath;
    }

    public String getVerticalLabelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        if (vodImgRsBean == null) {
            return "";
        }
        String verticallyPath = vodImgRsBean.getVerticallyPath();
        return StringUtils.isEmpty(verticallyPath) ? "" : verticallyPath;
    }

    public String getImgUrl(int i) {
        if (i == 1) {
            return getHorizontalLargeUrl();
        }
        return getVerticalLargeUrl();
    }

    public String getLabelImgUrl(int i) {
        if (i == 1) {
            return getHorizontalLabelUrl();
        }
        return getVerticalLabelUrl();
    }

    public int getWatchSize() {
        int i;
        int i2 = this.lastPosition;
        if (i2 <= 0 || (i = this.duration) <= 0) {
            return 1;
        }
        int i3 = (i2 * 100) / i;
        if (i3 < 1) {
            i3 = 1;
        }
        if (i3 > 100) {
            return 100;
        }
        return i3;
    }

    public String getWatchText() {
        if (getWatchSize() >= 99) {
            return "已看完";
        }
        return getWatchSize() + "%";
    }

    public PBootADs getBootadsResult() {
        return this.bootadsResult;
    }

    public void setBootadsResult(PBootADs pBootADs) {
        this.bootadsResult = pBootADs;
    }

    public int getChineseSubtitle() {
        return this.chineseSubtitle;
    }

    public void setChineseSubtitle(int i) {
        this.chineseSubtitle = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getId() {
        return this.f1930id;
    }

    public void setId(int i) {
        this.f1930id = i;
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

    public boolean isIsLike() {
        return this.isLike;
    }

    public void setIsLike(boolean z) {
        this.isLike = z;
    }

    public int getIsMosaic() {
        return this.isMosaic;
    }

    public void setIsMosaic(int i) {
        this.isMosaic = i;
    }

    public String getIssuerTime() {
        return this.issuerTime;
    }

    public void setIssuerTime(String str) {
        this.issuerTime = str;
    }

    public String getName() {
        return StringUtils.emptyString(this.name);
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public Integer getType() {
        Integer num = this.type;
        return Integer.valueOf(num == null ? 0 : num.intValue());
    }

    public void setType(Integer num) {
        this.type = num;
    }

    public int getUpTimeStr() {
        return this.upTimeStr;
    }

    public void setUpTimeStr(int i) {
        this.upTimeStr = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public List<FemaleListBean> getFemaleList() {
        return this.femaleList;
    }

    public void setFemaleList(List<FemaleListBean> list) {
        this.femaleList = list;
    }

    public String getPreviewGif() {
        return this.previewGif;
    }

    public void setPreviewGif(String str) {
        this.previewGif = str;
    }

    public boolean isGifPlaying() {
        return this.gifPlaying;
    }

    public void setGifPlaying(boolean z) {
        this.gifPlaying = z;
    }

    public int getEpisodeId() {
        return this.episodeId;
    }

    public void setEpisodeId(int i) {
        this.episodeId = i;
    }

    public String getLastPeriod() {
        return this.lastPeriod;
    }

    public void setLastPeriod(String str) {
        this.lastPeriod = str;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public String getUpAddr() {
        return this.upAddr;
    }

    public void setUpAddr(String str) {
        this.upAddr = str;
    }

    public int getUpId() {
        return this.upId;
    }

    public void setUpId(int i) {
        this.upId = i;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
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

    public boolean isPaoMain() {
        return this.type.intValue() == 21 || this.type.intValue() == 22 || this.type.intValue() == 23 || this.type.intValue() == 24 || this.type.intValue() == 25;
    }

    public boolean isDBScore() {
        return this.type.intValue() == 21;
    }

    public String getFilmTime() {
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public String getFilmTimeOrDoubanScoreOrTvNum() {
        if (!isPaoMain()) {
            return TimeUtils.stringForTime(this.duration * 1000);
        }
        if (this.type.intValue() == 21) {
            return MoneyUtils.getScore(this.doubanScore);
        }
        if (this.type.intValue() == 22 || this.type.intValue() == 24 || this.type.intValue() == 23) {
            return getEpisodeTitle(this.type.intValue(), this.episodeState, this.episodeUploadCount, this.lastPeriod);
        }
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public String getEpisodeSubTitle() {
        return (this.type.intValue() == 22 || this.type.intValue() == 24 || this.type.intValue() == 23) ? getEpisodeTitle(this.type.intValue(), this.episodeState, this.episodeUploadCount, this.lastPeriod) : "";
    }

    public String getEpisodeTitle(int i, int i2, int i3, String str) {
        String str2;
        StringBuilder sb;
        String str3;
        StringBuilder sb2;
        if (i2 == 1) {
            sb = new StringBuilder();
            sb.append(i3);
            str2 = "集全";
        } else {
            sb = new StringBuilder();
            sb.append("更新至");
            sb.append(i3);
            str2 = "集";
        }
        sb.append(str2);
        String sb3 = sb.toString();
        if (i != 24) {
            return sb3;
        }
        if (!StringUtils.isNotEmpty(str)) {
            return "";
        }
        if (i2 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i3);
            str3 = "期全";
        } else {
            sb2 = new StringBuilder();
            sb2.append(getLastFourText(str));
            str3 = "期";
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public String getLastFourText(String str) {
        return getMonth(str) + HelpFormatter.DEFAULT_OPT_PREFIX + getDay(str);
    }

    public String getYear(String str) {
        if (str.length() >= 4) {
            return str.substring(0, 4);
        }
        return StringUtils.emptyString(str);
    }

    public String getMonth(String str) {
        if (str.length() >= 6) {
            return str.substring(4, 6);
        }
        return StringUtils.emptyString(str);
    }

    public String getDay(String str) {
        if (str.length() >= 8) {
            return str.substring(6, 8);
        }
        return StringUtils.emptyString(str);
    }

    public String getSubTitle(int i) {
        String str;
        if (i == 1) {
            str = StringUtils.emptyString(this.focusH);
        } else {
            str = StringUtils.emptyString(this.focus);
        }
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        int i2 = this.playNum;
        if (i2 <= 9999) {
            return this.playNum + "次播放";
        }
        double d = i2;
        Double.isNaN(d);
        return String.format("%.2f万次播放", Double.valueOf(d / 10000.0d));
    }

    public String getChinesePlayNum() {
        int i = this.playNum;
        if (i == 0) {
            i = this.totalPlayNum;
        }
        if (i <= 9999) {
            return i + "次播放";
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

    public String getStringLikeNum() {
        int i = this.likeNum;
        if (i == 0) {
            i = this.favoritesCount;
        }
        if (i <= 9999) {
            return i + "";
        }
        double d = i;
        Double.isNaN(d);
        return String.format("%.2fw", Double.valueOf(d / 10000.0d));
    }

    public String getSubTitle(int i, boolean z) {
        String str;
        if (i == 1) {
            str = StringUtils.emptyString(this.focusH);
        } else {
            str = StringUtils.emptyString(this.focus);
        }
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        if (!z) {
            return StringUtils.emptyString(this.topOneType);
        }
        int i2 = this.playNum;
        if (i2 <= 9999) {
            return this.playNum + "次播放";
        }
        double d = i2;
        Double.isNaN(d);
        return String.format("%.2f万次播放", Double.valueOf(d / 10000.0d));
    }

    /* loaded from: classes10.dex */
    public static class BootadsResultBean {

        /* renamed from: id */
        private int f1931id;
        private String linkUrl;
        private int targetType;
        private String thumbnailUrl;
        private String title;
        private int type;

        public int getId() {
            return this.f1931id;
        }

        public void setId(int i) {
            this.f1931id = i;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public int getTargetType() {
            return this.targetType;
        }

        public void setTargetType(int i) {
            this.targetType = i;
        }

        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public void setThumbnailUrl(String str) {
            this.thumbnailUrl = str;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    /* loaded from: classes10.dex */
    public static class FemaleListBean {
        private String headImg;

        /* renamed from: id */
        private int f1932id;
        private String name;

        public String getHeadImg() {
            return this.headImg;
        }

        public void setHeadImg(String str) {
            this.headImg = str;
        }

        public int getId() {
            return this.f1932id;
        }

        public void setId(int i) {
            this.f1932id = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public String getTag() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.type);
        stringBuffer.append(this.f1930id);
        return stringBuffer.toString();
    }
}
