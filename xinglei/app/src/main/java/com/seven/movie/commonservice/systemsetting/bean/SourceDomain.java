package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.List;

/* loaded from: classes10.dex */
public class SourceDomain {
    public static final int CHANNEL_ONE = 0;
    public static final int CHANNEL_TWO = 2;
    @SerializedName("0")
    private Domain channel1;
    @SerializedName("2")
    private Domain channel2;
    private String urlPath;

    public Domain getChannel1() {
        return this.channel1;
    }

    public void setChannel1(Domain domain) {
        this.channel1 = domain;
    }

    public Domain getChannel2() {
        return this.channel2;
    }

    public void setChannel2(Domain domain) {
        this.channel2 = domain;
    }

    public void setUrlPath(String str) {
        this.urlPath = str;
    }

    private int calHostIndex(List<String> list) {
        int indexOf;
        if (ArrayUtils.isEmpty(list) || StringUtils.isEmpty(this.urlPath) || (indexOf = this.urlPath.indexOf(".")) <= 8) {
            return 0;
        }
        String str = this.urlPath;
        if (indexOf >= 32) {
            str = str.substring(indexOf - 32, indexOf);
        }
        int i = 1730056868;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int charAt = i ^ str.charAt(i2);
            i = charAt + (charAt << 1) + (charAt << 4) + (charAt << 7) + (charAt << 8) + (charAt << 24);
        }
        return Math.abs(i) % list.size();
    }

    public String getChannelOneImgAdr() {
        Domain domain = this.channel1;
        if (domain == null) {
            return "";
        }
        List<String> img_addr = domain.getImg_addr();
        if (ArrayUtils.isEmpty(img_addr)) {
            return "";
        }
        String str = img_addr.get(calHostIndex(img_addr));
        return StringUtils.isEmpty(str) ? "" : str;
    }

    public String getChannelTwoImgAdr() {
        Domain domain = this.channel2;
        if (domain == null) {
            return "";
        }
        List<String> img_addr = domain.getImg_addr();
        if (ArrayUtils.isEmpty(img_addr)) {
            return "";
        }
        String str = img_addr.get(calHostIndex(img_addr));
        return StringUtils.isEmpty(str) ? "" : str;
    }

    public String getChannelOneVideoAdr() {
        Domain domain = this.channel1;
        if (domain == null) {
            return "";
        }
        List<String> video_addr = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(video_addr)) {
            return "";
        }
        String str = video_addr.get(calHostIndex(video_addr));
        return StringUtils.isEmpty(str) ? "" : str;
    }

    public String getChannelTwoVideoAdr() {
        Domain domain = this.channel2;
        if (domain == null) {
            return "";
        }
        List<String> video_addr = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(video_addr)) {
            return "";
        }
        String str = video_addr.get(calHostIndex(video_addr));
        return StringUtils.isEmpty(str) ? "" : str;
    }

    private String concatUrl(String str, String str2) {
        if (str2.toLowerCase().startsWith("http")) {
            return str2;
        }
        return str + str2;
    }

    public String getFullVideoUrl(String str) {
        String str2;
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        int channelType = getChannelType(str);
        String fetchUrlNoParam = UrlParse.fetchUrlNoParam(str);
        this.urlPath = fetchUrlNoParam;
        if (channelType == -1) {
            return concatUrl(getChannelOneVideoAdr(), fetchUrlNoParam);
        }
        if (channelType != 0) {
            str2 = channelType != 2 ? "" : getChannelTwoVideoAdr();
        } else {
            str2 = getChannelOneVideoAdr();
        }
        return concatUrl(str2, fetchUrlNoParam);
    }

    public String getFullImgUrl(String str) {
        String str2;
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        int channelType = getChannelType(str);
        String fetchUrlNoParam = UrlParse.fetchUrlNoParam(str);
        this.urlPath = fetchUrlNoParam;
        if (channelType == -1) {
            return concatUrl(getChannelOneImgAdr(), fetchUrlNoParam);
        }
        if (channelType != 0) {
            str2 = channelType != 2 ? "" : getChannelTwoImgAdr();
        } else {
            str2 = getChannelOneImgAdr();
        }
        return concatUrl(str2, fetchUrlNoParam);
    }

    private int getChannelType(String str) {
        if (StringUtils.isEmpty(str)) {
            return -1;
        }
        String urlParamForKey = UrlParse.urlParamForKey(str, "type");
        if (StringUtils.isEmpty(urlParamForKey)) {
            return -1;
        }
        try {
            return Integer.valueOf(urlParamForKey.trim()).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
