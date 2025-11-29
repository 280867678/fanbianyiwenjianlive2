package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.umeng.commonsdk.proguard.C16041ao;

/* renamed from: com.gen.mh.webapps.pugins.c */
/* loaded from: classes4.dex */
public class C5763c extends Plugin {

    /* renamed from: d */
    public static final int f16781d = 0;

    /* renamed from: e */
    public static final int f16782e = 1;

    /* renamed from: f */
    public static final int f16783f = 2;

    /* renamed from: a */
    int f16784a = 0;

    /* renamed from: b */
    boolean f16785b = false;

    /* renamed from: c */
    boolean f16786c = false;

    public C5763c() {
        super(C16041ao.f49876d);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("complete", str);
        String str2 = (String) new Gson().fromJson(str, (Class<Object>) String.class);
        if (str2.equals(C6639b.f21503L) || str2.equals("begin")) {
            this.f16784a++;
        } else if (str2.equals(C6639b.f21504M)) {
            if (!this.f16785b) {
                int i = this.f16784a - 1;
                this.f16784a = i;
                if (i <= 0 && this.f16786c) {
                    this.f16785b = true;
                    getWebViewFragment().loadComplete(0);
                }
            }
        } else if (str2.equals("documentReady")) {
            this.f16786c = true;
            if (!this.f16785b && this.f16784a <= 0) {
                this.f16785b = true;
                getWebViewFragment().loadComplete(0);
            }
        } else if (str2.equals("webappReady")) {
            getWebViewFragment().loadComplete(1);
        }
        bVar.response(null);
    }
}
