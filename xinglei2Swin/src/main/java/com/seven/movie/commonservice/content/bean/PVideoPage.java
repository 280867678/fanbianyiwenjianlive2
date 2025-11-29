package com.seven.movie.commonservice.content.bean;

import android.text.TextUtils;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.CodeState;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;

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
    private int id;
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

    public static class BootadsResultBean {
        private int id;
        private String linkUrl;
        private int targetType;
        private String thumbnailUrl;
        private String title;
        private int type;

        public int getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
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

    public static class FemaleListBean {
        private String headImg;
        private int id;
        private String name;

        public String getHeadImg() {
            return this.headImg;
        }

        public void setHeadImg(String str) {
            this.headImg = str;
        }

        public int getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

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
        return MoneyUtils.getRealMoneyCent((long) this.price);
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
        if (isVodIssuerOrUpName()) {
            UpInfop upInfop = this.upIdInfo;
            if (upInfop != null && !TextUtils.isEmpty(upInfop.getUpName())) {
                return this.upIdInfo.getUpName();
            }
            if (!TextUtils.isEmpty(this.vodIssuer) && !TextUtils.isEmpty(this.vodNumber)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.vodIssuer);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                stringBuilder.append(this.vodNumber);
                return stringBuilder.toString();
            } else if (!TextUtils.isEmpty(this.vodIssuer)) {
                return this.vodIssuer;
            } else {
                if (!TextUtils.isEmpty(this.vodNumber)) {
                    return this.vodNumber;
                }
            }
        }
        return "";
    }

    public boolean isVodIssuerOrUpName() {
        if (TextUtils.isEmpty(this.vodIssuer)) {
            UpInfop upInfop = this.upIdInfo;
            if (upInfop == null || (upInfop != null && TextUtils.isEmpty(upInfop.getUpName()))) {
                return false;
            }
        }
        return true;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public String getGoods() {
        if (this.favoritesCount <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.favoritesCount);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) this.favoritesCount;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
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

    public PVideoPage(int i) {
        this.id = i;
    }

    public boolean hasChineseSubtitle() {
        return this.chineseSubtitle == 1;
    }

    public boolean isMoSaic() {
        return this.isMosaic == 2;
    }

    public String getFemaleNames() {
        String str = "";
        if (ArrayUtils.isEmpty(this.femaleList)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int size = this.femaleList.size();
        for (int i = 0; i < size; i++) {
            Object name = ((FemaleListBean) this.femaleList.get(i)).getName();
            if (StringUtils.isEmpty(name)) {
                stringBuffer.append(str);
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
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object horizontalLarge = vodImgRsBean.getHorizontalLarge();
        return StringUtils.isEmpty(horizontalLarge) ? str : horizontalLarge;
    }

    public String getVerticalLargeUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object verticalLarge = vodImgRsBean.getVerticalLarge();
        return StringUtils.isEmpty(verticalLarge) ? str : verticalLarge;
    }

    public String getHorizontalLabelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object horizontalPath = vodImgRsBean.getHorizontalPath();
        return StringUtils.isEmpty(horizontalPath) ? str : horizontalPath;
    }

    public String getVerticalLabelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        String str = "";
        if (vodImgRsBean == null) {
            return str;
        }
        Object verticallyPath = vodImgRsBean.getVerticallyPath();
        return StringUtils.isEmpty(verticallyPath) ? str : verticallyPath;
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
        int i = this.lastPosition;
        if (i <= 0) {
            return 1;
        }
        int i2 = this.duration;
        if (i2 <= 0) {
            return 1;
        }
        i = (i * 100) / i2;
        if (i < 1) {
            i = 1;
        }
        return i > 100 ? 100 : i;
    }

    public String getWatchText() {
        if (getWatchSize() >= 99) {
            return "已看完";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getWatchSize());
        stringBuilder.append("%");
        return stringBuilder.toString();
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
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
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
        if (!(this.type.intValue() == 21 || this.type.intValue() == 22 || this.type.intValue() == 23 || this.type.intValue() == 24)) {
            if (this.type.intValue() != 25) {
                return false;
            }
        }
        return true;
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
        if (!(this.type.intValue() == 22 || this.type.intValue() == 24)) {
            if (this.type.intValue() != 23) {
                return TimeUtils.stringForTime(this.duration * 1000);
            }
        }
        return getEpisodeTitle(this.type.intValue(), this.episodeState, this.episodeUploadCount, this.lastPeriod);
    }

    public String getEpisodeSubTitle() {
        if (!(this.type.intValue() == 22 || this.type.intValue() == 24)) {
            if (this.type.intValue() != 23) {
                return "";
            }
        }
        return getEpisodeTitle(this.type.intValue(), this.episodeState, this.episodeUploadCount, this.lastPeriod);
    }

    public String getEpisodeTitle(int i, int i2, int i3, String str) {
        StringBuilder stringBuilder;
        String str2;
        if (i2 == 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(i3);
            str2 = "集全";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("更新至");
            stringBuilder.append(i3);
            str2 = "集";
        }
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        if (i != 24) {
            return stringBuilder2;
        }
        if (StringUtils.isNotEmpty(str) == 0) {
            return "";
        }
        if (i2 == 1) {
            i = new StringBuilder();
            i.append(i3);
            i2 = "期全";
        } else {
            i = new StringBuilder();
            i.append(getLastFourText(str));
            i2 = "期";
        }
        i.append(i2);
        return i.toString();
    }

    public String getLastFourText(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getMonth(str));
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(getDay(str));
        return stringBuilder.toString();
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
        if (i == 1) {
            i = StringUtils.emptyString(this.focusH);
        } else {
            i = StringUtils.emptyString(this.focus);
        }
        if (!StringUtils.isEmpty(i)) {
            return i;
        }
        i = this.playNum;
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            i = new StringBuilder();
            i.append(this.playNum);
            i.append("次播放");
            return i.toString();
        }
        Object[] objArr = new Object[1];
        double d = (double) ((float) i);
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 10000.0d);
        return String.format("%.2f万次播放", objArr);
    }

    public String getChinesePlayNum() {
        int i = this.playNum;
        if (i == 0) {
            i = this.totalPlayNum;
        }
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("次播放");
            return stringBuilder.toString();
        }
        Object[] objArr = new Object[1];
        double d = (double) ((float) i);
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 10000.0d);
        return String.format("%.2f万次播放", objArr);
    }

    public String getStringPlayNum() {
        if (this.playNum <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.playNum);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) this.playNum;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public String getStringLikeNum() {
        int i = this.likeNum;
        if (i == 0) {
            i = this.favoritesCount;
        }
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        Object[] objArr = new Object[1];
        double d = (double) ((float) i);
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 10000.0d);
        return String.format("%.2fw", objArr);
    }

    public String getSubTitle(int i, boolean z) {
        if (i == 1) {
            i = StringUtils.emptyString(this.focusH);
        } else {
            i = StringUtils.emptyString(this.focus);
        }
        if (!StringUtils.isEmpty(i)) {
            return i;
        }
        if (!z) {
            return StringUtils.emptyString(this.topOneType);
        }
        boolean z2 = this.playNum;
        if (z2 <= true) {
            i = new StringBuilder();
            i.append(this.playNum);
            i.append("次播放");
            return i.toString();
        }
        z = new Object[1];
        double d = (double) ((float) z2);
        Double.isNaN(d);
        z[0] = Double.valueOf(d / 10000.0d);
        return String.format("%.2f万次播放", z);
    }

    public String getTag() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.type);
        stringBuffer.append(this.id);
        return stringBuffer.toString();
    }
}
