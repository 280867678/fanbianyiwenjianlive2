package tencent.p372l7;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.l7.g */
/* loaded from: classes.dex */
public final class C3057g implements DynamiteModule.AbstractC0335b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC0335b
    /* renamed from: a */
    public final DynamiteModule.AbstractC0335b.C0337b mo7203a(Context context, String str, DynamiteModule.AbstractC0335b.AbstractC0336a aVar) {
        int i;
        DynamiteModule.AbstractC0335b.C0337b bVar = new DynamiteModule.AbstractC0335b.C0337b();
        int a = aVar.mo7202a(context, str);
        bVar.f1927a = a;
        int i2 = 0;
        if (a != 0) {
            i = aVar.mo7201b(context, str, false);
            bVar.f1928b = i;
        } else {
            i = aVar.mo7201b(context, str, true);
            bVar.f1928b = i;
        }
        int i3 = bVar.f1927a;
        if (i3 != 0) {
            i2 = i3;
        } else if (i == 0) {
            bVar.f1929c = 0;
            return bVar;
        }
        if (i2 >= i) {
            bVar.f1929c = -1;
        } else {
            bVar.f1929c = 1;
        }
        return bVar;
    }
}
