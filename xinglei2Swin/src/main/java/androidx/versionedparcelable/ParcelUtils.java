package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class ParcelUtils {
    private static final String INNER_BUNDLE_KEY = "a";

    private ParcelUtils() {
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static Parcelable toParcelable(VersionedParcelable versionedParcelable) {
        return new ParcelImpl(versionedParcelable);
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static <T extends VersionedParcelable> T fromParcelable(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return ((ParcelImpl) parcelable).getVersionedParcel();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static void toOutputStream(VersionedParcelable versionedParcelable, OutputStream outputStream) {
        VersionedParcel versionedParcelStream = new VersionedParcelStream(null, outputStream);
        versionedParcelStream.writeVersionedParcelable(versionedParcelable);
        versionedParcelStream.closeField();
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static <T extends VersionedParcelable> T fromInputStream(InputStream inputStream) {
        return new VersionedParcelStream(inputStream, null).readVersionedParcelable();
    }

    public static void putVersionedParcelable(@NonNull Bundle bundle, @NonNull String str, @Nullable VersionedParcelable versionedParcelable) {
        if (versionedParcelable != null) {
            Parcelable bundle2 = new Bundle();
            bundle2.putParcelable(INNER_BUNDLE_KEY, toParcelable(versionedParcelable));
            bundle.putParcelable(str, bundle2);
        }
    }

    @androidx.annotation.Nullable
    public static <T extends androidx.versionedparcelable.VersionedParcelable> T getVersionedParcelable(@androidx.annotation.NonNull android.os.Bundle r1, @androidx.annotation.NonNull java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = r1.getParcelable(r2);	 Catch:{ RuntimeException -> 0x001e }
        r1 = (android.os.Bundle) r1;	 Catch:{ RuntimeException -> 0x001e }
        if (r1 != 0) goto L_0x000a;	 Catch:{ RuntimeException -> 0x001e }
    L_0x0009:
        return r0;	 Catch:{ RuntimeException -> 0x001e }
    L_0x000a:
        r2 = androidx.versionedparcelable.ParcelUtils.class;	 Catch:{ RuntimeException -> 0x001e }
        r2 = r2.getClassLoader();	 Catch:{ RuntimeException -> 0x001e }
        r1.setClassLoader(r2);	 Catch:{ RuntimeException -> 0x001e }
        r2 = "a";	 Catch:{ RuntimeException -> 0x001e }
        r1 = r1.getParcelable(r2);	 Catch:{ RuntimeException -> 0x001e }
        r1 = fromParcelable(r1);	 Catch:{ RuntimeException -> 0x001e }
        return r1;
    L_0x001e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.ParcelUtils.getVersionedParcelable(android.os.Bundle, java.lang.String):T");
    }

    public static void putVersionedParcelableList(@NonNull Bundle bundle, @NonNull String str, @NonNull List<? extends VersionedParcelable> list) {
        Parcelable bundle2 = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (VersionedParcelable toParcelable : list) {
            arrayList.add(toParcelable(toParcelable));
        }
        bundle2.putParcelableArrayList(INNER_BUNDLE_KEY, arrayList);
        bundle.putParcelable(str, bundle2);
    }

    @androidx.annotation.Nullable
    public static <T extends androidx.versionedparcelable.VersionedParcelable> java.util.List<T> getVersionedParcelableList(android.os.Bundle r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r1.getParcelable(r2);	 Catch:{ RuntimeException -> 0x0033 }
        r1 = (android.os.Bundle) r1;	 Catch:{ RuntimeException -> 0x0033 }
        r2 = androidx.versionedparcelable.ParcelUtils.class;	 Catch:{ RuntimeException -> 0x0033 }
        r2 = r2.getClassLoader();	 Catch:{ RuntimeException -> 0x0033 }
        r1.setClassLoader(r2);	 Catch:{ RuntimeException -> 0x0033 }
        r2 = "a";	 Catch:{ RuntimeException -> 0x0033 }
        r1 = r1.getParcelableArrayList(r2);	 Catch:{ RuntimeException -> 0x0033 }
        r1 = r1.iterator();	 Catch:{ RuntimeException -> 0x0033 }
    L_0x001e:
        r2 = r1.hasNext();	 Catch:{ RuntimeException -> 0x0033 }
        if (r2 == 0) goto L_0x0032;	 Catch:{ RuntimeException -> 0x0033 }
    L_0x0024:
        r2 = r1.next();	 Catch:{ RuntimeException -> 0x0033 }
        r2 = (android.os.Parcelable) r2;	 Catch:{ RuntimeException -> 0x0033 }
        r2 = fromParcelable(r2);	 Catch:{ RuntimeException -> 0x0033 }
        r0.add(r2);	 Catch:{ RuntimeException -> 0x0033 }
        goto L_0x001e;
    L_0x0032:
        return r0;
    L_0x0033:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.ParcelUtils.getVersionedParcelableList(android.os.Bundle, java.lang.String):java.util.List<T>");
    }
}
