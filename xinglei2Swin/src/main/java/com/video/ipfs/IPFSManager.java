package com.video.ipfs;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.video.ipfs.entity.IpfsInfo;
import com.video.ipfs.utils.NetworkUtils;
import com.video.ipfs.utils.VideoUrlUtils;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.callback.ResultCallBack;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class IPFSManager {
    public static final int NETWORK_LINE_AUTO_CDN_P2P = 1;
    public static final int NETWORK_LINE_CDN = 2;
    public static final int NETWORK_LINE_P2P = 3;
    private static final int TYPE_VIDEO_LABEL = 0;
    private static final int TYPE_VIDEO_URL = 1;
    private static IPFSManager instance;
    private Map<String, IpfsInfo> curVideoHostMap = new HashMap();
    public IpfsInfo currentIpfsInfo;
    private int defaultNetworkLine = 2;
    private boolean isDebug = false;
    private boolean isInit = false;
    private int networkLine = 2;

    public static IPFSManager getInstance() {
        if (instance == null) {
            instance = new IPFSManager();
        }
        return instance;
    }

    public void initSDK(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            this.isInit = null;
            return;
        }
        IpfsSDK.getInstance().init(context, str, str2, str3);
        this.isInit = true;
        LogUtil.setLogLevel(1);
    }

    public void initSDK(Context context, String str, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            this.isInit = null;
            return;
        }
        IpfsSDK.getInstance().init(context, str, str2, str3);
        this.isInit = true;
        this.isDebug = z;
        if (z) {
            LogUtil.setLogLevel(1);
        } else {
            LogUtil.setLogLevel(5);
        }
    }

    public String getIPFSVersion() {
        return IpfsSDK.getInstance().getVersion();
    }

    public void setDefaultNetLine(int i) {
        this.networkLine = i;
        this.defaultNetworkLine = i;
    }

    public boolean isCDN() {
        return this.networkLine == 2;
    }

    public void switchNetLine(int i) {
        if (this.isInit) {
            this.networkLine = i;
            if (i == 1) {
                IpfsSDK.getInstance().setCdnAutoEnable(true);
            } else if (i != 2) {
                if (i == 3) {
                    IpfsSDK.getInstance().setCdnAutoEnable(false);
                }
            }
        }
    }

    public int fetchNetLine(String str) {
        if (this.networkLine == 2) {
            return 2;
        }
        try {
            str = fetchIpfs(str);
            if (str == null) {
                return 1;
            }
            str = str.getIpfsVideoUrl();
            if (TextUtils.isEmpty(str)) {
                return 1;
            }
            str = IpfsSDK.getInstance().getWorkMode(str);
            if (str != null && str == 1) {
                return 3;
            }
            return 1;
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private IpfsInfo fetchIpfs(String str) {
        str = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        IpfsInfo ipfsInfo = (IpfsInfo) this.curVideoHostMap.get(str);
        if (ipfsInfo == null) {
            return null;
        }
        return ipfsInfo;
    }

    public void addMovie(String str, String str2) {
        if (this.isInit) {
            this.networkLine = this.defaultNetworkLine;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                IpfsInfo ipfsInfo = new IpfsInfo();
                ipfsInfo.setHasIpfs(false);
                ipfsInfo.setVideoLabel(str);
                ipfsInfo.setOriginVideoUrl(str2);
                str = VideoUrlUtils.getMovieId(str2);
                if (TextUtils.isEmpty(str) == null) {
                    ipfsInfo.setVideoId(str);
                    this.curVideoHostMap.put(str, ipfsInfo);
                }
            }
        }
    }

    public boolean hasIpfs(String str) {
        if (!this.isInit || TextUtils.isEmpty(str)) {
            return false;
        }
        str = VideoUrlUtils.getMovieId(str);
        if (!this.curVideoHostMap.containsKey(str)) {
            return false;
        }
        IpfsInfo ipfsInfo = (IpfsInfo) this.curVideoHostMap.get(str);
        if (ipfsInfo == null) {
            return false;
        }
        return ipfsInfo.isHasIpfs();
    }

    public void removeMovie(String str) {
        if (this.isInit && !TextUtils.isEmpty(str)) {
            if (this.curVideoHostMap.containsKey(VideoUrlUtils.getMovieId(str))) {
                stopForUrl(str);
            }
            IpfsSDK.getInstance().stopAll();
        }
    }

    public void stopForUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = fetchIpfs(str);
            if (str != null) {
                str = str.getIpfsVideoUrl();
                if (!TextUtils.isEmpty(str)) {
                    IpfsSDK.getInstance().stop(str);
                }
            }
        }
    }

    public void changeCdn(String str) {
        if (this.isInit && !TextUtils.isEmpty(str)) {
            String movieId = VideoUrlUtils.getMovieId(str);
            if (this.curVideoHostMap.containsKey(movieId)) {
                stopForUrl(str);
                this.currentIpfsInfo = (IpfsInfo) this.curVideoHostMap.get(movieId);
                this.curVideoHostMap.clear();
            }
            IpfsSDK.getInstance().stopAll();
        }
    }

    public void changeIpfs() {
        IpfsInfo ipfsInfo = this.currentIpfsInfo;
        if (ipfsInfo != null) {
            addMovie(this.currentIpfsInfo.getVideoLabel(), ipfsInfo.getOriginVideoUrl());
        }
    }

    public String getTsUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        CharSequence movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId)) {
            return str;
        }
        IpfsInfo ipfsInfo = (IpfsInfo) this.curVideoHostMap.get(movieId);
        if (ipfsInfo == null) {
            return str;
        }
        Object hostUrl = ipfsInfo.getHostUrl();
        if (TextUtils.isEmpty(hostUrl) || !ipfsInfo.isHasIpfs()) {
            return str;
        }
        str = VideoUrlUtils.generateFileName(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(hostUrl);
        stringBuilder.append("/");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public String getM3u8Url(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        CharSequence movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId)) {
            return str;
        }
        IpfsInfo ipfsInfo = (IpfsInfo) this.curVideoHostMap.get(movieId);
        if (ipfsInfo == null || !ipfsInfo.isHasIpfs()) {
            return str;
        }
        Object ipfsVideoUrl = ipfsInfo.getIpfsVideoUrl();
        return TextUtils.isEmpty(ipfsVideoUrl) ? str : ipfsVideoUrl;
    }

    public boolean registerForLabel(String str) {
        if (TextUtils.isEmpty(str) || !VideoUrlUtils.isM3U8(str)) {
            return false;
        }
        CharSequence movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId)) {
            return false;
        }
        IpfsInfo ipfsInfo = (IpfsInfo) this.curVideoHostMap.get(movieId);
        if (ipfsInfo == null) {
            return false;
        }
        Object videoLabel = ipfsInfo.getVideoLabel();
        if (TextUtils.isEmpty(videoLabel)) {
            return false;
        }
        IpfsSDK.getInstance().stopAll();
        try {
            fetchIPFSUrl(videoLabel, str, ipfsInfo);
            return ipfsInfo.isHasIpfs();
        } catch (String str2) {
            str2.printStackTrace();
            return false;
        }
    }

    private void putVideoHost(IpfsInfo ipfsInfo) {
        if (ipfsInfo != null && ipfsInfo.isHasIpfs() && !TextUtils.isEmpty(ipfsInfo.getHostUrl())) {
            CharSequence rootUrl = getRootUrl(ipfsInfo.getOriginVideoUrl());
            if (!TextUtils.isEmpty(rootUrl)) {
                this.curVideoHostMap.put(rootUrl, ipfsInfo);
            }
        }
    }

    private String getLocalIP() {
        if (this.isInit) {
            return NetworkUtils.getIPAddress(true);
        }
        return "";
    }

    private String getIPFSHost(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str) && this.isInit) {
            return getRootUrl(str);
        }
        return str2;
    }

    private String getRootUrl(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    private String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        String str2 = "";
        if (lastIndexOf3 != -1) {
            if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2) {
                str2 = str.substring(lastIndexOf2 + 1, lastIndexOf3);
            }
            return str2;
        }
        if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2 && (lastIndexOf + 2) + 8 > str.length()) {
            str2 = str.substring(lastIndexOf2 + 1, str.length());
        }
        return str2;
    }

    private String getUrlFile(String str) {
        try {
            return new URL(str).getFile();
        } catch (String str2) {
            str2.printStackTrace();
            return "";
        }
    }

    public void fetchIPFSUrl(String str, String str2, IpfsInfo ipfsInfo) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        final String str3 = str;
        final String str4 = str2;
        final IpfsInfo ipfsInfo2 = ipfsInfo;
        final CountDownLatch countDownLatch2 = countDownLatch;
        IpfsSDK.getInstance().getVodResourceUrl(str, str2, 30, new ResultCallBack() {
            public void onResult(String str, int i, String str2) {
                if (IPFSManager.this.isDebug) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("url:");
                    stringBuilder.append(str);
                    stringBuilder.append(",code:");
                    stringBuilder.append(i);
                    stringBuilder.append(",msg:");
                    stringBuilder.append(str2);
                    stringBuilder.append(",videoLabel:");
                    stringBuilder.append(str3);
                    stringBuilder.append(",videoUrl:");
                    stringBuilder.append(str4);
                    Log.i("AAA", stringBuilder.toString());
                }
                if (i == 0) {
                    if (TextUtils.isEmpty(str) != 0) {
                        ipfsInfo2.setHasIpfs(false);
                    }
                    if (str.contains("127.0.0.1") == 0) {
                        ipfsInfo2.setHasIpfs(false);
                    }
                    i = VideoUrlUtils.getRootUrl(str);
                    if (TextUtils.isEmpty(i)) {
                        ipfsInfo2.setHasIpfs(false);
                    }
                    ipfsInfo2.setHasIpfs(true);
                    ipfsInfo2.setIpfsVideoUrl(str);
                    ipfsInfo2.setHostUrl(i);
                } else {
                    ipfsInfo2.setHasIpfs(false);
                }
                countDownLatch2.countDown();
            }
        });
        countDownLatch.await();
    }

    public int getNetworkLine() {
        return this.networkLine;
    }

    public void release() {
        this.isInit = false;
        IpfsSDK.getInstance().stopAll();
        IpfsSDK.getInstance().release();
    }

    public boolean isInit() {
        return this.isInit;
    }
}
