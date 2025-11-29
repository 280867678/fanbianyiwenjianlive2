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

/* loaded from: classes13.dex */
public class IPFSManager {
    public static final int NETWORK_LINE_AUTO_CDN_P2P = 1;
    public static final int NETWORK_LINE_CDN = 2;
    public static final int NETWORK_LINE_P2P = 3;
    private static final int TYPE_VIDEO_LABEL = 0;
    private static final int TYPE_VIDEO_URL = 1;
    private static IPFSManager instance;
    public IpfsInfo currentIpfsInfo;
    private boolean isInit = false;
    private boolean isDebug = false;
    private int networkLine = 2;
    private int defaultNetworkLine = 2;
    private Map<String, IpfsInfo> curVideoHostMap = new HashMap();

    public static IPFSManager getInstance() {
        if (instance == null) {
            instance = new IPFSManager();
        }
        return instance;
    }

    public void initSDK(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            this.isInit = false;
            return;
        }
        IpfsSDK.getInstance().init(context, str, str2, str3);
        this.isInit = true;
        LogUtil.setLogLevel(1);
    }

    public void initSDK(Context context, String str, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            this.isInit = false;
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
            } else if (i != 2 && i == 3) {
                IpfsSDK.getInstance().setCdnAutoEnable(false);
            }
        }
    }

    public int fetchNetLine(String str) {
        IpfsInfo fetchIpfs;
        if (this.networkLine == 2) {
            return 2;
        }
        try {
            fetchIpfs = fetchIpfs(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (fetchIpfs == null) {
            return 1;
        }
        String ipfsVideoUrl = fetchIpfs.getIpfsVideoUrl();
        if (TextUtils.isEmpty(ipfsVideoUrl)) {
            return 1;
        }
        int workMode = IpfsSDK.getInstance().getWorkMode(ipfsVideoUrl);
        return (workMode != 0 && workMode == 1) ? 3 : 1;
    }

    private IpfsInfo fetchIpfs(String str) {
        IpfsInfo ipfsInfo;
        String movieId = VideoUrlUtils.getMovieId(str);
        if (!TextUtils.isEmpty(movieId) && (ipfsInfo = this.curVideoHostMap.get(movieId)) != null) {
            return ipfsInfo;
        }
        return null;
    }

    public void addMovie(String str, String str2) {
        if (this.isInit) {
            this.networkLine = this.defaultNetworkLine;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                IpfsInfo ipfsInfo = new IpfsInfo();
                ipfsInfo.setHasIpfs(false);
                ipfsInfo.setVideoLabel(str);
                ipfsInfo.setOriginVideoUrl(str2);
                String movieId = VideoUrlUtils.getMovieId(str2);
                if (!TextUtils.isEmpty(movieId)) {
                    ipfsInfo.setVideoId(movieId);
                    this.curVideoHostMap.put(movieId, ipfsInfo);
                }
            }
        }
    }

    public boolean hasIpfs(String str) {
        IpfsInfo ipfsInfo;
        if (!this.isInit || TextUtils.isEmpty(str)) {
            return false;
        }
        String movieId = VideoUrlUtils.getMovieId(str);
        if (!this.curVideoHostMap.containsKey(movieId) || (ipfsInfo = this.curVideoHostMap.get(movieId)) == null) {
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
        IpfsInfo fetchIpfs;
        if (!TextUtils.isEmpty(str) && (fetchIpfs = fetchIpfs(str)) != null) {
            String ipfsVideoUrl = fetchIpfs.getIpfsVideoUrl();
            if (!TextUtils.isEmpty(ipfsVideoUrl)) {
                IpfsSDK.getInstance().stop(ipfsVideoUrl);
            }
        }
    }

    public void changeCdn(String str) {
        if (this.isInit && !TextUtils.isEmpty(str)) {
            String movieId = VideoUrlUtils.getMovieId(str);
            if (this.curVideoHostMap.containsKey(movieId)) {
                stopForUrl(str);
                this.currentIpfsInfo = this.curVideoHostMap.get(movieId);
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
        IpfsInfo ipfsInfo;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId) || (ipfsInfo = this.curVideoHostMap.get(movieId)) == null) {
            return str;
        }
        String hostUrl = ipfsInfo.getHostUrl();
        if (TextUtils.isEmpty(hostUrl) || !ipfsInfo.isHasIpfs()) {
            return str;
        }
        String generateFileName = VideoUrlUtils.generateFileName(str);
        return hostUrl + "/" + generateFileName;
    }

    public String getM3u8Url(String str) {
        IpfsInfo ipfsInfo;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId) || (ipfsInfo = this.curVideoHostMap.get(movieId)) == null || !ipfsInfo.isHasIpfs()) {
            return str;
        }
        String ipfsVideoUrl = ipfsInfo.getIpfsVideoUrl();
        return TextUtils.isEmpty(ipfsVideoUrl) ? str : ipfsVideoUrl;
    }

    public boolean registerForLabel(String str) {
        IpfsInfo ipfsInfo;
        if (TextUtils.isEmpty(str) || !VideoUrlUtils.isM3U8(str)) {
            return false;
        }
        String movieId = VideoUrlUtils.getMovieId(str);
        if (TextUtils.isEmpty(movieId) || (ipfsInfo = this.curVideoHostMap.get(movieId)) == null) {
            return false;
        }
        String videoLabel = ipfsInfo.getVideoLabel();
        if (TextUtils.isEmpty(videoLabel)) {
            return false;
        }
        IpfsSDK.getInstance().stopAll();
        try {
            fetchIPFSUrl(videoLabel, str, ipfsInfo);
            return ipfsInfo.isHasIpfs();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void putVideoHost(IpfsInfo ipfsInfo) {
        if (ipfsInfo != null && ipfsInfo.isHasIpfs() && !TextUtils.isEmpty(ipfsInfo.getHostUrl())) {
            String rootUrl = getRootUrl(ipfsInfo.getOriginVideoUrl());
            if (!TextUtils.isEmpty(rootUrl)) {
                this.curVideoHostMap.put(rootUrl, ipfsInfo);
            }
        }
    }

    private String getLocalIP() {
        return !this.isInit ? "" : NetworkUtils.getIPAddress(true);
    }

    private String getIPFSHost(String str) {
        return (!TextUtils.isEmpty(str) && this.isInit) ? getRootUrl(str) : "";
    }

    private String getRootUrl(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    private String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        return lastIndexOf3 != -1 ? (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf3) : (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 8 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    private String getUrlFile(String str) {
        try {
            return new URL(str).getFile();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void fetchIPFSUrl(final String str, final String str2, final IpfsInfo ipfsInfo) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        IpfsSDK.getInstance().getVodResourceUrl(str, str2, 30, new ResultCallBack() { // from class: com.video.ipfs.IPFSManager.1
            @Override // com.zzz.ipfssdk.callback.ResultCallBack
            public void onResult(String str3, int i, String str4) {
                if (IPFSManager.this.isDebug) {
                    Log.i("AAA", "url:" + str3 + ",code:" + i + ",msg:" + str4 + ",videoLabel:" + str + ",videoUrl:" + str2);
                }
                if (i == 0) {
                    if (TextUtils.isEmpty(str3)) {
                        ipfsInfo.setHasIpfs(false);
                    }
                    if (!str3.contains("127.0.0.1")) {
                        ipfsInfo.setHasIpfs(false);
                    }
                    String rootUrl = VideoUrlUtils.getRootUrl(str3);
                    if (TextUtils.isEmpty(rootUrl)) {
                        ipfsInfo.setHasIpfs(false);
                    }
                    ipfsInfo.setHasIpfs(true);
                    ipfsInfo.setIpfsVideoUrl(str3);
                    ipfsInfo.setHostUrl(rootUrl);
                } else {
                    ipfsInfo.setHasIpfs(false);
                }
                countDownLatch.countDown();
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
