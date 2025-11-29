package com.taobao.gcanvas.bridges.rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

    public int size() {
        return this.mArray.size();
    }

    public boolean isNull(int i) {
        if (this.mArray.size() > i) {
            if (this.mArray.get(i) != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean getBoolean(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof Boolean) {
                return ((Boolean) i).booleanValue();
            }
        }
        return false;
    }

    public double getDouble(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof Number) {
                return (double) ((Number) i).floatValue();
            }
        }
        return 0.0d;
    }

    public int getInt(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof Number) {
                return ((Number) i).intValue();
            }
        }
        return 0;
    }

    public String getString(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof String) {
                return (String) i;
            }
        }
        return 0;
    }

    public IJSCallbackArray getArray(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof List) {
                return new WAEJSCallbackArray((List) i);
            }
        }
        return 0;
    }

    public IJSCallbackMap getMap(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i instanceof Map) {
                return new WAEJSCallbackMap((Map) i);
            }
        }
        return 0;
    }

    public IJSCallbackType getType(int i) {
        if (this.mArray.size() > i) {
            i = this.mArray.get(i);
            if (i == 0) {
                return IJSCallbackType.Null;
            }
            if (i instanceof Map) {
                return IJSCallbackType.Map;
            }
            if (i instanceof Boolean) {
                return IJSCallbackType.Boolean;
            }
            if (i instanceof String) {
                return IJSCallbackType.String;
            }
            if (i instanceof List) {
                return IJSCallbackType.Array;
            }
            if ((i instanceof Number) != 0) {
                return IJSCallbackType.Number;
            }
        }
        throw new RuntimeException("unknown type");
    }

    public void pushNull() {
        this.mArray.add(null);
    }

    public void pushBoolean(boolean z) {
        this.mArray.add(Boolean.valueOf(z));
    }

    public void pushDouble(double d) {
        this.mArray.add(Double.valueOf(d));
    }

    public void pushInt(int i) {
        this.mArray.add(Integer.valueOf(i));
    }

    public void pushString(String str) {
        this.mArray.add(str);
    }

    public void pushArray(IJSCallbackArray iJSCallbackArray) {
        if (iJSCallbackArray instanceof WAEJSCallbackArray) {
            this.mArray.add(((WAEJSCallbackArray) iJSCallbackArray).getArray());
        }
    }

    public void pushMap(IJSCallbackMap iJSCallbackMap) {
        if (iJSCallbackMap instanceof WAEJSCallbackMap) {
            this.mArray.add(((WAEJSCallbackMap) iJSCallbackMap).getMap());
        }
    }
}
