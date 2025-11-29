package com.seven.movie.commonservice.wallet.bean;

import android.text.TextUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes10.dex */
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
        return i == 0 ? "landscape" : i == 1 ? "portrait" : DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
    }

    public String getUrl() {
        if (TextUtils.isEmpty(this.params)) {
            return this.appletsAlias;
        }
        return this.appletsAlias + "?" + this.params;
    }

    public Map<String, Object> getCoverConfigParams() {
        if (this.h5Loading == null) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        String[] split = this.h5Loading.getCoordinate().split(CommonUtils.COMMA_STR);
        if (split.length >= 2) {
            hashMap.put("x", Integer.valueOf(split[0]));
            hashMap.put("y", Integer.valueOf(split[1]));
        }
        hashMap.put("width", Integer.valueOf(this.h5Loading.getFrameWidth()));
        hashMap.put("height", Integer.valueOf(this.h5Loading.getFrameHeight()));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("url", this.h5Loading.getLoadingImg());
        hashMap2.put("spriteCount", Integer.valueOf(this.h5Loading.getFrames()));
        hashMap2.put("interval", Float.valueOf(1.0f / (this.h5Loading.getFrameInterval() == 0 ? 1 : this.h5Loading.getFrameInterval())));
        hashMap2.put("cropWidth", Integer.valueOf(this.h5Loading.getFrameWidth()));
        hashMap2.put("cropHeight", Integer.valueOf(this.h5Loading.getFrameHeight()));
        HashMap hashMap3 = new HashMap();
        String[] split2 = this.h5Loading.getCloseCoordinate().split(CommonUtils.COMMA_STR);
        if (split2.length >= 2) {
            hashMap3.put("x", Integer.valueOf(split2[0]));
            hashMap3.put("y", Integer.valueOf(split2[1]));
        }
        hashMap3.put("width", Integer.valueOf(this.h5Loading.getCloseWidth()));
        hashMap3.put("height", Integer.valueOf(this.h5Loading.getCloseHeight()));
        HashMap hashMap4 = new HashMap();
        hashMap4.put("background", this.h5Loading.getImg());
        hashMap4.put("spinFrame", hashMap);
        hashMap4.put("spin", hashMap2);
        hashMap4.put("closeFrame", hashMap3);
        hashMap4.put("close", this.h5Loading.getCloseImg());
        return hashMap4;
    }

    public Map<String, Object> getConfigInfo() {
        HashMap hashMap = new HashMap();
        Map<String, Object> coverConfigParams = getCoverConfigParams();
        if (coverConfigParams.size() != 0) {
            hashMap.put("cover", coverConfigParams);
            hashMap.put("pageOrientation", getOrientation());
        }
        return hashMap;
    }
}
