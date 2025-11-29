package com.danikula.videocache.proxy;

import android.text.TextUtils;
import com.danikula.videocache.net.UrlParse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class MatchM3U8 {
    private static final MatchM3U8 ourInstance = new MatchM3U8();
    private int cycleTotalCount;
    private int selectDomainIndex;
    private String selectUseDomain;
    private String typeValue;
    private List<String> domainUseList = new ArrayList();
    private int cycleCount = 0;
    public boolean ipfsIsUse = false;

    public static MatchM3U8 getInstance() {
        return ourInstance;
    }

    private MatchM3U8() {
    }

    public String fetchSourceUrl(String str) {
        if (str.endsWith("ping")) {
            return str;
        }
        String urlParamForKey = UrlParse.urlParamForKey(str, "type");
        if (str.contains("127.0.0.1")) {
            this.ipfsIsUse = true;
            this.typeValue = urlParamForKey;
            if (TextUtils.isEmpty(this.typeValue)) {
                this.typeValue = "0";
            }
            init();
            this.cycleTotalCount = this.domainUseList.size();
            this.cycleCount = 0;
            return str;
        } else if (TextUtils.isEmpty(urlParamForKey) || !urlParamForKey.equals(this.typeValue) || TextUtils.isEmpty(this.selectUseDomain)) {
            this.typeValue = urlParamForKey;
            if (TextUtils.isEmpty(this.typeValue)) {
                this.typeValue = "0";
            }
            init();
            try {
                Timber.Tree tag = Timber.tag("AAA");
                tag.mo18i("fetch domain type:" + this.typeValue + ", domain m3u8 list.size : " + this.domainUseList.size() + ", domain m3u8 container:" + Arrays.asList(this.domainUseList), new Object[0]);
                if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                    ArrayList arrayList = new ArrayList();
                    MatchDomain.getInstance().findDomainPosition(this.domainUseList, arrayList, UrlParse.fetchUrlDomain(str));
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
        } else {
            String fetchUrlPath = UrlParse.fetchUrlPath(str);
            return this.selectUseDomain + fetchUrlPath;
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
        if (!TextUtils.isEmpty(this.typeValue) && (list = videoDomainMap.get(this.typeValue)) != null && list.size() != 0) {
            this.domainUseList.addAll(list);
        }
    }
}
