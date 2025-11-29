package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.parser;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.IDataSource */
/* loaded from: classes11.dex */
public interface IDataSource<T> {
    public static final String SCHEME_FILE_TAG = "file";
    public static final String SCHEME_HTTPS_TAG = "https";
    public static final String SCHEME_HTTP_TAG = "http";

    T data();

    void release();
}
