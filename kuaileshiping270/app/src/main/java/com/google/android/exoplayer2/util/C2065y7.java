package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.source.dash.manifest.UrlTemplate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.y7 */
/* loaded from: classes6.dex */
public class C2065y7 {
    public static int OooOo = 5;
    public static int OooOo0O = 1;
    public static int OooOo0o = 4;
    public static String OooOoO = "<[a-zA-Z_]+\\w*>";
    public static int OooOoO0 = 6;
    public static Pattern OooOoOO = Pattern.compile("<[a-zA-Z_]+\\w*>");
    public Boolean[] OooO = new Boolean[3];
    public int OooO00o;
    public Class<?> OooO0O0;
    public AbstractC1955v7 OooO0OO;
    public int OooO0Oo;
    @NonNull
    public String OooO0o;
    public boolean OooO0o0;
    @NonNull
    public String OooO0oO;
    @NonNull
    public String OooO0oo;
    public String OooOO0;
    @Nullable
    public Class<? extends AbstractC2101z6>[] OooOO0O;
    @Nullable
    public String[] OooOO0o;
    public boolean OooOOO;
    public int OooOOO0;
    public Intent OooOOOO;
    public AbstractC2064y6 OooOOOo;
    @Nullable
    public AbstractC1811r7<?> OooOOo;
    public String OooOOo0;
    public Object OooOOoo;
    public int OooOo0;
    public boolean OooOo00;

    public C2065y7(int i) {
        this.OooO00o = i;
    }

    public static C2065y7 OooO0o0(int i) {
        return new C2065y7(i);
    }

    public AbstractC2064y6 OooO() {
        return this.OooOOOo;
    }

    public C2065y7 OooO00o(Class<? extends AbstractC2101z6> cls, AbstractC1955v7 v7Var, int i, boolean z, int i2) {
        this.OooO0O0 = cls;
        this.OooO0OO = v7Var;
        this.OooO0Oo = i;
        this.OooOo00 = z;
        this.OooOo0 = i2;
        return this;
    }

    public C2065y7 OooO0O0(Intent intent) {
        this.OooOOOO = intent;
        return this;
    }

    public C2065y7 OooO0OO(String str, String str2, String str3, Class<?> cls, AbstractC1955v7 v7Var, Class<? extends AbstractC2101z6>[] clsArr, String[] strArr, int i, int i2, boolean z) {
        this.OooO0o = C1457h8.OooO0O0(str);
        this.OooO0oO = C1457h8.OooO0O0(str2);
        this.OooO0oo = C1457h8.OooO0O0(str3);
        this.OooO0O0 = cls;
        this.OooO0OO = v7Var;
        this.OooOO0O = clsArr;
        this.OooOO0o = strArr;
        this.OooOOO0 = i;
        this.OooO0Oo = i2;
        this.OooOOO = z;
        return this;
    }

    public C2065y7 OooO0Oo(String str, String str2, String str3, String str4, AbstractC1955v7 v7Var, Class<? extends AbstractC2101z6>[] clsArr, String[] strArr, int i, int i2, boolean z) {
        this.OooO0o = C1457h8.OooO0O0(str);
        this.OooO0oO = C1457h8.OooO0O0(str2);
        this.OooO0oo = C1457h8.OooO0O0(str3);
        this.OooOO0 = str4;
        this.OooO0OO = v7Var;
        this.OooOO0O = clsArr;
        this.OooOO0o = strArr;
        this.OooOOO0 = i;
        this.OooO0Oo = i2;
        this.OooOOO = z;
        return this;
    }

    public String OooO0o() {
        return this.OooOO0;
    }

    public int OooO0oO() {
        return this.OooOo0;
    }

    @Nullable
    public AbstractC1811r7 OooO0oo() {
        return this.OooOOo;
    }

    public Intent OooOO0() {
        return this.OooOOOO;
    }

    @Nullable
    public String[] OooOO0O() {
        return this.OooOO0o;
    }

    public Class<? extends AbstractC2101z6>[] OooOO0o() {
        return this.OooOO0O;
    }

    public Class<?> OooOOO() {
        return this.OooO0O0;
    }

    public int OooOOO0() {
        return this.OooO0Oo;
    }

    @Nullable
    public AbstractC1955v7 OooOOOO() {
        return this.OooO0OO;
    }

    public int OooOOOo() {
        return this.OooO00o;
    }

    public String OooOOo() {
        return this.OooOOo0;
    }

    public Object OooOOo0() {
        return this.OooOOoo;
    }

    public String OooOOoo() {
        String str = this.OooOO0;
        if (str != null) {
            return str.substring(str.lastIndexOf(".") + 1);
        }
        Class<?> cls = this.OooO0O0;
        if (cls != null) {
            return cls.getSimpleName();
        }
        AbstractC2064y6 y6Var = this.OooOOOo;
        if (y6Var != null) {
            return y6Var.getClass().getName().substring(this.OooOOOo.getClass().getName().lastIndexOf(".") + 1);
        }
        return null;
    }

    public boolean OooOo() {
        return this.OooO0o0;
    }

    public final boolean OooOo0(int i, String str) {
        Boolean[] boolArr = this.OooO;
        if (boolArr[i] != null && !boolArr[i].booleanValue()) {
            return false;
        }
        Boolean[] boolArr2 = this.OooO;
        Boolean valueOf = Boolean.valueOf(OooOoOO.matcher(str).find());
        boolArr2[i] = valueOf;
        return valueOf.booleanValue();
    }

    public int OooOo00() {
        return this.OooOOO0;
    }

    public final boolean OooOo0O(int i, @NonNull String str, @Nullable String str2, Bundle bundle) {
        if (!OooOo0(i, str) || str2 == null) {
            return true;
        }
        Bundle bundle2 = new Bundle();
        String str3 = "@@" + str + UrlTemplate.ESCAPED_DOLLAR;
        String str4 = "@@" + str2 + UrlTemplate.ESCAPED_DOLLAR;
        String[] split = str3.split(OooOoO);
        int i2 = 0;
        while (i2 < split.length) {
            int i3 = i2 + 1;
            if (i3 < split.length) {
                String str5 = split[i2];
                String substring = str3.substring(str5.length());
                if (!str4.startsWith(str5)) {
                    break;
                }
                String substring2 = str4.substring(str5.length());
                Matcher matcher = OooOoOO.matcher(substring);
                String group = matcher.find() ? matcher.group() : "";
                String replace = group.replace("<", "").replace(">", "");
                int indexOf = substring2.indexOf(split[i3]);
                String substring3 = substring2.substring(0, indexOf);
                if (C1457h8.OooO0o(replace)) {
                    break;
                }
                bundle2.putString(replace, substring3);
                str3 = substring.substring(group.length());
                str4 = substring2.substring(indexOf);
            } else if (str4.equals(str3)) {
                C1387f8.OooO0o0().OooO0O0("inject <> success, annoPart=%s, uriPart=%s, result=%s", str, str2, bundle2);
                bundle.putAll(bundle2);
                return true;
            }
            i2 = i3;
        }
        C1387f8.OooO0o0().OooO0OO("inject place holder error, annoPart=%s, uriPart=%s", str, str2);
        return false;
    }

    public boolean OooOo0o(Uri uri, Bundle bundle) {
        return OooOo0O(0, this.OooO0o, uri.getScheme(), bundle) && OooOo0O(1, this.OooO0oO, uri.getHost(), bundle) && OooOo0O(2, this.OooO0oo, uri.getPath(), bundle);
    }

    public boolean OooOoO() {
        return this.OooOOO;
    }

    public boolean OooOoO0() {
        return this.OooOo00;
    }

    public boolean OooOoOO(Uri uri) {
        String OooO0O0 = C1457h8.OooO0O0(uri.getScheme());
        String OooO0O02 = C1457h8.OooO0O0(uri.getHost());
        String OooO0O03 = C1457h8.OooO0O0(uri.getPath());
        return OooO0O0 != null && OooO0O0.matches(OooOo0(0, this.OooO0o) ? this.OooO0o.replaceAll(OooOoO, "[^/]*") : this.OooO0o) && OooO0O02 != null && OooO0O02.matches(OooOo0(1, this.OooO0oO) ? this.OooO0oO.replaceAll(OooOoO, "[^/]*") : this.OooO0oO) && OooO0O03 != null && OooO0O03.matches(OooOo0(2, this.OooO0oo) ? this.OooO0oo.replaceAll(OooOoO, "[^/]*") : this.OooO0oo);
    }

    public boolean OooOoo0() {
        return C1457h8.OooO0oO(this.OooO0o) || C1457h8.OooO0oO(this.OooO0oO) || C1457h8.OooO0oO(this.OooO0oo);
    }
}
