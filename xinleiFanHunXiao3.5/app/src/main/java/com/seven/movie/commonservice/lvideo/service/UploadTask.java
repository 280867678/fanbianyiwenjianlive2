package com.seven.movie.commonservice.lvideo.service;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.p071im.bean.LogInfo;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class UploadTask {
    public static final int FROM_AVATAR = 103;
    public static final int FROM_COMMUNITY = 102;
    public static final int FROM_FEED_BACK = 104;
    public static final int FROM_LOG = 106;
    public static final int FROM_VIDEO = 101;
    public static final int FROM_WORK_ORDER = 105;
    public static final int UPLOAD_FAILE = 3;
    public static final int UPLOAD_LOADING = 2;
    public static final int UPLOAD_SUCCESS = 4;
    public static final int UPLOAD_WAIT = 1;
    private int bounty;
    private int canDownload;
    private String clientFailReason;
    private String dimension;
    private int duration;
    private int endDay;
    private String feedbackContent;
    private String filmName;
    private int[] freeTime;
    private int fromType;
    private long imagesTotalSize;
    private String imgLocalUrl;
    private String imgUrl;
    private boolean isLogPath;
    private LinkedList<String> logPaths;
    private List<String> mImages;
    private List<String> mLocalImages;
    private LinkedList<String> mLocalLogPaths;
    private String objId;
    private int playFlag;
    private int price;
    private int qaCfId;
    private int qaId;
    private int rotate;
    private int selectPic;

    /* renamed from: sn */
    private String f1949sn;
    private int status = 1;
    private List<Integer> tagIds;
    private List<String> tags;
    private String title;
    private long totalSize;
    private int transcode;
    private int type;
    private String typeList;
    private long uploadSize;
    private String videoLocalUrl;
    private String videoUrl;
    private String vodTable;
    private String vodTypeList;
    private List<String> vodTypeLongList;
    private String vodTypeNameList;

    public int getBounty() {
        return this.bounty;
    }

    public void setBounty(int i) {
        this.bounty = i;
    }

    public int getEndDay() {
        return this.endDay;
    }

    public void setEndDay(int i) {
        this.endDay = i;
    }

    public String getClientFailReason() {
        return this.clientFailReason;
    }

    public void setClientFailReason(String str) {
        this.clientFailReason = str;
    }

    public boolean isLogPath() {
        return this.isLogPath;
    }

    public void setLogPath(boolean z) {
        this.isLogPath = z;
    }

    public LinkedList<String> getLocalLogPaths() {
        if (this.mLocalLogPaths == null) {
            this.mLocalLogPaths = new LinkedList<>();
        }
        return this.mLocalLogPaths;
    }

    public void setLocalLogPaths(LinkedList<String> linkedList) {
        this.mLocalLogPaths = linkedList;
    }

    public String getFilmName() {
        return this.filmName;
    }

    public void setFilmName(String str) {
        this.filmName = str;
    }

    public LinkedList<String> getLogPaths() {
        if (this.logPaths == null) {
            this.logPaths = new LinkedList<>();
        }
        return this.logPaths;
    }

    public void setLogPaths(LinkedList<String> linkedList) {
        this.logPaths = linkedList;
    }

    public int getPlayFlag() {
        return this.playFlag;
    }

    public void setPlayFlag(int i) {
        this.playFlag = i;
    }

    public int getQaCfId() {
        return this.qaCfId;
    }

    public void setQaCfId(int i) {
        this.qaCfId = i;
    }

    public int getQaId() {
        return this.qaId;
    }

    public void setQaId(int i) {
        this.qaId = i;
    }

    public String getObjId() {
        return this.objId;
    }

    public void setObjId(String str) {
        this.objId = str;
    }

    public String getFeedbackContent() {
        return this.feedbackContent;
    }

    public void setFeedbackContent(String str) {
        this.feedbackContent = str;
    }

    public String getTypeList() {
        return this.typeList;
    }

    public void setTypeList(String str) {
        this.typeList = str;
    }

    public void setImagesSize(long j) {
        this.imagesTotalSize = j;
    }

    public List<Integer> getTagIds() {
        return this.tagIds;
    }

    public void setTagIds(List<Integer> list) {
        this.tagIds = list;
    }

    public String getSn() {
        return this.f1949sn;
    }

    public void setSn(String str) {
        this.f1949sn = str;
    }

    public List<String> getLocalImages() {
        if (this.mLocalImages == null) {
            this.mLocalImages = new ArrayList();
        }
        return this.mLocalImages;
    }

    public void setLocalImages(List<String> list) {
        this.mLocalImages = list;
        this.imagesTotalSize = getImagesSize();
    }

    public List<String> getImages() {
        if (this.mImages == null) {
            this.mImages = new ArrayList();
        }
        return this.mImages;
    }

    public void setImages(List<String> list) {
        this.mImages = list;
    }

    public List<String> getVodTypeLongList() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.vodTypeNameList)) {
            return arrayList;
        }
        arrayList.add(this.vodTypeNameList);
        arrayList.add(this.vodTypeList);
        return arrayList;
    }

    public int getFromType() {
        return this.fromType;
    }

    public void setFromType(int i) {
        this.fromType = i;
    }

    public int[] getFreeTime() {
        return this.freeTime;
    }

    public void setFreeTime(int[] iArr) {
        this.freeTime = iArr;
    }

    public void setVodTypeLongList(List<String> list) {
        this.vodTypeLongList = list;
    }

    public String getVodTypeNameList() {
        return this.vodTypeNameList;
    }

    public void setVodTypeNameList(String str) {
        this.vodTypeNameList = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public boolean isLongVideo() {
        return this.type == 1;
    }

    public String getVideoLocalUrl() {
        return this.videoLocalUrl;
    }

    public void setVideoLocalUrl(String str) {
        this.videoLocalUrl = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getImgLocalUrl() {
        return this.imgLocalUrl;
    }

    public void setImgLocalUrl(String str) {
        this.imgLocalUrl = str;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public long getRealTotalSize() {
        if (isCommunityImages()) {
            return this.imagesTotalSize;
        }
        return this.totalSize * 1024;
    }

    public void setTotalSize(long j) {
        this.totalSize = j;
    }

    public long getUploadSize() {
        return this.uploadSize;
    }

    public int getProgress() {
        return SessionManager.getDefault().getCommonIntegerCache(StringUtils.emptyString(this.videoLocalUrl));
    }

    public void setUploadSize(long j) {
        this.uploadSize = j;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getSelectPic() {
        return this.selectPic;
    }

    public void setSelectPic(int i) {
        this.selectPic = i;
    }

    public int isCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public String getDimension() {
        return this.dimension;
    }

    public void setDimension(String str) {
        this.dimension = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public int getTranscode() {
        return this.transcode;
    }

    public void setTranscode(int i) {
        this.transcode = i;
    }

    public String getVodTable() {
        return isLongVideo() ? TitleCheckBean.LONG : TitleCheckBean.SHORT;
    }

    public void setVodTable(String str) {
        this.vodTable = str;
    }

    public String getVodTypeList() {
        return this.vodTypeList;
    }

    public void setVodTypeList(String str) {
        this.vodTypeList = str;
    }

    public ArrayList<LogInfo> getLogInfo() {
        ArrayList<LogInfo> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = this.logPaths;
        if (linkedList != null && linkedList.size() > 0) {
            for (int i = 0; i < this.logPaths.size(); i++) {
                LogInfo logInfo = new LogInfo();
                logInfo.setLogPath(this.logPaths.get(i));
                logInfo.setLogName(getLogName(this.logPaths.get(i)));
                arrayList.add(logInfo);
            }
        }
        return arrayList;
    }

    public String getLogName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("/");
        return split.length > 1 ? split[split.length - 1] : "";
    }

    public String getLogNames() {
        StringBuffer stringBuffer = new StringBuffer();
        LinkedList<String> linkedList = this.logPaths;
        if (linkedList != null && linkedList.size() > 0) {
            for (int i = 0; i < this.logPaths.size(); i++) {
                stringBuffer.append(getLogName(this.logPaths.get(i)));
                if (i != this.logPaths.size() - 1) {
                    stringBuffer.append(CommonUtils.COMMA_STR);
                }
            }
        }
        return stringBuffer.toString();
    }

    public boolean isCommunityVideo() {
        return !TextUtils.isEmpty(this.videoLocalUrl);
    }

    public boolean isCommunityImages() {
        List<String> list = this.mLocalImages;
        return list != null && list.size() > 0;
    }

    public boolean isLogInfo() {
        LinkedList<String> linkedList = this.logPaths;
        return linkedList != null && linkedList.size() > 0;
    }

    public boolean isUploadVideoComplete() {
        return !TextUtils.isEmpty(this.videoUrl);
    }

    public boolean isUploadCoverImagesComplete() {
        return !TextUtils.isEmpty(this.imgUrl);
    }

    public boolean isUploadImagesComplete() {
        List<String> list = this.mLocalImages;
        return list != null && list.size() > 0 && this.mLocalImages.size() == getImages().size();
    }

    public String uploadImageUrl() {
        List<String> list = this.mLocalImages;
        return (list == null || list.size() <= 0 || getImages().size() >= this.mLocalImages.size()) ? "" : this.mLocalImages.get(getImages().size());
    }

    public float getAverageProgress() {
        List<String> list = this.mLocalImages;
        if (list == null || list.size() <= 0) {
            return 0.0f;
        }
        return 1.0f / this.mLocalImages.size();
    }

    public float getCurrentDownloadProgress() {
        List<String> list = this.mLocalImages;
        if (list == null || list.size() <= 0 || getImages().size() >= this.mLocalImages.size()) {
            return 0.0f;
        }
        return (getImages().size() / this.mLocalImages.size()) * 100.0f;
    }

    public long getImagesSize() {
        List<String> list = this.mLocalImages;
        long j = 0;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.mLocalImages.size(); i++) {
                j += getFileSize(this.mLocalImages.get(i));
            }
        }
        return j;
    }

    public boolean isUploadCompelete() {
        if (TextUtils.isEmpty(this.videoLocalUrl) || TextUtils.isEmpty(this.videoUrl) || TextUtils.isEmpty(this.imgLocalUrl) || TextUtils.isEmpty(this.imgUrl)) {
            return !TextUtils.isEmpty(this.videoLocalUrl) && !TextUtils.isEmpty(this.videoUrl) && TextUtils.isEmpty(this.imgLocalUrl);
        }
        return true;
    }

    public String getUploadCacheKey() {
        if (!TextUtils.isEmpty(this.videoLocalUrl)) {
            return this.videoLocalUrl;
        }
        List<String> list = this.mLocalImages;
        return (list == null || list.size() <= 0) ? "cache_key" : this.mLocalImages.get(0);
    }

    public long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return new FileInputStream(file).available();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }
}
