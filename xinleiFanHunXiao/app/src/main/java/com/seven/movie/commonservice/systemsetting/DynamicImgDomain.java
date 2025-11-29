package com.seven.movie.commonservice.systemsetting;

import android.text.TextUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class DynamicImgDomain {
    private List<String> canUseDomainList = new ArrayList();
    private String originImgUrl;
    private String typeValue;

    public DynamicImgDomain(String str) {
        this.originImgUrl = str;
        init();
    }

    private void init() {
        List<String> list;
        this.canUseDomainList.clear();
        Map<String, List<String>> fetchImgDomain = SessionManager.getDefault().getResourceDomain().fetchImgDomain();
        this.typeValue = UrlParse.urlParamForKey(this.originImgUrl, "type");
        if (!(TextUtils.isEmpty(this.typeValue) || (list = fetchImgDomain.get(this.typeValue)) == null || list.size() == 0)) {
            for (String str : list) {
                if (!this.originImgUrl.contains(str)) {
                    this.canUseDomainList.add(str);
                }
            }
        }
    }

    public String fetchSourceUrl(String str) {
        List<String> list = this.canUseDomainList;
        if (!(list == null || list.size() == 0)) {
            try {
                String fetchUrlPath = UrlParse.fetchUrlPath(str);
                String replace = (this.canUseDomainList.get(0) + fetchUrlPath).replace("/mback/", "/");
                this.canUseDomainList.remove(0);
                return replace;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
