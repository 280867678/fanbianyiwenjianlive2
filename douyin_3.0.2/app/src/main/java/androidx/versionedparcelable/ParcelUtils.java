package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public class ParcelUtils {

    /* renamed from: a */
    private static final String f7736a = "a";

    private ParcelUtils() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Parcelable m31203a(VersionedParcelable eVar) {
        return new ParcelImpl(eVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static <T extends VersionedParcelable> T m31204a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m31298a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m31202a(VersionedParcelable eVar, OutputStream outputStream) {
        VersionedParcelStream dVar = new VersionedParcelStream(null, outputStream);
        dVar.m31282a(eVar);
        dVar.mo31182b();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static <T extends VersionedParcelable> T m31201a(InputStream inputStream) {
        return (T) new VersionedParcelStream(inputStream, null).m31210u();
    }

    /* renamed from: a */
    public static void m31206a(@NonNull Bundle bundle, @NonNull String str, @Nullable VersionedParcelable eVar) {
        if (eVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("a", m31203a(eVar));
            bundle.putParcelable(str, bundle2);
        }
    }

    @Nullable
    /* renamed from: a */
    public static <T extends VersionedParcelable> T m31207a(@NonNull Bundle bundle, @NonNull String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(ParcelUtils.class.getClassLoader());
            return (T) m31204a(bundle2.getParcelable("a"));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m31205a(@NonNull Bundle bundle, @NonNull String str, @NonNull List<? extends VersionedParcelable> list) {
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (VersionedParcelable eVar : list) {
            arrayList.add(m31203a(eVar));
        }
        bundle2.putParcelableArrayList("a", arrayList);
        bundle.putParcelable(str, bundle2);
    }

    @Nullable
    /* renamed from: b */
    public static <T extends VersionedParcelable> List<T> m31200b(Bundle bundle, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            bundle2.setClassLoader(ParcelUtils.class.getClassLoader());
            Iterator it = bundle2.getParcelableArrayList("a").iterator();
            while (it.hasNext()) {
                arrayList.add(m31204a((Parcelable) it.next()));
            }
            return arrayList;
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
