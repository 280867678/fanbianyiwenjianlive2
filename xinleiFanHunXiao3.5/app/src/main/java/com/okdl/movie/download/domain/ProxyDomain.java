package com.okdl.movie.download.domain;

import android.text.TextUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class ProxyDomain {
    private List<String> canUseDomainList = new ArrayList();
    private String originVideo;
    private String typeValue;

    public ProxyDomain(String str) {
        this.originVideo = str;
        init();
    }

    public void init() {
        List<String> list;
        this.canUseDomainList.clear();
        Map<String, List<String>> videoDomainMap = M3U8ParallelDloader.with().getVideoDomainMap();
        this.typeValue = UrlParse.urlParamForKey(this.originVideo, "type");
        if (!(TextUtils.isEmpty(this.typeValue) || (list = videoDomainMap.get(this.typeValue)) == null || list.size() == 0)) {
            for (String str : list) {
                if (!this.originVideo.contains(str)) {
                    this.canUseDomainList.add(str);
                }
            }
        }
    }

    public void init(String str) {
        this.originVideo = str;
        init();
    }

    public String fetchSourceUrl(String str) {
        List<String> list = this.canUseDomainList;
        if (!(list == null || list.size() == 0)) {
            try {
                String str2 = this.canUseDomainList.get(0) + UrlParse.fetchUrlPath(str);
                this.canUseDomainList.remove(0);
                return str2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
