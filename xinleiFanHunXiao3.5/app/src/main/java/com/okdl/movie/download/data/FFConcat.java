package com.okdl.movie.download.data;

import android.text.TextUtils;
import com.common.use.util.ArrayUtils;
import com.common.use.util.FileIOUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import timber.log.Timber;

/* loaded from: classes8.dex */
public class FFConcat {
    private String absolutePath;
    private AtomicInteger dloadCount;
    private String fileName;
    private String localUrl;
    private String rootPath;
    private List<String> movieUrls = new ArrayList();
    private List<String> m3u8Paths = new ArrayList();

    public FFConcat(List<String> list) {
        this.movieUrls.addAll(list);
        this.dloadCount = new AtomicInteger(list.size());
    }

    public boolean exitFile() {
        if (!TextUtils.isEmpty(this.rootPath) && !TextUtils.isEmpty(this.fileName)) {
            File file = new File(this.rootPath, this.fileName);
            if (file.exists()) {
                this.absolutePath = file.getAbsolutePath();
                return true;
            }
        }
        return false;
    }

    public void dloadFinishM3U8(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.m3u8Paths.add(str);
            this.dloadCount.decrementAndGet();
        }
    }

    public boolean dloadFinish() {
        return this.dloadCount.get() == 0;
    }

    public void createFFConcatFile() {
        if (dloadFinish() && !ArrayUtils.isEmpty(this.m3u8Paths)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("ffconcat version 1.0");
            stringBuffer.append(System.getProperty("line.separator"));
            for (int i = 0; i < this.m3u8Paths.size(); i++) {
                if (this.movieUrls.size() - 1 >= i) {
                    stringBuffer.append("file");
                    stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuffer.append(this.movieUrls.get(i));
                    stringBuffer.append(System.getProperty("line.separator"));
                    String parseM3U8File = parseM3U8File(this.m3u8Paths.get(i));
                    stringBuffer.append("duration");
                    stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuffer.append(parseM3U8File);
                    stringBuffer.append(System.getProperty("line.separator"));
                }
            }
            this.absolutePath = this.rootPath + File.separator + this.fileName;
            FileIOUtils.writeFileFromString(this.absolutePath, stringBuffer.toString());
            Timber.Tree tag = Timber.tag("DDD");
            tag.mo18i("ffConcatPath:" + this.absolutePath, new Object[0]);
            Timber.tag("DDD").mo18i(stringBuffer.toString(), new Object[0]);
        }
    }

    public String parseM3U8File(String str) {
        if (StringUtils.isEmpty(str)) {
            return "00:00:00.000";
        }
        MovieDloadInfo movieDloadInfo = new MovieDloadInfo();
        try {
            M3U8Parse.readM3U8Buf(movieDloadInfo, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return TimeUtils.strToPlayTime(movieDloadInfo.getTotalDurationMs());
    }

    public String getRootPath() {
        return this.rootPath;
    }

    public void setRootPath(String str) {
        this.rootPath = str;
    }

    public String getAbsolutePath() {
        return this.absolutePath;
    }

    public void setAbsolutePath(String str) {
        this.absolutePath = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public List<String> getMovieUrls() {
        return this.movieUrls;
    }

    public void setMovieUrls(List<String> list) {
        this.movieUrls = list;
    }

    public AtomicInteger getDloadCount() {
        return this.dloadCount;
    }

    public void setDloadCount(AtomicInteger atomicInteger) {
        this.dloadCount = atomicInteger;
    }

    public String getLocalUrl() {
        return this.localUrl;
    }

    public void setLocalUrl(String str) {
        this.localUrl = str;
    }
}
