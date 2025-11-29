package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.p213a.p214a.CustomStyleTextureRequest;
import com.autonavi.amap.mapcore.FileUtil;

/* renamed from: com.amap.api.a.a.dd */
/* loaded from: classes.dex */
public class CustomStyleTextureTask implements Runnable {

    /* renamed from: a */
    private Context f9265a;

    /* renamed from: b */
    private CustomStyleTextureRequest f9266b;

    /* renamed from: c */
    private StyleParserResult f9267c;

    /* renamed from: d */
    private AbstractC2020a f9268d;

    /* compiled from: CustomStyleTextureTask.java */
    /* renamed from: com.amap.api.a.a.dd$a */
    /* loaded from: classes.dex */
    public interface AbstractC2020a {
        /* renamed from: a */
        void mo15635a(String str, StyleParserResult dkVar);
    }

    public CustomStyleTextureTask(Context context) {
        this.f9265a = context;
        if (this.f9266b == null) {
            this.f9266b = new CustomStyleTextureRequest(this.f9265a, "");
        }
    }

    /* renamed from: a */
    public void m15638a(String str) {
        CustomStyleTextureRequest dcVar = this.f9266b;
        if (dcVar != null) {
            dcVar.m15645a(str);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                if (this.f9266b != null) {
                    CustomStyleTextureRequest.C2019a a = this.f9266b.m15110a();
                    String str = null;
                    if (!(a == null || a.f9263a == null)) {
                        str = m15641a(this.f9265a) + "/custom_texture_data";
                        m15637a(str, a.f9263a);
                    }
                    if (this.f9268d != null) {
                        this.f9268d.mo15635a(str, this.f9267c);
                    }
                }
                SDKLogHandler.m14818a(this.f9265a, C2044en.m15376e());
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m15637a(String str, byte[] bArr) {
        FileUtil.writeDatasToFile(str, bArr);
    }

    /* renamed from: a */
    private String m15641a(Context context) {
        return FileUtil.getMapBaseStorage(context);
    }

    /* renamed from: a */
    public void m15642a() {
        this.f9265a = null;
        if (this.f9266b != null) {
            this.f9266b = null;
        }
    }

    /* renamed from: b */
    public void m15636b() {
        ThreadUtil.m15451a().m15450a(this);
    }

    /* renamed from: a */
    public void m15640a(AbstractC2020a aVar) {
        this.f9268d = aVar;
    }

    /* renamed from: a */
    public void m15639a(StyleParserResult dkVar) {
        this.f9267c = dkVar;
    }
}
