package com.security.sdk.p091b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.security.sdk.AbstractC2750d;
import com.security.sdk.open.JRunnable;
import com.security.sdk.p092c.C2747a;
import com.security.sdk.p092c.C2749c;

/* renamed from: com.security.sdk.b.a */
public class C2743a implements AbstractC2750d {

    /* renamed from: a */
    AbstractC2744b f1838a;

    /* renamed from: b */
    private String f1839b = "https://usdk.nwljq.com/downloads/secInfo/sec_info232.json";

    /* renamed from: c */
    private Context f1840c;

    /* renamed from: d */
    private String f1841d;

    public C2743a(Context context, String str, AbstractC2744b bVar) {
        this.f1840c = context;
        this.f1841d = str;
        this.f1838a = bVar;
    }

    @Override // com.security.sdk.AbstractC2750d
    /* renamed from: a */
    public void mo39960a() {
        try {
            C2745c cVar = new C2745c();
            String a = cVar.mo39963a(this.f1839b);
            if (!TextUtils.isEmpty(a)) {
                JsonArray asJsonArray = new JsonParser().parse(a).getAsJsonArray();
                Log.i("mmm", "cups:" + C2747a.m2137a());
                String[] split = C2747a.m2137a().split(",");
                String str = "";
                String str2 = str;
                int i = 0;
                for (int i2 = 0; i2 < asJsonArray.size(); i2++) {
                    JsonObject asJsonObject = asJsonArray.get(i2).getAsJsonObject();
                    String asString = asJsonObject.get("cpu").getAsString();
                    int length = split.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        } else if (split[i3].contains(asString)) {
                            i = asJsonObject.get("versionCode").getAsInt();
                            str = asJsonObject.get("downloadUrl").getAsString();
                            str2 = asJsonObject.get("md5").getAsString();
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i != 0) {
                        break;
                    }
                }
                if (this.f1840c != null) {
                    C2749c cVar2 = new C2749c(this.f1840c);
                    if (i > ((Integer) cVar2.mo39969b("soVersionCode", 1)).intValue() && cVar.mo39964a(str, this.f1841d, str2)) {
                        cVar2.mo39967a("soVersionCode", Integer.valueOf(i));
                        if (this.f1838a != null) {
                            this.f1838a.onSuccess();
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void mo39961b() {
        new Thread(new JRunnable(this)).start();
    }
}
