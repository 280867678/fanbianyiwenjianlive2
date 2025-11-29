package com.taobao.gcanvas.bridges.spec.module;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IGBridgeModule<JSCallback> {
    /* renamed from: a */
    String mo31215a(JSONObject jSONObject);

    /* renamed from: a */
    void mo31213a(int i);

    /* renamed from: a */
    void mo31218a(String str, double d);

    /* renamed from: a */
    void mo31209a(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2);

    /* renamed from: a */
    void mo31208a(String str, int i, int i2, int i3, int i4, int i5, String str2);

    /* renamed from: a */
    void mo31217a(String str, ContextType contextType);

    /* renamed from: a */
    void mo31216a(String str, String str2);

    /* renamed from: a */
    void mo31207a(String str, String str2, int i, JSCallback jscallback);

    /* renamed from: a */
    void mo31206a(JSONArray jSONArray, JSCallback jscallback);

    /* loaded from: classes5.dex */
    public enum ContextType {
        _2D(0),
        _3D(1);
        
        private int value;

        ContextType(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }
}
