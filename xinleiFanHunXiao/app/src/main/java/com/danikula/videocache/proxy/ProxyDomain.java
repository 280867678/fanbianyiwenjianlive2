package com.danikula.videocache.proxy;

import android.text.TextUtils;
import com.danikula.videocache.net.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class ProxyDomain {
    private List<String> canUseDomainList = new ArrayList();
    private String originVideo;
    private String typeValue;

    public ProxyDomain(String str) {
        this.originVideo = str;
        init();
    }

    private void init() {
        List<String> list;
        this.canUseDomainList.clear();
        Map<String, List<String>> videoDomainMap = ProxyCacheDefaultManager.getInstance().getVideoDomainMap();
        this.typeValue = UrlParse.urlParamForKey(this.originVideo, "type");
        if (!(TextUtils.isEmpty(this.typeValue) || (list = videoDomainMap.get(this.typeValue)) == null || list.size() == 0)) {
            for (String str : list) {
                if (!this.originVideo.startsWith(str)) {
                    this.canUseDomainList.add(str);
                }
            }
        }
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
