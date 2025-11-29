package com.danikula.videocache.server;

import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.entity.HlsPlay;
import com.danikula.videocache.entity.HlsPlayConstant;
import com.danikula.videocache.file.FFConcatHelper;
import com.danikula.videocache.file.FileCache;
import com.danikula.videocache.file.FileNameUtil;
import com.danikula.videocache.file.strategy.StorageCacheManager;
import com.danikula.videocache.hls.FileUtils;
import com.danikula.videocache.net.NetworkUtils;
import com.danikula.videocache.net.OkHttpUrlSource;
import com.danikula.videocache.net.UrlParse;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.seven.movie.common.utils.IOUtils;
import com.video.ipfs.IPFSManager;
import com.zzbwuhan.beard.BCrypto;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import timber.log.Timber;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class HttpProxyCache extends ProxyCache {
    private static final float NO_CACHE_BARRIER = 0.2f;
    public final FileCache cache;
    private Config config;
    private Map<String, Object> hlsPlayMap;
    private CacheListener listener;
    public final OkHttpUrlSource source;

    public HttpProxyCache(OkHttpUrlSource okHttpUrlSource, FileCache fileCache) {
        super(okHttpUrlSource, fileCache);
        this.cache = fileCache;
        this.source = okHttpUrlSource;
    }

    public HttpProxyCache(OkHttpUrlSource okHttpUrlSource, FileCache fileCache, Map<String, Object> map) {
        super(okHttpUrlSource, fileCache);
        this.cache = fileCache;
        this.source = okHttpUrlSource;
        this.hlsPlayMap = map;
    }

    public HttpProxyCache(OkHttpUrlSource okHttpUrlSource, FileCache fileCache, Map<String, Object> map, Config config) {
        super(okHttpUrlSource, fileCache);
        this.cache = fileCache;
        this.source = okHttpUrlSource;
        this.hlsPlayMap = map;
        this.config = config;
    }

    public void registerCacheListener(CacheListener cacheListener) {
        this.listener = cacheListener;
        this.source.registerCacheListener(this.listener);
    }

    public void processRequest(GetRequest getRequest, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(newResponseHeaders(getRequest).getBytes("UTF-8"));
        long j = getRequest.rangeOffset;
        String url = this.source.getUrl();
        if (FileNameUtil.isM3U8(url) && !IPFSManager.getInstance().isCDN()) {
            boolean registerForLabel = IPFSManager.getInstance().registerForLabel(ProxyCacheDefaultManager.getInstance().getProxyCacheStrategy().getVideoUrl(UrlParse.fetchUrlNoParam(url)));
            Timber.Tree tag = Timber.tag("AAA");
            tag.i("ipfsRegister : " + registerForLabel, new Object[0]);
        }
        if (StorageCacheManager.getInstance().useNotCache()) {
            Timber.Tree tag2 = Timber.tag("TTT");
            tag2.i("processRequest: use storage less," + this.source.getUrl(), new Object[0]);
            responseWithoutCache(bufferedOutputStream, j);
        } else if (!StorageCacheManager.getInstance().hasStoragePermissions(this.source.sourceInfoStorage.getContext())) {
            Timber.Tree tag3 = Timber.tag("TTT");
            tag3.i("processRequest: has no permission," + this.source.getUrl(), new Object[0]);
            responseWithoutCache(bufferedOutputStream, j);
        } else if (HlsPlayConstant.isReloadM3U8(this.hlsPlayMap)) {
            Timber.Tree tag4 = Timber.tag("TTT");
            tag4.i("processRequest: reload m3u8 from net," + this.source.getUrl(), new Object[0]);
            responseWithoutCache(bufferedOutputStream, j);
        } else if (!NetworkUtils.isAvailable(this.source.sourceInfoStorage.getContext()) || !NetworkUtils.isConnected(this.source.sourceInfoStorage.getContext())) {
            Timber.Tree tag5 = Timber.tag("TTT");
            tag5.i("processRequest: load m3u8 not net," + this.source.getUrl(), new Object[0]);
            if (!isUseCache()) {
                this.source.close();
            } else if (!FileNameUtil.isPlayCache(this.config.sourceInfoStorage.getContext(), this.config.cacheRoot.getAbsolutePath())) {
                responseWithCache(bufferedOutputStream);
                HlsPlayConstant.putPlayCurrentId(this.hlsPlayMap, this.source.getUrl());
            } else if (HlsPlayConstant.isNextTsPlay(this.hlsPlayMap, this.source.getUrl())) {
                responseWithCache(bufferedOutputStream);
                HlsPlayConstant.putPlayCurrentId(this.hlsPlayMap, this.source.getUrl());
            } else {
                this.source.close();
            }
        } else if (isUseCache()) {
            Timber.Tree tag6 = Timber.tag("TTT");
            tag6.i("processRequest: has cache," + this.source.getUrl(), new Object[0]);
            responseWithCache(bufferedOutputStream);
            HlsPlayConstant.putPlayCurrentId(this.hlsPlayMap, this.source.getUrl());
        } else {
            Timber.Tree tag7 = Timber.tag("TTT");
            tag7.i("processRequest: has not cache," + this.source.getUrl(), new Object[0]);
            responseWithCache(bufferedOutputStream, j);
        }
    }

    private boolean isUseCache(GetRequest getRequest) throws ProxyCacheException {
        long length = this.source.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !getRequest.partial || ((float) getRequest.rangeOffset) <= ((float) this.cache.available()) + (((float) length) * NO_CACHE_BARRIER);
    }

    private boolean isUseCache() throws ProxyCacheException {
        long available = this.cache.available();
        if (available != 0 && available >= 10) {
            SourceInfo sourceInfo = this.config.sourceInfoStorage.get(this.source.getUrl());
            long j = sourceInfo != null ? sourceInfo.length : 0L;
            if (this.cache.isCompleted()) {
                j = this.cache.available();
            }
            Timber.Tree tag = Timber.tag("TTT");
            tag.i("isUseCache cacheAvailable:" + available + " sourceLength:" + j + " completed: " + this.cache.isCompleted(), new Object[0]);
            if (j == 0 || j < 10 || available != j) {
                return false;
            }
            return this.cache.isCompleted();
        }
        return false;
    }

    private String newResponseHeaders(GetRequest getRequest) throws IOException, ProxyCacheException {
        String mime = this.cache.isCompleted() ? "video/mp2t" : this.source.getMime();
        boolean z = !TextUtils.isEmpty(mime);
        long available = this.cache.isCompleted() ? this.cache.available() : this.source.length();
        boolean z2 = available >= 0;
        long j = getRequest.partial ? available - getRequest.rangeOffset : available;
        boolean z3 = z2 && getRequest.partial;
        StringBuilder sb = new StringBuilder();
        sb.append(getRequest.partial ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? format("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? format("Content-Range: bytes %d-%d/%d\n", Long.valueOf(getRequest.rangeOffset), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = format("Content-Type: %s\n", mime);
        }
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    private void responseIsM3U8Online(OutputStream outputStream) throws IOException {
        responseIsM3U8(outputStream, true, null);
    }

    private void responseIsM3U8(OutputStream outputStream) throws IOException {
        responseIsM3U8(outputStream, false, null);
    }

    private void responseIsM3U8(OutputStream outputStream, byte[] bArr) throws IOException {
        responseIsM3U8(outputStream, false, bArr);
    }

    private void responseIsM3U8(OutputStream outputStream, boolean z, byte[] bArr) throws IOException {
        if (FileNameUtil.isM3U8(this.source.getUrl())) {
            StringBuffer stringBuffer = new StringBuffer();
            if (bArr == null) {
                FileUtils.readM3U8Buf(stringBuffer, this.cache.file.getAbsolutePath());
            } else {
                FileUtils.readM3U8Buf(stringBuffer, bArr);
            }
            parseM3U8(stringBuffer.toString().getBytes());
            if (HlsPlayConstant.getHlsPlayTsCount(this.hlsPlayMap) > 1 || !HlsPlayConstant.getHLSPlayEroor()) {
                Timber.Tree tag = Timber.tag("TTT");
                tag.i("m3u8:" + stringBuffer.toString(), new Object[0]);
                outputStream.write(stringBuffer.toString().getBytes("UTF-8"));
            } else {
                this.listener.onFileLoadIsWrong(1000, "m3u8 is error, segment is one!");
                Timber.tag("TTT").e("segment is one ", new Object[0]);
                outputStream.flush();
                return;
            }
        } else if (FFConcatHelper.isFFConcatFile(this.source.getUrl())) {
            String parseFile = new FFConcatHelper(this.source.getUrl()).parseFile(this.cache.file.getAbsolutePath());
            Timber.Tree tag2 = Timber.tag("TTT");
            tag2.i("fileContent:" + parseFile, new Object[0]);
            outputStream.write(parseFile.getBytes("UTF-8"));
        }
        if (z) {
            StorageCacheManager.getInstance().runningCacheTs(this.cache.file.getAbsolutePath());
        }
    }

    private void responseIsTs(OutputStream outputStream, byte[] bArr, int i, long j, long j2) throws IOException {
        if (j2 == 0) {
            outputStream.write(bArr, 0, i);
        } else {
            outputStream.write(bArr, 0, BCrypto.decodeVideoBuf2(bArr, i, j2, (int) j));
        }
    }

    private void responseIsTs(OutputStream outputStream, FileOutputStream fileOutputStream, byte[] bArr, int i, long j, long j2) throws IOException {
        if (j2 == 0) {
            outputStream.write(bArr, 0, i);
            return;
        }
        int decodeVideoBuf2 = BCrypto.decodeVideoBuf2(bArr, i, j2, (int) j);
        outputStream.write(bArr, 0, decodeVideoBuf2);
        fileOutputStream.write(bArr, 0, decodeVideoBuf2);
    }

    private void responseWithCache(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        Timber.Tree tag = Timber.tag("TTT");
        tag.i("key:" + HlsPlayConstant.getHlsKey(), new Object[0]);
        Timber.Tree tag2 = Timber.tag("TTT");
        tag2.i("key id:" + HlsPlayConstant.getKeyPtr(), new Object[0]);
        while (true) {
            int read = read(bArr, j, bArr.length);
            if (read != -1) {
                if (!FileNameUtil.isM3U8(this.source.getUrl()) && !FFConcatHelper.isFFConcatFile(this.source.getUrl())) {
                    responseIsTs(outputStream, bArr, read, j, HlsPlayConstant.getKeyPtr().longValue());
                }
                j += read;
            } else {
                responseIsM3U8Online(outputStream);
                outputStream.flush();
                return;
            }
        }
    }

    private void responseWithCache(OutputStream outputStream) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        if (!FileNameUtil.isM3U8(this.source.getUrl()) && !FFConcatHelper.isFFConcatFile(this.source.getUrl())) {
            long j = 0;
            while (true) {
                int read = this.cache.read(bArr, j, bArr.length);
                if (read == -1) {
                    break;
                }
                responseIsTs(outputStream, bArr, read, j, HlsPlayConstant.getKeyPtr().longValue());
                j += read;
            }
        } else {
            responseIsM3U8(outputStream);
        }
        outputStream.flush();
    }

    private void responseWithoutCache(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        OkHttpUrlSource okHttpUrlSource = new OkHttpUrlSource(this.source);
        try {
            okHttpUrlSource.open((int) j);
            byte[] bArr = new byte[8192];
            byte[] bArr2 = new byte[0];
            long j2 = j;
            while (true) {
                int read = okHttpUrlSource.read(bArr);
                if (read != -1) {
                    if (FileNameUtil.isM3U8(this.source.getUrl())) {
                        bArr2 = addBytes(bArr2, bArr, read);
                    } else {
                        responseIsTs(outputStream, bArr, read, j2, HlsPlayConstant.getKeyPtr().longValue());
                    }
                    j2 += read;
                } else {
                    responseIsM3U8(outputStream, bArr2);
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            okHttpUrlSource.close();
        }
    }

    public byte[] addBytes(byte[] bArr, byte[] bArr2, int i) {
        byte[] bArr3 = new byte[bArr.length + i];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, i);
        return bArr3;
    }

    private String format(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.server.ProxyCache
    protected void onCachePercentsAvailableChanged(int i) {
        if (this.listener != null && i == 100) {
            HlsPlayConstant.putPlayCurrentId(this.hlsPlayMap, this.source.getUrl());
        }
    }

    private void parseM3U8(byte[] bArr) {
        if (bArr != null) {
            try {
                HlsPlaylist parse = new HlsPlaylistParser().parse(Uri.parse(this.source.getUrl()), (InputStream) new ByteArrayInputStream(bArr));
                HlsMediaPlaylist hlsMediaPlaylist = null;
                if (parse instanceof HlsMediaPlaylist) {
                    hlsMediaPlaylist = (HlsMediaPlaylist) parse;
                }
                List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.segments;
                if (!(list == null || list.size() == 0)) {
                    int i = 1;
                    if (list.size() == 1 && list.get(0).url.startsWith("http")) {
                        HlsPlayConstant.putHLSPlayError(true);
                    }
                    Timber.Tree tag = Timber.tag("TTT");
                    tag.i("segment: " + hlsMediaPlaylist.baseUri, new Object[0]);
                    String rootUrl = FileNameUtil.getRootUrl(hlsMediaPlaylist.baseUri);
                    HlsPlayConstant.putHlsPlayTsCount(this.hlsPlayMap, list.size());
                    for (HlsMediaPlaylist.Segment segment : list) {
                        String fileName = FileNameUtil.getFileName(segment.url);
                        HlsPlay hlsPlay = new HlsPlay();
                        hlsPlay.rootUrl = rootUrl;
                        hlsPlay.url = hlsMediaPlaylist.baseUri;
                        String str = segment.fullSegmentEncryptionKeyUri;
                        if (!TextUtils.isEmpty(str)) {
                            String fileName2 = FileNameUtil.getFileName(str);
                            if (!this.hlsPlayMap.containsKey(fileName2)) {
                                this.hlsPlayMap.put(fileName2, hlsPlay);
                            }
                        }
                        hlsPlay.currentNum = i;
                        this.hlsPlayMap.put(fileName, hlsPlay);
                        i++;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
