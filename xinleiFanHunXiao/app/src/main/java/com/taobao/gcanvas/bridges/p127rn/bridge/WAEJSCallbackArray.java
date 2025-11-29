package com.taobao.gcanvas.bridges.p127rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackArray */
/* loaded from: classes12.dex */
public class WAEJSCallbackArray implements IJSCallbackArray {
    private List mArray;

    public WAEJSCallbackArray(List list) {
        this.mArray = list;
    }

    public WAEJSCallbackArray() {
        this.mArray = new ArrayList();
    }

    public List getArray() {
        return this.mArray;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public int size() {
        return this.mArray.size();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public boolean isNull(int i) {
        return this.mArray.size() <= i || this.mArray.get(i) == null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public boolean getBoolean(int i) {
        if (this.mArray.size() <= i) {
            return false;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public double getDouble(int i) {
        if (this.mArray.size() <= i) {
            return 0.0d;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        return 0.0d;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public int getInt(int i) {
        if (this.mArray.size() <= i) {
            return 0;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public String getString(int i) {
        if (this.mArray.size() <= i) {
            return null;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public IJSCallbackArray getArray(int i) {
        if (this.mArray.size() <= i) {
            return null;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof List) {
            return new WAEJSCallbackArray((List) obj);
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public IJSCallbackMap getMap(int i) {
        if (this.mArray.size() <= i) {
            return null;
        }
        Object obj = this.mArray.get(i);
        if (obj instanceof Map) {
            return new WAEJSCallbackMap((Map) obj);
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public IJSCallbackType getType(int i) {
        if (this.mArray.size() > i) {
            Object obj = this.mArray.get(i);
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

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushNull() {
        this.mArray.add(null);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushBoolean(boolean z) {
        this.mArray.add(Boolean.valueOf(z));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushDouble(double d) {
        this.mArray.add(Double.valueOf(d));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushInt(int i) {
        this.mArray.add(Integer.valueOf(i));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushString(String str) {
        this.mArray.add(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushArray(IJSCallbackArray iJSCallbackArray) {
        if (iJSCallbackArray instanceof WAEJSCallbackArray) {
            this.mArray.add(((WAEJSCallbackArray) iJSCallbackArray).getArray());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray
    public void pushMap(IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            this.mArray.add(((WAEJSCallbackMap) iJSCallbackMap).getMap());
        }
    }
}
