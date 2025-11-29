package com.seven.movie.commonservice.user.bean;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes10.dex */
public class SerializableMap implements Serializable {
    private Map<String, Object> mStringObjectMap;

    public Map<String, Object> getStringObjectMap() {
        return this.mStringObjectMap;
    }

    public void setStringObjectMap(Map<String, Object> map) {
        this.mStringObjectMap = map;
    }
}
