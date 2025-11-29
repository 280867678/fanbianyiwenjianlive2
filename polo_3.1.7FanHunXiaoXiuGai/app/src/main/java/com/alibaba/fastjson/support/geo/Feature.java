package com.alibaba.fastjson.support.geo;

import android.support.transition.Transition;
import com.alibaba.fastjson.annotation.JSONType;
import java.util.LinkedHashMap;
import java.util.Map;

@JSONType(orders = {"type", Transition.MATCH_ID_STR, "bbox", "coordinates", "properties"}, typeName = "Feature")
/* loaded from: classes.dex */
public class Feature extends Geometry {
    public Geometry geometry;

    /* renamed from: id */
    public String f241id;
    public Map<String, String> properties = new LinkedHashMap();

    public Feature() {
        super("Feature");
    }

    public Geometry getGeometry() {
        return this.geometry;
    }

    public String getId() {
        return this.f241id;
    }

    public Map<String, String> getProperties() {
        return this.properties;
    }

    public void setGeometry(Geometry geometry) {
        this.geometry = geometry;
    }

    public void setId(String str) {
        this.f241id = str;
    }

    public void setProperties(Map<String, String> map) {
        this.properties = map;
    }
}
