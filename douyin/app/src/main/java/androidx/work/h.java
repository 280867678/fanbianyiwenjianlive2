package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* compiled from: InputMerger.java */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2193a = j.a("InputMerger");

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static h a(String str) {
        try {
            return (h) Class.forName(str).newInstance();
        } catch (Exception e) {
            j a2 = j.a();
            String str2 = f2193a;
            a2.b(str2, "Trouble instantiating + " + str, e);
            return null;
        }
    }

    @NonNull
    public abstract d a(@NonNull List<d> list);
}
