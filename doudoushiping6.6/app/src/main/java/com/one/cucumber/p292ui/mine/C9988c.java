package com.one.cucumber.p292ui.mine;

import android.support.p019v4.app.NotificationCompat;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.one.cucumber.p292ui.search.SearchItemFragment;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.C10723w;
import com.umeng.socialize.net.dplus.C16398a;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = C10723w.f36409h, onCreated = "CREATE UNIQUE INDEX index_name ON download(label,fileSavePath)")
/* renamed from: com.one.cucumber.ui.mine.c */
/* loaded from: classes3.dex */
public class C9988c {
    @Column(name = "autoRename")
    private boolean autoRename;
    @Column(name = "autoResume")
    private boolean autoResume;
    @Column(name = "checked")
    private boolean checked;
    @Column(name = WonderfulAreaDetailActivity.f35707c)
    private String cover;
    @Column(name = "coverFileSavePath")
    private String coverFileSavePath;
    @Column(name = "downId")
    private int downId;
    @Column(name = "downloadId")
    private long downloadId;
    @Column(name = "downloadLenght")
    private long downloadLenght;
    @Column(name = "encryKey")
    private String encryKey;
    @Column(name = "fileLength")
    private long fileLength;
    @Column(name = "fileName")
    private String fileName;
    @Column(name = "fileSavePath")
    private String fileSavePath;
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private long f33596id;
    @Column(name = "isDouyin")
    private boolean isDouyin;
    @Column(name = "isSquareVideo")
    private boolean isSquareVideo;
    @Column(name = SearchItemFragment.f33956c)
    private String label;
    @Column(name = "mins")
    private String mins;
    @Column(name = "payFlag")
    private int payFlag;
    @Column(name = C16398a.f51281O)
    private int position;
    @Column(name = NotificationCompat.CATEGORY_PROGRESS)
    private int progress;
    @Column(name = "resultUrl")
    private String resultUrl;
    @Column(name = "retryStatus")
    private int retryStatus;
    @Column(name = TransferTable.f7676t)
    private String speed;
    @Column(name = "url")
    private String url;
    @Column(name = "vipFlag")
    private int vipFlag;
    @Column(name = TransferTable.f7661e)
    private DownloadState state = DownloadState.STOPPED;
    @Column(name = "imgState")
    private DownloadState imgState = DownloadState.STOPPED;
    @Column(name = "percent")
    private String percent = "未观看";

    public int getPayFlag() {
        return this.payFlag;
    }

    public void setPayFlag(int i) {
        this.payFlag = i;
    }

    public boolean isDouyin() {
        return this.isDouyin;
    }

    public void setDouyin(boolean z) {
        this.isDouyin = z;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getDownId() {
        return this.downId;
    }

    public void setDownId(int i) {
        this.downId = i;
    }

    public String getPercent() {
        return this.percent;
    }

    public void setPercent(String str) {
        this.percent = str;
    }

    public String getSpeed() {
        return this.speed;
    }

    public void setSpeed(String str) {
        this.speed = str;
    }

    public String getEncryKey() {
        return this.encryKey;
    }

    public void setEncryKey(String str) {
        this.encryKey = str;
    }

    public int getRetryStatus() {
        return this.retryStatus;
    }

    public void setRetryStatus(int i) {
        this.retryStatus = i;
    }

    public String getResultUrl() {
        return this.resultUrl;
    }

    public void setResultUrl(String str) {
        this.resultUrl = str;
    }

    public long getDownloadLenght() {
        return this.downloadLenght;
    }

    public void setDownloadLenght(long j) {
        this.downloadLenght = j;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public long getDownloadId() {
        return this.downloadId;
    }

    public void setDownloadId(long j) {
        this.downloadId = j;
    }

    public DownloadState getImgState() {
        return this.imgState;
    }

    public void setImgState(DownloadState downloadState) {
        this.imgState = downloadState;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    public String getCoverFileSavePath() {
        return this.coverFileSavePath;
    }

    public void setCoverFileSavePath(String str) {
        this.coverFileSavePath = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public long getId() {
        return this.f33596id;
    }

    public void setId(long j) {
        this.f33596id = j;
    }

    public DownloadState getState() {
        return this.state;
    }

    public void setState(DownloadState downloadState) {
        this.state = downloadState;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public String getFileSavePath() {
        return this.fileSavePath;
    }

    public void setFileSavePath(String str) {
        this.fileSavePath = str;
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int i) {
        this.progress = i;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public void setFileLength(long j) {
        this.fileLength = j;
    }

    public boolean isAutoResume() {
        return this.autoResume;
    }

    public void setAutoResume(boolean z) {
        this.autoResume = z;
    }

    public boolean isAutoRename() {
        return this.autoRename;
    }

    public void setAutoRename(boolean z) {
        this.autoRename = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9988c) && this.f33596id == ((C9988c) obj).f33596id;
    }

    public int hashCode() {
        long j = this.f33596id;
        return (int) (j ^ (j >>> 32));
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public boolean isSquareVideo() {
        return this.isSquareVideo;
    }

    public void setSquareVideo(boolean z) {
        this.isSquareVideo = z;
    }
}
