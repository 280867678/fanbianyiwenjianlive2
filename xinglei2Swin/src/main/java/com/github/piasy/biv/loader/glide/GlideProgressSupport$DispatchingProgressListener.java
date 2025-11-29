package com.github.piasy.biv.loader.glide;

import com.github.piasy.biv.loader.glide.GlideProgressSupport.ProgressListener;
import com.github.piasy.biv.loader.glide.GlideProgressSupport.ResponseProgressListener;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;

class GlideProgressSupport$DispatchingProgressListener implements ResponseProgressListener {
    private static final Map<String, ProgressListener> LISTENERS = new HashMap();
    private static final Map<String, Integer> PROGRESSES = new HashMap();
    private static final String URL_QUERY_PARAM_START = "\\?";

    private GlideProgressSupport$DispatchingProgressListener() {
    }

    static void forget(String str) {
        LISTENERS.remove(getRawKey(str));
        PROGRESSES.remove(getRawKey(str));
    }

    static void expect(String str, ProgressListener progressListener) {
        LISTENERS.put(getRawKey(str), progressListener);
    }

    public void update(HttpUrl httpUrl, long j, long j2) {
        httpUrl = getRawKey(httpUrl.toString());
        ProgressListener progressListener = (ProgressListener) LISTENERS.get(httpUrl);
        if (progressListener != null) {
            Integer num = (Integer) PROGRESSES.get(httpUrl);
            if (num == null) {
                progressListener.onDownloadStart();
            }
            if (j2 <= j) {
                progressListener.onDownloadFinish();
                forget(httpUrl);
                return;
            }
            j = (int) ((((float) j) / ((float) j2)) * 100.0f);
            if (num == null || j != num.intValue()) {
                PROGRESSES.put(httpUrl, Integer.valueOf(j));
                progressListener.onProgress(j);
            }
        }
    }

    private static String getRawKey(String str) {
        return str.split(URL_QUERY_PARAM_START)[0];
    }
}
