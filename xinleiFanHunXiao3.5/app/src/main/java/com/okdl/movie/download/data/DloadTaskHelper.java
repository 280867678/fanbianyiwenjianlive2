package com.okdl.movie.download.data;

import android.util.Log;
import com.common.use.util.FileNameUtil;
import com.common.use.util.FileUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.ShellUtils;
import com.common.use.util.StringUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.TaskState;
import com.okdl.movie.download.domain.UrlParse;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class DloadTaskHelper {
    private EncryptMovieInfo mEncryptMovieInfo = new EncryptMovieInfo();

    public MovieDloadInfo createMovieDloadInfo(String str) {
        MovieDloadInfo movieDloadInfo = new MovieDloadInfo();
        String rootUrl = M3U8Parse.getRootUrl(str);
        String generationId = M3U8Parse.generationId(str);
        String m3U8Filename = M3U8Parse.getM3U8Filename(str);
        String urlParamForKey = UrlParse.urlParamForKey(str, "type");
        movieDloadInfo.setBaseUrl(rootUrl);
        movieDloadInfo.setM3u8Name(m3U8Filename);
        movieDloadInfo.setFileName(generationId);
        if (StringUtils.isNotEmpty(urlParamForKey)) {
            movieDloadInfo.setType(urlParamForKey);
        }
        return movieDloadInfo;
    }

    public void changeMovieHost(DloadTaskInfo dloadTaskInfo, String str) {
        if (dloadTaskInfo != null) {
            dloadTaskInfo.setMovieUrl(str);
            MovieDloadInfo movieDloadInfo = dloadTaskInfo.getMovieDloadInfo();
            if (movieDloadInfo != null) {
                movieDloadInfo.setBaseUrl(M3U8Parse.getRootUrl(str));
            }
        }
    }

    public void createDloadTaskInfo(DloadTaskInfo dloadTaskInfo) {
        String movieUrl = dloadTaskInfo.getMovieUrl();
        String generationId = M3U8Parse.generationId(movieUrl);
        String str = M3U8ParallelDloader.with().getRootPath() + generationId + File.separator;
        dloadTaskInfo.setId(generationId);
        dloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
        dloadTaskInfo.setMoviePath(str);
        checkMovieFile(str);
        dloadTaskInfo.setMovieDloadInfo(createMovieDloadInfo(movieUrl));
    }

    public void createCacheTaskInfo(DloadTaskInfo dloadTaskInfo) {
        String movieUrl = dloadTaskInfo.getMovieUrl();
        String generationId = M3U8Parse.generationId(movieUrl);
        String str = M3U8ParallelDloader.with().getCacheRootPath() + generationId + File.separator;
        dloadTaskInfo.setId(generationId);
        dloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
        dloadTaskInfo.setMoviePath(str);
        checkMovieFile(str);
        dloadTaskInfo.setMovieDloadInfo(createMovieDloadInfo(movieUrl));
    }

    public void attachTsInfos(DloadTaskInfo dloadTaskInfo, String str) {
        M3U8Parse.fetchMDInfo(dloadTaskInfo.getMovieDloadInfo(), str);
    }

    private void checkMovieFile(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public String getM3U8Path(DloadTaskInfo dloadTaskInfo) {
        MovieDloadInfo movieDloadInfo;
        if (dloadTaskInfo == null) {
            return "";
        }
        String moviePath = dloadTaskInfo.getMoviePath();
        if (StringUtils.isEmpty(moviePath) || (movieDloadInfo = dloadTaskInfo.getMovieDloadInfo()) == null) {
            return "";
        }
        String m3u8Name = movieDloadInfo.getM3u8Name();
        if (StringUtils.isEmpty(m3u8Name)) {
            return "";
        }
        return moviePath + m3u8Name;
    }

    public boolean checkM3U8Exits(DloadTaskInfo dloadTaskInfo) {
        return FileUtils.isFileExists(getM3U8Path(dloadTaskInfo));
    }

    public void deleteM3U8File(DloadTaskInfo dloadTaskInfo) {
        if (checkM3U8Exits(dloadTaskInfo)) {
            FileUtils.delete(getM3U8Path(dloadTaskInfo));
        }
    }

    public void deleteLocalMovie(String str) {
        if (!StringUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = "rm -rf " + str;
            ShellUtils.CommandResult execCmd = ShellUtils.execCmd(str2, false);
            long currentTimeMillis2 = System.currentTimeMillis();
            Log.i("DDDD", "delete movie cmd:" + str2 + ", cast time:" + (currentTimeMillis2 - currentTimeMillis) + ", msg:" + execCmd.toString());
        }
    }

    public void writeMovieInfoSDCard(DloadTaskInfo dloadTaskInfo) {
        if (dloadTaskInfo != null) {
            this.mEncryptMovieInfo.writeMovieInfoSDCard(GsonUtils.toJson(dloadTaskInfo), dloadTaskInfo.getMoviePath());
        }
    }

    public boolean isCurStateForState(DloadTaskInfo dloadTaskInfo, @TaskState.TaskDloadState int i) {
        return dloadTaskInfo != null && dloadTaskInfo.getDownState() == i;
    }

    public String localTsName(String str) {
        return StringUtils.isEmpty(str) ? str : FileNameUtil.generateFileName(str);
    }

    public String resultPath(String str, String str2) {
        if (StringUtils.isNotEmpty(str2) && (str2.startsWith("http") || str2.startsWith("HTTP"))) {
            return str2;
        }
        String str3 = str.split("://")[0];
        String str4 = str.split("://")[1];
        String[] split = str2.split(File.separator);
        if (split.length <= 0 || split[0].equals("")) {
            return str3 + "://" + str4 + str2;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(str4.split("/")));
        for (int i = 0; i < split.length; i++) {
            if (!split[i].equals(".")) {
                if (split[i].equals("..")) {
                    arrayList.remove(arrayList.size() - 1);
                } else {
                    arrayList.add(split[i]);
                }
            }
        }
        return str3 + "://" + joinUrl(arrayList, File.separator);
    }

    public String joinUrl(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
