package com.one.cucumber.entity;

import android.text.TextUtils;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.SplitFileInfo;
import com.one.cucumber.entity.main.LocalBean;
import com.one.cucumber.utils.C10722v;
import com.zhihu.matisse.MimeType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class UploadInfo implements Serializable {
    private ChargeBean charge;
    private Classify cls;
    private String content;
    private String coverHorizontal;
    private String coverVertical;
    private String filePath;
    private String hash;
    private MyVideoBean linkVideoId;
    private LocalBean local;
    private MimeType mimeType;
    private List<PartTagBean> partETags;
    private String pathKey;
    private ArrayList<String> picList;
    private SplitFileInfo splitFileInfo;
    private String suffix;
    private TopicBean talkBean;
    private String uploadId;
    private int uploadType;
    private String title = "";
    private String info = "";
    private String code = "";
    private String actor = "";
    private ArrayList<LabelSearch.SubclassBean> tagIds = new ArrayList<>();
    private int status = -1;
    private int time = -1;

    public float getCurrentProgress() {
        SplitFileInfo splitFileInfo = this.splitFileInfo;
        if (splitFileInfo == null) {
            return 0.0f;
        }
        ArrayList<SplitFileInfo.Block> blockPathList = splitFileInfo.getBlockPathList();
        int i = 0;
        if (this.status == 1) {
            long j = 0;
            while (i < blockPathList.size()) {
                long current = blockPathList.get(i).getCurrent();
                if (current >= 0) {
                    j += current;
                }
                i++;
            }
            float oriFileSize = (((float) j) * 100.0f) / ((float) this.splitFileInfo.getOriFileSize());
            if (oriFileSize >= 100.0f) {
                return 100.0f;
            }
            return oriFileSize;
        }
        int i2 = 0;
        while (i < blockPathList.size()) {
            if (!TextUtils.isEmpty(blockPathList.get(i).getUploadPath())) {
                i2++;
            }
            i++;
        }
        return (i2 * 100.0f) / this.splitFileInfo.getBlockCount();
    }

    public ArrayList<String> getPicList() {
        if (this.picList == null) {
            this.picList = new ArrayList<>();
        }
        return this.picList;
    }

    public MyVideoBean getLinkVideo() {
        return this.linkVideoId;
    }

    public void setLinkVideo(MyVideoBean myVideoBean) {
        this.linkVideoId = myVideoBean;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public TopicBean getTalkBean() {
        return this.talkBean;
    }

    public void setTalkBean(TopicBean topicBean) {
        this.talkBean = topicBean;
    }

    public void setPicList(ArrayList<String> arrayList) {
        this.picList = arrayList;
    }

    public int getUploadType() {
        return this.uploadType;
    }

    public void setUploadType(int i) {
        this.uploadType = i;
    }

    public ChargeBean getCharge() {
        return this.charge;
    }

    public void setCharge(ChargeBean chargeBean) {
        this.charge = chargeBean;
    }

    public void setMimeType(MimeType mimeType) {
        this.mimeType = mimeType;
    }

    public MimeType getMimeType() {
        return this.mimeType;
    }

    public List<PartTagBean> getPartETags() {
        return this.partETags;
    }

    public void setPartETags(List<PartTagBean> list) {
        this.partETags = list;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public String getSuffix() {
        if (TextUtils.isEmpty(this.suffix)) {
            this.suffix = "";
        }
        return this.suffix;
    }

    public void setSuffix(String str) {
        this.suffix = str;
    }

    public String getPathKey() {
        return this.pathKey;
    }

    public void setPathKey(String str) {
        this.pathKey = str;
    }

    public int getTime() {
        return this.time;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public String getHash() {
        return this.hash;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public String getCoverHorizontal() {
        return this.coverHorizontal;
    }

    public void setCoverHorizontal(String str) {
        this.coverHorizontal = str;
    }

    public String getCoverVertical() {
        return this.coverVertical;
    }

    public void setCoverVertical(String str) {
        this.coverVertical = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        C10722v.m36055a("修改上传状态：" + i);
        this.status = i;
    }

    public SplitFileInfo getSplitFileInfo() {
        if (this.splitFileInfo == null) {
            this.splitFileInfo = new SplitFileInfo();
        }
        return this.splitFileInfo;
    }

    public void setSplitFileInfo(SplitFileInfo splitFileInfo) {
        this.splitFileInfo = splitFileInfo;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getInfo() {
        return this.info;
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getActor() {
        return this.actor;
    }

    public void setActor(String str) {
        this.actor = str;
    }

    public Classify getCls() {
        return this.cls;
    }

    public void setCls(Classify classify) {
        this.cls = classify;
    }

    public LocalBean getLocal() {
        return this.local;
    }

    public void setLocal(LocalBean localBean) {
        this.local = localBean;
    }

    public ArrayList<LabelSearch.SubclassBean> getTagIds() {
        if (this.tagIds == null) {
            this.tagIds = new ArrayList<>();
        }
        return this.tagIds;
    }

    public void setTagIds(ArrayList<LabelSearch.SubclassBean> arrayList) {
        this.tagIds = arrayList;
    }

    public String toString() {
        return "UploadVideoInfo{filePath='" + this.filePath + "', title='" + this.title + "', info='" + this.info + "', code='" + this.code + "', actor='" + this.actor + "', cls=" + this.cls + ", local=" + this.local + ", tagIds=" + this.tagIds + ", coverHorizontal='" + this.coverHorizontal + "', coverVertical='" + this.coverVertical + "', status=" + this.status + ", hash='" + this.hash + "', time=" + this.time + ", suffix='" + this.suffix + "', pathKey='" + this.pathKey + "', splitFileInfo=" + this.splitFileInfo + ", uploadId='" + this.uploadId + "', partETags=" + this.partETags + '}';
    }

    public String print() {
        return "\n源文件路径：" + this.filePath + "\n标题：" + this.title + "\n简介：" + this.info + "\n番号：" + this.code + "\n演员：" + this.actor + "\n分类：" + this.cls + "\n地区：" + this.local + "\n标签：" + this.tagIds + "\n后台横屏封面路径：" + this.coverHorizontal + "\n后台竖屏封面路径：" + this.coverVertical + "\n状态：" + this.status + "\nhash：" + this.hash + "\n时间：" + this.time + "\n后缀：" + this.suffix + "\nuploadId：" + this.uploadId + "\n";
    }
}
