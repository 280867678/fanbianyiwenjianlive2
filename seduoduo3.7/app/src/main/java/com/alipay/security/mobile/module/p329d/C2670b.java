package com.alipay.security.mobile.module.p329d;

import com.alipay.security.mobile.module.http.p330v2.AbstractC2682a;
import com.alipay.security.mobile.module.p325a.C2658b;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.alipay.security.mobile.module.d.b */
/* loaded from: classes.dex */
public final class C2670b {

    /* renamed from: a */
    public File f9046a;

    /* renamed from: b */
    public AbstractC2682a f9047b;

    public C2670b(String str, AbstractC2682a aVar) {
        this.f9046a = null;
        this.f9047b = null;
        this.f9046a = new File(str);
        this.f9047b = aVar;
    }

    /* renamed from: a */
    public static String m35226a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", VUserManagerService.ATTR_ID);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public final void m35228a() {
        new Thread(new RunnableC2671c(this)).start();
    }

    /* renamed from: b */
    public final synchronized void m35225b() {
        if (this.f9046a != null) {
            if (this.f9046a.exists() && this.f9046a.isDirectory() && this.f9046a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f9046a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() >= 2) {
                        str2 = (String) arrayList.get(arrayList.size() - 2);
                        size--;
                    } else {
                        return;
                    }
                }
                if (!this.f9047b.mo35204a(m35226a(C2658b.m35302a(this.f9046a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f9046a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }
}
