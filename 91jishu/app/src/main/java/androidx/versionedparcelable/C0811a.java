package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import com.umeng.analytics.pro.C6475am;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public class C0811a {
    private C0811a() {
    }

    /* renamed from: a */
    public static <T extends AbstractC0814d> T m22937a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m22940l();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: b */
    public static <T extends AbstractC0814d> T m22936b(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C0811a.class.getClassLoader());
            return (T) m22937a(bundle2.getParcelable(C6475am.f26180av));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
