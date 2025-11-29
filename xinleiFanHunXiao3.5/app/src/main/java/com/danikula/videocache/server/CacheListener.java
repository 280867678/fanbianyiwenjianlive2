package com.danikula.videocache.server;

import java.io.File;

/* loaded from: classes7.dex */
public interface CacheListener {
    public static final int ERROR_CODE_403 = 104;
    public static final int ERROR_CODE_CONNECT_FAIL = 101;
    public static final int ERROR_CODE_NO_NET = 103;
    public static final int ERROR_CODE_READ_DATA = 102;
    public static final String ERROR_MSG_403 = "read timeout !";
    public static final String ERROR_MSG_CONNECT_FAIL = "Connection reset by peer";
    public static final String ERROR_MSG_NO_NET = "read no network !";
    public static final String ERROR_MSG_READ_DATA = "read data error !";

    void onCacheAvailable(File file, String str, int i);

    void onFileLoadIsWrong(int i, String str);
}
