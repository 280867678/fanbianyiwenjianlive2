package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.xiaomi.push.fz */
/* loaded from: classes2.dex */
public class C6500fz implements AbstractC6507gd {

    /* renamed from: a */
    private String f24675a;

    /* renamed from: a */
    private List<C6500fz> f24676a;

    /* renamed from: a */
    private String[] f24677a;

    /* renamed from: b */
    private String f24678b;

    /* renamed from: b */
    private String[] f24679b;

    /* renamed from: c */
    private String f24680c;

    public C6500fz(String str, String str2, String[] strArr, String[] strArr2) {
        this.f24677a = null;
        this.f24679b = null;
        this.f24676a = null;
        this.f24675a = str;
        this.f24678b = str2;
        this.f24677a = strArr;
        this.f24679b = strArr2;
    }

    public C6500fz(String str, String str2, String[] strArr, String[] strArr2, String str3, List<C6500fz> list) {
        this.f24677a = null;
        this.f24679b = null;
        this.f24676a = null;
        this.f24675a = str;
        this.f24678b = str2;
        this.f24677a = strArr;
        this.f24679b = strArr2;
        this.f24680c = str3;
        this.f24676a = list;
    }

    /* renamed from: a */
    public static C6500fz m1820a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> keySet = bundle2.keySet();
        String[] strArr = new String[keySet.size()];
        String[] strArr2 = new String[keySet.size()];
        int i = 0;
        for (String str : keySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(m1820a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new C6500fz(string, string2, strArr, strArr2, string3, arrayList);
    }

    /* renamed from: a */
    public static Parcelable[] m1816a(List<C6500fz> list) {
        return m1815a((C6500fz[]) list.toArray(new C6500fz[list.size()]));
    }

    /* renamed from: a */
    public static Parcelable[] m1815a(C6500fz[] fzVarArr) {
        if (fzVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fzVarArr.length];
        for (int i = 0; i < fzVarArr.length; i++) {
            parcelableArr[i] = fzVarArr[i].m1822a();
        }
        return parcelableArr;
    }

    /* renamed from: a */
    public Bundle m1823a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f24675a);
        bundle.putString("ext_ns", this.f24678b);
        bundle.putString("ext_text", this.f24680c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f24677a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f24677a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f24679b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<C6500fz> list = this.f24676a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", m1816a(this.f24676a));
        }
        return bundle;
    }

    /* renamed from: a */
    public Parcelable m1822a() {
        return m1823a();
    }

    /* renamed from: a */
    public String m1821a() {
        return this.f24675a;
    }

    /* renamed from: a */
    public String m1818a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        } else if (this.f24677a == null) {
            return null;
        } else {
            int i = 0;
            while (true) {
                String[] strArr = this.f24677a;
                if (i >= strArr.length) {
                    return null;
                }
                if (str.equals(strArr[i])) {
                    return this.f24679b[i];
                }
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m1819a(C6500fz fzVar) {
        if (this.f24676a == null) {
            this.f24676a = new ArrayList();
        }
        if (!this.f24676a.contains(fzVar)) {
            this.f24676a.add(fzVar);
        }
    }

    /* renamed from: a */
    public void m1817a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = C6520gn.m1727a(str);
        }
        this.f24680c = str;
    }

    /* renamed from: b */
    public String m1814b() {
        return this.f24678b;
    }

    /* renamed from: c */
    public String m1813c() {
        return !TextUtils.isEmpty(this.f24680c) ? C6520gn.m1724b(this.f24680c) : this.f24680c;
    }

    @Override // com.xiaomi.push.AbstractC6507gd
    /* renamed from: d */
    public String mo1755d() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f24675a);
        if (!TextUtils.isEmpty(this.f24678b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f24678b);
            sb.append("\"");
        }
        String[] strArr = this.f24677a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f24677a.length; i++) {
                if (!TextUtils.isEmpty(this.f24679b[i])) {
                    sb.append(" ");
                    sb.append(this.f24677a[i]);
                    sb.append("=\"");
                    sb.append(C6520gn.m1727a(this.f24679b[i]));
                    sb.append("\"");
                }
            }
        }
        if (!TextUtils.isEmpty(this.f24680c)) {
            sb.append(">");
            sb.append(this.f24680c);
        } else {
            List<C6500fz> list = this.f24676a;
            if (list == null || list.size() <= 0) {
                str = "/>";
                sb.append(str);
                return sb.toString();
            }
            sb.append(">");
            for (C6500fz fzVar : this.f24676a) {
                sb.append(fzVar.mo1755d());
            }
        }
        sb.append("</");
        sb.append(this.f24675a);
        str = ">";
        sb.append(str);
        return sb.toString();
    }

    public String toString() {
        return mo1755d();
    }
}
