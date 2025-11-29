package com.google.android.exoplayer2.util;

import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.i8 */
/* loaded from: classes6.dex */
public abstract class AbstractC1491i8 {
    public boolean OooO00o;
    public Map<String, String> OooO0O0;

    public Map<String, String> OooO00o() {
        return this.OooO0O0;
    }

    public boolean OooO0O0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        Map<String, String> map;
        if (this == obj) {
            return true;
        }
        if (obj != null && AbstractC1491i8.class == obj.getClass()) {
            AbstractC1491i8 i8Var = (AbstractC1491i8) obj;
            if (this.OooO00o == i8Var.OooO0O0() && ((map = this.OooO0O0) == null ? i8Var.OooO00o() == null : map.equals(i8Var.OooO00o()))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.OooO00o ? 1 : 0) * 31;
        Map<String, String> map = this.OooO0O0;
        return i + (map != null ? map.hashCode() : 0);
    }
}
