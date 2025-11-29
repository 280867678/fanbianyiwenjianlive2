package com.video.editor.m3u8;

import android.os.Handler;
import android.util.Log;
import com.common.use.util.FileIOUtils;
import com.common.use.util.FileNameUtil;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.video.editor.MovieCallback;
import com.video.editor.VideoHandler;
import com.video.editor.ffmpeg.VideoEditor;
import com.zzbwuhan.beard.BCrypto;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class HlsCtl {
    private static final String EXTINF = "#EXTINF:";
    private static final String SECRET_KEY = "#EXT-SECRET-KEY:";
    private static final String SECRET_KEY_INDEX = "#EXT-SECRET-KEY-INDEX:";
    private static final String TAG_KEY = "#EXT-X-KEY";
    private static final String TS_TAG_PARAM = ".ts?";
    private String concatMovieName;
    private Hls mHls;
    private File outputMovieFile;
    private MovieCallback sMovieCallback;
    private String tempFolderPath;
    private Handler uiHandler;
    private String tempFolder = "temp";
    private boolean isDelTemp = false;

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
        double parseDouble;
        TsInfo tsInfo;
        List<String> readFile2List = FileIOUtils.readFile2List(this.mHls.getMoviePath());
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        TsInfo tsInfo2 = null;
        long j = 0;
        for (String str : readFile2List) {
            if (!StringUtils.isEmpty(str)) {
                if (str.startsWith(SECRET_KEY)) {
                    this.mHls.setSecretKey(str.substring(16));
                    stringBuffer.append(str);
                    stringBuffer.append(System.getProperty("line.separator"));
                } else if (str.startsWith(SECRET_KEY_INDEX)) {
                    try {
                        this.mHls.setKeyIdx(Integer.valueOf(str.substring(22).trim()).intValue());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    stringBuffer.append(str);
                    stringBuffer.append(System.getProperty("line.separator"));
                } else if (str.startsWith(TAG_KEY)) {
                    Pattern compile = Pattern.compile("URI=\"(.+?)\"");
                    this.mHls.setAesKey(parseStringAttr(str, compile));
                    String parseStringAttr = parseStringAttr(str, compile);
                    stringBuffer.append(str.replace(parseStringAttr, FileNameUtil.generateFileName(parseStringAttr)));
                    stringBuffer.append(System.getProperty("line.separator"));
                } else if (str.startsWith(EXTINF)) {
                    try {
                        parseDouble = Double.parseDouble(str.substring(8, str.length() - 1));
                        double d = j;
                        Double.isNaN(d);
                        j = (long) (d + parseDouble);
                        tsInfo = new TsInfo();
                    } catch (Exception e3) {
                        e = e3;
                    }
                    try {
                        tsInfo.setDuration(parseDouble);
                        tsInfo2 = tsInfo;
                    } catch (Exception e4) {
                        e = e4;
                        tsInfo2 = tsInfo;
                        e.printStackTrace();
                        stringBuffer.append(str);
                        stringBuffer.append(System.getProperty("line.separator"));
                    }
                    stringBuffer.append(str);
                    stringBuffer.append(System.getProperty("line.separator"));
                } else if (str.endsWith(".ts") || str.endsWith(".TS")) {
                    tsInfo2.setTsName(str);
                    arrayList.add(tsInfo2);
                    stringBuffer.append(FileNameUtil.generateFileName(str));
                    stringBuffer.append(System.getProperty("line.separator"));
                } else if (str.toLowerCase().contains(TS_TAG_PARAM)) {
                    String generateFileName = FileNameUtil.generateFileName(str);
                    tsInfo2.setTsName(generateFileName);
                    arrayList.add(tsInfo2);
                    stringBuffer.append(generateFileName);
                    stringBuffer.append(System.getProperty("line.separator"));
                } else {
                    stringBuffer.append(str);
                    stringBuffer.append(System.getProperty("line.separator"));
                }
            }
        }
        this.mHls.setDuration(j);
        this.mHls.setTsInfoList(arrayList);
        this.mHls.changeM3u8Path();
        FileIOUtils.writeFileFromString(this.mHls.getMoviePath(), stringBuffer.toString());
    }

    public boolean checkAndDecryptMovie() {
        String secretKey = this.mHls.getSecretKey();
        if (StringUtils.isEmpty(secretKey)) {
            return true;
        }
        long decodeKey = BCrypto.decodeKey(secretKey, this.mHls.getKeyIdx());
        List<TsInfo> tsInfoList = this.mHls.getTsInfoList();
        String rootPath = this.mHls.getRootPath();
        this.tempFolderPath = rootPath + File.separator + this.tempFolder;
        if (FileUtils.isFileExists(this.tempFolderPath)) {
            FileUtils.deleteAllInDir(this.tempFolderPath);
        }
        FileUtils.createOrExistsDir(this.tempFolderPath);
        if (!copyFileAndDecrypt(this.mHls.getM3u8Name(), this.tempFolderPath, 0L)) {
            return false;
        }
        String aesKey = this.mHls.getAesKey();
        if (StringUtils.isNotEmpty(aesKey) && !copyFileAndDecrypt(aesKey, this.tempFolderPath, 0L)) {
            return false;
        }
        Iterator<TsInfo> it2 = tsInfoList.iterator();
        boolean z = false;
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (!copyFileAndDecrypt(it2.next().getTsName(), this.tempFolderPath, decodeKey)) {
                z = false;
                break;
            } else if (VideoHandler.isCancel) {
                return false;
            } else {
                z = true;
            }
        }
        if (decodeKey != 0) {
            BCrypto.releaseKey(decodeKey);
        }
        return z;
    }

    public void concatHlsToMp4(String str, float f, final String str2) {
        VideoEditor.mergeVideo3(str, str2, 0L, new VideoEditor.OnEditListener() { // from class: com.video.editor.m3u8.HlsCtl.1
            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onSuccess() {
                Log.i("TTT", "onSuccess");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() { // from class: com.video.editor.m3u8.HlsCtl.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onSuccess(str2);
                        }
                    }
                });
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onFailure() {
                Log.i("TTT", "onFailure");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() { // from class: com.video.editor.m3u8.HlsCtl.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onError(2, "concat ts error !");
                        }
                    }
                });
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onProgress(int i) {
                Log.i("TTT", "onProgress:" + i);
            }
        });
    }

    public void concatHlsToMp4(String str, final String str2) {
        VideoEditor.mergeVideo3(str, str2, this.mHls.getDuration(), new VideoEditor.OnEditListener() { // from class: com.video.editor.m3u8.HlsCtl.2
            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onSuccess() {
                if (HlsCtl.this.isDelTemp) {
                    new Thread() { // from class: com.video.editor.m3u8.HlsCtl.2.1
                        @Override // java.lang.Thread, java.lang.Runnable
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
                HlsCtl.this.uiHandler.post(new Runnable() { // from class: com.video.editor.m3u8.HlsCtl.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (HlsCtl.this.sMovieCallback != null) {
                            HlsCtl.this.sMovieCallback.onSuccess(str2);
                        }
                    }
                });
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onFailure() {
                Log.i("Concat", "onFailure");
                if (HlsCtl.this.isDelTemp) {
                    FileUtils.deleteAllInDir(HlsCtl.this.tempFolderPath);
                }
                HlsCtl.this.uiHandler.post(new Runnable() { // from class: com.video.editor.m3u8.HlsCtl.2.3
                    @Override // java.lang.Runnable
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

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onProgress(final int i) {
                if (!VideoHandler.isCancel) {
                    Log.i("Concat", "onProgress:" + i);
                    HlsCtl.this.uiHandler.post(new Runnable() { // from class: com.video.editor.m3u8.HlsCtl.2.4
                        @Override // java.lang.Runnable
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
            return randomAccessRead(file, new File(str2 + File.separator + str), j);
        } else if (str.contains(".m3u8") || str.contains(".M3U8")) {
            this.sMovieCallback.onError(5, "movie file incomplete m3u8 !");
            return false;
        } else if (!str.contains(".key") && !str.contains(".KEY")) {
            return true;
        } else {
            this.sMovieCallback.onError(6, "movie file incomplete key !");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[Catch: IOException -> 0x0068, TRY_LEAVE, TryCatch #1 {IOException -> 0x0068, blocks: (B:42:0x0064, B:46:0x006c), top: B:51:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean randomAccessRead(File file, File file2, long j) {
        Exception e;
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    int i = 0;
                    while (true) {
                        int read = randomAccessFile.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        if (j == 0) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.write(bArr, 0, BCrypto.decodeVideoBuf2(bArr, read, j, i));
                        }
                        i += read;
                    }
                    try {
                        randomAccessFile.close();
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    randomAccessFile2 = randomAccessFile;
                    try {
                        e.printStackTrace();
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                                return false;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                throw th;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (randomAccessFile != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            randomAccessFile = null;
        }
    }

    /* loaded from: classes9.dex */
    class ConcatMovieRunnable implements Runnable {
        ConcatMovieRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            HlsCtl.this.parseHls();
            if (StringUtils.isEmpty(HlsCtl.this.mHls.getSecretKey())) {
                str2 = HlsCtl.this.mHls.getMoviePath();
                if (HlsCtl.this.outputMovieFile == null) {
                    str = HlsCtl.this.mHls.getRootPath() + File.separator + HlsCtl.this.concatMovieName;
                } else {
                    str = HlsCtl.this.outputMovieFile.getAbsolutePath();
                }
            } else if (HlsCtl.this.checkAndDecryptMovie()) {
                str2 = HlsCtl.this.tempFolderPath + File.separator + HlsCtl.this.mHls.getM3u8Name();
                if (HlsCtl.this.outputMovieFile == null) {
                    str = HlsCtl.this.mHls.getRootPath() + File.separator + HlsCtl.this.concatMovieName;
                } else {
                    str = HlsCtl.this.outputMovieFile.getAbsolutePath();
                }
            } else {
                return;
            }
            if (!VideoHandler.isCancel) {
                HlsCtl.this.concatHlsToMp4(str2, str);
            } else if (HlsCtl.this.sMovieCallback != null) {
                HlsCtl.this.sMovieCallback.onError(9, "movie edit cancel !");
            }
        }
    }

    public boolean copyFile(File file, String str) {
        if (!(file == null || str == null)) {
            File file2 = new File(str + "FileName");
            if (file2.exists()) {
                file2.delete();
            }
            try {
                file2.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                FileChannel channel = new FileInputStream(file).getChannel();
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                channel.transferTo(0L, channel.size(), channel2);
                try {
                    channel.close();
                    channel2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return true;
            } catch (FileNotFoundException e3) {
                e3.printStackTrace();
            } catch (IOException e4) {
                e4.printStackTrace();
                return false;
            }
        }
        return false;
    }

    private static String parseStringAttr(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        return (!matcher.find() || matcher.groupCount() != 1) ? "" : matcher.group(1);
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }

    public void setDelTemp(boolean z) {
        this.isDelTemp = z;
    }
}
