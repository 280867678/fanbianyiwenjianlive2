package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.lf */
/* loaded from: classes6.dex */
public final class C1604lf extends AbstractC1358eg {
    public final String OooO0O0;
    public final List<String> OooO0OO;

    public C1604lf(@NonNull String str, List<String> list) {
        this.OooO0O0 = str;
        this.OooO0OO = list;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        JSONArray jSONArray = new JSONArray();
        for (String str : this.OooO0OO) {
            jSONArray.put(str);
        }
        a.put("fl.launch.options.key", this.OooO0O0);
        a.put("fl.launch.options.values", jSONArray);
        return a;
    }
}
