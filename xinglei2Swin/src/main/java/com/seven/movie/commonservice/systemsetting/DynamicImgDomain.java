package com.seven.movie.commonservice.systemsetting;

import android.text.TextUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DynamicImgDomain {
    private List<String> canUseDomainList = new ArrayList();
    private String originImgUrl;
    private String typeValue;

    public DynamicImgDomain(String str) {
        this.originImgUrl = str;
        init();
    }

    private void init() {
        this.canUseDomainList.clear();
        Map fetchImgDomain = SessionManager.getDefault().getResourceDomain().fetchImgDomain();
        this.typeValue = UrlParse.urlParamForKey(this.originImgUrl, "type");
        if (!TextUtils.isEmpty(this.typeValue)) {
            List<String> list = (List) fetchImgDomain.get(this.typeValue);
            if (list != null) {
                if (list.size() != 0) {
                    for (String str : list) {
                        if (!this.originImgUrl.contains(str)) {
                            this.canUseDomainList.add(str);
                        }
                    }
                }
            }
        }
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
                    str = stringBuilder.toString().replace("/mback/", "/");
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
