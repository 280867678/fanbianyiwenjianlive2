package com.liulishuo.okdownload.domain;

import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MatchDomain {
    private int cycleTotalCount;
    private int selectDomainIndex;
    private String selectUseDomain;
    private List<String> domainUseList = new ArrayList();
    private int cycleCount = 0;

    public String fetchSourceUrl(String str) {
        try {
            if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                this.cycleTotalCount = this.domainUseList.size();
                this.cycleCount = 0;
                String fetchUrlPath = fetchUrlPath(str);
                if (TextUtils.isEmpty(this.selectUseDomain)) {
                    this.selectDomainIndex = 0;
                    this.selectUseDomain = this.domainUseList.get(this.selectDomainIndex);
                }
                return this.selectUseDomain + fetchUrlPath;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String changeSourceUrl(String str) {
        this.cycleCount++;
        if (this.cycleCount >= this.cycleTotalCount) {
            return "";
        }
        List<String> list = this.domainUseList;
        if (!(list == null || list.size() == 0)) {
            this.selectDomainIndex++;
            this.selectUseDomain = this.domainUseList.get(this.selectDomainIndex);
            str = this.selectUseDomain + fetchUrlPath(str);
            if (this.selectDomainIndex == this.domainUseList.size() - 1) {
                this.selectDomainIndex = -1;
            }
        }
        return str;
    }

    public void setDomainUseList(List<String> list) {
        this.domainUseList = list;
    }

    public void reset() {
        this.cycleCount = 0;
        this.selectDomainIndex = 0;
        this.selectUseDomain = "";
    }

    private String fetchUrlPath(String str) {
        try {
            URL url = new URL(str);
            String path = url.getPath();
            if (path.startsWith("/vback_m")) {
                path = path.substring(8);
            } else if (path.startsWith("/vback")) {
                path = path.substring(6);
            } else if (path.startsWith("/video")) {
                path = path.substring(6);
            }
            String query = url.getQuery();
            if (TextUtils.isEmpty(query)) {
                return path;
            }
            return path + "?" + query;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
