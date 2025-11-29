package com.seven.movie.commonservice.wallet.bean;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.DebugKt;

public class ThirdLoginp {
    private String appletsAlias;
    private H5Info h5Loading;
    private int openType;
    private String params;
    private int showType;

    public int getOpenType() {
        return this.openType;
    }

    public void setOpenType(int i) {
        this.openType = i;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public String getAppletsAlias() {
        return this.appletsAlias;
    }

    public void setAppletsAlias(String str) {
        this.appletsAlias = str;
    }

    public String getParams() {
        return this.params;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public String getOrientation() {
        int i = this.showType;
        if (i == 0) {
            return "landscape";
        }
        return i == 1 ? "portrait" : DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
    }

    public String getUrl() {
        if (TextUtils.isEmpty(this.params)) {
            return this.appletsAlias;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.appletsAlias);
        stringBuilder.append("?");
        stringBuilder.append(this.params);
        return stringBuilder.toString();
    }

    public Map<String, Object> getCoverConfigParams() {
        if (this.h5Loading == null) {
            return new HashMap();
        }
        Map hashMap = new HashMap();
        String str = ",";
        String[] split = this.h5Loading.getCoordinate().split(str);
        String str2 = "y";
        String str3 = "x";
        if (split.length >= 2) {
            hashMap.put(str3, Integer.valueOf(split[0]));
            hashMap.put(str2, Integer.valueOf(split[1]));
        }
        String str4 = "width";
        hashMap.put(str4, Integer.valueOf(this.h5Loading.getFrameWidth()));
        String str5 = "height";
        hashMap.put(str5, Integer.valueOf(this.h5Loading.getFrameHeight()));
        Map hashMap2 = new HashMap();
        hashMap2.put("url", this.h5Loading.getLoadingImg());
        hashMap2.put("spriteCount", Integer.valueOf(this.h5Loading.getFrames()));
        hashMap2.put("interval", Float.valueOf(1.0f / ((float) (this.h5Loading.getFrameInterval() == 0 ? 1 : this.h5Loading.getFrameInterval()))));
        hashMap2.put("cropWidth", Integer.valueOf(this.h5Loading.getFrameWidth()));
        hashMap2.put("cropHeight", Integer.valueOf(this.h5Loading.getFrameHeight()));
        Map hashMap3 = new HashMap();
        String[] split2 = this.h5Loading.getCloseCoordinate().split(str);
        if (split2.length >= 2) {
            hashMap3.put(str3, Integer.valueOf(split2[0]));
            hashMap3.put(str2, Integer.valueOf(split2[1]));
        }
        hashMap3.put(str4, Integer.valueOf(this.h5Loading.getCloseWidth()));
        hashMap3.put(str5, Integer.valueOf(this.h5Loading.getCloseHeight()));
        Map<String, Object> hashMap4 = new HashMap();
        hashMap4.put("background", this.h5Loading.getImg());
        hashMap4.put("spinFrame", hashMap);
        hashMap4.put("spin", hashMap2);
        hashMap4.put("closeFrame", hashMap3);
        hashMap4.put("close", this.h5Loading.getCloseImg());
        return hashMap4;
    }

    public Map<String, Object> getConfigInfo() {
        Map<String, Object> hashMap = new HashMap();
        Map coverConfigParams = getCoverConfigParams();
        if (coverConfigParams.size() != 0) {
            hashMap.put("cover", coverConfigParams);
            hashMap.put("pageOrientation", getOrientation());
        }
        return hashMap;
    }
}
