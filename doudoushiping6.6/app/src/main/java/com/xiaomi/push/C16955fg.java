package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: com.xiaomi.push.fg */
/* loaded from: classes3.dex */
public class C16955fg implements AbstractC16960fk {

    /* renamed from: a */
    private String f53342a;

    /* renamed from: b */
    private String f53343b;

    /* renamed from: c */
    private String[] f53344c;

    /* renamed from: d */
    private String[] f53345d;

    /* renamed from: e */
    private String f53346e;

    /* renamed from: f */
    private List<C16955fg> f53347f;

    public C16955fg(String str, String str2, String[] strArr, String[] strArr2) {
        this.f53344c = null;
        this.f53345d = null;
        this.f53347f = null;
        this.f53342a = str;
        this.f53343b = str2;
        this.f53344c = strArr;
        this.f53345d = strArr2;
    }

    public C16955fg(String str, String str2, String[] strArr, String[] strArr2, String str3, List<C16955fg> list) {
        this.f53344c = null;
        this.f53345d = null;
        this.f53347f = null;
        this.f53342a = str;
        this.f53343b = str2;
        this.f53344c = strArr;
        this.f53345d = strArr2;
        this.f53346e = str3;
        this.f53347f = list;
    }

    /* renamed from: a */
    public static C16955fg m20566a(Bundle bundle) {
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
                arrayList2.add(m20566a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new C16955fg(string, string2, strArr, strArr2, string3, arrayList);
    }

    /* renamed from: a */
    public static Parcelable[] m20563a(List<C16955fg> list) {
        return m20562a((C16955fg[]) list.toArray(new C16955fg[list.size()]));
    }

    /* renamed from: a */
    public static Parcelable[] m20562a(C16955fg[] fgVarArr) {
        if (fgVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fgVarArr.length];
        for (int i = 0; i < fgVarArr.length; i++) {
            parcelableArr[i] = fgVarArr[i].m20557f();
        }
        return parcelableArr;
    }

    /* renamed from: a */
    public String m20567a() {
        return this.f53342a;
    }

    /* renamed from: a */
    public String m20564a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        } else if (this.f53344c == null) {
            return null;
        } else {
            int i = 0;
            while (true) {
                String[] strArr = this.f53344c;
                if (i >= strArr.length) {
                    return null;
                }
                if (str.equals(strArr[i])) {
                    return this.f53345d[i];
                }
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m20565a(C16955fg fgVar) {
        if (this.f53347f == null) {
            this.f53347f = new ArrayList();
        }
        if (!this.f53347f.contains(fgVar)) {
            this.f53347f.add(fgVar);
        }
    }

    /* renamed from: b */
    public String m20561b() {
        return this.f53343b;
    }

    /* renamed from: b */
    public void m20560b(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = C16970ft.m20487a(str);
        }
        this.f53346e = str;
    }

    /* renamed from: c */
    public String m20559c() {
        return !TextUtils.isEmpty(this.f53346e) ? C16970ft.m20484b(this.f53346e) : this.f53346e;
    }

    @Override // com.xiaomi.push.AbstractC16960fk
    /* renamed from: d */
    public String mo20510d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f53342a);
        if (!TextUtils.isEmpty(this.f53343b)) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f53343b);
            sb.append("\"");
        }
        String[] strArr = this.f53344c;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f53344c.length; i++) {
                if (!TextUtils.isEmpty(this.f53345d[i])) {
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(this.f53344c[i]);
                    sb.append("=\"");
                    sb.append(C16970ft.m20487a(this.f53345d[i]));
                    sb.append("\"");
                }
            }
        }
        if (!TextUtils.isEmpty(this.f53346e)) {
            sb.append(">");
            sb.append(this.f53346e);
        } else {
            List<C16955fg> list = this.f53347f;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
                return sb.toString();
            }
            sb.append(">");
            for (C16955fg fgVar : this.f53347f) {
                sb.append(fgVar.mo20510d());
            }
        }
        sb.append("</");
        sb.append(this.f53342a);
        sb.append(">");
        return sb.toString();
    }

    /* renamed from: e */
    public Bundle m20558e() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f53342a);
        bundle.putString("ext_ns", this.f53343b);
        bundle.putString("ext_text", this.f53346e);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f53344c;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f53344c;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f53345d[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<C16955fg> list = this.f53347f;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", m20563a(this.f53347f));
        }
        return bundle;
    }

    /* renamed from: f */
    public Parcelable m20557f() {
        return m20558e();
    }

    public String toString() {
        return mo20510d();
    }
}
