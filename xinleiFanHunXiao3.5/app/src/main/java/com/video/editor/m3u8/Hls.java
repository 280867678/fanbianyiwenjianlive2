package com.video.editor.m3u8;

import com.common.use.util.FileNameUtil;
import com.common.use.util.StringUtils;
import java.io.File;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes9.dex */
public class Hls {
    private String aesKey;
    private long duration;
    private int keyIdx;
    private String m3u8Name;
    private String moviePath;
    private String rootPath;
    private String secretKey;
    private List<TsInfo> tsInfoList;

    public Hls(String str) {
        this.moviePath = str;
        this.m3u8Name = FileNameUtil.generateFileName(str);
        this.rootPath = FileNameUtil.getRootUrl(str);
    }

    public List<TsInfo> getTsInfoList() {
        return this.tsInfoList;
    }

    public void setTsInfoList(List<TsInfo> list) {
        this.tsInfoList = list;
    }

    public int getKeyIdx() {
        return this.keyIdx;
    }

    public void setKeyIdx(int i) {
        this.keyIdx = i;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public String getRootPath() {
        return this.rootPath;
    }

    public void setRootPath(String str) {
        this.rootPath = str;
    }

    public String getMoviePath() {
        return this.moviePath;
    }

    public void setMoviePath(String str) {
        this.moviePath = str;
    }

    public String getM3u8Name() {
        return this.m3u8Name;
    }

    public void setM3u8Name(String str) {
        this.m3u8Name = str;
    }

    public String getAesKey() {
        return this.aesKey;
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public long getDuration() {
        return this.duration;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public String getTsAbsolutePath(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("/")) {
            return str;
        }
        return this.rootPath + File.separator + str;
    }

    public void changeM3u8Path() {
        this.moviePath = this.rootPath + File.separator + "concat.m3u8";
    }

    public String toString() {
        return "{\"moviePath\":\"" + this.moviePath + Typography.quote + ",\"rootPath\":\"" + this.rootPath + Typography.quote + ",\"m3u8Name\":\"" + this.m3u8Name + Typography.quote + ",\"tsInfoList\":" + this.tsInfoList + ",\"keyIdx\":" + this.keyIdx + ",\"secretKey\":\"" + this.secretKey + Typography.quote + ",\"aesKey\":\"" + this.aesKey + Typography.quote + ",\"duration\":" + this.duration + '}';
    }
}
