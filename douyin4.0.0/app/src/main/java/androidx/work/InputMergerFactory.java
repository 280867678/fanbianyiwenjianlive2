package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.work.i */
/* loaded from: classes.dex */
public abstract class InputMergerFactory {
    @Nullable
    /* renamed from: a */
    public abstract InputMerger mo34858a(@NonNull String str);

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public final InputMerger m34859b(@NonNull String str) {
        InputMerger a = mo34858a(str);
        return a == null ? InputMerger.m34862a(str) : a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static InputMergerFactory m34860a() {
        return new InputMergerFactory() { // from class: androidx.work.i.1
            @Override // androidx.work.InputMergerFactory
            @Nullable
            /* renamed from: a */
            public InputMerger mo34858a(@NonNull String str) {
                return null;
            }
        };
    }
}
