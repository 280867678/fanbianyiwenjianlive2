package com.bytedance.pangle;

import com.bytedance.pangle.download.IDownloaderProvider;
import com.bytedance.pangle.log.IZeusLogger;
import com.bytedance.pangle.log.IZeusReporter;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class GlobalParam {
    private static GlobalParam mInstance;
    private boolean mCheckPermission;
    private File mDownloadDir;
    private IDownloaderProvider mDownloaderProvider;
    private boolean mFastDex2oat;
    private String mHostUrl;
    private IZeusLogger mLogger;
    private IZeusReporter mReporter;
    private boolean hasInit = false;
    private boolean mDebug = true;
    private boolean mCloseDefaultReport = true;
    private int mInstallThreads = 4;
    private boolean mCheckMatchHostAbi = true;
    private Map<String, String> mRequestHeader = new HashMap();

    public static GlobalParam getInstance() {
        if (mInstance == null) {
            synchronized (GlobalParam.class) {
                if (mInstance == null) {
                    mInstance = new GlobalParam();
                }
            }
        }
        return mInstance;
    }

    public void setDebug(boolean z) {
        ensureInit();
        this.mDebug = z;
    }

    public void setHostUrl(String str) {
        ensureInit();
        this.mHostUrl = str;
    }

    public void setReporter(IZeusReporter iZeusReporter) {
        ensureInit();
        this.mReporter = iZeusReporter;
    }

    public void setLogger(IZeusLogger iZeusLogger) {
        ensureInit();
        this.mLogger = iZeusLogger;
    }

    public void setCloseDefaultReport(boolean z) {
        ensureInit();
        this.mCloseDefaultReport = z;
    }

    public void setDownloadDir(File file) {
        ensureInit();
        this.mDownloadDir = file;
    }

    public void setInstallThreads(int i) {
        ensureInit();
        this.mInstallThreads = i;
    }

    public void addRequestHeader(String str, String str2) {
        ensureInit();
        this.mRequestHeader.put(str, str2);
    }

    public void setDownloaderProvider(IDownloaderProvider iDownloaderProvider) {
        ensureInit();
        this.mDownloaderProvider = iDownloaderProvider;
    }

    public boolean checkMatchHostAbi() {
        return this.mCheckMatchHostAbi;
    }

    public void setCheckMatchHostAbi(boolean z) {
        this.mCheckMatchHostAbi = z;
    }

    public boolean checkPermission() {
        return this.mCheckPermission;
    }

    public void setCheckPermission(boolean z) {
        this.mCheckPermission = z;
    }

    public boolean isDebug() {
        return this.mDebug;
    }

    public boolean isFastDex2oat() {
        return this.mFastDex2oat;
    }

    public void setFastDex2oat(boolean z) {
        this.mFastDex2oat = z;
    }

    public int getInstallThreads() {
        return this.mInstallThreads;
    }

    public String getHostUrl() {
        return this.mHostUrl;
    }

    public IZeusReporter getReporter() {
        return this.mReporter;
    }

    public File getDownloadDir() {
        return this.mDownloadDir;
    }

    public IZeusLogger getLogger() {
        return this.mLogger;
    }

    public boolean isCloseDefaultReport() {
        return this.mCloseDefaultReport;
    }

    public Map<String, String> getRequestHeader() {
        return this.mRequestHeader;
    }

    public IDownloaderProvider getDownloaderProvider() {
        return this.mDownloaderProvider;
    }

    public void init() {
        this.hasInit = true;
    }

    private void ensureInit() {
        if (!this.hasInit) {
            return;
        }
        throw new RuntimeException();
    }
}
