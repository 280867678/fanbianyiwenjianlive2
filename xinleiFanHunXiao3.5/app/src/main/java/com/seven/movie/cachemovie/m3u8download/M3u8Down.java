package com.seven.movie.cachemovie.m3u8download;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.common.use.util.StringUtils;
import com.seven.movie.cachemovie.mvp.model.entity.DownloadListener;
import com.seven.movie.cachemovie.util.Md5Util;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.utils.HttpUtil;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes9.dex */
public class M3u8Down extends Handler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private DownloadInfo downloadInfo;
    private String infoPath;
    private String mBaseUrl;
    private DownloadListener mListener;
    private String mM3u8Name;
    private String mM3u8Url;
    private String mMd5Name;
    private String mRootPath;
    public static int M3U8_DOWN_ERROR = 1;
    public static int M3U8_PARSE_ERROR = 2;
    public static int TS_DOWN_ERROR = 3;
    public static int TS_COUNT_ERROR = 4;
    private final byte THREAD_COUNT = 2;
    private final byte MSG_PROGRESS = 1;
    private final byte MSG_FINISH = 2;
    private final byte MSG_PAUSE = 3;
    private final byte MSG_CANCEL = 4;
    private final byte MSG_COMPLETED = 5;
    private final byte MSG_FAILED = 6;
    private final byte MSG_FAILED_HEADER = 7;
    private final byte MSG_FINISH_HEADER = 8;
    private final byte MSG_FINISH_TS_LENGHT = 9;
    private final byte MSG_FAILED_TS_LENGHT = 10;
    private final byte MSG_FINISH_TS = 11;
    private final byte MSG_FAILED_TS = 12;
    private final byte MSG_IO_ERROR_TS = HttpTokens.CARRIAGE_RETURN;
    private final byte MSG_TOKEN_EXPIRE = 14;
    private final byte MSG_CREATE_TASK = 15;
    private boolean isDownloading = false;
    private int mPauseCount = 0;
    private long mDownloadSzie = 0;
    private float[] mTsDownloadSize = new float[2];
    private long[] mTsDownloadTime = new long[2];
    private long mTotalSize = 0;
    private long mTotalSeconds = 0;
    private boolean[] mAliveThread = new boolean[2];
    private Lock lock = new ReentrantLock();
    private Map<String, M3u8> mapNeedDown = new HashMap();
    private long mProcessTime = System.currentTimeMillis();
    public int stopBackDownState = -2;

    public String merge(String str) throws IOException {
        return str;
    }

    public M3u8Down(DownloadData downloadData, DownloadListener downloadListener) {
        this.downloadInfo = null;
        this.mListener = downloadListener;
        this.mM3u8Url = downloadData.getVideoUrl();
        String str = this.mM3u8Url;
        int lastIndexOf = str.lastIndexOf("?");
        str = lastIndexOf > 0 ? str.substring(0, lastIndexOf) : str;
        this.mMd5Name = Md5Util.getMd5(str);
        int lastIndexOf2 = str.lastIndexOf("/");
        int i = lastIndexOf2 + 1;
        this.mBaseUrl = str.substring(0, i);
        this.mM3u8Name = str.substring(i);
        this.mRootPath = M3u8DownManager.getVideoCacheFolder() + File.separator + this.mMd5Name;
        File file = new File(this.mRootPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        while (lastIndexOf2 < 2) {
            this.mTsDownloadSize[0] = 0.0f;
            this.mTsDownloadTime[0] = 0;
            lastIndexOf2++;
        }
        this.infoPath = this.mRootPath + File.separator + "info";
        if (downloadData != null) {
            this.downloadInfo = new DownloadInfo(downloadData);
            this.downloadInfo.setLocalUrl(this.infoPath, getM3u8FilePath());
        }
    }

    public String getM3u8FilePath() {
        return this.mRootPath + File.separator + this.mM3u8Name;
    }

    public boolean parseIndex() {
        boolean z;
        if (!this.mapNeedDown.isEmpty()) {
            return true;
        }
        File file = new File(getM3u8FilePath());
        if (!file.exists()) {
            return false;
        }
        this.mTotalSeconds = 0L;
        this.mDownloadSzie = 0L;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            float f = 0.0f;
            float f2 = 0.0f;
            while (true) {
                String readLine = randomAccessFile.readLine();
                if (readLine == null) {
                    z = false;
                    break;
                } else if (readLine.startsWith("#EXTINF:")) {
                    String substring = readLine.substring(8);
                    if (substring.endsWith(CommonUtils.COMMA_STR)) {
                        substring = substring.substring(0, substring.length() - 1);
                    }
                    f = Float.parseFloat(substring);
                } else if (readLine.endsWith(".ts")) {
                    M3u8 m3u8 = new M3u8(readLine, f);
                    this.mTotalSeconds = ((float) this.mTotalSeconds) + f;
                    File file2 = new File(this.mRootPath + File.separator + m3u8.file);
                    if (file2.exists() && file2.length() >= 1) {
                        this.mDownloadSzie += file2.length();
                        if (f2 == 0.0f) {
                            f2 = ((float) file2.length()) / m3u8.seconds;
                        }
                    }
                    this.mapNeedDown.put(m3u8.file, m3u8);
                } else if (!readLine.startsWith("#")) {
                    Log.w("m3u8格式错误", readLine);
                    z = true;
                    break;
                }
            }
            randomAccessFile.close();
            if (z) {
                return false;
            }
            if (f2 > 0.0f) {
                this.mTotalSize = f2 * ((float) this.mTotalSeconds);
            }
            if (this.mapNeedDown.size() <= 0) {
                if (this.mDownloadSzie <= 0) {
                    return false;
                }
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public synchronized void downM3u8File() throws IOException {
        final File file = new File(getM3u8FilePath());
        if (file.exists()) {
            sendMessage(15, true, 0);
        } else {
            HttpUtil.getInstance().downFile(this.mM3u8Url, new Callback() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8Down.1
                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) throws IOException {
                    String str = response.headers().get("X-Token-Expire");
                    if (!StringUtils.isNotEmpty(str) || str.equals("0")) {
                        if (file.getParentFile().exists()) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                            randomAccessFile.write(response.body().bytes());
                            randomAccessFile.close();
                        }
                        M3u8Down.this.sendMessage(15, true, 0);
                        return;
                    }
                    M3u8Down.this.sendMessage(15, true, 0);
                }

                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    M3u8Down.this.sendMessage(15, false, 0);
                }
            });
        }
    }

    public synchronized void start() throws IOException {
        if (this.mPauseCount <= 0) {
            this.mListener.onStart(this.downloadInfo.getDownloadData().getId());
            this.stopBackDownState = -2;
            final File file = new File(getM3u8FilePath());
            if (file.exists()) {
                sendMessage(8, 0, 0);
            } else {
                HttpUtil.getInstance().downFile(this.mM3u8Url, new Callback() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8Down.2
                    @Override // okhttp3.Callback
                    public void onResponse(Call call, Response response) throws IOException {
                        String str = response.headers().get("X-Token-Expire");
                        if (StringUtils.isNotEmpty(str) && !str.equals("0")) {
                            M3u8Down.this.sendMessage(14, 0, 0);
                        } else if (file.getParentFile().exists()) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                            randomAccessFile.write(response.body().bytes());
                            randomAccessFile.close();
                            M3u8Down.this.sendMessage(8, 0, 0);
                        } else {
                            M3u8Down.this.sendMessage(7, 0, 0);
                        }
                    }

                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException iOException) {
                        M3u8Down.this.sendMessage(7, 0, 0);
                    }
                });
            }
        }
    }

    public void pause() {
        if (this.mPauseCount <= 0) {
            this.mPauseCount = 0;
            for (int i = 0; i < 2; i++) {
                if (this.mAliveThread[i]) {
                    this.mPauseCount++;
                }
            }
        }
    }

    public void delete() {
        pause();
        this.downloadInfo._delete(new File(this.mRootPath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(int i, Object obj, int i2) {
        Message message = new Message();
        message.what = i;
        message.obj = obj;
        message.arg1 = i2;
        sendMessage(message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (this.mListener != null) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    this.mAliveThread[message.arg1] = false;
                    if (!isAlive()) {
                        downFinish();
                    }
                } else if (i == 3) {
                    this.mAliveThread[message.arg1] = false;
                    if (!isAlive()) {
                        this.downloadInfo.save(false);
                        resetValue();
                        DownloadListener downloadListener = this.mListener;
                        if (downloadListener != null) {
                            downloadListener.onPause(this.downloadInfo.getDownloadData());
                        }
                    }
                } else if (i == 7) {
                    downFailed(M3U8_DOWN_ERROR);
                } else if (i != 8) {
                    switch (i) {
                        case 11:
                            String obj = message.obj.toString();
                            if (this.mapNeedDown.containsKey(obj)) {
                                this.mapNeedDown.remove(obj);
                                getTsFileLenght(message.arg1);
                                return;
                            }
                            this.mAliveThread[message.arg1] = false;
                            Log.w("MH警告", String.format("找不到对应ts数据,%s", message.obj.toString()));
                            return;
                        case 12:
                            String obj2 = message.obj.toString();
                            if (this.mapNeedDown.containsKey(obj2)) {
                                this.lock.lock();
                                M3u8 m3u8 = this.mapNeedDown.get(obj2);
                                m3u8.state = M3u8.STATE_NULL;
                                this.mapNeedDown.put(obj2, m3u8);
                                this.lock.unlock();
                            }
                            this.mAliveThread[message.arg1] = false;
                            if (!isAlive()) {
                                this.mPauseCount = 0;
                                downFailed(TS_DOWN_ERROR);
                                return;
                            }
                            return;
                        case 13:
                            String obj3 = message.obj.toString();
                            if (this.mapNeedDown.containsKey(obj3)) {
                                this.lock.lock();
                                M3u8 m3u82 = this.mapNeedDown.get(obj3);
                                m3u82.state = M3u8.STATE_NULL;
                                this.mapNeedDown.put(obj3, m3u82);
                                this.lock.unlock();
                            }
                            boolean[] zArr = this.mAliveThread;
                            int i2 = message.arg1;
                            zArr[i2] = false;
                            getTsFileLenght(i2);
                            Log.e("down error", "重启缓存thread == " + message.arg1 + " bool ==== " + this.mAliveThread[message.arg1]);
                            return;
                        case 14:
                            downFailed(M3U8_DOWN_ERROR);
                            return;
                        case 15:
                            this.mListener.onM3u8DownFinished(this.downloadInfo.getDownloadData().getId(), ((Boolean) message.obj).booleanValue());
                            return;
                        default:
                            return;
                    }
                } else if (!parseIndex()) {
                    downFailed(M3U8_PARSE_ERROR);
                    File file = new File(getM3u8FilePath());
                    if (file.exists()) {
                        file.delete();
                    }
                } else if (this.mapNeedDown.size() == 0) {
                    downFinish();
                } else {
                    for (int i3 = 0; i3 < 2; i3++) {
                        getTsFileLenght(i3);
                    }
                }
            } else {
                downProcess();
            }
        }
    }

    private void getTsFileLenght(int i) {
        String str;
        this.lock.lock();
        Iterator<String> it2 = this.mapNeedDown.keySet().iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                str = "";
                break;
            }
            str = it2.next();
            M3u8 m3u8 = this.mapNeedDown.get(str);
            if (m3u8.state == M3u8.STATE_NULL) {
                m3u8.state = M3u8.STATE_DOWN;
                this.mapNeedDown.put(str, m3u8);
                break;
            }
            i2++;
        }
        if (str.equals("") && i2 > 0 && i2 == this.mapNeedDown.size()) {
            this.mAliveThread[i] = false;
        } else if (str.equals("")) {
            sendMessage(2, "", i);
        } else {
            this.mAliveThread[i] = true;
            this.lock.unlock();
            try {
                downTsFile(str, i);
            } catch (Exception e) {
                e.printStackTrace();
                sendMessage(12, str, i);
            }
        }
    }

    private void downTsFile(final String str, final int i) throws IOException {
        final M3u8 m3u8 = this.mapNeedDown.get(str);
        String str2 = this.mBaseUrl + m3u8.file;
        final String str3 = this.mRootPath + File.separator + m3u8.file;
        final File file = new File(this.mRootPath + File.separator + m3u8.cacheName);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        final long length = (!file.exists() || !file.isFile()) ? 0L : file.length();
        HttpUtil.getInstance().downloadFileByRange(str2, length, -1L, new Callback() { // from class: com.seven.movie.cachemovie.m3u8download.M3u8Down.3
            /* JADX WARN: Removed duplicated region for block: B:34:0x00f0 A[Catch: all -> 0x0200, IOException -> 0x0202, TRY_ENTER, TryCatch #7 {IOException -> 0x0202, all -> 0x0200, blocks: (B:14:0x0077, B:15:0x007c, B:17:0x0082, B:19:0x008a, B:21:0x0095, B:25:0x009e, B:27:0x00a4, B:29:0x00ac, B:34:0x00f0, B:36:0x0117, B:38:0x012b, B:40:0x0139, B:41:0x013c, B:47:0x0177, B:48:0x01b1), top: B:73:0x0077 }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0259  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x00ac A[SYNTHETIC] */
            @Override // okhttp3.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(Call call, Response response) throws IOException {
                RandomAccessFile randomAccessFile;
                RandomAccessFile randomAccessFile2;
                InterruptedException e;
                if (response.code() != 200 && response.code() != 206) {
                    M3u8Down.this.close(response.body());
                    M3u8Down.this.sendMessage(12, str, i);
                } else if (M3u8Down.this.mPauseCount > 0) {
                    m3u8.state = M3u8.STATE_NULL;
                    M3u8Down.this.close(response.body());
                    M3u8Down.this.sendMessage(3, 0, i);
                } else {
                    long contentLength = response.body().contentLength();
                    InputStream byteStream = response.body().byteStream();
                    byte[] bArr = new byte[8192];
                    try {
                        randomAccessFile2 = new RandomAccessFile(file, "rw");
                        try {
                            randomAccessFile2.seek(length);
                            while (true) {
                                int read = byteStream.read(bArr);
                                if (read > 0) {
                                    if (M3u8DownManager.getM3u8DownManager().sleepValue != 0) {
                                        try {
                                            contentLength = contentLength;
                                        } catch (InterruptedException e2) {
                                            e = e2;
                                            contentLength = contentLength;
                                        }
                                        try {
                                            Thread.sleep(M3u8DownManager.getM3u8DownManager().sleepValue * 2);
                                        } catch (InterruptedException e3) {
                                            e = e3;
                                            e.printStackTrace();
                                            if (M3u8Down.this.mPauseCount <= 0) {
                                            }
                                        }
                                    } else {
                                        contentLength = contentLength;
                                    }
                                    if (M3u8Down.this.mPauseCount <= 0) {
                                        m3u8.state = M3u8.STATE_NULL;
                                        M3u8Down.this.close(randomAccessFile2, byteStream, response.body());
                                        M3u8Down.this.sendMessage(3, 0, i);
                                        M3u8Down.this.close(randomAccessFile2, byteStream, response.body());
                                        if (M3u8Down.this.mPauseCount > 0) {
                                            Log.e("down error ", "http请求以及读写完成时暂停");
                                            M3u8Down.this.sendMessage(3, 0, i);
                                            return;
                                        }
                                        return;
                                    }
                                    randomAccessFile2.write(bArr, 0, read);
                                    float[] fArr = M3u8Down.this.mTsDownloadSize;
                                    int i2 = i;
                                    fArr[i2] = fArr[i2] + read;
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (currentTimeMillis - M3u8Down.this.mTsDownloadTime[i] >= 1000) {
                                        M3u8Down.this.mTsDownloadTime[i] = currentTimeMillis;
                                        M3u8Down.this.sendMessage(1, 0, 0);
                                    }
                                } else {
                                    long length2 = randomAccessFile2.length();
                                    if (length > 0) {
                                        length2 -= length;
                                    }
                                    Log.d("下载ts结束", String.format("%s:请求长度:%s mtsdownladsiz:%s", Long.toString(length2), Long.toString(contentLength), Float.toString(M3u8Down.this.mTsDownloadSize[i])));
                                    if ((length2 <= 1024 || contentLength != -1) && length2 != contentLength) {
                                        Log.e("下载ts出错 大小不对", String.format("下载大小%s-理论大小%s", Long.toString(length2), Long.toString(contentLength)));
                                        M3u8Down.this.mTsDownloadSize[i] = 0.0f;
                                        file.delete();
                                        M3u8Down.this.sendMessage(12, str, i);
                                    } else {
                                        M3u8Down.this.mDownloadSzie = ((float) M3u8Down.this.mDownloadSzie) + M3u8Down.this.mTsDownloadSize[i];
                                        M3u8Down.this.mTsDownloadSize[i] = 0.0f;
                                        file.renameTo(new File(str3));
                                        M3u8Down.this.sendMessage(11, str, i);
                                    }
                                    M3u8Down.this.close(randomAccessFile2, byteStream, response.body());
                                    if (M3u8Down.this.mPauseCount <= 0) {
                                        return;
                                    }
                                }
                            }
                        } catch (IOException unused) {
                            randomAccessFile = randomAccessFile2;
                            try {
                                Log.e("down error ", "缓存读写IOException");
                                M3u8Down.this.sendMessage(13, str, i);
                                M3u8Down.this.close(randomAccessFile, byteStream, response.body());
                                if (M3u8Down.this.mPauseCount <= 0) {
                                    return;
                                }
                                Log.e("down error ", "http请求以及读写完成时暂停");
                                M3u8Down.this.sendMessage(3, 0, i);
                            } catch (Throwable th) {
                                th = th;
                                randomAccessFile2 = randomAccessFile;
                                M3u8Down.this.close(randomAccessFile2, byteStream, response.body());
                                if (M3u8Down.this.mPauseCount > 0) {
                                    Log.e("down error ", "http请求以及读写完成时暂停");
                                    M3u8Down.this.sendMessage(3, 0, i);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            M3u8Down.this.close(randomAccessFile2, byteStream, response.body());
                            if (M3u8Down.this.mPauseCount > 0) {
                            }
                            throw th;
                        }
                    } catch (IOException unused2) {
                        randomAccessFile = null;
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile2 = null;
                    }
                }
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                Log.e("down error ", "http请求超时");
                M3u8Down.this.sendMessage(12, str, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close(Closeable... closeableArr) {
        int length = closeableArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                try {
                    if (closeableArr[i2] != null) {
                        closeableArr[i2].close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    while (i < length) {
                        closeableArr[i] = null;
                        i++;
                    }
                    return;
                }
            } catch (Throwable th) {
                while (i < length) {
                    closeableArr[i] = null;
                    i++;
                }
                throw th;
            }
        }
        while (i < length) {
            closeableArr[i] = null;
            i++;
        }
    }

    private void downFailed(int i) {
        Log.e("failed error type ", i + "");
        resetValue();
        DownloadListener downloadListener = this.mListener;
        if (downloadListener != null) {
            downloadListener.onFailed(this.downloadInfo.getDownloadData().getId(), i);
        }
    }

    private void downProcess() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mProcessTime >= 1000) {
            this.mProcessTime = currentTimeMillis;
            long j = this.mDownloadSzie;
            for (int i = 0; i < 2; i++) {
                j = ((float) j) + this.mTsDownloadSize[i];
            }
            DownloadData downloadData = this.downloadInfo.getDownloadData();
            downloadData.setSpeed(j - downloadData.getDownloadSize());
            downloadData.setDownloadSize(j);
            DownloadInfo downloadInfo = this.downloadInfo;
            if (downloadInfo != null) {
                downloadInfo.setDownloadedSize(j);
            }
            DownloadListener downloadListener = this.mListener;
            if (downloadListener != null) {
                downloadListener.onUpdate(downloadData);
            }
        }
    }

    private void downFinish() {
        resetValue();
        if (this.mapNeedDown.isEmpty()) {
            Log.d("downFinish", "下载完成");
            DownloadListener downloadListener = this.mListener;
            if (downloadListener != null) {
                downloadListener.onFinished(this.downloadInfo.getDownloadData());
            }
            DownloadInfo downloadInfo = this.downloadInfo;
            if (downloadInfo != null) {
                downloadInfo.setFinishDown();
                return;
            }
            return;
        }
        this.lock.lock();
        for (String str : this.mapNeedDown.keySet()) {
            M3u8 m3u8 = this.mapNeedDown.get(str);
            byte b = m3u8.state;
            byte b2 = M3u8.STATE_NULL;
            if (b != b2) {
                m3u8.state = b2;
                this.mapNeedDown.put(str, m3u8);
            }
        }
        this.lock.unlock();
        downFailed(TS_COUNT_ERROR);
    }

    private void resetValue() {
        for (int i = 0; i < 2; i++) {
            this.mAliveThread[i] = false;
        }
        this.mPauseCount = 0;
    }

    public boolean isAlive() {
        for (int i = 0; i < 2; i++) {
            if (this.mAliveThread[i]) {
                return true;
            }
        }
        return false;
    }

    public byte[] setByte(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length - i];
        for (int i2 = 0; i2 < bArr.length - i; i2++) {
            bArr2[i2] = bArr[i + i2];
        }
        return bArr2;
    }
}
