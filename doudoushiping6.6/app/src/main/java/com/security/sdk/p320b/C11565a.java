package com.security.sdk.p320b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.one.cucumber.constants.C8911g;
import com.security.sdk.AbstractC11572d;
import com.security.sdk.open.JRunnable;
import com.security.sdk.p321c.C11569a;
import com.security.sdk.p321c.C11571c;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.security.sdk.b.a */
/* loaded from: classes3.dex */
public class C11565a implements AbstractC11572d {

    /* renamed from: a */
    AbstractC11566b f39693a;

    /* renamed from: b */
    private String f39694b = "https://usdk.nwljq.com/downloads/secInfo/sec_info232.json";

    /* renamed from: c */
    private Context f39695c;

    /* renamed from: d */
    private String f39696d;

    public C11565a(Context context, String str, AbstractC11566b bVar) {
        this.f39695c = context;
        this.f39696d = str;
        this.f39693a = bVar;
    }

    @Override // com.security.sdk.AbstractC11572d
    /* renamed from: a */
    public void mo33172a() {
        try {
            C11567c cVar = new C11567c();
            String a = cVar.m33193a(this.f39694b);
            if (!TextUtils.isEmpty(a)) {
                JsonArray asJsonArray = new JsonParser().parse(a).getAsJsonArray();
                Log.i("mmm", "cups:" + C11569a.m33184a());
                String[] split = C11569a.m33184a().split(C16737c.f52602r);
                String str = "";
                String str2 = str;
                int i = 0;
                for (int i2 = 0; i2 < asJsonArray.size(); i2++) {
                    JsonObject asJsonObject = asJsonArray.get(i2).getAsJsonObject();
                    String asString = asJsonObject.get(C16041ao.f49894v).getAsString();
                    int length = split.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        } else if (split[i3].contains(asString)) {
                            i = asJsonObject.get(C8911g.f29069e).getAsInt();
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
                if (this.f39695c != null) {
                    C11571c cVar2 = new C11571c(this.f39695c);
                    if (i > ((Integer) cVar2.m33173b("soVersionCode", 1)).intValue() && cVar.m33192a(str, this.f39696d, str2)) {
                        cVar2.m33176a("soVersionCode", Integer.valueOf(i));
                        if (this.f39693a != null) {
                            this.f39693a.onSuccess();
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m33194b() {
        new Thread(new JRunnable(this)).start();
    }
}
