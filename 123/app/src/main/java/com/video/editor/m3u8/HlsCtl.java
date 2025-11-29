package com.video.editor.m3u8;

import android.os.Handler;
import android.util.Log;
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
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void parseHls() {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.video.editor.m3u8.HlsCtl.parseHls():void");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean randomAccessRead(java.io.File r8, java.io.File r9, long r10) {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: all -> 0x0045, Exception -> 0x0049
            java.lang.String r3 = "rw"
            r2.<init>(r8, r3)     // Catch: all -> 0x0045, Exception -> 0x0049
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: all -> 0x003e, Exception -> 0x0041
            r8.<init>(r9)     // Catch: all -> 0x003e, Exception -> 0x0041
            r9 = 8192(0x2000, float:1.14794E-41)
            byte[] r9 = new byte[r9]     // Catch: all -> 0x003a, Exception -> 0x003c
            r0 = 0
        L_0x0013:
            int r3 = r2.read(r9)     // Catch: all -> 0x003a, Exception -> 0x003c
            r4 = -1
            if (r3 == r4) goto L_0x002d
            r4 = 0
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0024
            r8.write(r9, r1, r3)     // Catch: all -> 0x003a, Exception -> 0x003c
            goto L_0x002b
        L_0x0024:
            int r4 = com.zzbwuhan.beard.BCrypto.decodeVideoBuf2(r9, r3, r10, r0)     // Catch: all -> 0x003a, Exception -> 0x003c
            r8.write(r9, r1, r4)     // Catch: all -> 0x003a, Exception -> 0x003c
        L_0x002b:
            int r0 = r0 + r3
            goto L_0x0013
        L_0x002d:
            r9 = 1
            r2.close()     // Catch: IOException -> 0x0035
            r8.close()     // Catch: IOException -> 0x0035
            goto L_0x0039
        L_0x0035:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0039:
            return r9
        L_0x003a:
            r9 = move-exception
            goto L_0x0062
        L_0x003c:
            r9 = move-exception
            goto L_0x0043
        L_0x003e:
            r9 = move-exception
            r8 = r0
            goto L_0x0062
        L_0x0041:
            r9 = move-exception
            r8 = r0
        L_0x0043:
            r0 = r2
            goto L_0x004b
        L_0x0045:
            r9 = move-exception
            r8 = r0
            r2 = r8
            goto L_0x0062
        L_0x0049:
            r9 = move-exception
            r8 = r0
        L_0x004b:
            r9.printStackTrace()     // Catch: all -> 0x0060
            if (r0 == 0) goto L_0x0056
            r0.close()     // Catch: IOException -> 0x0054
            goto L_0x0056
        L_0x0054:
            r8 = move-exception
            goto L_0x005c
        L_0x0056:
            if (r8 == 0) goto L_0x005f
            r8.close()     // Catch: IOException -> 0x0054
            goto L_0x005f
        L_0x005c:
            r8.printStackTrace()
        L_0x005f:
            return r1
        L_0x0060:
            r9 = move-exception
            r2 = r0
        L_0x0062:
            if (r2 == 0) goto L_0x006a
            r2.close()     // Catch: IOException -> 0x0068
            goto L_0x006a
        L_0x0068:
            r8 = move-exception
            goto L_0x0070
        L_0x006a:
            if (r8 == 0) goto L_0x0073
            r8.close()     // Catch: IOException -> 0x0068
            goto L_0x0073
        L_0x0070:
            r8.printStackTrace()
        L_0x0073:
            goto L_0x0075
        L_0x0074:
            throw r9
        L_0x0075:
            goto L_0x0074
        */
        throw new UnsupportedOperationException("Method not decompiled: com.video.editor.m3u8.HlsCtl.randomAccessRead(java.io.File, java.io.File, long):boolean");
    }

    /* loaded from: classes13.dex */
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
