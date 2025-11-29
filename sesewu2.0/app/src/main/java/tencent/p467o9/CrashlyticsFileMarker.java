package tencent.p467o9;

import java.io.File;
import java.io.IOException;
import tencent.p374l9.Logger;
import tencent.p583s1.outline;
import tencent.p622t9.FileStore;

/* renamed from: tencent.o9.c0 */
/* loaded from: classes.dex */
public class CrashlyticsFileMarker {

    /* renamed from: a */
    public final String f16223a;

    /* renamed from: b */
    public final FileStore f16224b;

    public CrashlyticsFileMarker(String str, FileStore fVar) {
        this.f16223a = str;
        this.f16224b = fVar;
    }

    /* renamed from: a */
    public boolean m5428a() {
        try {
            return m5427b().createNewFile();
        } catch (IOException e) {
            Logger fVar = Logger.f13258a;
            StringBuilder T = outline.m3646T("Error creating marker: ");
            T.append(this.f16223a);
            fVar.m7185d(T.toString(), e);
            return false;
        }
    }

    /* renamed from: b */
    public final File m5427b() {
        return this.f16224b.m3354a(this.f16223a);
    }
}
