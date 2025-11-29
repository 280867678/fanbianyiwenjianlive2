package com.flurry.sdk;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.by */
/* loaded from: classes.dex */
public final class C1107by {

    /* renamed from: b */
    public static String f2500b;

    /* renamed from: c */
    public static String f2501c;

    /* renamed from: a */
    public EnumC1108a f2502a;

    /* renamed from: d */
    public Object f2503d;

    /* renamed from: com.flurry.sdk.by$a */
    /* loaded from: classes.dex */
    public enum EnumC1108a {
        String("string"),
        Locale("localizedString"),
        Tombstone("tombstone");
        

        /* renamed from: d */
        public String f2508d;

        EnumC1108a(String str) {
            this.f2508d = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f2508d;
        }
    }

    public C1107by(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (EnumC1108a.String.f2508d.equals(optString)) {
            this.f2502a = EnumC1108a.String;
            this.f2503d = jSONObject.optString(LitePalParser.ATTR_VALUE);
        } else if (EnumC1108a.Locale.f2508d.equals(optString)) {
            this.f2502a = EnumC1108a.Locale;
            this.f2503d = jSONObject.optJSONObject(LitePalParser.ATTR_VALUE);
        } else if (EnumC1108a.Tombstone.f2508d.equals(optString)) {
            this.f2502a = EnumC1108a.Tombstone;
        } else {
            C1150cy.m19601b("ConfigItem", "Unknown ConfigItem type: ".concat(String.valueOf(optString)));
        }
    }

    /* renamed from: a */
    public final String m19727a() {
        Object obj = this.f2503d;
        if (obj == null) {
            return null;
        }
        if (this.f2502a != EnumC1108a.Locale) {
            return (String) obj;
        }
        if (f2500b == null) {
            f2500b = Locale.getDefault().toString();
            f2501c = Locale.getDefault().getLanguage();
        }
        JSONObject jSONObject = (JSONObject) this.f2503d;
        String optString = jSONObject.optString(f2500b, null);
        if (optString == null) {
            optString = jSONObject.optString(f2501c, null);
        }
        return optString == null ? jSONObject.optString("default") : optString;
    }

    /* renamed from: a */
    public final JSONObject m19726a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("type", this.f2502a.toString());
            jSONObject.put(LitePalParser.ATTR_VALUE, this.f2503d);
            return jSONObject;
        } catch (JSONException e) {
            C1150cy.m19606a("ConfigItem", "Error to create JSON object.", e);
            return null;
        }
    }
}
