package com.mixpanel.android.viewcrawler;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.mixpanel.android.mpmetrics.AbstractC8397q;
import com.mixpanel.android.util.C8432d;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.C8436g;
import com.mixpanel.android.util.ImageStore;
import com.mixpanel.android.viewcrawler.AbstractC8480l;
import com.mixpanel.android.viewcrawler.C8458e;
import com.one.cucumber.constants.C8903d;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.xml.transform.OutputKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class EditProtocol {

    /* renamed from: e */
    private static final Class<?>[] f27258e = new Class[0];

    /* renamed from: f */
    private static final List<C8458e.C8461c> f27259f = Collections.emptyList();

    /* renamed from: g */
    private static final String f27260g = "MixpanelAPI.EProtocol";

    /* renamed from: a */
    private final Context f27261a;

    /* renamed from: b */
    private final AbstractC8397q f27262b;

    /* renamed from: c */
    private final ImageStore f27263c;

    /* renamed from: d */
    private final AbstractC8480l.AbstractC8493i f27264d;

    /* loaded from: classes3.dex */
    public static class BadInstructionsException extends Exception {
        private static final long serialVersionUID = -4062004792184145311L;

        public BadInstructionsException(String str) {
            super(str);
        }

        public BadInstructionsException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes3.dex */
    public static class InapplicableInstructionsException extends BadInstructionsException {
        private static final long serialVersionUID = 3977056710817909104L;

        public InapplicableInstructionsException(String str) {
            super(str);
        }
    }

    /* loaded from: classes3.dex */
    public static class CantGetEditAssetsException extends Exception {
        public CantGetEditAssetsException(String str) {
            super(str);
        }

        public CantGetEditAssetsException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.EditProtocol$a */
    /* loaded from: classes3.dex */
    public static class C8442a {

        /* renamed from: a */
        public final AbstractC8480l f27265a;

        /* renamed from: b */
        public final List<String> f27266b;

        private C8442a(AbstractC8480l lVar, List<String> list) {
            this.f27265a = lVar;
            this.f27266b = list;
        }
    }

    public EditProtocol(Context context, AbstractC8397q qVar, ImageStore imageStore, AbstractC8480l.AbstractC8493i iVar) {
        this.f27261a = context;
        this.f27262b = qVar;
        this.f27263c = imageStore;
        this.f27264d = iVar;
    }

    /* renamed from: a */
    public AbstractC8480l m42371a(JSONObject jSONObject, AbstractC8480l.AbstractC8492h hVar) throws BadInstructionsException {
        try {
            String string = jSONObject.getString("event_name");
            String string2 = jSONObject.getString("event_type");
            List<C8458e.C8461c> a = m42373a(jSONObject.getJSONArray("path"), this.f27262b);
            if (a.size() == 0) {
                throw new InapplicableInstructionsException("event '" + string + "' will not be bound to any element in the UI.");
            } else if ("click".equals(string2)) {
                return new AbstractC8480l.C8482a(a, 1, string, hVar);
            } else {
                if ("selected".equals(string2)) {
                    return new AbstractC8480l.C8482a(a, 4, string, hVar);
                }
                if ("text_changed".equals(string2)) {
                    return new AbstractC8480l.C8484b(a, string, hVar);
                }
                if ("detected".equals(string2)) {
                    return new AbstractC8480l.C8495k(a, string, hVar);
                }
                throw new BadInstructionsException("Mixpanel can't track event type \"" + string2 + "\"");
            }
        } catch (JSONException e) {
            throw new BadInstructionsException("Can't interpret instructions due to JSONException", e);
        }
    }

    /* renamed from: a */
    public C8442a m42372a(JSONObject jSONObject) throws BadInstructionsException, CantGetEditAssetsException {
        AbstractC8480l lVar;
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            List<C8458e.C8461c> a = m42373a(jSONObject.getJSONArray("path"), this.f27262b);
            if (a.size() != 0) {
                if (jSONObject.getString("change_type").equals("property")) {
                    String string = jSONObject.getJSONObject("property").getString("classname");
                    if (string != null) {
                        try {
                            C8462f a2 = m42375a(Class.forName(string), jSONObject.getJSONObject("property"));
                            JSONArray jSONArray = jSONObject.getJSONArray("args");
                            Object[] objArr = new Object[jSONArray.length()];
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                                objArr[i] = m42374a(jSONArray2.get(0), jSONArray2.getString(1), arrayList);
                            }
                            C8447a a3 = a2.m42326a(objArr);
                            if (a3 != null) {
                                lVar = new AbstractC8480l.C8494j(a, a3, a2.f27334c);
                            } else {
                                throw new BadInstructionsException("Can't update a read-only property " + a2.f27332a + " (add a mutator to make this work)");
                            }
                        } catch (ClassNotFoundException e) {
                            throw new BadInstructionsException("Can't find class for visit path: " + str, e);
                        }
                    } else {
                        throw new BadInstructionsException("Can't bind an edit property without a target class");
                    }
                } else if (jSONObject.getString("change_type").equals(C6639b.f21514j)) {
                    JSONArray jSONArray3 = jSONObject.getJSONArray("args");
                    ArrayList arrayList2 = new ArrayList();
                    int length = jSONArray3.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject optJSONObject = jSONArray3.optJSONObject(i2);
                        String string2 = optJSONObject.getString("view_id_name");
                        String string3 = optJSONObject.getString("anchor_id_name");
                        Integer a4 = m42376a(-1, string2, this.f27262b);
                        if (string3.equals("0")) {
                            num = 0;
                        } else if (string3.equals("-1")) {
                            num = -1;
                        } else {
                            num = m42376a(-1, string3, this.f27262b);
                        }
                        if (!(a4 == null || num == null)) {
                            arrayList2.add(new AbstractC8480l.C8489f(a4.intValue(), optJSONObject.getInt("verb"), num.intValue()));
                        }
                        C8435f.m42387d(f27260g, "View (" + string2 + ") or anchor (" + string3 + ") not found.");
                    }
                    lVar = new AbstractC8480l.C8490g(a, arrayList2, jSONObject.getString("name"), this.f27264d);
                } else {
                    throw new BadInstructionsException("Can't figure out the edit type");
                }
                return new C8442a(lVar, arrayList);
            }
            throw new InapplicableInstructionsException("Edit will not be bound to any element in the UI.");
        } catch (NoSuchMethodException e2) {
            throw new BadInstructionsException("Can't create property mutator", e2);
        } catch (JSONException e3) {
            throw new BadInstructionsException("Can't interpret instructions due to JSONException", e3);
        }
    }

    /* renamed from: b */
    public C8475k m42369b(JSONObject jSONObject) throws BadInstructionsException {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONObject("config").getJSONArray("classes");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                Class<?> cls = Class.forName(jSONObject2.getString("name"));
                JSONArray jSONArray2 = jSONObject2.getJSONArray("properties");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList.add(m42375a(cls, jSONArray2.getJSONObject(i2)));
                }
            }
            return new C8475k(this.f27261a, arrayList, this.f27262b);
        } catch (ClassNotFoundException e) {
            throw new BadInstructionsException("Can't resolve types for snapshot configuration", e);
        } catch (JSONException e2) {
            throw new BadInstructionsException("Can't read snapshot configuration", e2);
        }
    }

    /* renamed from: c */
    public C8436g<String, Object> m42368c(JSONObject jSONObject) throws BadInstructionsException {
        Object obj;
        try {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("type");
            if ("number".equals(string2)) {
                String string3 = jSONObject.getString(OutputKeys.ENCODING);
                if ("d".equals(string3)) {
                    obj = Double.valueOf(jSONObject.getDouble("value"));
                } else if ("l".equals(string3)) {
                    obj = Long.valueOf(jSONObject.getLong("value"));
                } else {
                    throw new BadInstructionsException("number must have encoding of type \"l\" for long or \"d\" for double in: " + jSONObject);
                }
            } else if ("boolean".equals(string2)) {
                obj = Boolean.valueOf(jSONObject.getBoolean("value"));
            } else if ("string".equals(string2)) {
                obj = jSONObject.getString("value");
            } else {
                throw new BadInstructionsException("Unrecognized tweak type " + string2 + " in: " + jSONObject);
            }
            return new C8436g<>(string, obj);
        } catch (JSONException e) {
            throw new BadInstructionsException("Can't read tweak update", e);
        }
    }

    /* renamed from: a */
    List<C8458e.C8461c> m42373a(JSONArray jSONArray, AbstractC8397q qVar) throws JSONException {
        int i;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String a = C8432d.m42396a(jSONObject, "prefix");
            String a2 = C8432d.m42396a(jSONObject, "view_class");
            int optInt = jSONObject.optInt(C8903d.f28972f, -1);
            String a3 = C8432d.m42396a(jSONObject, "contentDescription");
            int optInt2 = jSONObject.optInt("id", -1);
            String a4 = C8432d.m42396a(jSONObject, "mp_id_name");
            String a5 = C8432d.m42396a(jSONObject, C16398a.f51285S);
            if ("shortest".equals(a)) {
                i = 1;
            } else if (a == null) {
                i = 0;
            } else {
                C8435f.m42387d(f27260g, "Unrecognized prefix type \"" + a + "\". No views will be matched");
                return f27259f;
            }
            Integer a6 = m42376a(optInt2, a4, qVar);
            if (a6 == null) {
                return f27259f;
            }
            arrayList.add(new C8458e.C8461c(i, a2, optInt, a6.intValue(), a3, a5));
        }
        return arrayList;
    }

    /* renamed from: a */
    private Integer m42376a(int i, String str, AbstractC8397q qVar) {
        int i2;
        if (str == null) {
            i2 = -1;
        } else if (qVar.mo42504a(str)) {
            i2 = qVar.mo42502b(str);
        } else {
            C8435f.m42387d(f27260g, "Path element contains an id name not known to the system. No views will be matched.\nMake sure that you're not stripping your packages R class out with proguard.\nid name was \"" + str + "\"");
            return null;
        }
        if (-1 != i2 && -1 != i && i2 != i) {
            C8435f.m42385e(f27260g, "Path contains both a named and an explicit id, and they don't match. No views will be matched.");
            return null;
        } else if (-1 != i2) {
            return Integer.valueOf(i2);
        } else {
            return Integer.valueOf(i);
        }
    }

    /* renamed from: a */
    private C8462f m42375a(Class<?> cls, JSONObject jSONObject) throws BadInstructionsException {
        C8447a aVar;
        try {
            String string = jSONObject.getString("name");
            String str = null;
            if (jSONObject.has("get")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("get");
                aVar = new C8447a(cls, jSONObject2.getString("selector"), f27258e, Class.forName(jSONObject2.getJSONObject("result").getString("type")));
            } else {
                aVar = null;
            }
            if (jSONObject.has("set")) {
                str = jSONObject.getJSONObject("set").getString("selector");
            }
            return new C8462f(string, cls, aVar, str);
        } catch (ClassNotFoundException e) {
            throw new BadInstructionsException("Can't read property JSON, relevant arg/return class not found", e);
        } catch (NoSuchMethodException e2) {
            throw new BadInstructionsException("Can't create property reader", e2);
        } catch (JSONException e3) {
            throw new BadInstructionsException("Can't read property JSON", e3);
        }
    }

    /* renamed from: a */
    private Object m42374a(Object obj, String str, List<String> list) throws BadInstructionsException, CantGetEditAssetsException {
        try {
            if (!"java.lang.CharSequence".equals(str) && !"boolean".equals(str) && !"java.lang.Boolean".equals(str)) {
                if (!"int".equals(str) && !"java.lang.Integer".equals(str)) {
                    if (!"float".equals(str) && !"java.lang.Float".equals(str)) {
                        if ("android.graphics.drawable.Drawable".equals(str)) {
                            return m42370a((JSONObject) obj, list);
                        }
                        if ("android.graphics.drawable.BitmapDrawable".equals(str)) {
                            return m42370a((JSONObject) obj, list);
                        }
                        if ("android.graphics.drawable.ColorDrawable".equals(str)) {
                            return new ColorDrawable(((Number) obj).intValue());
                        }
                        throw new BadInstructionsException("Don't know how to interpret type " + str + " (arg was " + obj + ")");
                    }
                    return Float.valueOf(((Number) obj).floatValue());
                }
                return Integer.valueOf(((Number) obj).intValue());
            }
            return obj;
        } catch (ClassCastException unused) {
            throw new BadInstructionsException("Couldn't interpret <" + obj + "> as " + str);
        }
    }

    /* renamed from: a */
    private Drawable m42370a(JSONObject jSONObject, List<String> list) throws BadInstructionsException, CantGetEditAssetsException {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            if (!jSONObject.isNull("url")) {
                String string = jSONObject.getString("url");
                boolean z = false;
                if (jSONObject.isNull("dimensions")) {
                    i = 0;
                    i4 = 0;
                    i3 = 0;
                    i2 = 0;
                } else {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("dimensions");
                    int i5 = jSONObject2.getInt(C6639b.f21500I);
                    i4 = jSONObject2.getInt(C6639b.f21502K);
                    i3 = jSONObject2.getInt("top");
                    i2 = jSONObject2.getInt("bottom");
                    i = i5;
                    z = true;
                }
                try {
                    Bitmap b = this.f27263c.m42420b(string);
                    list.add(string);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), b);
                    if (z) {
                        bitmapDrawable.setBounds(i, i3, i4, i2);
                    }
                    return bitmapDrawable;
                } catch (ImageStore.CantGetImageException e) {
                    throw new CantGetEditAssetsException(e.getMessage(), e.getCause());
                }
            } else {
                throw new BadInstructionsException("Can't construct a BitmapDrawable with a null url");
            }
        } catch (JSONException e2) {
            throw new BadInstructionsException("Couldn't read drawable description", e2);
        }
    }
}
