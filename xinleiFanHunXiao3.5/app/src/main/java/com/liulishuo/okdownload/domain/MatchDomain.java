package com.liulishuo.okdownload.domain;

import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class MatchDomain {
    private int cycleTotalCount;
    private int selectDomainIndex;
    private String selectUseDomain;
    private List<String> domainUseList = new ArrayList();
    private int cycleCount = 0;

    public String fetchSourceUrl(String str) {
        try {
            if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                ArrayList arrayList = new ArrayList();
                findDomainPosition(this.domainUseList, arrayList, fetchUrlDomain(str));
                this.selectDomainIndex = -1;
                this.cycleTotalCount = this.domainUseList.size();
                this.cycleCount = 0;
                this.domainUseList.clear();
                this.domainUseList.addAll(arrayList);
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

    public String fetchUrlDomain(String str) {
        try {
            URL url = new URL(str);
            return url.getProtocol() + "://" + url.getAuthority();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r8 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int findDomainPosition(List<String> list, List<String> list2, String str) {
        ArrayList arrayList;
        if (list2 == null) {
            arrayList = new ArrayList();
        }
        int i = -1;
        if (list == null) {
            return -1;
        }
        arrayList.clear();
        String str2 = str;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str3 = list.get(i2);
            if (str3.endsWith("/")) {
                str3 = str3.substring(0, str3.length() - 1);
            }
            if (str2.endsWith("/")) {
                str2 = str2.substring(0, str2.length() - 1);
            }
            if (!str3.equals(str2)) {
                arrayList.add(str3);
                i = i2;
            }
        }
        return i;
    }
}
