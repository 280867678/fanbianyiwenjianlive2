package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* renamed from: androidx.work.e */
/* loaded from: classes.dex */
public abstract class InputMerger {

    /* renamed from: a */
    private static final String f8090a = Logger.m30898a("InputMerger");

    @NonNull
    /* renamed from: a */
    public abstract Data mo30901a(@NonNull List<Data> list);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static InputMerger m30902a(String str) {
        try {
            return (InputMerger) Class.forName(str).newInstance();
        } catch (Exception e) {
            Logger a = Logger.m30900a();
            String str2 = f8090a;
            a.mo30893e(str2, "Trouble instantiating + " + str, e);
            return null;
        }
    }
}
