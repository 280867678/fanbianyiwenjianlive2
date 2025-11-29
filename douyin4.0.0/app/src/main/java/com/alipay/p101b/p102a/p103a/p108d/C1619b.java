package com.alipay.p101b.p102a.p103a.p108d;

import com.alipay.p101b.p102a.p103a.p104a.C1607b;
import com.alipay.p101b.p102a.p103a.p109e.p112c.AbstractC1630a;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.alipay.b.a.a.d.b */
/* loaded from: classes.dex */
public final class C1619b {

    /* renamed from: a */
    private File f11051a;

    /* renamed from: b */
    private AbstractC1630a f11052b;

    public C1619b(String str, AbstractC1630a aVar) {
        this.f11051a = null;
        this.f11052b = null;
        this.f11051a = new File(str);
        this.f11052b = aVar;
    }

    /* renamed from: a */
    private static String m32863a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put(IjkMediaPlayer.AbstractC7649e.f37799n, str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m32862b() {
        if (this.f11051a != null) {
            if (this.f11051a.exists() && this.f11051a.isDirectory() && this.f11051a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f11051a.list()) {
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
                if (!this.f11052b.mo32844a(m32863a(C1607b.m32939a(this.f11051a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f11051a, (String) arrayList.get(i)).delete();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m32865a() {
        new Thread(new RunnableC1620c(this)).start();
    }
}
