package com.seven.movie.cachemovie.mvp.model.entity;

import com.seven.movie.commonservice.cache.bean.DownloadData;

/* loaded from: classes9.dex */
public interface DownloadListener {

    /* renamed from: com.seven.movie.cachemovie.mvp.model.entity.DownloadListener$-CC  reason: invalid class name */
    /* loaded from: classes9.dex */
    public final /* synthetic */ class CC {
        public static void $default$onCancel(DownloadListener downloadListener) {
        }

        public static void $default$onFailed(DownloadListener downloadListener, String str, int i) {
        }

        public static void $default$onFinished(DownloadListener downloadListener, DownloadData downloadData) {
        }

        public static void $default$onM3u8DownFinished(DownloadListener downloadListener, String str, boolean z) {
        }

        public static void $default$onPause(DownloadListener downloadListener, DownloadData downloadData) {
        }

        public static void $default$onRefreshAll(DownloadListener downloadListener) {
        }

        public static void $default$onStart(DownloadListener downloadListener, String str) {
        }

        public static void $default$onUpdate(DownloadListener downloadListener, DownloadData downloadData) {
        }
    }

    void onCancel();

    void onFailed(String str, int i);

    void onFinished(DownloadData downloadData);

    void onM3u8DownFinished(String str, boolean z);

    void onPause(DownloadData downloadData);

    void onRefreshAll();

    void onStart(String str);

    void onUpdate(DownloadData downloadData);
}
