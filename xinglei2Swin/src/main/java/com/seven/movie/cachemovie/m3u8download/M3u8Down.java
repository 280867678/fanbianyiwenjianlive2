package com.seven.movie.cachemovie.m3u8download;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.seven.movie.cachemovie.mvp.model.entity.DownloadListener;
import com.seven.movie.cachemovie.util.Md5Util;
import com.seven.movie.commonsdk.utils.HttpUtil;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.eclipse.jetty.http.HttpTokens;

public class M3u8Down extends Handler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int M3U8_DOWN_ERROR = 1;
    public static int M3U8_PARSE_ERROR = 2;
    public static int TS_COUNT_ERROR = 4;
    public static int TS_DOWN_ERROR = 3;
    private final byte MSG_CANCEL = (byte) 4;
    private final byte MSG_COMPLETED = (byte) 5;
    private final byte MSG_CREATE_TASK = (byte) 15;
    private final byte MSG_FAILED = (byte) 6;
    private final byte MSG_FAILED_HEADER = (byte) 7;
    private final byte MSG_FAILED_TS = (byte) 12;
    private final byte MSG_FAILED_TS_LENGHT = (byte) 10;
    private final byte MSG_FINISH = (byte) 2;
    private final byte MSG_FINISH_HEADER = (byte) 8;
    private final byte MSG_FINISH_TS = (byte) 11;
    private final byte MSG_FINISH_TS_LENGHT = (byte) 9;
    private final byte MSG_IO_ERROR_TS = HttpTokens.CARRIAGE_RETURN;
    private final byte MSG_PAUSE = (byte) 3;
    private final byte MSG_PROGRESS = (byte) 1;
    private final byte MSG_TOKEN_EXPIRE = (byte) 14;
    private final byte THREAD_COUNT = (byte) 2;
    private DownloadInfo downloadInfo = null;
    private String infoPath;
    private boolean isDownloading = false;
    private Lock lock = new ReentrantLock();
    private boolean[] mAliveThread = new boolean[2];
    private String mBaseUrl;
    private long mDownloadSzie = 0;
    private DownloadListener mListener;
    private String mM3u8Name;
    private String mM3u8Url;
    private String mMd5Name;
    private int mPauseCount = 0;
    private long mProcessTime = System.currentTimeMillis();
    private String mRootPath;
    private long mTotalSeconds = 0;
    private long mTotalSize = 0;
    private float[] mTsDownloadSize = new float[2];
    private long[] mTsDownloadTime = new long[2];
    private Map<String, M3u8> mapNeedDown = new HashMap();
    public int stopBackDownState = -2;

    public String merge(String str) throws IOException {
        return str;
    }

    static {
        Class cls = M3u8Down.class;
    }

    public M3u8Down(DownloadData downloadData, DownloadListener downloadListener) {
        this.mListener = downloadListener;
        this.mM3u8Url = downloadData.getVideoUrl();
        downloadListener = this.mM3u8Url;
        int lastIndexOf = downloadListener.lastIndexOf("?");
        if (lastIndexOf > 0) {
            downloadListener = downloadListener.substring(0, lastIndexOf);
        }
        this.mMd5Name = Md5Util.getMd5(downloadListener);
        lastIndexOf = downloadListener.lastIndexOf("/");
        int i = lastIndexOf + 1;
        this.mBaseUrl = downloadListener.substring(0, i);
        this.mM3u8Name = downloadListener.substring(i);
        downloadListener = new StringBuilder();
        downloadListener.append(M3u8DownManager.getVideoCacheFolder());
        downloadListener.append(File.separator);
        downloadListener.append(this.mMd5Name);
        this.mRootPath = downloadListener.toString();
        downloadListener = new File(this.mRootPath);
        if (!downloadListener.exists()) {
            downloadListener.mkdirs();
        }
        while (lastIndexOf < 2) {
            this.mTsDownloadSize[0] = null;
            this.mTsDownloadTime[0] = null;
            lastIndexOf++;
        }
        downloadListener = new StringBuilder();
        downloadListener.append(this.mRootPath);
        downloadListener.append(File.separator);
        downloadListener.append("info");
        this.infoPath = downloadListener.toString();
        if (downloadData != null) {
            this.downloadInfo = new DownloadInfo(downloadData);
            this.downloadInfo.setLocalUrl(this.infoPath, getM3u8FilePath());
        }
    }

    public String getM3u8FilePath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mRootPath);
        stringBuilder.append(File.separator);
        stringBuilder.append(this.mM3u8Name);
        return stringBuilder.toString();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean parseIndex() {
        /*
        r15 = this;
        r0 = r15.mapNeedDown;
        r0 = r0.isEmpty();
        r1 = 1;
        if (r0 != 0) goto L_0x000a;
    L_0x0009:
        return r1;
    L_0x000a:
        r0 = new java.io.File;
        r2 = r15.getM3u8FilePath();
        r0.<init>(r2);
        r2 = r0.exists();
        r3 = 0;
        if (r2 != 0) goto L_0x001b;
    L_0x001a:
        return r3;
    L_0x001b:
        r4 = 0;
        r15.mTotalSeconds = r4;
        r15.mDownloadSzie = r4;
        r2 = new java.io.RandomAccessFile;	 Catch:{ IOException -> 0x00ea }
        r6 = "r";
        r2.<init>(r0, r6);	 Catch:{ IOException -> 0x00ea }
        r0 = 0;
        r6 = 0;
        r7 = 0;
    L_0x002b:
        r8 = r2.readLine();	 Catch:{ IOException -> 0x00ea }
        if (r8 == 0) goto L_0x00c6;
    L_0x0031:
        r9 = "#EXTINF:";
        r9 = r8.startsWith(r9);	 Catch:{ IOException -> 0x00ea }
        if (r9 == 0) goto L_0x0055;
    L_0x0039:
        r6 = 8;
        r6 = r8.substring(r6);	 Catch:{ IOException -> 0x00ea }
        r8 = ",";
        r8 = r6.endsWith(r8);	 Catch:{ IOException -> 0x00ea }
        if (r8 == 0) goto L_0x0050;
    L_0x0047:
        r8 = r6.length();	 Catch:{ IOException -> 0x00ea }
        r8 = r8 - r1;
        r6 = r6.substring(r3, r8);	 Catch:{ IOException -> 0x00ea }
    L_0x0050:
        r6 = java.lang.Float.parseFloat(r6);	 Catch:{ IOException -> 0x00ea }
        goto L_0x002b;
    L_0x0055:
        r9 = ".ts";
        r9 = r8.endsWith(r9);	 Catch:{ IOException -> 0x00ea }
        if (r9 == 0) goto L_0x00b7;
    L_0x005d:
        r9 = new com.seven.movie.cachemovie.m3u8download.M3u8;	 Catch:{ IOException -> 0x00ea }
        r9.<init>(r8, r6);	 Catch:{ IOException -> 0x00ea }
        r10 = r15.mTotalSeconds;	 Catch:{ IOException -> 0x00ea }
        r8 = (float) r10;	 Catch:{ IOException -> 0x00ea }
        r8 = r8 + r6;
        r10 = (long) r8;	 Catch:{ IOException -> 0x00ea }
        r15.mTotalSeconds = r10;	 Catch:{ IOException -> 0x00ea }
        r8 = new java.io.File;	 Catch:{ IOException -> 0x00ea }
        r10 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x00ea }
        r10.<init>();	 Catch:{ IOException -> 0x00ea }
        r11 = r15.mRootPath;	 Catch:{ IOException -> 0x00ea }
        r10.append(r11);	 Catch:{ IOException -> 0x00ea }
        r11 = java.io.File.separator;	 Catch:{ IOException -> 0x00ea }
        r10.append(r11);	 Catch:{ IOException -> 0x00ea }
        r11 = r9.file;	 Catch:{ IOException -> 0x00ea }
        r10.append(r11);	 Catch:{ IOException -> 0x00ea }
        r10 = r10.toString();	 Catch:{ IOException -> 0x00ea }
        r8.<init>(r10);	 Catch:{ IOException -> 0x00ea }
        r10 = r8.exists();	 Catch:{ IOException -> 0x00ea }
        if (r10 == 0) goto L_0x00ae;
    L_0x008c:
        r10 = r8.length();	 Catch:{ IOException -> 0x00ea }
        r12 = 1;
        r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1));
        if (r14 >= 0) goto L_0x0097;
    L_0x0096:
        goto L_0x00ae;
    L_0x0097:
        r10 = r15.mDownloadSzie;	 Catch:{ IOException -> 0x00ea }
        r12 = r8.length();	 Catch:{ IOException -> 0x00ea }
        r10 = r10 + r12;
        r15.mDownloadSzie = r10;	 Catch:{ IOException -> 0x00ea }
        r10 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
        if (r10 != 0) goto L_0x002b;
    L_0x00a4:
        r7 = r8.length();	 Catch:{ IOException -> 0x00ea }
        r7 = (float) r7;	 Catch:{ IOException -> 0x00ea }
        r8 = r9.seconds;	 Catch:{ IOException -> 0x00ea }
        r7 = r7 / r8;
        goto L_0x002b;
    L_0x00ae:
        r8 = r15.mapNeedDown;	 Catch:{ IOException -> 0x00ea }
        r10 = r9.file;	 Catch:{ IOException -> 0x00ea }
        r8.put(r10, r9);	 Catch:{ IOException -> 0x00ea }
        goto L_0x002b;
    L_0x00b7:
        r9 = "#";
        r9 = r8.startsWith(r9);	 Catch:{ IOException -> 0x00ea }
        if (r9 != 0) goto L_0x002b;
    L_0x00bf:
        r6 = "m3u8格式错误";
        android.util.Log.w(r6, r8);	 Catch:{ IOException -> 0x00ea }
        r6 = 1;
        goto L_0x00c7;
    L_0x00c6:
        r6 = 0;
    L_0x00c7:
        r2.close();	 Catch:{ IOException -> 0x00ea }
        if (r6 == 0) goto L_0x00cd;
    L_0x00cc:
        return r3;
    L_0x00cd:
        r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
        if (r0 <= 0) goto L_0x00d9;
    L_0x00d1:
        r8 = r15.mTotalSeconds;	 Catch:{ IOException -> 0x00ea }
        r0 = (float) r8;	 Catch:{ IOException -> 0x00ea }
        r7 = r7 * r0;
        r6 = (long) r7;	 Catch:{ IOException -> 0x00ea }
        r15.mTotalSize = r6;	 Catch:{ IOException -> 0x00ea }
    L_0x00d9:
        r0 = r15.mapNeedDown;	 Catch:{ IOException -> 0x00ea }
        r0 = r0.size();	 Catch:{ IOException -> 0x00ea }
        if (r0 > 0) goto L_0x00e9;
    L_0x00e1:
        r6 = r15.mDownloadSzie;	 Catch:{ IOException -> 0x00ea }
        r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1));
        if (r0 <= 0) goto L_0x00e8;
    L_0x00e7:
        goto L_0x00e9;
    L_0x00e8:
        return r3;
    L_0x00e9:
        return r1;
    L_0x00ea:
        r0 = move-exception;
        r0.printStackTrace();
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.m3u8download.M3u8Down.parseIndex():boolean");
    }

    public synchronized void downM3u8File() throws IOException {
        File file = new File(getM3u8FilePath());
        if (file.exists()) {
            sendMessage(15, Boolean.valueOf(true), 0);
        } else {
            HttpUtil.getInstance().downFile(this.mM3u8Url, new M3u8Down$1(this, file));
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void start() throws java.io.IOException {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4.mPauseCount;	 Catch:{ all -> 0x0043 }
        if (r0 <= 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r4);
        return;
    L_0x0007:
        r0 = r4.mListener;	 Catch:{ all -> 0x0043 }
        r1 = r4.downloadInfo;	 Catch:{ all -> 0x0043 }
        r1 = r1.getDownloadData();	 Catch:{ all -> 0x0043 }
        r1 = r1.getId();	 Catch:{ all -> 0x0043 }
        r0.onStart(r1);	 Catch:{ all -> 0x0043 }
        r0 = -2;
        r4.stopBackDownState = r0;	 Catch:{ all -> 0x0043 }
        r0 = r4.getM3u8FilePath();	 Catch:{ all -> 0x0043 }
        r1 = new java.io.File;	 Catch:{ all -> 0x0043 }
        r1.<init>(r0);	 Catch:{ all -> 0x0043 }
        r0 = r1.exists();	 Catch:{ all -> 0x0043 }
        if (r0 == 0) goto L_0x0033;
    L_0x0028:
        r0 = 8;
        r1 = 0;
        r2 = java.lang.Integer.valueOf(r1);	 Catch:{ all -> 0x0043 }
        r4.sendMessage(r0, r2, r1);	 Catch:{ all -> 0x0043 }
        goto L_0x0041;
    L_0x0033:
        r0 = com.seven.movie.commonsdk.utils.HttpUtil.getInstance();	 Catch:{ all -> 0x0043 }
        r2 = r4.mM3u8Url;	 Catch:{ all -> 0x0043 }
        r3 = new com.seven.movie.cachemovie.m3u8download.M3u8Down$2;	 Catch:{ all -> 0x0043 }
        r3.<init>(r4, r1);	 Catch:{ all -> 0x0043 }
        r0.downFile(r2, r3);	 Catch:{ all -> 0x0043 }
    L_0x0041:
        monitor-exit(r4);
        return;
    L_0x0043:
        r0 = move-exception;
        monitor-exit(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.m3u8download.M3u8Down.start():void");
    }

    public void pause() {
        if (this.mPauseCount <= 0) {
            int i = 0;
            this.mPauseCount = 0;
            while (i < 2) {
                if (this.mAliveThread[i]) {
                    this.mPauseCount++;
                }
                i++;
            }
        }
    }

    public void delete() {
        pause();
        this.downloadInfo._delete(new File(this.mRootPath));
    }

    private void sendMessage(int i, Object obj, int i2) {
        Message message = new Message();
        message.what = i;
        message.obj = obj;
        message.arg1 = i2;
        sendMessage(message);
    }

    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (this.mListener != null) {
            int i = message.what;
            if (i != 1) {
                int i2 = 0;
                if (i == 2) {
                    this.mAliveThread[message.arg1] = false;
                    if (isAlive() == null) {
                        downFinish();
                    }
                } else if (i == 3) {
                    this.mAliveThread[message.arg1] = false;
                    if (isAlive() == null) {
                        this.downloadInfo.save(false);
                        resetValue();
                        message = this.mListener;
                        if (message != null) {
                            message.onPause(this.downloadInfo.getDownloadData());
                        }
                    }
                } else if (i == 7) {
                    downFailed(M3U8_DOWN_ERROR);
                } else if (i != 8) {
                    String obj;
                    M3u8 m3u8;
                    switch (i) {
                        case 11:
                            obj = message.obj.toString();
                            if (!this.mapNeedDown.containsKey(obj)) {
                                this.mAliveThread[message.arg1] = false;
                                Log.w("MH警告", String.format("找不到对应ts数据,%s", new Object[]{message.obj.toString()}));
                                break;
                            }
                            this.mapNeedDown.remove(obj);
                            getTsFileLenght(message.arg1);
                            break;
                        case 12:
                            obj = message.obj.toString();
                            if (this.mapNeedDown.containsKey(obj)) {
                                this.lock.lock();
                                m3u8 = (M3u8) this.mapNeedDown.get(obj);
                                m3u8.state = M3u8.STATE_NULL;
                                this.mapNeedDown.put(obj, m3u8);
                                this.lock.unlock();
                            }
                            this.mAliveThread[message.arg1] = false;
                            if (isAlive() == null) {
                                this.mPauseCount = 0;
                                downFailed(TS_DOWN_ERROR);
                                break;
                            }
                            break;
                        case 13:
                            obj = message.obj.toString();
                            if (this.mapNeedDown.containsKey(obj)) {
                                this.lock.lock();
                                m3u8 = (M3u8) this.mapNeedDown.get(obj);
                                m3u8.state = M3u8.STATE_NULL;
                                this.mapNeedDown.put(obj, m3u8);
                                this.lock.unlock();
                            }
                            boolean[] zArr = this.mAliveThread;
                            int i3 = message.arg1;
                            zArr[i3] = false;
                            getTsFileLenght(i3);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("重启缓存thread == ");
                            stringBuilder.append(message.arg1);
                            stringBuilder.append(" bool ==== ");
                            stringBuilder.append(this.mAliveThread[message.arg1]);
                            Log.e("down error", stringBuilder.toString());
                            break;
                        case 14:
                            downFailed(M3U8_DOWN_ERROR);
                            break;
                        case 15:
                            this.mListener.onM3u8DownFinished(this.downloadInfo.getDownloadData().getId(), ((Boolean) message.obj).booleanValue());
                            break;
                        default:
                            break;
                    }
                } else if (parseIndex() == null) {
                    downFailed(M3U8_PARSE_ERROR);
                    message = new File(getM3u8FilePath());
                    if (message.exists()) {
                        message.delete();
                    }
                } else if (this.mapNeedDown.size() == null) {
                    downFinish();
                } else {
                    while (i2 < 2) {
                        getTsFileLenght(i2);
                        i2++;
                    }
                }
            } else {
                downProcess();
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void getTsFileLenght(int r9) {
        /*
        r8 = this;
        r0 = r8.lock;
        r0.lock();
        r0 = r8.mapNeedDown;
        r0 = r0.keySet();
        r0 = r0.iterator();
        r1 = 0;
        r2 = 0;
    L_0x0011:
        r3 = r0.hasNext();
        r4 = "";
        if (r3 == 0) goto L_0x003a;
    L_0x0019:
        r3 = r0.next();
        r3 = (java.lang.String) r3;
        r5 = r8.mapNeedDown;
        r5 = r5.get(r3);
        r5 = (com.seven.movie.cachemovie.m3u8download.M3u8) r5;
        r6 = r5.state;
        r7 = com.seven.movie.cachemovie.m3u8download.M3u8.STATE_NULL;
        if (r6 != r7) goto L_0x0037;
    L_0x002d:
        r0 = com.seven.movie.cachemovie.m3u8download.M3u8.STATE_DOWN;
        r5.state = r0;
        r0 = r8.mapNeedDown;
        r0.put(r3, r5);
        goto L_0x003b;
    L_0x0037:
        r2 = r2 + 1;
        goto L_0x0011;
    L_0x003a:
        r3 = r4;
    L_0x003b:
        r0 = r3.equals(r4);
        if (r0 == 0) goto L_0x0050;
    L_0x0041:
        if (r2 <= 0) goto L_0x0050;
    L_0x0043:
        r0 = r8.mapNeedDown;
        r0 = r0.size();
        if (r2 != r0) goto L_0x0050;
    L_0x004b:
        r0 = r8.mAliveThread;
        r0[r9] = r1;
        return;
    L_0x0050:
        r0 = r3.equals(r4);
        if (r0 == 0) goto L_0x005b;
    L_0x0056:
        r0 = 2;
        r8.sendMessage(r0, r4, r9);
        return;
    L_0x005b:
        r0 = r8.mAliveThread;
        r1 = 1;
        r0[r9] = r1;
        r0 = r8.lock;
        r0.unlock();
        r8.downTsFile(r3, r9);	 Catch:{ Exception -> 0x0069 }
        goto L_0x0072;
    L_0x0069:
        r0 = move-exception;
        r0.printStackTrace();
        r0 = 12;
        r8.sendMessage(r0, r3, r9);
    L_0x0072:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.m3u8download.M3u8Down.getTsFileLenght(int):void");
    }

    private void downTsFile(String str, int i) throws IOException {
        M3u8 m3u8 = (M3u8) this.mapNeedDown.get(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mBaseUrl);
        stringBuilder.append(m3u8.file);
        String stringBuilder2 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.mRootPath);
        stringBuilder.append(File.separator);
        stringBuilder.append(m3u8.cacheName);
        String stringBuilder3 = stringBuilder.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.mRootPath);
        stringBuilder4.append(File.separator);
        stringBuilder4.append(m3u8.file);
        String stringBuilder5 = stringBuilder4.toString();
        File file = new File(stringBuilder3);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        long length = (file.exists() && file.isFile()) ? file.length() : 0;
        long j = length;
        HttpUtil.getInstance().downloadFileByRange(stringBuilder2, j, -1, new M3u8Down$3(this, str, i, m3u8, file, j, stringBuilder5));
    }

    private void close(Closeable... closeableArr) {
        int length = closeableArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            try {
                if (closeableArr[i2] != null) {
                    closeableArr[i2].close();
                }
                i2++;
            } catch (IOException e) {
                e.printStackTrace();
                while (i < length) {
                    closeableArr[i] = null;
                    i++;
                }
                return;
            } catch (Throwable th) {
                while (i < length) {
                    closeableArr[i] = null;
                    i++;
                }
            }
        }
        while (i < length) {
            closeableArr[i] = null;
            i++;
        }
    }

    private void downFailed(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("");
        Log.e("failed error type ", stringBuilder.toString());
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
            currentTimeMillis = this.mDownloadSzie;
            for (int i = 0; i < 2; i++) {
                currentTimeMillis = (long) (((float) currentTimeMillis) + this.mTsDownloadSize[i]);
            }
            DownloadData downloadData = this.downloadInfo.getDownloadData();
            downloadData.setSpeed(currentTimeMillis - downloadData.getDownloadSize());
            downloadData.setDownloadSize(currentTimeMillis);
            DownloadInfo downloadInfo = this.downloadInfo;
            if (downloadInfo != null) {
                downloadInfo.setDownloadedSize(currentTimeMillis);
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
            M3u8 m3u8 = (M3u8) this.mapNeedDown.get(str);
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
        byte[] bArr2 = new byte[(bArr.length - i)];
        for (int i2 = 0; i2 < bArr.length - i; i2++) {
            bArr2[i2] = bArr[i + i2];
        }
        return bArr2;
    }
}
