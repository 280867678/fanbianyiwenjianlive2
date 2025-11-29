package j.a.e.a;

import a.b.a.m;
import a.b.a.p;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import j.a.c;
import j.a.i.a;
import j.a.i.e;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SkinCompatUserThemeManager.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: i  reason: collision with root package name */
    private static final String f12842i = "SkinCompatUserThemeManager";

    /* renamed from: j  reason: collision with root package name */
    private static final String f12843j = "type";

    /* renamed from: k  reason: collision with root package name */
    private static final String f12844k = "color";
    private static final String l = "drawable";
    private static final String m = "drawableName";
    private static final String n = "drawablePathAndAngle";
    private static f o = new f();

    /* renamed from: d  reason: collision with root package name */
    private boolean f12848d;

    /* renamed from: h  reason: collision with root package name */
    private boolean f12852h;

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, a> f12845a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final Object f12846b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<ColorStateList>> f12847c = new WeakHashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, String> f12849e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private final Object f12850f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<Drawable>> f12851g = new WeakHashMap<>();

    private f() {
        try {
            j();
        } catch (JSONException e2) {
            this.f12845a.clear();
            this.f12849e.clear();
            if (j.a.i.f.DEBUG) {
                j.a.i.f.a(f12842i, "startLoadFromSharedPreferences error: " + e2);
            }
        }
    }

    private void g() {
        synchronized (this.f12846b) {
            this.f12847c.clear();
        }
    }

    private void h() {
        synchronized (this.f12850f) {
            this.f12851g.clear();
        }
    }

    public static f i() {
        return o;
    }

    private void j() throws JSONException {
        String d2 = e.e().d();
        if (!TextUtils.isEmpty(d2)) {
            JSONArray jSONArray = new JSONArray(d2);
            if (j.a.i.f.DEBUG) {
                j.a.i.f.a(f12842i, "startLoadFromSharedPreferences: " + jSONArray.toString());
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject.has("type")) {
                    String string = jSONObject.getString("type");
                    if (f12844k.equals(string)) {
                        a a2 = a.a(jSONObject);
                        if (a2 != null) {
                            this.f12845a.put(a2.f12792b, a2);
                        }
                    } else if (l.equals(string)) {
                        String string2 = jSONObject.getString(m);
                        String string3 = jSONObject.getString(n);
                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                            this.f12849e.put(string2, string3);
                        }
                    }
                }
            }
            this.f12848d = this.f12845a.isEmpty();
            this.f12852h = this.f12849e.isEmpty();
        }
    }

    public void a() {
        JSONArray jSONArray = new JSONArray();
        for (String str : this.f12845a.keySet()) {
            a aVar = this.f12845a.get(str);
            if (aVar != null) {
                try {
                    jSONArray.put(a.a(aVar).putOpt("type", f12844k));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        for (String str2 : this.f12849e.keySet()) {
            try {
                jSONArray.put(new JSONObject().putOpt("type", l).putOpt(m, str2).putOpt(n, this.f12849e.get(str2)));
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        if (j.a.i.f.DEBUG) {
            j.a.i.f.a(f12842i, "Apply user theme: " + jSONArray.toString());
        }
        e.e().b(jSONArray.toString()).a();
        c.n().c();
    }

    public ColorStateList b(@m int i2) {
        a aVar;
        ColorStateList f2 = f(i2);
        if (f2 == null) {
            String c2 = c(i2, f12844k);
            if (!(TextUtils.isEmpty(c2) || (aVar = this.f12845a.get(c2)) == null || (f2 = aVar.o()) == null)) {
                a(i2, f2);
            }
        }
        return f2;
    }

    public String c(String str) {
        String str2 = this.f12849e.get(str);
        return !TextUtils.isEmpty(str2) ? str2.split(":")[0] : "";
    }

    public void d(@m int i2) {
        String c2 = c(i2, f12844k);
        if (!TextUtils.isEmpty(c2)) {
            this.f12845a.remove(c2);
            h(i2);
            this.f12848d = this.f12845a.isEmpty();
        }
    }

    public void e(@p int i2) {
        String c2 = c(i2, l);
        if (!TextUtils.isEmpty(c2)) {
            this.f12849e.remove(c2);
            i(i2);
            this.f12852h = this.f12849e.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f12852h;
    }

    private ColorStateList f(@m int i2) {
        synchronized (this.f12846b) {
            WeakReference<ColorStateList> weakReference = this.f12847c.get(Integer.valueOf(i2));
            if (weakReference != null) {
                ColorStateList colorStateList = weakReference.get();
                if (colorStateList != null) {
                    return colorStateList;
                }
                this.f12847c.remove(Integer.valueOf(i2));
            }
            return null;
        }
    }

    private void i(@p int i2) {
        synchronized (this.f12850f) {
            this.f12851g.remove(Integer.valueOf(i2));
        }
    }

    private Drawable g(@p int i2) {
        synchronized (this.f12850f) {
            WeakReference<Drawable> weakReference = this.f12851g.get(Integer.valueOf(i2));
            if (weakReference != null) {
                Drawable drawable = weakReference.get();
                if (drawable != null) {
                    return drawable;
                }
                this.f12851g.remove(Integer.valueOf(i2));
            }
            return null;
        }
    }

    private void h(@m int i2) {
        synchronized (this.f12846b) {
            this.f12847c.remove(Integer.valueOf(i2));
        }
    }

    public Drawable c(@p int i2) {
        Drawable g2 = g(i2);
        if (g2 == null) {
            String c2 = c(i2, l);
            if (!TextUtils.isEmpty(c2)) {
                String str = this.f12849e.get(c2);
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split(":");
                    int i3 = 0;
                    String str2 = split[0];
                    if (split.length == 2) {
                        i3 = Integer.valueOf(split[1]).intValue();
                    }
                    if (e(str2)) {
                        if (i3 == 0) {
                            g2 = Drawable.createFromPath(str2);
                        } else {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(i3);
                            Bitmap decodeFile = BitmapFactory.decodeFile(str2);
                            g2 = new BitmapDrawable((Resources) null, Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true));
                        }
                        if (g2 != null) {
                            a(i2, g2);
                        }
                    }
                }
            }
        }
        return g2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12845a.remove(str);
            this.f12848d = this.f12845a.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f12848d;
    }

    private static boolean e(String str) {
        boolean z = !TextUtils.isEmpty(str) && new File(str).exists();
        if (j.a.i.f.DEBUG && !z) {
            j.a.i.f.a(f12842i, "Invalid drawable path : " + str);
        }
        return z;
    }

    public void b(@p int i2, String str) {
        if (e(str)) {
            String c2 = c(i2, l);
            if (!TextUtils.isEmpty(c2)) {
                int a2 = a.a(str);
                this.f12849e.put(c2, str + ":" + String.valueOf(a2));
                i(i2);
                this.f12852h = false;
            }
        }
    }

    public void d() {
        this.f12849e.clear();
        h();
        this.f12852h = true;
        a();
    }

    public int b(String str) {
        String str2 = this.f12849e.get(str);
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        String[] split = str2.split(":");
        if (split.length == 2) {
            return Integer.valueOf(split[1]).intValue();
        }
        return 0;
    }

    public void a(@m int i2, a aVar) {
        String c2 = c(i2, f12844k);
        if (!TextUtils.isEmpty(c2) && aVar != null) {
            aVar.f12792b = c2;
            this.f12845a.put(c2, aVar);
            h(i2);
            this.f12848d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        g();
        h();
    }

    public void a(@m int i2, String str) {
        if (a.a("colorDefault", str)) {
            String c2 = c(i2, f12844k);
            if (!TextUtils.isEmpty(c2)) {
                this.f12845a.put(c2, new a(c2, str));
                h(i2);
                this.f12848d = false;
            }
        }
    }

    public void c() {
        this.f12845a.clear();
        g();
        this.f12848d = true;
        a();
    }

    private String c(int i2, String str) {
        Context d2 = c.n().d();
        if (str.equalsIgnoreCase(d2.getResources().getResourceTypeName(i2))) {
            return d2.getResources().getResourceEntryName(i2);
        }
        return null;
    }

    public a a(String str) {
        return this.f12845a.get(str);
    }

    public a a(@m int i2) {
        String c2 = c(i2, f12844k);
        if (!TextUtils.isEmpty(c2)) {
            return this.f12845a.get(c2);
        }
        return null;
    }

    public void a(@p int i2, String str, int i3) {
        if (e(str)) {
            String c2 = c(i2, l);
            if (!TextUtils.isEmpty(c2)) {
                this.f12849e.put(c2, str + ":" + String.valueOf(i3));
                i(i2);
                this.f12852h = false;
            }
        }
    }

    private void a(@m int i2, ColorStateList colorStateList) {
        if (colorStateList != null) {
            synchronized (this.f12846b) {
                this.f12847c.put(Integer.valueOf(i2), new WeakReference<>(colorStateList));
            }
        }
    }

    private void a(@p int i2, Drawable drawable) {
        if (drawable != null) {
            synchronized (this.f12850f) {
                this.f12851g.put(Integer.valueOf(i2), new WeakReference<>(drawable));
            }
        }
    }
}
