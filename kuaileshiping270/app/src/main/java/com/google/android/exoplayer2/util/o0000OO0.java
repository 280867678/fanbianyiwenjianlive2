package com.google.android.exoplayer2.util;

import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public class o0000OO0 {
    public String OooO0OO;
    public LinkedHashMap OooO0O0 = new LinkedHashMap();
    public HashMap<String, String> OooO0Oo = new HashMap<>();
    public boolean OooO0o0 = false;
    public int OooO00o = 0;

    public o0000OO0(String str, String str2) {
        this.OooO0OO = "";
        this.OooO0O0.put("URL_KEY_DEFAULT", str);
        this.OooO0OO = str2;
    }

    public o0000OO0 OooO00o() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.OooO0O0);
        return new o0000OO0(linkedHashMap, this.OooO0OO);
    }

    public boolean OooO0O0(Object obj) {
        if (obj != null) {
            return this.OooO0O0.containsValue(obj);
        }
        return false;
    }

    public Object OooO0OO() {
        return OooO0o0(this.OooO00o);
    }

    public Object OooO0Oo() {
        return OooO0o(this.OooO00o);
    }

    public Object OooO0o(int i) {
        int i2 = 0;
        for (Object obj : this.OooO0O0.keySet()) {
            if (i2 == i) {
                return this.OooO0O0.get(obj);
            }
            i2++;
        }
        return null;
    }

    public String OooO0o0(int i) {
        int i2 = 0;
        for (Object obj : this.OooO0O0.keySet()) {
            if (i2 == i) {
                return obj.toString();
            }
            i2++;
        }
        return null;
    }

    public o0000OO0(LinkedHashMap linkedHashMap, String str) {
        this.OooO0OO = "";
        this.OooO0O0.clear();
        this.OooO0O0.putAll(linkedHashMap);
        this.OooO0OO = str;
    }
}
