package com.android.volley.toolbox;

import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.ParseError;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.android.volley.toolbox.n */
/* loaded from: classes2.dex */
public class C3149n extends AbstractC3150o<JSONObject> {
    public C3149n(int i, String str, JSONObject jSONObject, C3112j.AbstractC3114b<JSONObject> bVar, C3112j.AbstractC3113a aVar) {
        super(i, str, jSONObject == null ? null : jSONObject.toString(), bVar, aVar);
    }

    public C3149n(String str, JSONObject jSONObject, C3112j.AbstractC3114b<JSONObject> bVar, C3112j.AbstractC3113a aVar) {
        this(jSONObject == null ? 0 : 1, str, jSONObject, bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.toolbox.AbstractC3150o, com.android.volley.Request
    /* renamed from: a */
    public C3112j<JSONObject> mo61587a(C3108h hVar) {
        try {
            return C3112j.m61709a(new JSONObject(new String(hVar.f9322b, C3134h.m61646a(hVar.f9323c))), C3134h.m61648a(hVar));
        } catch (UnsupportedEncodingException e) {
            return C3112j.m61710a(new ParseError(e));
        } catch (JSONException e2) {
            return C3112j.m61710a(new ParseError(e2));
        }
    }
}
