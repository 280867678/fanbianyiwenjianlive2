package com.seven.movie.commonservice.systemsetting.service;

import android.text.TextUtils;
import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MatchZipDomain {
    private static final MatchZipDomain ourInstance = new MatchZipDomain();
    private int cycleCount = 0;
    private int cycleTotalCount;
    private List<String> domainUseList = new ArrayList();
    private int selectDomainIndex;
    private String selectUseDomain;
    private String typeValue;

    public static MatchZipDomain getInstance() {
        return ourInstance;
    }

    private MatchZipDomain() {
    }

    public String fetchSourceUrl(String str) {
        String urlParamForKey = UrlParse.urlParamForKey(str, "type");
        if (TextUtils.isEmpty(this.typeValue)) {
            this.typeValue = urlParamForKey;
        }
        if (TextUtils.isEmpty(this.typeValue)) {
            this.typeValue = "0";
        }
        if (!this.typeValue.equals(urlParamForKey)) {
            init();
        }
        String str2 = "";
        if (ArrayUtils.isEmpty(this.domainUseList)) {
            init();
            this.selectUseDomain = str2;
        }
        try {
            if (this.domainUseList != null) {
                if (this.domainUseList.size() != 0) {
                    this.cycleTotalCount = this.domainUseList.size();
                    this.cycleCount = 0;
                    str = UrlParse.fetchUrlPath(str);
                    if (TextUtils.isEmpty(this.selectUseDomain)) {
                        this.selectDomainIndex = 0;
                        this.selectUseDomain = (String) this.domainUseList.get(this.selectDomainIndex);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.selectUseDomain);
                    stringBuilder.append(str);
                    return filterZipUrl(stringBuilder.toString());
                }
            }
            return filterZipUrl(SessionManager.getDefault().getImgHost(str));
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public String changeSourceUrl(String str) {
        this.cycleCount++;
        if (this.cycleCount >= this.cycleTotalCount) {
            return "";
        }
        List list = this.domainUseList;
        if (list != null) {
            if (list.size() != 0) {
                this.selectDomainIndex++;
                this.selectUseDomain = (String) this.domainUseList.get(this.selectDomainIndex);
                str = UrlParse.fetchUrlPath(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.selectUseDomain);
                stringBuilder.append(str);
                str = filterZipUrl(stringBuilder.toString());
                if (this.selectDomainIndex == this.domainUseList.size() - 1) {
                    this.selectDomainIndex = -1;
                }
            }
        }
        return str;
    }

    private void init() {
        this.domainUseList.clear();
        Map fetchImgDomain = SessionManager.getDefault().getResourceDomain().fetchImgDomain();
        if (!TextUtils.isEmpty(this.typeValue)) {
            List<String> list = (List) fetchImgDomain.get(this.typeValue);
            if (list != null) {
                if (list.size() != 0) {
                    for (String add : list) {
                        this.domainUseList.add(add);
                    }
                }
            }
        }
    }

    private String filterZipUrl(String str) {
        return str.replace("/mback/", "/");
    }
}
