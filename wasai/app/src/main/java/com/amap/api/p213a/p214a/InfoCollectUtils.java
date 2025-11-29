package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.model.LatLng;
import java.lang.ref.WeakReference;
import java.util.Hashtable;

/* renamed from: com.amap.api.a.a.dx */
/* loaded from: classes.dex */
public class InfoCollectUtils {

    /* renamed from: a */
    private static boolean f9377a = false;

    /* renamed from: d */
    private static volatile InfoCollectUtils f9378d;

    /* renamed from: b */
    private Hashtable<String, String> f9379b = new Hashtable<>();

    /* renamed from: c */
    private WeakReference<Context> f9380c = null;

    private InfoCollectUtils() {
    }

    /* renamed from: a */
    public static InfoCollectUtils m15539a() {
        if (f9378d == null) {
            synchronized (InfoCollectUtils.class) {
                if (f9378d == null) {
                    f9378d = new InfoCollectUtils();
                }
            }
        }
        return f9378d;
    }

    /* renamed from: b */
    public static void m15533b() {
        if (f9378d != null) {
            if (f9378d.f9379b != null && f9378d.f9379b.size() > 0) {
                synchronized (f9378d.f9379b) {
                    f9378d.m15532c();
                    if (f9378d.f9380c != null) {
                        f9378d.f9380c.clear();
                    }
                }
            }
            f9378d = null;
        }
        m15534a(false);
    }

    /* renamed from: a */
    public static void m15534a(boolean z) {
        f9377a = z;
    }

    /* renamed from: a */
    public static void m15538a(int i) {
        if (f9377a) {
            m15534a(i < 1000);
        }
    }

    /* renamed from: a */
    public void m15537a(Context context) {
        if (context != null) {
            this.f9380c = new WeakReference<>(context);
        }
    }

    /* renamed from: a */
    public void m15536a(LatLng latLng, String str, String str2) {
        if (!f9377a) {
            this.f9379b.clear();
        } else if (latLng != null && !TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("{");
            stringBuffer.append("\"lon\":");
            stringBuffer.append(latLng.longitude);
            stringBuffer.append(",");
            stringBuffer.append("\"lat\":");
            stringBuffer.append(latLng.latitude);
            stringBuffer.append(",");
            stringBuffer.append("\"title\":");
            stringBuffer.append("\"");
            stringBuffer.append(str);
            stringBuffer.append("\"");
            stringBuffer.append(",");
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            stringBuffer.append("\"snippet\":");
            stringBuffer.append("\"");
            stringBuffer.append(str2);
            stringBuffer.append("\"");
            stringBuffer.append("}");
            m15535a(stringBuffer.toString());
        }
    }

    /* renamed from: a */
    private void m15535a(String str) {
        Hashtable<String, String> hashtable;
        if (str != null && (hashtable = this.f9379b) != null) {
            synchronized (hashtable) {
                String b = MD5.m14931b(str);
                if (this.f9379b != null && !this.f9379b.contains(b)) {
                    this.f9379b.put(b, str);
                }
                if (m15531d()) {
                    m15532c();
                }
            }
        }
    }

    /* renamed from: c */
    private void m15532c() {
        WeakReference<Context> weakReference;
        if (!f9377a) {
            this.f9379b.clear();
        } else if (this.f9379b != null) {
            StringBuffer stringBuffer = new StringBuffer();
            int i = 0;
            int size = this.f9379b.size();
            if (size > 0) {
                stringBuffer.append("[");
                for (String str : this.f9379b.values()) {
                    i++;
                    stringBuffer.append(str);
                    if (i < size) {
                        stringBuffer.append(",");
                    }
                }
                stringBuffer.append("]");
                String stringBuffer2 = stringBuffer.toString();
                if (!(TextUtils.isEmpty(stringBuffer2) || (weakReference = this.f9380c) == null || weakReference.get() == null)) {
                    MarkInfoManager.m14372a(stringBuffer2, this.f9380c.get());
                }
            }
            this.f9379b.clear();
        }
    }

    /* renamed from: d */
    private boolean m15531d() {
        Hashtable<String, String> hashtable = this.f9379b;
        return hashtable != null && hashtable.size() > 20;
    }
}
