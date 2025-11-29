package com.video.editor.m3u8;

import android.os.Handler;
import android.util.Log;
import com.common.use.util.FileIOUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.video.editor.MovieCallback;
import com.video.editor.VideoHandler;
import com.video.editor.ffmpeg.VideoEditor;
import com.video.editor.ffmpeg.VideoEditor.OnEditListener;
import com.zzbwuhan.beard.BCrypto;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class HlsCtl {
    private static final String EXTINF = "#EXTINF:";
    private static final String SECRET_KEY = "#EXT-SECRET-KEY:";
    private static final String SECRET_KEY_INDEX = "#EXT-SECRET-KEY-INDEX:";
    private static final String TAG_KEY = "#EXT-X-KEY";
    private static final String TS_TAG_PARAM = ".ts?";
    private String concatMovieName;
    private boolean isDelTemp = false;
    private Hls mHls;
    private File outputMovieFile;
    private MovieCallback sMovieCallback;
    private String tempFolder = "temp";
    private String tempFolderPath;
    private Handler uiHandler;

    class ConcatMovieRunnable implements Runnable {
        ConcatMovieRunnable() {
        }

        public void run() {
            String moviePath;
            String stringBuilder;
            HlsCtl.this.parseHls();
            StringBuilder stringBuilder2;
            if (StringUtils.isEmpty(HlsCtl.this.mHls.getSecretKey())) {
                moviePath = HlsCtl.this.mHls.getMoviePath();
                if (HlsCtl.this.outputMovieFile == null) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(HlsCtl.this.mHls.getRootPath());
                    stringBuilder2.append(File.separator);
                    stringBuilder2.append(HlsCtl.this.concatMovieName);
                    stringBuilder = stringBuilder2.toString();
                } else {
                    stringBuilder = HlsCtl.this.outputMovieFile.getAbsolutePath();
                }
            } else if (HlsCtl.this.checkAndDecryptMovie()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(HlsCtl.this.tempFolderPath);
                stringBuilder3.append(File.separator);
                stringBuilder3.append(HlsCtl.this.mHls.getM3u8Name());
                moviePath = stringBuilder3.toString();
                if (HlsCtl.this.outputMovieFile == null) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(HlsCtl.this.mHls.getRootPath());
                    stringBuilder2.append(File.separator);
                    stringBuilder2.append(HlsCtl.this.concatMovieName);
                    stringBuilder = stringBuilder2.toString();
                } else {
                    stringBuilder = HlsCtl.this.outputMovieFile.getAbsolutePath();
                }
            } else {
                return;
            }
            if (VideoHandler.isCancel) {
                if (HlsCtl.this.sMovieCallback != null) {
                    HlsCtl.this.sMovieCallback.onError(9, "movie edit cancel !");
                }
                return;
            }
            HlsCtl.this.concatHlsToMp4(moviePath, stringBuilder);
        }
    }

    public HlsCtl(String str, String str2, Handler handler) {
        this.concatMovieName = str2;
        this.uiHandler = handler;
        this.mHls = new Hls(str);
    }

    public HlsCtl(String str, String str2, File file, Handler handler) {
        this.outputMovieFile = file;
        this.uiHandler = handler;
        this.concatMovieName = str2;
        this.mHls = new Hls(str);
    }

    public void concatMovieToMp4() {
        new Thread(new ConcatMovieRunnable()).start();
    }

    public void parseHls() {
        Exception e;
        String str;
        List<String> readFile2List = FileIOUtils.readFile2List(this.mHls.getMoviePath());
        StringBuffer stringBuffer = new StringBuffer();
        List arrayList = new ArrayList();
        TsInfo tsInfo = null;
        long j = 0;
        for (String str2 : readFile2List) {
            if (!StringUtils.isEmpty(str2)) {
                boolean startsWith = str2.startsWith(SECRET_KEY);
                Object obj = TS_TAG_PARAM;
                if (startsWith) {
                    this.mHls.setSecretKey(str2.substring(16));
                } else if (str2.startsWith(SECRET_KEY_INDEX)) {
                    try {
                        this.mHls.setKeyIdx(Integer.valueOf(str2.substring(22).trim()).intValue());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (str2.startsWith(TAG_KEY)) {
                    this.mHls.setAesKey(parseStringAttr(str2, Pattern.compile("URI=\"(.+?)\"")));
                } else if (str2.startsWith(EXTINF)) {
                    try {
                        double parseDouble = Double.parseDouble(str2.substring(8, str2.length() - 1));
                        double d = (double) j;
                        Double.isNaN(d);
                        j = (long) (d + parseDouble);
                        TsInfo tsInfo2 = new TsInfo();
                        try {
                            tsInfo2.setDuration(parseDouble);
                            tsInfo = tsInfo2;
                        } catch (Exception e3) {
                            TsInfo tsInfo3 = tsInfo2;
                            e2 = e3;
                            tsInfo = tsInfo3;
                            e2.printStackTrace();
                            str = "line.separator";
                            if (str2.toLowerCase().contains(obj)) {
                                stringBuffer.append(str2.substring(0, (str2.toLowerCase().indexOf(obj) + 4) - 1));
                                stringBuffer.append(System.getProperty(str));
                            } else {
                                stringBuffer.append(str2);
                                stringBuffer.append(System.getProperty(str));
                            }
                        }
                    } catch (Exception e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        str = "line.separator";
                        if (str2.toLowerCase().contains(obj)) {
                            stringBuffer.append(str2);
                            stringBuffer.append(System.getProperty(str));
                        } else {
                            stringBuffer.append(str2.substring(0, (str2.toLowerCase().indexOf(obj) + 4) - 1));
                            stringBuffer.append(System.getProperty(str));
                        }
                    }
                } else {
                    if (!str2.endsWith(".ts")) {
                        if (!str2.endsWith(".TS")) {
                            if (str2.toLowerCase().contains(obj)) {
                                tsInfo.setTsName(str2.substring(0, (str2.toLowerCase().indexOf(obj) + 4) - 1));
                                arrayList.add(tsInfo);
                            }
                        }
                    }
                    tsInfo.setTsName(str2);
                    arrayList.add(tsInfo);
                }
                str = "line.separator";
                if (str2.toLowerCase().contains(obj)) {
                    stringBuffer.append(str2.substring(0, (str2.toLowerCase().indexOf(obj) + 4) - 1));
                    stringBuffer.append(System.getProperty(str));
                } else {
                    stringBuffer.append(str2);
                    stringBuffer.append(System.getProperty(str));
                }
            }
        }
        this.mHls.setDuration(j);
        this.mHls.setTsInfoList(arrayList);
        FileIOUtils.writeFileFromString(this.mHls.getMoviePath(), stringBuffer.toString());
    }

    public boolean checkAndDecryptMovie() {
        Object secretKey = this.mHls.getSecretKey();
        if (StringUtils.isEmpty(secretKey)) {
            return true;
        }
        long decodeKey = BCrypto.decodeKey(secretKey, this.mHls.getKeyIdx());
        List<TsInfo> tsInfoList = this.mHls.getTsInfoList();
        String rootPath = this.mHls.getRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootPath);
        stringBuilder.append(File.separator);
        stringBuilder.append(this.tempFolder);
        this.tempFolderPath = stringBuilder.toString();
        if (FileUtils.isFileExists(this.tempFolderPath)) {
            FileUtils.deleteAllInDir(this.tempFolderPath);
        }
        FileUtils.createOrExistsDir(this.tempFolderPath);
        if (!copyFileAndDecrypt(this.mHls.getM3u8Name(), this.tempFolderPath, 0)) {
            return false;
        }
        Object aesKey = this.mHls.getAesKey();
        if (StringUtils.isNotEmpty(aesKey) && !copyFileAndDecrypt(aesKey, this.tempFolderPath, 0)) {
            return false;
        }
        aesKey = null;
        for (TsInfo tsName : tsInfoList) {
            if (!copyFileAndDecrypt(tsName.getTsName(), this.tempFolderPath, decodeKey)) {
                aesKey = null;
                break;
            } else if (VideoHandler.isCancel) {
                return false;
            } else {
                aesKey = 1;
            }
        }
        if (decodeKey != 0) {
            BCrypto.releaseKey(decodeKey);
        }
        if (aesKey != null) {
            return true;
        }
        return false;
    }

    public void concatHlsToMp4(String str, float f, final String str2) {
        VideoEditor.mergeVideo3(str, str2, 0, new OnEditListener() {
            public void onSuccess() {
                Log.i("TTT", "onSuccess");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onSuccess(str2);
                        }
                    }
                });
            }

            public void onFailure() {
                Log.i("TTT", "onFailure");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onError(2, "concat ts error !");
                        }
                    }
                });
            }

            public void onProgress(int i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onProgress:");
                stringBuilder.append(i);
                Log.i("TTT", stringBuilder.toString());
            }
        });
    }

    public void concatHlsToMp4(String str, final String str2) {
        VideoEditor.mergeVideo3(str, str2, this.mHls.getDuration(), new OnEditListener() {
            public void onSuccess() {
                if (HlsCtl.this.isDelTemp) {
                    new Thread() {
                        public void run() {
                            super.run();
                            FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                        }
                    }.start();
                }
                if (VideoHandler.isCancel) {
                    onFailure();
                    return;
                }
                Log.i("Concat", "onSuccess");
                HlsCtl.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onSuccess(str2);
                        }
                    }
                });
            }

            public void onFailure() {
                Log.i("Concat", "onFailure");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (HlsCtl.this.sMovieCallback == null) {
                            return;
                        }
                        if (VideoHandler.isCancel) {
                            HlsCtl.this.sMovieCallback.onError(9, "cancel edit!");
                        } else {
                            HlsCtl.this.sMovieCallback.onError(2, "concat ts error !");
                        }
                    }
                });
            }

            public void onProgress(final int i) {
                if (!VideoHandler.isCancel) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onProgress:");
                    stringBuilder.append(i);
                    Log.i("Concat", stringBuilder.toString());
                    HlsCtl.this.uiHandler.post(new Runnable() {
                        public void run() {
                            if (HlsCtl.this.sMovieCallback != null) {
                                HlsCtl.this.sMovieCallback.onProgress(i);
                            }
                        }
                    });
                }
            }
        });
    }

    private boolean copyFileAndDecrypt(String str, String str2, long j) {
        String tsAbsolutePath = this.mHls.getTsAbsolutePath(str);
        if (FileUtils.isFileExists(tsAbsolutePath)) {
            File file = new File(tsAbsolutePath);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(File.separator);
            stringBuilder.append(str);
            return randomAccessRead(file, new File(stringBuilder.toString()), j);
        }
        if (str.contains(".m3u8") == null) {
            if (str.contains(".M3U8") == null) {
                if (str.contains(".key") == null) {
                    if (str.contains(".KEY") == null) {
                        return true;
                    }
                }
                this.sMovieCallback.onError(6, "movie file incomplete key !");
                return false;
            }
        }
        this.sMovieCallback.onError(5, "movie file incomplete m3u8 !");
        return false;
    }

    public boolean randomAccessRead(File file, File file2, long j) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                file = new FileOutputStream(file2);
            } catch (Exception e) {
                file2 = e;
                file = null;
                randomAccessFile2 = randomAccessFile;
                try {
                    file2.printStackTrace();
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (File file3) {
                            file3.printStackTrace();
                            return false;
                        }
                    }
                    if (file3 != null) {
                        file3.close();
                    }
                    return false;
                } catch (Throwable th) {
                    file2 = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (File file32) {
                            file32.printStackTrace();
                            throw file2;
                        }
                    }
                    if (file32 != null) {
                        file32.close();
                    }
                    throw file2;
                }
            } catch (Throwable th2) {
                file2 = th2;
                file32 = null;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                if (file32 != null) {
                    file32.close();
                }
                throw file2;
            }
            try {
                file2 = new byte[8192];
                int i = 0;
                while (true) {
                    int read = randomAccessFile.read(file2);
                    if (read == -1) {
                        break;
                    }
                    if (j == 0) {
                        file32.write(file2, 0, read);
                    } else {
                        file32.write(file2, 0, BCrypto.decodeVideoBuf2(file2, read, j, i));
                    }
                    i += read;
                }
                try {
                    randomAccessFile.close();
                    file32.close();
                } catch (File file322) {
                    file322.printStackTrace();
                }
                return true;
            } catch (Exception e2) {
                file2 = e2;
                randomAccessFile2 = randomAccessFile;
                file2.printStackTrace();
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                return false;
            } catch (Throwable th3) {
                file2 = th3;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                throw file2;
            }
        } catch (Exception e3) {
            file2 = e3;
            file322 = null;
            file2.printStackTrace();
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            if (file322 != null) {
                file322.close();
            }
            return false;
        } catch (Throwable th4) {
            file2 = th4;
            file322 = null;
            randomAccessFile = file322;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            if (file322 != null) {
                file322.close();
            }
            throw file2;
        }
    }

    public boolean copyFile(File file, String str) {
        if (file != null) {
            if (str != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append("FileName");
                File file2 = new File(stringBuilder.toString());
                if (file2.exists() != null) {
                    file2.delete();
                }
                try {
                    file2.createNewFile();
                } catch (String str2) {
                    str2.printStackTrace();
                }
                try {
                    file = new FileInputStream(file).getChannel();
                    str2 = new FileOutputStream(file2).getChannel();
                    file.transferTo(0, file.size(), str2);
                    try {
                        file.close();
                        str2.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return true;
                } catch (File file32) {
                    file32.printStackTrace();
                } catch (File file322) {
                    file322.printStackTrace();
                    return false;
                }
            }
        }
        return false;
    }

    private static String parseStringAttr(String str, Pattern pattern) {
        str = pattern.matcher(str);
        return (str.find() == null || str.groupCount() != 1) ? "" : str.group(1);
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }

    public void setDelTemp(boolean z) {
        this.isDelTemp = z;
    }
}
