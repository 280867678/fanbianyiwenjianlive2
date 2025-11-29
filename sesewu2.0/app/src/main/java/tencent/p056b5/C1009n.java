package tencent.p056b5;

import android.media.UnsupportedSchemeException;
import android.util.Log;
import java.util.UUID;
import tencent.p056b5.ExoMediaDrm;

/* compiled from: lambda */
/* renamed from: tencent.b5.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C1009n implements ExoMediaDrm.AbstractC0997c {

    /* renamed from: a */
    public static final /* synthetic */ C1009n f5776a = new C1009n();

    @Override // tencent.p056b5.ExoMediaDrm.AbstractC0997c
    /* renamed from: a */
    public final ExoMediaDrm mo9790a(UUID uuid) {
        int i = FrameworkMediaDrm.f5752d;
        try {
            try {
                return new FrameworkMediaDrm(uuid);
            } catch (UnsupportedDrmException unused) {
                String valueOf = String.valueOf(uuid);
                StringBuilder sb = new StringBuilder(valueOf.length() + 53);
                sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
                sb.append(valueOf);
                sb.append(".");
                Log.e("FrameworkMediaDrm", sb.toString());
                return new DummyExoMediaDrm();
            }
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }
}
