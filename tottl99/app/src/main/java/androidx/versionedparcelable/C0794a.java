package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import com.umeng.analytics.pro.C6448am;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public class C0794a {
    private C0794a() {
    }

    /* renamed from: a */
    public static <T extends AbstractC0797d> T m4588a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).mo4774l();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: b */
    public static <T extends AbstractC0797d> T m4589b(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C0794a.class.getClassLoader());
            return (T) m4588a(bundle2.getParcelable(C6448am.f24019av));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
