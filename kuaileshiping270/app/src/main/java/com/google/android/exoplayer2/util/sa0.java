package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oa0;
import com.google.android.exoplayer2.util.sa0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public final class sa0 extends oa0.OooO00o {
    @Nullable
    public final Executor OooO00o;

    /* loaded from: classes6.dex */
    public class OooO00o implements oa0<Object, na0<?>> {
        public final /* synthetic */ Type OooO00o;
        public final /* synthetic */ Executor OooO0O0;

        public OooO00o(sa0 sa0Var, Type type, Executor executor) {
            this.OooO00o = type;
            this.OooO0O0 = executor;
        }

        @Override // com.google.android.exoplayer2.util.oa0
        public Type OooO00o() {
            return this.OooO00o;
        }

        /* renamed from: OooO0OO */
        public na0<Object> OooO0O0(na0<Object> na0Var) {
            Executor executor = this.OooO0O0;
            return executor == null ? na0Var : new OooO0O0(executor, na0Var);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements na0<T> {
        public final Executor OooO0Oo;
        public final na0<T> OooO0o0;

        /* loaded from: classes6.dex */
        public class OooO00o implements pa0<T> {
            public final /* synthetic */ pa0 OooO00o;

            public OooO00o(pa0 pa0Var) {
                this.OooO00o = pa0Var;
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO00o(na0<T> na0Var, final Throwable th) {
                Executor executor = OooO0O0.this.OooO0Oo;
                final pa0 pa0Var = this.OooO00o;
                executor.execute(new Runnable() { // from class: com.google.android.exoplayer2.util.la0
                    @Override // java.lang.Runnable
                    public final void run() {
                        sa0.OooO0O0.OooO00o.this.OooO0OO(pa0Var, th);
                    }
                });
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO0O0(na0<T> na0Var, final db0<T> db0Var) {
                Executor executor = OooO0O0.this.OooO0Oo;
                final pa0 pa0Var = this.OooO00o;
                executor.execute(new Runnable() { // from class: com.google.android.exoplayer2.util.ka0
                    @Override // java.lang.Runnable
                    public final void run() {
                        sa0.OooO0O0.OooO00o.this.OooO0Oo(pa0Var, db0Var);
                    }
                });
            }

            public /* synthetic */ void OooO0OO(pa0 pa0Var, Throwable th) {
                pa0Var.OooO00o(OooO0O0.this, th);
            }

            public /* synthetic */ void OooO0Oo(pa0 pa0Var, db0 db0Var) {
                if (OooO0O0.this.OooO0o0.OooO0O0()) {
                    pa0Var.OooO00o(OooO0O0.this, new IOException("Canceled"));
                } else {
                    pa0Var.OooO0O0(OooO0O0.this, db0Var);
                }
            }
        }

        public OooO0O0(Executor executor, na0<T> na0Var) {
            this.OooO0Oo = executor;
            this.OooO0o0 = na0Var;
        }

        @Override // com.google.android.exoplayer2.util.na0
        public z50 OooO00o() {
            return this.OooO0o0.OooO00o();
        }

        @Override // com.google.android.exoplayer2.util.na0
        public boolean OooO0O0() {
            return this.OooO0o0.OooO0O0();
        }

        @Override // com.google.android.exoplayer2.util.na0
        public void OooO0Oo(pa0<T> pa0Var) {
            Objects.requireNonNull(pa0Var, "callback == null");
            this.OooO0o0.OooO0Oo(new OooO00o(pa0Var));
        }

        @Override // com.google.android.exoplayer2.util.na0
        /* renamed from: OooO0o0 */
        public na0<T> clone() {
            return new OooO0O0(this.OooO0Oo, this.OooO0o0.OooO0o0());
        }

        @Override // com.google.android.exoplayer2.util.na0
        public void cancel() {
            this.OooO0o0.cancel();
        }
    }

    public sa0(@Nullable Executor executor) {
        this.OooO00o = executor;
    }

    @Override // com.google.android.exoplayer2.util.oa0.OooO00o
    @Nullable
    public oa0<?, ?> OooO00o(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        Executor executor = null;
        if (oa0.OooO00o.OooO0OO(type) != na0.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type OooO0oO = ib0.OooO0oO(0, (ParameterizedType) type);
            if (!ib0.OooOO0o(annotationArr, gb0.class)) {
                executor = this.OooO00o;
            }
            return new OooO00o(this, OooO0oO, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
