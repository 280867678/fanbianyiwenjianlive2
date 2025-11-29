package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResourceDomain {
    public Map<String, Domain> domainMap = new HashMap();

    public void setDomainMap(Map<String, Domain> map) {
        this.domainMap.clear();
        this.domainMap.putAll(map);
    }

    public String getFullVideoUrl(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        String channelType = getChannelType(str);
        String fetchUrlNoParam = UrlParse.fetchUrlNoParam(str);
        if (StringUtils.isNotEmpty(channelType)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(fetchUrlNoParam);
            stringBuilder.append("?type=");
            stringBuilder.append(channelType);
            fetchUrlNoParam = stringBuilder.toString();
        }
        return concatUrl(getChannelVideoAdr(channelType, str), fetchUrlNoParam);
    }

    public String getFullImgUrl(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        return concatUrl(getChannelImgAdr(getChannelType(str), str), str);
    }

    public String getChannelVideoAdr(String str, String str2) {
        if (this.domainMap.isEmpty()) {
            return SessionManager.getDefault().getVideoHost();
        }
        if (StringUtils.isEmpty(str)) {
            str = "0";
        }
        Domain domain = (Domain) this.domainMap.get(str);
        if (domain == null) {
            return SessionManager.getDefault().getVideoHost();
        }
        str = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(str)) {
            return SessionManager.getDefault().getVideoHost();
        }
        str = (String) str.get(calHostIndex(str, str2));
        if (StringUtils.isEmpty(str) != null) {
            str = SessionManager.getDefault().getVideoHost();
        }
        return str;
    }

    public String getChannelImgAdr(String str, String str2) {
        if (this.domainMap.isEmpty()) {
            return SessionManager.getDefault().getImgHost();
        }
        if (StringUtils.isEmpty(str)) {
            str = "0";
        }
        Domain domain = (Domain) this.domainMap.get(str);
        if (domain == null) {
            return SessionManager.getDefault().getImgHost();
        }
        str = domain.getImg_addr();
        if (ArrayUtils.isEmpty(str)) {
            return SessionManager.getDefault().getImgHost();
        }
        str = (String) str.get(calHostIndex(str, str2));
        if (StringUtils.isEmpty(str) != null) {
            str = SessionManager.getDefault().getImgHost();
        }
        return str;
    }

    private String concatUrl(String str, String str2) {
        if (str2.toLowerCase().startsWith("http")) {
            return str2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    private String getChannelType(String str) {
        String str2 = "0";
        if (StringUtils.isEmpty(str)) {
            return str2;
        }
        str = UrlParse.urlParamForKey(str, "type");
        return StringUtils.isEmpty(str) ? str2 : str;
    }

    private int calHostIndex(List<String> list, String str) {
        int i = 0;
        if (ArrayUtils.isEmpty(list) || StringUtils.isEmpty(str)) {
            return 0;
        }
        int indexOf = str.indexOf(".");
        if (indexOf <= 8) {
            return 0;
        }
        if (indexOf >= 32) {
            str = str.substring(indexOf - 32, indexOf);
        }
        indexOf = 1730056868;
        while (i < str.length()) {
            indexOf ^= str.charAt(i);
            indexOf += ((((indexOf << 1) + (indexOf << 4)) + (indexOf << 7)) + (indexOf << 8)) + (indexOf << 24);
            i++;
        }
        return Math.abs(indexOf) % list.size();
    }

    public Map<String, List<String>> fetchVideoDomain() {
        Map<String, List<String>> hashMap = new HashMap();
        Map map = this.domainMap;
        if (map != null) {
            if (map.size() != 0) {
                for (String str : this.domainMap.keySet()) {
                    Domain domain = (Domain) this.domainMap.get(str);
                    if (domain != null) {
                        List arrayList = new ArrayList();
                        arrayList.addAll(domain.getVideo_addr());
                        if (!ArrayUtils.isEmpty(arrayList)) {
                            hashMap.put(str, arrayList);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public Map<String, List<String>> fetchImgDomain() {
        Map<String, List<String>> hashMap = new HashMap();
        Map map = this.domainMap;
        if (map != null) {
            if (map.size() != 0) {
                for (String str : this.domainMap.keySet()) {
                    Domain domain = (Domain) this.domainMap.get(str);
                    if (domain != null) {
                        List arrayList = new ArrayList();
                        arrayList.addAll(domain.getImg_addr());
                        if (!ArrayUtils.isEmpty(arrayList)) {
                            hashMap.put(str, arrayList);
                        }
                    }
                }
            }
        }
        return hashMap;
    }
}
