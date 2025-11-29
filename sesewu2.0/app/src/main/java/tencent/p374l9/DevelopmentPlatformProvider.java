package tencent.p374l9;

import android.content.Context;
import java.io.IOException;
import tencent.p467o9.C4069l;

/* renamed from: tencent.l9.e */
/* loaded from: classes.dex */
public class DevelopmentPlatformProvider {

    /* renamed from: a */
    public final Context f13254a;

    /* renamed from: b */
    public C3070b f13255b = null;

    /* compiled from: DevelopmentPlatformProvider.java */
    /* renamed from: tencent.l9.e$b */
    /* loaded from: classes.dex */
    public class C3070b {

        /* renamed from: a */
        public final String f13256a;

        /* renamed from: b */
        public final String f13257b;

        public C3070b(DevelopmentPlatformProvider eVar, C3069a aVar) {
            String[] list;
            int f = C4069l.m5402f(eVar.f13254a, "com.google.firebase.crashlytics.unity_version", "string");
            if (f != 0) {
                this.f13256a = "Unity";
                String string = eVar.f13254a.getResources().getString(f);
                this.f13257b = string;
                Logger fVar = Logger.f13258a;
                fVar.m7184e("Unity Editor version is: " + string);
                return;
            }
            boolean z = false;
            try {
                if (!(eVar.f13254a.getAssets() == null || (list = eVar.f13254a.getAssets().list("flutter_assets")) == null)) {
                    if (list.length > 0) {
                        z = true;
                    }
                }
            } catch (IOException unused) {
            }
            if (z) {
                this.f13256a = "Flutter";
                this.f13257b = null;
                Logger.f13258a.m7184e("Development platform is: Flutter");
                return;
            }
            this.f13256a = null;
            this.f13257b = null;
        }
    }

    public DevelopmentPlatformProvider(Context context) {
        this.f13254a = context;
    }
}
