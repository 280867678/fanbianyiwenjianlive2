package com.okdl.movie.download.data;

import android.util.Log;
import com.common.use.util.FileUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.ShellUtils;
import com.common.use.util.ShellUtils.CommandResult;
import com.common.use.util.StringUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.TaskState$TaskDloadState;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DloadTaskHelper {
    private EncryptMovieInfo mEncryptMovieInfo = new EncryptMovieInfo();

    public MovieDloadInfo createMovieDloadInfo(String str) {
        MovieDloadInfo movieDloadInfo = new MovieDloadInfo();
        String rootUrl = M3U8Parse.getRootUrl(str);
        String generationId = M3U8Parse.generationId(str);
        str = M3U8Parse.getM3U8Filename(str);
        movieDloadInfo.setBaseUrl(rootUrl);
        movieDloadInfo.setM3u8Name(str);
        movieDloadInfo.setFileName(generationId);
        return movieDloadInfo;
    }

    public void changeMovieHost(DloadTaskInfo dloadTaskInfo, String str) {
        if (dloadTaskInfo != null) {
            dloadTaskInfo.setMovieUrl(str);
            dloadTaskInfo = dloadTaskInfo.getMovieDloadInfo();
            if (dloadTaskInfo != null) {
                dloadTaskInfo.setBaseUrl(M3U8Parse.getRootUrl(str));
            }
        }
    }

    public void createDloadTaskInfo(DloadTaskInfo dloadTaskInfo) {
        String movieUrl = dloadTaskInfo.getMovieUrl();
        String generationId = M3U8Parse.generationId(movieUrl);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(M3U8ParallelDloader.with().getRootPath());
        stringBuilder.append(generationId);
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        dloadTaskInfo.setId(generationId);
        dloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
        dloadTaskInfo.setMoviePath(stringBuilder2);
        checkMovieFile(stringBuilder2);
        dloadTaskInfo.setMovieDloadInfo(createMovieDloadInfo(movieUrl));
    }

    public void createCacheTaskInfo(DloadTaskInfo dloadTaskInfo) {
        String movieUrl = dloadTaskInfo.getMovieUrl();
        String generationId = M3U8Parse.generationId(movieUrl);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(M3U8ParallelDloader.with().getCacheRootPath());
        stringBuilder.append(generationId);
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        dloadTaskInfo.setId(generationId);
        dloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
        dloadTaskInfo.setMoviePath(stringBuilder2);
        checkMovieFile(stringBuilder2);
        dloadTaskInfo.setMovieDloadInfo(createMovieDloadInfo(movieUrl));
    }

    public void attachTsInfos(DloadTaskInfo dloadTaskInfo, String str) {
        M3U8Parse.fetchMDInfo(dloadTaskInfo.getMovieDloadInfo(), str);
    }

    private void checkMovieFile(String str) {
        File file = new File(str);
        if (file.exists() == null) {
            file.mkdirs();
        }
    }

    public String getM3U8Path(DloadTaskInfo dloadTaskInfo) {
        String str = "";
        if (dloadTaskInfo == null) {
            return str;
        }
        Object moviePath = dloadTaskInfo.getMoviePath();
        if (StringUtils.isEmpty(moviePath)) {
            return str;
        }
        dloadTaskInfo = dloadTaskInfo.getMovieDloadInfo();
        if (dloadTaskInfo == null) {
            return str;
        }
        dloadTaskInfo = dloadTaskInfo.getM3u8Name();
        if (StringUtils.isEmpty(dloadTaskInfo)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(moviePath);
        stringBuilder.append(dloadTaskInfo);
        return stringBuilder.toString();
    }

    public boolean checkM3U8Exits(DloadTaskInfo dloadTaskInfo) {
        return FileUtils.isFileExists(getM3U8Path(dloadTaskInfo));
    }

    public void deleteLocalMovie(String str) {
        if (!StringUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rm -rf ");
            stringBuilder.append(str);
            str = stringBuilder.toString();
            CommandResult execCmd = ShellUtils.execCmd(str, false);
            long currentTimeMillis2 = System.currentTimeMillis();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("delete movie cmd:");
            stringBuilder2.append(str);
            stringBuilder2.append(", cast time:");
            stringBuilder2.append(currentTimeMillis2 - currentTimeMillis);
            stringBuilder2.append(", msg:");
            stringBuilder2.append(execCmd.toString());
            Log.i("DDDD", stringBuilder2.toString());
        }
    }

    public void writeMovieInfoSDCard(DloadTaskInfo dloadTaskInfo) {
        if (dloadTaskInfo != null) {
            this.mEncryptMovieInfo.writeMovieInfoSDCard(GsonUtils.toJson(dloadTaskInfo), dloadTaskInfo.getMoviePath());
        }
    }

    public boolean isCurStateForState(DloadTaskInfo dloadTaskInfo, @TaskState$TaskDloadState int i) {
        return dloadTaskInfo != null && dloadTaskInfo.getDownState() == i;
    }

    public String localTsName(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(lastIndexOf + 1);
    }

    public String resultPath(String str, String str2) {
        String str3 = "://";
        int i = 0;
        String str4 = str.split(str3)[0];
        str = str.split(str3)[1];
        String[] split = str2.split(File.separator);
        if (split.length <= 0 || split[0].equals("")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str4);
            stringBuilder.append(str3);
            stringBuilder.append(str);
            stringBuilder.append(str2);
            return stringBuilder.toString();
        }
        str2 = new ArrayList(Arrays.asList(str.split("/")));
        while (i < split.length) {
            if (split[i].equals(".") == null) {
                if (split[i].equals("..") != null) {
                    str2.remove(str2.size() - 1);
                } else {
                    str2.add(split[i]);
                }
            }
            i++;
        }
        str = new StringBuilder();
        str.append(str4);
        str.append(str3);
        str.append(joinUrl(str2, File.separator));
        return str.toString();
    }

    public String joinUrl(List<String> list, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            stringBuilder.append((String) list.get(i));
            if (i != list.size() - 1) {
                stringBuilder.append(str);
            }
        }
        return stringBuilder.toString();
    }
}
