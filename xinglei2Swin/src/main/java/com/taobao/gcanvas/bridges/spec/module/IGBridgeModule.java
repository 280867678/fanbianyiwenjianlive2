package com.taobao.gcanvas.bridges.spec.module;

import org.json.JSONArray;
import org.json.JSONObject;

public interface IGBridgeModule<JSCallback> {

    public enum ContextType {
        _2D(0),
        _3D(1);
        
        private int value;

        private ContextType(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }

    void bindImageTexture(String str, String str2, int i, JSCallback jSCallback);

    String enable(JSONObject jSONObject);

    void preLoadImage(JSONArray jSONArray, JSCallback jSCallback);

    void render(String str, String str2);

    void setContextType(String str, ContextType contextType);

    void setDevicePixelRatio(String str, double d);

    void setLogLevel(int i);

    void texImage2D(String str, int i, int i2, int i3, int i4, int i5, String str2);

    void texSubImage2D(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2);
}
