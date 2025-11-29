package com.seven.movie.commonservice.systemsetting.service;

import android.text.TextUtils;
import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class MatchZipDomain {
    private static final MatchZipDomain ourInstance = new MatchZipDomain();
    private int cycleTotalCount;
    private int selectDomainIndex;
    private String selectUseDomain;
    private String typeValue;
    private List<String> domainUseList = new ArrayList();
    private int cycleCount = 0;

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
        if (ArrayUtils.isEmpty(this.domainUseList)) {
            init();
            this.selectUseDomain = "";
        }
        try {
            if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                this.cycleTotalCount = this.domainUseList.size();
                this.cycleCount = 0;
                String fetchUrlPath = UrlParse.fetchUrlPath(str);
                if (TextUtils.isEmpty(this.selectUseDomain)) {
                    this.selectDomainIndex = 0;
                    this.selectUseDomain = this.domainUseList.get(this.selectDomainIndex);
                }
                return filterZipUrl(this.selectUseDomain + fetchUrlPath);
            }
            return filterZipUrl(SessionManager.getDefault().getImgHost(str));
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
            str = filterZipUrl(this.selectUseDomain + UrlParse.fetchUrlPath(str));
            if (this.selectDomainIndex == this.domainUseList.size() - 1) {
                this.selectDomainIndex = -1;
            }
        }
        return str;
    }

    private void init() {
        List<String> list;
        this.domainUseList.clear();
        Map<String, List<String>> fetchImgDomain = SessionManager.getDefault().getResourceDomain().fetchImgDomain();
        if (!(TextUtils.isEmpty(this.typeValue) || (list = fetchImgDomain.get(this.typeValue)) == null || list.size() == 0)) {
            for (String str : list) {
                this.domainUseList.add(str);
            }
        }
    }

    private String filterZipUrl(String str) {
        return str.replace("/mback/", "/");
    }
}
