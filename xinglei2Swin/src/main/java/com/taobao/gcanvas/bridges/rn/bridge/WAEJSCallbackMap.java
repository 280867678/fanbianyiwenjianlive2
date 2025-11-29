package com.taobao.gcanvas.bridges.rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap.IJSCallbackMapKeySetIterator;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WAEJSCallbackMap implements IJSCallbackMap {
    private Map mMap;

    private static class WAEJSCallbackMapIterator implements IJSCallbackMapKeySetIterator {
        int index = null;
        private Object[] keys;

        public WAEJSCallbackMapIterator(WAEJSCallbackMap wAEJSCallbackMap) {
            this.keys = wAEJSCallbackMap.mMap.keySet().toArray();
        }

        public boolean hasNextKey() {
            return this.index < this.keys.length - 1;
        }

        public String nextKey() {
            Object[] objArr = this.keys;
            int i = this.index;
            this.index = i + 1;
            return (String) objArr[i];
        }
    }

    public WAEJSCallbackMap(Map map) {
        this.mMap = map;
    }

    public WAEJSCallbackMap() {
        this.mMap = new HashMap();
    }

    public Map getMap() {
        return this.mMap;
    }

    public boolean hasKey(String str) {
        return this.mMap.containsKey(str);
    }

    public boolean isNull(String str) {
        if (this.mMap.containsKey(str)) {
            if (this.mMap.get(str) != null) {
                return null;
            }
        }
        return true;
    }

    public boolean getBoolean(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof Boolean)) ? ((Boolean) this.mMap.get(str)).booleanValue() : null;
    }

    public double getDouble(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof Number)) ? ((Number) this.mMap.get(str)).doubleValue() : 0.0d;
    }

    public int getInt(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof Number)) ? ((Number) this.mMap.get(str)).intValue() : null;
    }

    public String getString(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof String)) ? (String) this.mMap.get(str) : null;
    }

    public IJSCallbackArray getArray(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof List)) ? new WAEJSCallbackArray((List) this.mMap.get(str)) : null;
    }

    public IJSCallbackMap getMap(String str) {
        return (this.mMap.containsKey(str) && (this.mMap.get(str) instanceof List)) ? new WAEJSCallbackMap((Map) this.mMap.get(str)) : null;
    }

    public IJSCallbackType getType(String str) {
        if (this.mMap.containsKey(str)) {
            str = this.mMap.get(str);
            if (str == null) {
                return IJSCallbackType.Null;
            }
            if (str instanceof Map) {
                return IJSCallbackType.Map;
            }
            if (str instanceof Boolean) {
                return IJSCallbackType.Boolean;
            }
            if (str instanceof String) {
                return IJSCallbackType.String;
            }
            if (str instanceof List) {
                return IJSCallbackType.Array;
            }
            if ((str instanceof Number) != null) {
                return IJSCallbackType.Number;
            }
        }
        throw new RuntimeException("unknown type");
    }

    public IJSCallbackMapKeySetIterator keySetIterator() {
        return new WAEJSCallbackMapIterator(this);
    }

    public void putNull(String str) {
        this.mMap.put(str, null);
    }

    public void putBoolean(String str, boolean z) {
        this.mMap.put(str, Boolean.valueOf(z));
    }

    public void putDouble(String str, double d) {
        this.mMap.put(str, Double.valueOf(d));
    }

    public void putInt(String str, int i) {
        this.mMap.put(str, Integer.valueOf(i));
    }

    public void putString(String str, String str2) {
        this.mMap.put(str, str2);
    }

    public void putArray(String str, IJSCallbackArray iJSCallbackArray) {
        if (iJSCallbackArray instanceof WAEJSCallbackArray) {
            this.mMap.put(str, ((WAEJSCallbackArray) iJSCallbackArray).getArray());
        }
    }

    public void putMap(String str, IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            this.mMap.put(str, ((WAEJSCallbackMap) iJSCallbackMap).getMap());
        }
    }

    public void merge(IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            iJSCallbackMap = ((WAEJSCallbackMap) iJSCallbackMap).getMap();
            for (Object next : iJSCallbackMap.keySet()) {
                this.mMap.put(next, iJSCallbackMap.get(next));
            }
        }
    }
}
