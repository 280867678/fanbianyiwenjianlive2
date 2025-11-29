package j.a.e.a;

import a.b.a.m;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import j.a.i.f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ColorState.java */
/* loaded from: classes.dex */
public final class a {
    private static final String o = "ColorState";

    /* renamed from: a  reason: collision with root package name */
    boolean f12791a;

    /* renamed from: b  reason: collision with root package name */
    String f12792b;

    /* renamed from: c  reason: collision with root package name */
    String f12793c;

    /* renamed from: d  reason: collision with root package name */
    String f12794d;

    /* renamed from: e  reason: collision with root package name */
    String f12795e;

    /* renamed from: f  reason: collision with root package name */
    String f12796f;

    /* renamed from: g  reason: collision with root package name */
    String f12797g;

    /* renamed from: h  reason: collision with root package name */
    String f12798h;

    /* renamed from: i  reason: collision with root package name */
    String f12799i;

    /* renamed from: j  reason: collision with root package name */
    String f12800j;

    /* renamed from: k  reason: collision with root package name */
    String f12801k;
    String l;
    String m;
    String n;

    /* compiled from: ColorState.java */
    /* renamed from: j.a.e.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0346a {

        /* renamed from: a  reason: collision with root package name */
        String f12802a;

        /* renamed from: b  reason: collision with root package name */
        String f12803b;

        /* renamed from: c  reason: collision with root package name */
        String f12804c;

        /* renamed from: d  reason: collision with root package name */
        String f12805d;

        /* renamed from: e  reason: collision with root package name */
        String f12806e;

        /* renamed from: f  reason: collision with root package name */
        String f12807f;

        /* renamed from: g  reason: collision with root package name */
        String f12808g;

        /* renamed from: h  reason: collision with root package name */
        String f12809h;

        /* renamed from: i  reason: collision with root package name */
        String f12810i;

        /* renamed from: j  reason: collision with root package name */
        String f12811j;

        /* renamed from: k  reason: collision with root package name */
        String f12812k;
        String l;

        public C0346a() {
        }

        public C0346a a(String str) {
            if (a.a("colorAccelerated", str)) {
                this.f12809h = str;
            }
            return this;
        }

        public C0346a b(String str) {
            if (a.a("colorActivated", str)) {
                this.f12808g = str;
            }
            return this;
        }

        public C0346a c(String str) {
            if (a.a("colorChecked", str)) {
                this.f12807f = str;
            }
            return this;
        }

        public C0346a d(String str) {
            if (a.a("colorDefault", str)) {
                this.l = str;
            }
            return this;
        }

        public C0346a e(String str) {
            if (a.a("colorDragCanAccept", str)) {
                this.f12811j = str;
            }
            return this;
        }

        public C0346a f(String str) {
            if (a.a("colorDragHovered", str)) {
                this.f12812k = str;
            }
            return this;
        }

        public C0346a g(String str) {
            if (a.a("colorEnabled", str)) {
                this.f12805d = str;
            }
            return this;
        }

        public C0346a h(String str) {
            if (a.a("colorFocused", str)) {
                this.f12804c = str;
            }
            return this;
        }

        public C0346a i(String str) {
            if (a.a("colorHovered", str)) {
                this.f12810i = str;
            }
            return this;
        }

        public C0346a j(String str) {
            if (a.a("colorPressed", str)) {
                this.f12806e = str;
            }
            return this;
        }

        public C0346a k(String str) {
            if (a.a("colorSelected", str)) {
                this.f12803b = str;
            }
            return this;
        }

        public C0346a l(String str) {
            if (a.a("colorWindowFocused", str)) {
                this.f12802a = str;
            }
            return this;
        }

        public C0346a(a aVar) {
            this.f12802a = aVar.f12793c;
            this.f12803b = aVar.f12794d;
            this.f12804c = aVar.f12795e;
            this.f12805d = aVar.f12796f;
            this.f12806e = aVar.f12797g;
            this.f12807f = aVar.f12798h;
            this.f12808g = aVar.f12799i;
            this.f12809h = aVar.f12800j;
            this.f12810i = aVar.f12801k;
            this.f12811j = aVar.l;
            this.f12812k = aVar.m;
            this.l = aVar.n;
        }

        public C0346a a(Context context, @m int i2) {
            this.f12809h = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a b(Context context, @m int i2) {
            this.f12808g = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a c(Context context, @m int i2) {
            this.f12807f = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a d(Context context, @m int i2) {
            this.l = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a e(Context context, @m int i2) {
            this.f12811j = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a f(Context context, @m int i2) {
            this.f12812k = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a g(Context context, @m int i2) {
            this.f12805d = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a h(Context context, @m int i2) {
            this.f12804c = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a i(Context context, @m int i2) {
            this.f12810i = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a j(Context context, @m int i2) {
            this.f12806e = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a k(Context context, @m int i2) {
            this.f12803b = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public C0346a l(Context context, @m int i2) {
            this.f12802a = context.getResources().getResourceEntryName(i2);
            return this;
        }

        public a a() {
            if (!TextUtils.isEmpty(this.l)) {
                return new a(this.f12802a, this.f12803b, this.f12804c, this.f12805d, this.f12806e, this.f12807f, this.f12808g, this.f12809h, this.f12810i, this.f12811j, this.f12812k, this.l);
            }
            throw new j.a.f.a("Default color can not empty!");
        }
    }

    a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f12793c = str;
        this.f12794d = str2;
        this.f12795e = str3;
        this.f12796f = str4;
        this.f12797g = str5;
        this.f12798h = str6;
        this.f12799i = str7;
        this.f12800j = str8;
        this.f12801k = str9;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        this.f12791a = TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str9) && TextUtils.isEmpty(str10) && TextUtils.isEmpty(str11);
        if (this.f12791a && !str12.startsWith("#")) {
            throw new j.a.f.a("Default color cannot be a reference, when only default color is available!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cc A[Catch: Exception -> 0x0201, TryCatch #6 {Exception -> 0x0201, blocks: (B:78:0x01c0, B:80:0x01cc, B:81:0x01de, B:83:0x01e4, B:84:0x01fb), top: B:105:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e4 A[Catch: Exception -> 0x0201, LOOP:0: B:82:0x01e2->B:83:0x01e4, LOOP_END, TryCatch #6 {Exception -> 0x0201, blocks: (B:78:0x01c0, B:80:0x01cc, B:81:0x01de, B:83:0x01e4, B:84:0x01fb), top: B:105:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.content.res.ColorStateList p() {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j.a.e.a.a.p():android.content.res.ColorStateList");
    }

    public String a() {
        return this.f12800j;
    }

    public String b() {
        return this.f12799i;
    }

    public String c() {
        return this.f12798h;
    }

    public String d() {
        return this.n;
    }

    public String e() {
        return this.l;
    }

    public String f() {
        return this.m;
    }

    public String g() {
        return this.f12796f;
    }

    public String h() {
        return this.f12795e;
    }

    public String i() {
        return this.f12801k;
    }

    public String j() {
        return this.f12792b;
    }

    public String k() {
        return this.f12797g;
    }

    public String l() {
        return this.f12794d;
    }

    public String m() {
        return this.f12793c;
    }

    public boolean n() {
        return this.f12791a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList o() {
        if (this.f12791a) {
            return ColorStateList.valueOf(Color.parseColor(this.n));
        }
        return p();
    }

    private String a(String str) {
        if (str.startsWith("#")) {
            return str;
        }
        a a2 = f.i().a(str);
        if (a2 == null) {
            return null;
        }
        if (a2.n()) {
            return a2.n;
        }
        if (!f.DEBUG) {
            return null;
        }
        f.a(o, str + " cannot reference " + a2.f12792b);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str, String str2) {
        boolean z = !TextUtils.isEmpty(str2) && (!str2.startsWith("#") || str2.length() == 7 || str2.length() == 9);
        if (f.DEBUG && !z) {
            f.a(o, "Invalid color -> " + str + ": " + str2);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONObject a(a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (aVar.f12791a) {
            jSONObject.putOpt("colorName", aVar.f12792b).putOpt("colorDefault", aVar.n).putOpt("onlyDefaultColor", Boolean.valueOf(aVar.f12791a));
        } else {
            jSONObject.putOpt("colorName", aVar.f12792b).putOpt("colorWindowFocused", aVar.f12793c).putOpt("colorSelected", aVar.f12794d).putOpt("colorFocused", aVar.f12795e).putOpt("colorEnabled", aVar.f12796f).putOpt("colorPressed", aVar.f12797g).putOpt("colorChecked", aVar.f12798h).putOpt("colorActivated", aVar.f12799i).putOpt("colorAccelerated", aVar.f12800j).putOpt("colorHovered", aVar.f12801k).putOpt("colorDragCanAccept", aVar.l).putOpt("colorDragHovered", aVar.m).putOpt("colorDefault", aVar.n).putOpt("onlyDefaultColor", Boolean.valueOf(aVar.f12791a));
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        this.f12792b = str;
        this.n = str2;
        this.f12791a = true;
        if (!str2.startsWith("#")) {
            throw new j.a.f.a("Default color cannot be a reference, when only default color is available!");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(JSONObject jSONObject) {
        if (!jSONObject.has("colorName") || !jSONObject.has("colorDefault") || !jSONObject.has("onlyDefaultColor")) {
            return null;
        }
        try {
            boolean z = jSONObject.getBoolean("onlyDefaultColor");
            String string = jSONObject.getString("colorName");
            String string2 = jSONObject.getString("colorDefault");
            if (z) {
                return new a(string, string2);
            }
            C0346a aVar = new C0346a();
            aVar.d(string2);
            if (jSONObject.has("colorWindowFocused")) {
                aVar.l(jSONObject.getString("colorWindowFocused"));
            }
            if (jSONObject.has("colorSelected")) {
                aVar.k(jSONObject.getString("colorSelected"));
            }
            if (jSONObject.has("colorFocused")) {
                aVar.h(jSONObject.getString("colorFocused"));
            }
            if (jSONObject.has("colorEnabled")) {
                aVar.g(jSONObject.getString("colorEnabled"));
            }
            if (jSONObject.has("colorPressed")) {
                aVar.j(jSONObject.getString("colorPressed"));
            }
            if (jSONObject.has("colorChecked")) {
                aVar.c(jSONObject.getString("colorChecked"));
            }
            if (jSONObject.has("colorActivated")) {
                aVar.b(jSONObject.getString("colorActivated"));
            }
            if (jSONObject.has("colorAccelerated")) {
                aVar.a(jSONObject.getString("colorAccelerated"));
            }
            if (jSONObject.has("colorHovered")) {
                aVar.i(jSONObject.getString("colorHovered"));
            }
            if (jSONObject.has("colorDragCanAccept")) {
                aVar.e(jSONObject.getString("colorDragCanAccept"));
            }
            if (jSONObject.has("colorDragHovered")) {
                aVar.f(jSONObject.getString("colorDragHovered"));
            }
            a a2 = aVar.a();
            a2.f12792b = string;
            return a2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
