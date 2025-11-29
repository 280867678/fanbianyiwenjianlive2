package com.security.sdk.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.security.sdk.c.c;
import com.security.sdk.d;
import com.security.sdk.open.JRunnable;

/* loaded from: classes3.dex */
public class a implements d {

    /* renamed from: a  reason: collision with root package name */
    b f652a;

    /* renamed from: b  reason: collision with root package name */
    private String f653b = "https://usdk.nwljq.com/downloads/secInfo/sec_info232.json";
    private Context c;
    private String d;

    public a(Context context, String str, b bVar) {
        this.c = context;
        this.d = str;
        this.f652a = bVar;
    }

    @Override // com.security.sdk.d
    public void a() {
        try {
            c cVar = new c();
            String a2 = cVar.a(this.f653b);
            if (!TextUtils.isEmpty(a2)) {
                JsonArray asJsonArray = new JsonParser().parse(a2).getAsJsonArray();
                Log.i("mmm", "cups:" + com.security.sdk.c.a.a());
                String[] split = com.security.sdk.c.a.a().split(",");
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
                if (this.c != null) {
                    c cVar2 = new c(this.c);
                    if (i > ((Integer) cVar2.b("soVersionCode", 1)).intValue() && cVar.a(str, this.d, str2)) {
                        cVar2.a("soVersionCode", Integer.valueOf(i));
                        if (this.f652a != null) {
                            this.f652a.onSuccess();
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        new Thread(new JRunnable(this)).start();
    }
}
