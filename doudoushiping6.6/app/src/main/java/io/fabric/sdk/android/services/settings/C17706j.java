package io.fabric.sdk.android.services.settings;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.p463c.C17600b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.settings.j */
/* loaded from: classes.dex */
public class C17706j implements AbstractC17704h {

    /* renamed from: a */
    private final AbstractC17568i f56209a;

    public C17706j(AbstractC17568i iVar) {
        this.f56209a = iVar;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x005a: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:19:0x0059 */
    @Override // io.fabric.sdk.android.services.settings.AbstractC17704h
    /* renamed from: a */
    public JSONObject mo17471a() {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        JSONObject jSONObject;
        C17558d.m18063i().mo18001a(C17558d.f55732a, "Reading cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = new File(new C17600b(this.f56209a).mo17933c(), C17714r.f56251a);
                if (file.exists()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        jSONObject = new JSONObject(CommonUtils.m17905a((InputStream) fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to fetch cached settings", e);
                        CommonUtils.m17908a((Closeable) fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "No cached settings found.");
                    jSONObject = null;
                }
                CommonUtils.m17908a((Closeable) fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17908a((Closeable) fileInputStream2, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.m17908a((Closeable) fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // io.fabric.sdk.android.services.settings.AbstractC17704h
    /* renamed from: a */
    public void mo17470a(long j, JSONObject jSONObject) {
        Throwable th;
        Exception e;
        FileWriter fileWriter;
        C17558d.m18063i().mo18001a(C17558d.f55732a, "Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    jSONObject.put(C17720u.f56293a, j);
                    fileWriter = new FileWriter(new File(new C17600b(this.f56209a).mo17933c(), C17714r.f56251a));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
                CommonUtils.m17908a((Closeable) fileWriter, "Failed to close settings writer.");
            } catch (Exception e3) {
                e = e3;
                fileWriter2 = fileWriter;
                C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to cache settings", e);
                CommonUtils.m17908a((Closeable) fileWriter2, "Failed to close settings writer.");
            } catch (Throwable th3) {
                th = th3;
                fileWriter2 = fileWriter;
                CommonUtils.m17908a((Closeable) fileWriter2, "Failed to close settings writer.");
                throw th;
            }
        }
    }
}
