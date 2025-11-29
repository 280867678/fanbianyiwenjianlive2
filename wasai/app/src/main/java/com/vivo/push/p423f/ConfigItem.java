package com.vivo.push.p423f;

/* renamed from: com.vivo.push.f.d */
/* loaded from: classes2.dex */
public final class ConfigItem {

    /* renamed from: a */
    private String f19185a;

    /* renamed from: b */
    private String f19186b;

    public ConfigItem(String str, String str2) {
        this.f19185a = str;
        this.f19186b = str2;
    }

    /* renamed from: a */
    public final String m5237a() {
        return this.f19185a;
    }

    /* renamed from: b */
    public final String m5236b() {
        return this.f19186b;
    }

    public final int hashCode() {
        String str = this.f19185a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ConfigItem dVar = (ConfigItem) obj;
        String str = this.f19185a;
        if (str == null) {
            if (dVar.f19185a != null) {
                return false;
            }
        } else if (!str.equals(dVar.f19185a)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "ConfigItem{mKey='" + this.f19185a + "', mValue='" + this.f19186b + "'}";
    }
}
