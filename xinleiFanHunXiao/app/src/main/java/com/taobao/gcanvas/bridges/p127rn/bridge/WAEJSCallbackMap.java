package com.taobao.gcanvas.bridges.p127rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackMap */
/* loaded from: classes12.dex */
public class WAEJSCallbackMap implements IJSCallbackMap {
    private Map mMap;

    public WAEJSCallbackMap(Map map) {
        this.mMap = map;
    }

    public WAEJSCallbackMap() {
        this.mMap = new HashMap();
    }

    public Map getMap() {
        return this.mMap;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public boolean hasKey(String str) {
        return this.mMap.containsKey(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public boolean isNull(String str) {
        return !this.mMap.containsKey(str) || this.mMap.get(str) == null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public boolean getBoolean(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof Boolean)) {
            return false;
        }
        return ((Boolean) this.mMap.get(str)).booleanValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public double getDouble(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof Number)) {
            return 0.0d;
        }
        return ((Number) this.mMap.get(str)).doubleValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public int getInt(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof Number)) {
            return 0;
        }
        return ((Number) this.mMap.get(str)).intValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public String getString(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof String)) {
            return null;
        }
        return (String) this.mMap.get(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public IJSCallbackArray getArray(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof List)) {
            return null;
        }
        return new WAEJSCallbackArray((List) this.mMap.get(str));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public IJSCallbackMap getMap(String str) {
        if (!this.mMap.containsKey(str) || !(this.mMap.get(str) instanceof List)) {
            return null;
        }
        return new WAEJSCallbackMap((Map) this.mMap.get(str));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public IJSCallbackType getType(String str) {
        if (this.mMap.containsKey(str)) {
            Object obj = this.mMap.get(str);
            if (obj == null) {
                return IJSCallbackType.Null;
            }
            if (obj instanceof Map) {
                return IJSCallbackType.Map;
            }
            if (obj instanceof Boolean) {
                return IJSCallbackType.Boolean;
            }
            if (obj instanceof String) {
                return IJSCallbackType.String;
            }
            if (obj instanceof List) {
                return IJSCallbackType.Array;
            }
            if (obj instanceof Number) {
                return IJSCallbackType.Number;
            }
        }
        throw new RuntimeException("unknown type");
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public IJSCallbackMap.IJSCallbackMapKeySetIterator keySetIterator() {
        return new WAEJSCallbackMapIterator(this);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putNull(String str) {
        this.mMap.put(str, null);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putBoolean(String str, boolean z) {
        this.mMap.put(str, Boolean.valueOf(z));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putDouble(String str, double d) {
        this.mMap.put(str, Double.valueOf(d));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putInt(String str, int i) {
        this.mMap.put(str, Integer.valueOf(i));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putString(String str, String str2) {
        this.mMap.put(str, str2);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putArray(String str, IJSCallbackArray iJSCallbackArray) {
        if (iJSCallbackArray instanceof WAEJSCallbackArray) {
            this.mMap.put(str, ((WAEJSCallbackArray) iJSCallbackArray).getArray());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void putMap(String str, IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            this.mMap.put(str, ((WAEJSCallbackMap) iJSCallbackMap).getMap());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap
    public void merge(IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            Map map = ((WAEJSCallbackMap) iJSCallbackMap).getMap();
            for (Object obj : map.keySet()) {
                this.mMap.put(obj, map.get(obj));
            }
        }
    }

    /* renamed from: com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackMap$WAEJSCallbackMapIterator */
    /* loaded from: classes12.dex */
    private static class WAEJSCallbackMapIterator implements IJSCallbackMap.IJSCallbackMapKeySetIterator {
        int index = 0;
        private Object[] keys;

        public WAEJSCallbackMapIterator(WAEJSCallbackMap wAEJSCallbackMap) {
            this.keys = wAEJSCallbackMap.mMap.keySet().toArray();
        }

        @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap.IJSCallbackMapKeySetIterator
        public boolean hasNextKey() {
            return this.index < this.keys.length - 1;
        }

        @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap.IJSCallbackMapKeySetIterator
        public String nextKey() {
            Object[] objArr = this.keys;
            int i = this.index;
            this.index = i + 1;
            return (String) objArr[i];
        }
    }
}
