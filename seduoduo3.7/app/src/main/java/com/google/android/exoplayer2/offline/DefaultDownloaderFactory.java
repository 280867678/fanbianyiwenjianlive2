package com.google.android.exoplayer2.offline;

import android.util.SparseArray;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class DefaultDownloaderFactory implements DownloaderFactory {

    /* renamed from: a */
    public static final SparseArray<Constructor<? extends Downloader>> f16349a = m28426a();

    /* renamed from: b */
    public final CacheDataSource.Factory f16350b;

    /* renamed from: c */
    public final Executor f16351c;

    @Override // com.google.android.exoplayer2.offline.DownloaderFactory
    /* renamed from: a */
    public Downloader mo28329a(DownloadRequest downloadRequest) {
        int b = Util.m25299b(downloadRequest.f16412b, downloadRequest.f16413c);
        if (b == 0 || b == 1 || b == 2) {
            return m28425a(downloadRequest, b);
        }
        if (b == 4) {
            return new ProgressiveDownloader(new MediaItem.Builder().m30444b(downloadRequest.f16412b).m30452a(downloadRequest.f16416f).m30457a(), this.f16350b, this.f16351c);
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Unsupported type: ");
        sb.append(b);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: a */
    public final Downloader m28425a(DownloadRequest downloadRequest, int i) {
        Constructor<? extends Downloader> constructor = f16349a.get(i);
        if (constructor != null) {
            try {
                return constructor.newInstance(new MediaItem.Builder().m30444b(downloadRequest.f16412b).m30442b(downloadRequest.f16414d).m30452a(downloadRequest.f16416f).m30447a(downloadRequest.f16415e).m30457a(), this.f16350b, this.f16351c);
            } catch (Exception unused) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Failed to instantiate downloader for content type ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            }
        } else {
            StringBuilder sb2 = new StringBuilder(43);
            sb2.append("Module missing for content type ");
            sb2.append(i);
            throw new IllegalStateException(sb2.toString());
        }
    }

    /* renamed from: a */
    public static SparseArray<Constructor<? extends Downloader>> m28426a() {
        SparseArray<Constructor<? extends Downloader>> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, m28424a(Class.forName("com.google.android.exoplayer2.source.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m28424a(Class.forName("com.google.android.exoplayer2.source.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m28424a(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    /* renamed from: a */
    public static Constructor<? extends Downloader> m28424a(Class<?> cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(MediaItem.class, CacheDataSource.Factory.class, Executor.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Downloader constructor missing", e);
        }
    }
}
