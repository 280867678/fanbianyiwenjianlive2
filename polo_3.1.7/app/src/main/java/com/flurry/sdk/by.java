package com.flurry.sdk;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class by {

    /* renamed from: b  reason: collision with root package name */
    public static String f1728b;

    /* renamed from: c  reason: collision with root package name */
    public static String f1729c;

    /* renamed from: a  reason: collision with root package name */
    public a f1730a;

    /* renamed from: d  reason: collision with root package name */
    public Object f1731d;

    /* loaded from: classes.dex */
    public enum a {
        String("string"),
        Locale("localizedString"),
        Tombstone("tombstone");
        

        /* renamed from: d  reason: collision with root package name */
        public String f1736d;

        a(String str) {
            this.f1736d = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f1736d;
        }
    }

    public by(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (a.String.f1736d.equals(optString)) {
            this.f1730a = a.String;
            this.f1731d = jSONObject.optString(LitePalParser.ATTR_VALUE);
        } else if (a.Locale.f1736d.equals(optString)) {
            this.f1730a = a.Locale;
            this.f1731d = jSONObject.optJSONObject(LitePalParser.ATTR_VALUE);
        } else if (a.Tombstone.f1736d.equals(optString)) {
            this.f1730a = a.Tombstone;
        } else {
            cy.b("ConfigItem", "Unknown ConfigItem type: ".concat(String.valueOf(optString)));
        }
    }

    public final String a() {
        Object obj = this.f1731d;
        if (obj == null) {
            return null;
        }
        if (this.f1730a != a.Locale) {
            return (String) obj;
        }
        if (f1728b == null) {
            f1728b = Locale.getDefault().toString();
            f1729c = Locale.getDefault().getLanguage();
        }
        JSONObject jSONObject = (JSONObject) this.f1731d;
        String optString = jSONObject.optString(f1728b, null);
        if (optString == null) {
            optString = jSONObject.optString(f1729c, null);
        }
        return optString == null ? jSONObject.optString("default") : optString;
    }

    public final JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("type", this.f1730a.toString());
            jSONObject.put(LitePalParser.ATTR_VALUE, this.f1731d);
            return jSONObject;
        } catch (JSONException e2) {
            cy.a("ConfigItem", "Error to create JSON object.", e2);
            return null;
        }
    }
}
