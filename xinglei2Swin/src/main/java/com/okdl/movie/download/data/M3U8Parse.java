package com.okdl.movie.download.data;

import androidx.annotation.NonNull;
import com.common.use.util.FileNameUtil;
import com.common.use.util.StringUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class M3U8Parse {
    public static String generationId(@NonNull String str) {
        return FileNameUtil.generateFolder(str);
    }

    public static String getRootUrl(@NonNull String str) {
        return FileNameUtil.getRootUrl(str);
    }

    public static String getM3U8Filename(@NonNull String str) {
        return FileNameUtil.generateFileName(str);
    }

    public static void fetchMDInfo(MovieDloadInfo movieDloadInfo, String str) {
        try {
            readM3U8Buf(movieDloadInfo, str);
        } catch (MovieDloadInfo movieDloadInfo2) {
            movieDloadInfo2.printStackTrace();
        }
    }

    public static void readM3U8Buf(MovieDloadInfo movieDloadInfo, String str) throws IOException {
        if (movieDloadInfo != null && !StringUtils.isEmpty(str)) {
            InputStream fileInputStream = new FileInputStream(str);
            str = new BufferedReader(new InputStreamReader(fileInputStream));
            parseM3U8Buf(str, movieDloadInfo);
            str.close();
            fileInputStream.close();
        }
    }

    private static void parseM3U8Buf(BufferedReader bufferedReader, MovieDloadInfo movieDloadInfo) throws IOException {
        Object readLine = bufferedReader.readLine();
        Pattern compile = Pattern.compile("URI=\"(.+?)\"");
        List arrayList = new ArrayList();
        double d = 0.0d;
        TsInfo tsInfo = null;
        while (readLine != null) {
            if (StringUtils.isEmpty(readLine)) {
                readLine = bufferedReader.readLine();
            } else {
                String trim = readLine.trim();
                if (trim.toUpperCase().startsWith("#EXT-SECRET-KEY:")) {
                    movieDloadInfo.setSecretKey(trim.substring(16));
                } else if (trim.toUpperCase().startsWith("#EXT-SECRET-KEY-INDEX:")) {
                    movieDloadInfo.setSecretKeyIndex(Integer.parseInt(trim.substring(22)));
                } else if (trim.startsWith("#EXT-X-KEY")) {
                    movieDloadInfo.setAesKey(parseStringAttr(trim, compile));
                } else if (trim.toUpperCase().startsWith("#EXTINF:")) {
                    double parseDouble = Double.parseDouble(trim.substring(8, trim.length() - 1));
                    d += parseDouble;
                    TsInfo tsInfo2 = new TsInfo();
                    tsInfo2.setDuration(parseDouble);
                    tsInfo = tsInfo2;
                } else if (trim.toLowerCase().endsWith(".ts")) {
                    tsInfo.setTsName(trim);
                    arrayList.add(tsInfo);
                } else {
                    Object obj = ".ts?";
                    if (trim.toLowerCase().contains(obj)) {
                        tsInfo.setTsName(trim.substring(0, (trim.toLowerCase().indexOf(obj) + 4) - 1));
                        arrayList.add(tsInfo);
                    }
                }
                readLine = bufferedReader.readLine();
            }
        }
        movieDloadInfo.setTotalTsCount(arrayList.size());
        movieDloadInfo.setTsInfos(arrayList);
        movieDloadInfo.setTotalDuration((int) d);
    }

    private static String parseStringAttr(String str, Pattern pattern) {
        str = pattern.matcher(str);
        return (str.find() == null || str.groupCount() != 1) ? "" : str.group(1);
    }
}
