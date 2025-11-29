package com.okdl.movie.download.domain;

import android.text.TextUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes8.dex */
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
        this.typeValue = UrlParse.urlParamForKey(str, "type");
        if (TextUtils.isEmpty(this.typeValue)) {
            this.typeValue = "0";
        }
        init();
        try {
            Timber.Tree tag = Timber.tag("DDDD");
            tag.mo18i("fetch domain type:" + this.typeValue + ", domain m3u8 list.size : " + this.domainUseList.size() + ", domain m3u8 container:" + Arrays.asList(this.domainUseList), new Object[0]);
            if (!(this.domainUseList == null || this.domainUseList.size() == 0)) {
                ArrayList arrayList = new ArrayList();
                findDomainPosition(this.domainUseList, arrayList, UrlParse.fetchUrlDomain(str));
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
        Map<String, List<String>> videoDomainMap = M3U8ParallelDloader.with().getVideoDomainMap();
        if (!TextUtils.isEmpty(this.typeValue) && (list = videoDomainMap.get(this.typeValue)) != null && list.size() != 0) {
            this.domainUseList.addAll(list);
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
