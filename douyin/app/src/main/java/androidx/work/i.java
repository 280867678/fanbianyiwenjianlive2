package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: InputMergerFactory.java */
/* loaded from: classes.dex */
public abstract class i {

    /* compiled from: InputMergerFactory.java */
    /* loaded from: classes.dex */
    class a extends i {
        a() {
        }

        @Override // androidx.work.i
        @Nullable
        public h a(@NonNull String str) {
            return null;
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static i a() {
        return new a();
    }

    @Nullable
    public abstract h a(@NonNull String str);

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final h b(@NonNull String str) {
        h a2 = a(str);
        return a2 == null ? h.a(str) : a2;
    }
}
