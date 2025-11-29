package d.l.c;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class h5 implements l5 {

    /* renamed from: a  reason: collision with root package name */
    private String f10300a;

    /* renamed from: b  reason: collision with root package name */
    private String f10301b;

    /* renamed from: c  reason: collision with root package name */
    private String[] f10302c;

    /* renamed from: d  reason: collision with root package name */
    private String[] f10303d;

    /* renamed from: e  reason: collision with root package name */
    private String f10304e;

    /* renamed from: f  reason: collision with root package name */
    private List<h5> f10305f;

    public h5(String str, String str2, String[] strArr, String[] strArr2) {
        this.f10302c = null;
        this.f10303d = null;
        this.f10305f = null;
        this.f10300a = str;
        this.f10301b = str2;
        this.f10302c = strArr;
        this.f10303d = strArr2;
    }

    public h5(String str, String str2, String[] strArr, String[] strArr2, String str3, List<h5> list) {
        this.f10302c = null;
        this.f10303d = null;
        this.f10305f = null;
        this.f10300a = str;
        this.f10301b = str2;
        this.f10302c = strArr;
        this.f10303d = strArr2;
        this.f10304e = str3;
        this.f10305f = list;
    }

    public static h5 a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> keySet = bundle2.keySet();
        String[] strArr = new String[keySet.size()];
        String[] strArr2 = new String[keySet.size()];
        int i2 = 0;
        for (String str : keySet) {
            strArr[i2] = str;
            strArr2[i2] = bundle2.getString(str);
            i2++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new h5(string, string2, strArr, strArr2, string3, arrayList);
    }

    public static Parcelable[] a(List<h5> list) {
        return a((h5[]) list.toArray(new h5[list.size()]));
    }

    public static Parcelable[] a(h5[] h5VarArr) {
        if (h5VarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[h5VarArr.length];
        for (int i2 = 0; i2 < h5VarArr.length; i2++) {
            parcelableArr[i2] = h5VarArr[i2].m5717a();
        }
        return parcelableArr;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f10300a);
        bundle.putString("ext_ns", this.f10301b);
        bundle.putString("ext_text", this.f10304e);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f10302c;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.f10302c;
                if (i2 >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i2], this.f10303d[i2]);
                i2++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<h5> list = this.f10305f;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f10305f));
        }
        return bundle;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Parcelable m5717a() {
        return a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5718a() {
        return this.f10300a;
    }

    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        } else if (this.f10302c == null) {
            return null;
        } else {
            int i2 = 0;
            while (true) {
                String[] strArr = this.f10302c;
                if (i2 >= strArr.length) {
                    return null;
                }
                if (str.equals(strArr[i2])) {
                    return this.f10303d[i2];
                }
                i2++;
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5719a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = v5.a(str);
        }
        this.f10304e = str;
    }

    public String b() {
        return this.f10301b;
    }

    public String c() {
        return !TextUtils.isEmpty(this.f10304e) ? v5.b(this.f10304e) : this.f10304e;
    }

    @Override // d.l.c.l5
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f10300a);
        if (!TextUtils.isEmpty(this.f10301b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f10301b);
            sb.append("\"");
        }
        String[] strArr = this.f10302c;
        if (strArr != null && strArr.length > 0) {
            for (int i2 = 0; i2 < this.f10302c.length; i2++) {
                if (!TextUtils.isEmpty(this.f10303d[i2])) {
                    sb.append(" ");
                    sb.append(this.f10302c[i2]);
                    sb.append("=\"");
                    sb.append(v5.a(this.f10303d[i2]));
                    sb.append("\"");
                }
            }
        }
        if (!TextUtils.isEmpty(this.f10304e)) {
            sb.append(">");
            sb.append(this.f10304e);
        } else {
            List<h5> list = this.f10305f;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
                return sb.toString();
            }
            sb.append(">");
            for (h5 h5Var : this.f10305f) {
                sb.append(h5Var.d());
            }
        }
        sb.append("</");
        sb.append(this.f10300a);
        sb.append(">");
        return sb.toString();
    }

    public String toString() {
        return d();
    }
}
