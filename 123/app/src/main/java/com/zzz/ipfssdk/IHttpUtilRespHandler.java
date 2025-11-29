package com.zzz.ipfssdk;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public interface IHttpUtilRespHandler {
    boolean checkEnd();

    void end(int i);

    void handleHttpRespBody(byte[] bArr, int i);

    void handleHttpRespHeader(int i, Map<String, List<String>> map);

    void onException(Exception exc);
}
