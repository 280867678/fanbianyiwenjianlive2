package com.danikula.videocache.proxy;

import android.text.TextUtils;
import com.danikula.videocache.net.UrlParse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class MatchDomain {
    private static final MatchDomain ourInstance = new MatchDomain();
    private int cycleTotalCount;
    private int selectDomainIndex;
    private String selectUseDomain;
    private String typeValue;
    private List<String> domainUseList = new ArrayList();
    private int cycleCount = 0;
    public boolean ipfsIsUse = true;

    public static MatchDomain getInstance() {
        return ourInstance;
    }

    private MatchDomain() {
    }

    public String fetchSourceUrl(String str) {
        if (str.endsWith("ping")) {
            return str;
        }
        this.typeValue = UrlParse.urlParamForKey(str, "type");
        if (TextUtils.isEmpty(this.typeValue)) {
            this.typeValue = "0";
        }
        init();
        try {
            if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                this.cycleTotalCount = this.domainUseList.size();
                this.cycleCount = 0;
                String fetchUrlPath = UrlParse.fetchUrlPath(str);
                if (this.ipfsIsUse && str.contains("127.0.0.1")) {
                    return str;
                }
                this.selectDomainIndex = 0;
                this.selectUseDomain = this.domainUseList.get(this.selectDomainIndex);
                return this.selectUseDomain + fetchUrlPath;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String changeSourceUrl(String str) {
        if (str.endsWith("ping")) {
            return str;
        }
        this.cycleCount++;
        if (this.ipfsIsUse) {
            this.ipfsIsUse = false;
            this.selectDomainIndex = 0;
            this.cycleCount--;
        }
        if (this.cycleCount >= this.cycleTotalCount) {
            return "";
        }
        List<String> list = this.domainUseList;
        if (!(list == null || list.size() == 0)) {
            this.selectDomainIndex++;
            this.selectUseDomain = this.domainUseList.get(this.selectDomainIndex);
            str = this.selectUseDomain + UrlParse.fetchUrlPath(str);
            if (this.selectDomainIndex == this.domainUseList.size() - 1) {
                this.selectDomainIndex = -1;
            }
        }
        return str;
    }

    private void init() {
        List<String> list;
        this.domainUseList.clear();
        Map<String, List<String>> videoDomainMap = ProxyCacheDefaultManager.getInstance().getVideoDomainMap();
        if (!(TextUtils.isEmpty(this.typeValue) || (list = videoDomainMap.get(this.typeValue)) == null || list.size() == 0)) {
            for (String str : list) {
                this.domainUseList.add(str);
            }
        }
    }

    public boolean isIpfsIsUse() {
        return this.ipfsIsUse;
    }

    public void setIpfsIsUse(boolean z) {
        this.ipfsIsUse = z;
    }
}
