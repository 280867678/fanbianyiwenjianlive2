package com.arialyy.aria.m3u8;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.arialyy.aria.core.AriaConfig;
import com.arialyy.aria.core.common.CompleteInfo;
import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.M3U8Entity;
import com.arialyy.aria.core.loader.IInfoTask;
import com.arialyy.aria.core.loader.ILoaderVisitor;
import com.arialyy.aria.core.processor.IBandWidthUrlConverter;
import com.arialyy.aria.core.processor.IKeyUrlConverter;
import com.arialyy.aria.exception.AriaM3U8Exception;
import com.arialyy.aria.http.ConnectionHelp;
import com.arialyy.aria.http.HttpTaskOption;
import com.arialyy.aria.util.ALog;
import com.arialyy.aria.util.CheckUtil;
import com.arialyy.aria.util.CommonUtil;
import com.arialyy.aria.util.FileUtil;
import com.arialyy.aria.util.Regular;
import com.just.agentweb.AgentWebPermissions;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class M3U8InfoTask implements IInfoTask {
    public static final String M3U8_INDEX_FORMAT = "%s.index";
    private IInfoTask.Callback mCallback;
    private DownloadEntity mEntity;
    private HttpTaskOption mHttpOption;
    private M3U8TaskOption mM3U8Option;
    private DTaskWrapper mTaskWrapper;
    private OnGetLivePeerCallback onGetPeerCallback;
    private final String TAG = "M3U8InfoThread";
    private boolean isStop = false;
    private int mConnectTimeOut = AriaConfig.getInstance().getDConfig().getConnectTimeOut();

    /* loaded from: classes.dex */
    public interface OnGetLivePeerCallback {
        void onGetPeer(String str, String str2);
    }

    public M3U8InfoTask(DTaskWrapper dTaskWrapper) {
        boolean z = false;
        this.mTaskWrapper = dTaskWrapper;
        this.mEntity = dTaskWrapper.mo26604getEntity();
        this.mHttpOption = (HttpTaskOption) dTaskWrapper.getTaskOption();
        this.mM3U8Option = (M3U8TaskOption) dTaskWrapper.getM3u8Option();
        this.mEntity.getM3U8Entity().setLive(this.mTaskWrapper.getRequestType() == 8 ? true : z);
    }

    private void addIndexInfo(boolean z, FileOutputStream fileOutputStream, String str) {
        if (!z) {
            return;
        }
        fileOutputStream.write(str.concat("\r\n").getBytes(Charset.forName("UTF-8")));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7 A[Catch: IOException -> 0x00a3, TRY_LEAVE, TryCatch #3 {IOException -> 0x00a3, blocks: (B:48:0x009f, B:41:0x00a7), top: B:47:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void downloadKey(String str, M3U8Entity m3U8Entity) {
        HttpURLConnection httpURLConnection;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(m3U8Entity.keyPath);
                if (file.exists()) {
                    return;
                }
                ALog.m14629d("M3U8InfoThread", "密钥不存在，下载密钥");
                FileUtil.createFile(file);
                IKeyUrlConverter keyUrlConverter = this.mM3U8Option.getKeyUrlConverter();
                String str2 = m3U8Entity.keyUrl;
                if (keyUrlConverter != null) {
                    str2 = keyUrlConverter.convert(this.mEntity.getUrl(), str, str2);
                }
                if (TextUtils.isEmpty(str2)) {
                    ALog.m14628e("M3U8InfoThread", "m3u8密钥key url 为空");
                    return;
                }
                HttpURLConnection handleConnection = ConnectionHelp.handleConnection(ConnectionHelp.handleUrl(str2, this.mHttpOption), this.mHttpOption);
                try {
                    ConnectionHelp.setConnectParam(this.mHttpOption, handleConnection);
                    handleConnection.setConnectTimeout(this.mConnectTimeOut);
                    handleConnection.connect();
                    InputStream convertInputStream = ConnectionHelp.convertInputStream(handleConnection);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = convertInputStream.read(bArr);
                            if (read == -1) {
                                fileOutputStream2.close();
                                handleConnection.disconnect();
                                return;
                            }
                            fileOutputStream2.write(bArr, 0, read);
                        }
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        Exception exc = e;
                        httpURLConnection = handleConnection;
                        e = exc;
                        try {
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                            httpURLConnection.disconnect();
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    throw th;
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        Throwable th3 = th;
                        httpURLConnection = handleConnection;
                        th = th3;
                        if (fileOutputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Exception e5) {
            e = e5;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    private void failDownload(String str, boolean z) {
        if (this.isStop) {
            return;
        }
        this.mCallback.onFail(this.mEntity, new AriaM3U8Exception(str), z);
    }

    private int getBandWidth(String str) {
        Matcher matcher = Pattern.compile(Regular.BANDWIDTH).matcher(str);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group());
        }
        return 0;
    }

    private void getKeyInfo(String str, String str2) {
        String[] split = str2.substring(str2.indexOf(":") + 1).split(",");
        M3U8Entity m3U8Entity = this.mEntity.getM3U8Entity();
        for (String str3 : split) {
            if (str3.startsWith("METHOD")) {
                m3U8Entity.method = str3.split("=")[1];
            } else if (str3.startsWith("URI")) {
                m3U8Entity.keyUrl = str3.substring(str3.indexOf("=") + 1).replaceAll("\"", "");
                m3U8Entity.keyPath = ((M3U8TaskOption) this.mTaskWrapper.getM3u8Option()).getKeyPath() == null ? new File(this.mEntity.getFilePath()).getParent() + "/" + CommonUtil.getStrMd5(m3U8Entity.keyUrl) + ".key" : ((M3U8TaskOption) this.mTaskWrapper.getM3u8Option()).getKeyPath();
            } else if (str3.startsWith("IV")) {
                m3U8Entity.f13542iv = str3.split("=")[1];
            } else if (str3.startsWith("KEYFORMAT")) {
                m3U8Entity.keyFormat = str3.split("=")[1];
            } else if (str3.startsWith("KEYFORMATVERSIONS")) {
                m3U8Entity.keyFormatVersion = str3.split("=")[1];
            }
        }
        downloadKey(str, m3U8Entity);
    }

    private void handleBandWidth(HttpURLConnection httpURLConnection, String str) {
        IBandWidthUrlConverter bandWidthDefConverter = this.mM3U8Option.isUseDefConvert() ? new BandWidthDefConverter() : this.mM3U8Option.getBandWidthUrlConverter();
        if (bandWidthDefConverter != null) {
            str = bandWidthDefConverter.convert(this.mEntity.getUrl(), str);
            if (!str.startsWith("http")) {
                failDownload(String.format("码率转换器转换后的url地址无效，转换后的url：%s", str), false);
                return;
            }
        } else {
            ALog.m14629d("M3U8InfoThread", "没有设置码率转换器");
        }
        this.mM3U8Option.setBandWidthUrl(str);
        ALog.m14629d("M3U8InfoThread", String.format("新码率url：%s", str));
        String headerField = httpURLConnection.getHeaderField("Set-Cookie");
        httpURLConnection.disconnect();
        HttpURLConnection handleConnection = ConnectionHelp.handleConnection(ConnectionHelp.handleUrl(str, this.mHttpOption), this.mHttpOption);
        ConnectionHelp.setConnectParam(this.mHttpOption, handleConnection);
        handleConnection.setRequestProperty("Cookie", headerField);
        handleConnection.setConnectTimeout(this.mConnectTimeOut);
        handleConnection.connect();
        handleConnect(str, handleConnection);
        handleConnection.disconnect();
    }

    private void handleConnect(String str, HttpURLConnection httpURLConnection) {
        String str2;
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode != 200) {
            if (responseCode == 302 || responseCode == 301 || responseCode == 303 || responseCode == 201 || responseCode == 307) {
                handleUrlReTurn(httpURLConnection, httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION));
                return;
            } else if (responseCode < 400) {
                failDownload(String.format("不支持的响应，code: %s", Integer.valueOf(responseCode)), true);
                return;
            } else {
                failDownload("下载失败错误，错误码：" + responseCode, false);
                return;
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(ConnectionHelp.convertInputStream(httpURLConnection)));
        String readLine = bufferedReader.readLine();
        if (TextUtils.isEmpty(readLine) || !readLine.equalsIgnoreCase("#EXTM3U")) {
            str2 = "读取M3U8信息失败，读取不到#EXTM3U标签";
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = this.mTaskWrapper.getRequestType() == 8;
            boolean isGenerateIndexFile = ((M3U8TaskOption) this.mTaskWrapper.getM3u8Option()).isGenerateIndexFile();
            FileOutputStream fileOutputStream = null;
            if (isGenerateIndexFile) {
                String format = String.format(M3U8_INDEX_FORMAT, this.mEntity.getFilePath());
                File file = new File(format);
                if (!file.exists()) {
                    FileUtil.createFile(format);
                }
                fileOutputStream = new FileOutputStream(file);
                ALog.m14629d("M3U8InfoThread", readLine);
                addIndexInfo(true, fileOutputStream, readLine);
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null || this.isStop) {
                    break;
                }
                ALog.m14629d("M3U8InfoThread", readLine2);
                if (readLine2.startsWith("#EXT-X-ENDLIST")) {
                    addIndexInfo(isGenerateIndexFile && !z, fileOutputStream, readLine2);
                } else if (readLine2.startsWith("#EXTINF")) {
                    String readLine3 = bufferedReader.readLine();
                    if (z) {
                        OnGetLivePeerCallback onGetLivePeerCallback = this.onGetPeerCallback;
                        if (onGetLivePeerCallback != null) {
                            onGetLivePeerCallback.onGetPeer(readLine3, readLine2);
                        }
                    } else {
                        arrayList.add(readLine3);
                    }
                    ALog.m14629d("M3U8InfoThread", readLine3);
                    addIndexInfo(isGenerateIndexFile && !z, fileOutputStream, readLine2);
                    addIndexInfo(isGenerateIndexFile && !z, fileOutputStream, readLine3);
                } else if (readLine2.startsWith("#EXT-X-STREAM-INF")) {
                    addIndexInfo(isGenerateIndexFile, fileOutputStream, readLine2);
                    int bandWidth = this.mM3U8Option.getBandWidth();
                    int bandWidth2 = getBandWidth(readLine2);
                    if (bandWidth == 0 || bandWidth2 == bandWidth) {
                        handleBandWidth(httpURLConnection, bufferedReader.readLine());
                        return;
                    } else {
                        failDownload(String.format("【%s】码率不存在", Integer.valueOf(bandWidth)), false);
                        return;
                    }
                } else {
                    boolean startsWith = readLine2.startsWith("#EXT-X-KEY");
                    addIndexInfo(isGenerateIndexFile, fileOutputStream, readLine2);
                    if (startsWith) {
                        getKeyInfo(str, readLine2);
                    }
                }
            }
            if (z || !arrayList.isEmpty()) {
                if (!z && this.mEntity.getM3U8Entity().getPeerNum() == 0) {
                    this.mEntity.getM3U8Entity().setPeerNum(arrayList.size());
                    this.mEntity.getM3U8Entity().update();
                }
                CompleteInfo completeInfo = new CompleteInfo();
                completeInfo.obj = arrayList;
                onSucceed(completeInfo);
                if (fileOutputStream == null) {
                    return;
                }
                fileOutputStream.close();
                return;
            }
            str2 = String.format("获取M3U8下载地址列表失败，url: %s", this.mEntity.getUrl());
        }
        failDownload(str2, false);
    }

    private void handleUrlReTurn(HttpURLConnection httpURLConnection, String str) {
        ALog.m14629d("M3U8InfoThread", "30x跳转，新url为【" + str + "】");
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("null")) {
            IInfoTask.Callback callback = this.mCallback;
            if (callback == null) {
                return;
            }
            callback.onFail(this.mEntity, new AriaM3U8Exception("获取重定向链接失败"), false);
            return;
        }
        if (str.startsWith("/")) {
            Uri parse = Uri.parse(this.mEntity.getUrl());
            str = parse.getHost() + str;
        }
        if (!CheckUtil.checkUrl(str)) {
            failDownload("下载失败，重定向url错误", false);
            return;
        }
        this.mHttpOption.setRedirectUrl(str);
        this.mEntity.setRedirect(true);
        this.mEntity.setRedirectUrl(str);
        String headerField = httpURLConnection.getHeaderField("Set-Cookie");
        httpURLConnection.disconnect();
        HttpURLConnection handleConnection = ConnectionHelp.handleConnection(ConnectionHelp.handleUrl(str, this.mHttpOption), this.mHttpOption);
        ConnectionHelp.setConnectParam(this.mHttpOption, handleConnection);
        handleConnection.setRequestProperty("Cookie", headerField);
        handleConnection.setConnectTimeout(this.mConnectTimeOut);
        handleConnection.connect();
        handleConnect(str, handleConnection);
        handleConnection.disconnect();
    }

    private void onSucceed(CompleteInfo completeInfo) {
        if (this.isStop) {
            return;
        }
        this.mCallback.onSucceed(this.mEntity.getKey(), completeInfo);
    }

    @Override // com.arialyy.aria.core.loader.ILoaderComponent
    public void accept(ILoaderVisitor iLoaderVisitor) {
        iLoaderVisitor.addComponent(this);
    }

    public void cancel() {
        this.isStop = true;
    }

    @Override // com.arialyy.aria.core.loader.IInfoTask, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        TrafficStats.setThreadStatsTag(UUID.randomUUID().toString().hashCode());
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnection = ConnectionHelp.handleConnection(ConnectionHelp.handleUrl(this.mEntity.getUrl(), this.mHttpOption), this.mHttpOption);
                ConnectionHelp.setConnectParam(this.mHttpOption, httpURLConnection);
                httpURLConnection.setConnectTimeout(this.mConnectTimeOut);
                httpURLConnection.connect();
                handleConnect(this.mEntity.getUrl(), httpURLConnection);
            } catch (IOException e) {
                failDownload(e.getMessage(), false);
                if (httpURLConnection == null) {
                    return;
                }
            }
            httpURLConnection.disconnect();
        } catch (Throwable th) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    @Override // com.arialyy.aria.core.loader.IInfoTask
    public void setCallback(IInfoTask.Callback callback) {
        this.mCallback = callback;
    }

    public void setOnGetPeerCallback(OnGetLivePeerCallback onGetLivePeerCallback) {
        this.onGetPeerCallback = onGetLivePeerCallback;
    }

    public void setStop(boolean z) {
        this.isStop = z;
    }

    public void stop() {
        this.isStop = true;
    }
}
