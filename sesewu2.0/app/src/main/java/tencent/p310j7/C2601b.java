package tencent.p310j7;

import android.content.Context;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.j7.b */
/* loaded from: classes.dex */
public class C2601b {

    /* renamed from: b */
    public static C2601b f11597b = new C2601b();

    /* renamed from: a */
    public C2600a f11598a = null;

    /* renamed from: a */
    public static C2600a m7801a(Context context) {
        C2600a aVar;
        C2601b bVar = f11597b;
        synchronized (bVar) {
            if (bVar.f11598a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                bVar.f11598a = new C2600a(context);
            }
            aVar = bVar.f11598a;
        }
        return aVar;
    }
}
