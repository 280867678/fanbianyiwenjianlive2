package com.alipay.p094b.p095a.p096a.p101d;

import com.alipay.p094b.p095a.p096a.p097a.C1395b;
import com.alipay.p094b.p095a.p096a.p102e.p105c.AbstractC1418a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.alipay.b.a.a.d.b */
/* loaded from: classes.dex */
public final class C1407b {

    /* renamed from: a */
    private File f9521a;

    /* renamed from: b */
    private AbstractC1418a f9522b;

    public C1407b(String str, AbstractC1418a aVar) {
        this.f9521a = null;
        this.f9522b = null;
        this.f9521a = new File(str);
        this.f9522b = aVar;
    }

    /* renamed from: a */
    private static String m29019a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put(IjkMediaPlayer.AbstractC6581e.f34281n, str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m29018b() {
        if (this.f9521a != null) {
            if (this.f9521a.exists() && this.f9521a.isDirectory() && this.f9521a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f9521a.list()) {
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
                if (!this.f9522b.mo29000a(m29019a(C1395b.m29095a(this.f9521a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f9521a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m29021a() {
        new Thread(new RunnableC1408c(this)).start();
    }
}
