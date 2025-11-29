package com.okdl.movie.download.domain;

import android.text.TextUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProxyDomain {
    private List<String> canUseDomainList = new ArrayList();
    private String originVideo;
    private String typeValue;

    public ProxyDomain(String str) {
        this.originVideo = str;
        init();
    }

    public void init() {
        this.canUseDomainList.clear();
        Map videoDomainMap = M3U8ParallelDloader.with().getVideoDomainMap();
        this.typeValue = UrlParse.urlParamForKey(this.originVideo, "type");
        if (!TextUtils.isEmpty(this.typeValue)) {
            List<String> list = (List) videoDomainMap.get(this.typeValue);
            if (list != null) {
                if (list.size() != 0) {
                    for (String str : list) {
                        if (!this.originVideo.contains(str)) {
                            this.canUseDomainList.add(str);
                        }
                    }
                }
            }
        }
    }

    public void init(String str) {
        this.originVideo = str;
        init();
    }

    public String fetchSourceUrl(String str) {
        List list = this.canUseDomainList;
        String str2 = "";
        if (list != null) {
            if (list.size() != 0) {
                try {
                    str = UrlParse.fetchUrlPath(str);
                    String str3 = (String) this.canUseDomainList.get(0);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(str);
                    str = stringBuilder.toString();
                    this.canUseDomainList.remove(0);
                    return str;
                } catch (String str4) {
                    str4.printStackTrace();
                }
            }
        }
        return str2;
    }
}
