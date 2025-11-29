package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.seven.movie.commonservice.utils.UrlParse;
import java.util.List;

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
        int i = 0;
        if (ArrayUtils.isEmpty(list) || StringUtils.isEmpty(this.urlPath)) {
            return 0;
        }
        int indexOf = this.urlPath.indexOf(".");
        if (indexOf <= 8) {
            return 0;
        }
        String str = this.urlPath;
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

    public String getChannelOneImgAdr() {
        Domain domain = this.channel1;
        String str = "";
        if (domain == null) {
            return str;
        }
        List img_addr = domain.getImg_addr();
        if (ArrayUtils.isEmpty(img_addr)) {
            return str;
        }
        String str2 = (String) img_addr.get(calHostIndex(img_addr));
        return StringUtils.isEmpty(str2) ? str : str2;
    }

    public String getChannelTwoImgAdr() {
        Domain domain = this.channel2;
        String str = "";
        if (domain == null) {
            return str;
        }
        List img_addr = domain.getImg_addr();
        if (ArrayUtils.isEmpty(img_addr)) {
            return str;
        }
        String str2 = (String) img_addr.get(calHostIndex(img_addr));
        return StringUtils.isEmpty(str2) ? str : str2;
    }

    public String getChannelOneVideoAdr() {
        Domain domain = this.channel1;
        String str = "";
        if (domain == null) {
            return str;
        }
        List video_addr = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(video_addr)) {
            return str;
        }
        String str2 = (String) video_addr.get(calHostIndex(video_addr));
        return StringUtils.isEmpty(str2) ? str : str2;
    }

    public String getChannelTwoVideoAdr() {
        Domain domain = this.channel2;
        String str = "";
        if (domain == null) {
            return str;
        }
        List video_addr = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(video_addr)) {
            return str;
        }
        String str2 = (String) video_addr.get(calHostIndex(video_addr));
        return StringUtils.isEmpty(str2) ? str : str2;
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

    public String getFullVideoUrl(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        int channelType = getChannelType(str);
        str = UrlParse.fetchUrlNoParam(str);
        this.urlPath = str;
        if (channelType == -1) {
            return concatUrl(getChannelOneVideoAdr(), str);
        }
        String channelOneVideoAdr;
        if (channelType == 0) {
            channelOneVideoAdr = getChannelOneVideoAdr();
        } else if (channelType != 2) {
            channelOneVideoAdr = "";
        } else {
            channelOneVideoAdr = getChannelTwoVideoAdr();
        }
        return concatUrl(channelOneVideoAdr, str);
    }

    public String getFullImgUrl(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        int channelType = getChannelType(str);
        str = UrlParse.fetchUrlNoParam(str);
        this.urlPath = str;
        if (channelType == -1) {
            return concatUrl(getChannelOneImgAdr(), str);
        }
        String channelOneImgAdr;
        if (channelType == 0) {
            channelOneImgAdr = getChannelOneImgAdr();
        } else if (channelType != 2) {
            channelOneImgAdr = "";
        } else {
            channelOneImgAdr = getChannelTwoImgAdr();
        }
        return concatUrl(channelOneImgAdr, str);
    }

    private int getChannelType(String str) {
        int i = -1;
        if (StringUtils.isEmpty(str)) {
            return -1;
        }
        str = UrlParse.urlParamForKey(str, "type");
        if (StringUtils.isEmpty(str)) {
            return -1;
        }
        try {
            i = Integer.valueOf(str.trim()).intValue();
        } catch (String str2) {
            str2.printStackTrace();
        }
        return i;
    }
}
