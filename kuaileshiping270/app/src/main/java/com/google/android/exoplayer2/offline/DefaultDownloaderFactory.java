package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.util.List;

/* loaded from: classes6.dex */
public class DefaultDownloaderFactory implements DownloaderFactory {
    @Nullable
    public static final Constructor<? extends Downloader> DASH_DOWNLOADER_CONSTRUCTOR;
    @Nullable
    public static final Constructor<? extends Downloader> HLS_DOWNLOADER_CONSTRUCTOR;
    @Nullable
    public static final Constructor<? extends Downloader> SS_DOWNLOADER_CONSTRUCTOR;
    public final DownloaderConstructorHelper downloaderConstructorHelper;

    static {
        Constructor<? extends Downloader> constructor;
        Constructor<? extends Downloader> constructor2;
        Constructor<? extends Downloader> constructor3 = null;
        try {
            constructor = getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.dash.offline.DashDownloader"));
        } catch (ClassNotFoundException unused) {
            constructor = null;
        }
        DASH_DOWNLOADER_CONSTRUCTOR = constructor;
        try {
            constructor2 = getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.hls.offline.HlsDownloader"));
        } catch (ClassNotFoundException unused2) {
            constructor2 = null;
        }
        HLS_DOWNLOADER_CONSTRUCTOR = constructor2;
        try {
            constructor3 = getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader"));
        } catch (ClassNotFoundException unused3) {
        }
        SS_DOWNLOADER_CONSTRUCTOR = constructor3;
    }

    public DefaultDownloaderFactory(DownloaderConstructorHelper downloaderConstructorHelper) {
        this.downloaderConstructorHelper = downloaderConstructorHelper;
    }

    public static Constructor<? extends Downloader> getDownloaderConstructor(Class<?> cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(Uri.class, List.class, DownloaderConstructorHelper.class);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Downloader constructor missing", e);
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloaderFactory
    public Downloader createDownloader(DownloadRequest downloadRequest) {
        char c;
        String str = downloadRequest.type;
        int hashCode = str.hashCode();
        if (hashCode == 3680) {
            if (str.equals(DownloadRequest.TYPE_SS)) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 103407) {
            if (str.equals(DownloadRequest.TYPE_HLS)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 3075986) {
            if (hashCode == 1131547531 && str.equals(DownloadRequest.TYPE_PROGRESSIVE)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(DownloadRequest.TYPE_DASH)) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return new ProgressiveDownloader(downloadRequest.uri, downloadRequest.customCacheKey, this.downloaderConstructorHelper);
        }
        if (c == 1) {
            return createDownloader(downloadRequest, DASH_DOWNLOADER_CONSTRUCTOR);
        }
        if (c == 2) {
            return createDownloader(downloadRequest, HLS_DOWNLOADER_CONSTRUCTOR);
        }
        if (c == 3) {
            return createDownloader(downloadRequest, SS_DOWNLOADER_CONSTRUCTOR);
        }
        throw new IllegalArgumentException("Unsupported type: " + downloadRequest.type);
    }

    private Downloader createDownloader(DownloadRequest downloadRequest, @Nullable Constructor<? extends Downloader> constructor) {
        if (constructor != null) {
            try {
                return constructor.newInstance(downloadRequest.uri, downloadRequest.streamKeys, this.downloaderConstructorHelper);
            } catch (Exception e) {
                throw new RuntimeException("Failed to instantiate downloader for: " + downloadRequest.type, e);
            }
        } else {
            throw new IllegalStateException("Module missing for: " + downloadRequest.type);
        }
    }
}
