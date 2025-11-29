package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import com.umeng.analytics.pro.C6817am;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public class C0818a {
    private C0818a() {
    }

    /* renamed from: a */
    public static <T extends AbstractC0821d> T m23940a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m23943n();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: b */
    public static <T extends AbstractC0821d> T m23939b(Bundle bundle, String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C0818a.class.getClassLoader());
            return (T) m23940a(bundle2.getParcelable(C6817am.f26938av));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
