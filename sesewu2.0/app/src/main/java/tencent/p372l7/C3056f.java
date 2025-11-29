package tencent.p372l7;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.l7.f */
/* loaded from: classes.dex */
public final class C3056f implements DynamiteModule.AbstractC0335b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC0335b
    /* renamed from: a */
    public final DynamiteModule.AbstractC0335b.C0337b mo7203a(Context context, String str, DynamiteModule.AbstractC0335b.AbstractC0336a aVar) {
        DynamiteModule.AbstractC0335b.C0337b bVar = new DynamiteModule.AbstractC0335b.C0337b();
        bVar.f1927a = aVar.mo7202a(context, str);
        int b = aVar.mo7201b(context, str, true);
        bVar.f1928b = b;
        int i = bVar.f1927a;
        if (i == 0) {
            if (b == 0) {
                bVar.f1929c = 0;
                return bVar;
            }
            i = 0;
        }
        if (i >= b) {
            bVar.f1929c = -1;
        } else {
            bVar.f1929c = 1;
        }
        return bVar;
    }
}
