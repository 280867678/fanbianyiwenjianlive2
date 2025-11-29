package com.android.volley.toolbox;

import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.ParseError;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.android.volley.toolbox.m */
/* loaded from: classes2.dex */
public class C3148m extends AbstractC3150o<JSONArray> {
    public C3148m(String str, C3112j.AbstractC3114b<JSONArray> bVar, C3112j.AbstractC3113a aVar) {
        super(0, str, null, bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.toolbox.AbstractC3150o, com.android.volley.Request
    /* renamed from: a */
    public C3112j<JSONArray> mo61587a(C3108h hVar) {
        try {
            return C3112j.m61709a(new JSONArray(new String(hVar.f9322b, C3134h.m61646a(hVar.f9323c))), C3134h.m61648a(hVar));
        } catch (UnsupportedEncodingException e) {
            return C3112j.m61710a(new ParseError(e));
        } catch (JSONException e2) {
            return C3112j.m61710a(new ParseError(e2));
        }
    }
}
