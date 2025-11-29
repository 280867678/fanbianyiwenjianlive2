package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* renamed from: androidx.work.h */
/* loaded from: classes.dex */
public abstract class InputMerger {

    /* renamed from: a */
    private static final String f9493a = Logger.m34417a("InputMerger");

    @NonNull
    /* renamed from: a */
    public abstract Data mo34861a(@NonNull List<Data> list);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static InputMerger m34862a(String str) {
        try {
            return (InputMerger) Class.forName(str).newInstance();
        } catch (Exception e) {
            Logger a = Logger.m34419a();
            String str2 = f9493a;
            a.mo34412e(str2, "Trouble instantiating + " + str, e);
            return null;
        }
    }
}
