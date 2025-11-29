package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oa0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@IgnoreJRERequirement
/* loaded from: classes6.dex */
public final class qa0 extends oa0.OooO00o {
    public static final oa0.OooO00o OooO00o = new qa0();

    @IgnoreJRERequirement
    /* loaded from: classes6.dex */
    public static final class OooO00o<R> implements oa0<R, CompletableFuture<R>> {
        public final Type OooO00o;

        @IgnoreJRERequirement
        /* renamed from: com.google.android.exoplayer2.util.qa0$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3030OooO00o implements pa0<R> {
            public final CompletableFuture<R> OooO00o;

            public C3030OooO00o(OooO00o oooO00o, CompletableFuture<R> completableFuture) {
                this.OooO00o = completableFuture;
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO00o(na0<R> na0Var, Throwable th) {
                this.OooO00o.completeExceptionally(th);
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO0O0(na0<R> na0Var, db0<R> db0Var) {
                if (db0Var.OooO0Oo()) {
                    this.OooO00o.complete(db0Var.OooO00o());
                } else {
                    this.OooO00o.completeExceptionally(new ta0(db0Var));
                }
            }
        }

        public OooO00o(Type type) {
            this.OooO00o = type;
        }

        @Override // com.google.android.exoplayer2.util.oa0
        public Type OooO00o() {
            return this.OooO00o;
        }

        /* renamed from: OooO0OO */
        public CompletableFuture<R> OooO0O0(na0<R> na0Var) {
            OooO0O0 oooO0O0 = new OooO0O0(na0Var);
            na0Var.OooO0Oo(new C3030OooO00o(this, oooO0O0));
            return oooO0O0;
        }
    }

    @IgnoreJRERequirement
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> extends CompletableFuture<T> {
        public final na0<?> OooO0Oo;

        public OooO0O0(na0<?> na0Var) {
            this.OooO0Oo = na0Var;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.OooO0Oo.cancel();
            }
            return super.cancel(z);
        }
    }

    @IgnoreJRERequirement
    /* loaded from: classes6.dex */
    public static final class OooO0OO<R> implements oa0<R, CompletableFuture<db0<R>>> {
        public final Type OooO00o;

        @IgnoreJRERequirement
        /* loaded from: classes6.dex */
        public class OooO00o implements pa0<R> {
            public final CompletableFuture<db0<R>> OooO00o;

            public OooO00o(OooO0OO oooO0OO, CompletableFuture<db0<R>> completableFuture) {
                this.OooO00o = completableFuture;
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO00o(na0<R> na0Var, Throwable th) {
                this.OooO00o.completeExceptionally(th);
            }

            @Override // com.google.android.exoplayer2.util.pa0
            public void OooO0O0(na0<R> na0Var, db0<R> db0Var) {
                this.OooO00o.complete(db0Var);
            }
        }

        public OooO0OO(Type type) {
            this.OooO00o = type;
        }

        @Override // com.google.android.exoplayer2.util.oa0
        public Type OooO00o() {
            return this.OooO00o;
        }

        /* renamed from: OooO0OO */
        public CompletableFuture<db0<R>> OooO0O0(na0<R> na0Var) {
            OooO0O0 oooO0O0 = new OooO0O0(na0Var);
            na0Var.OooO0Oo(new OooO00o(this, oooO0O0));
            return oooO0O0;
        }
    }

    @Override // com.google.android.exoplayer2.util.oa0.OooO00o
    @Nullable
    public oa0<?, ?> OooO00o(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        if (oa0.OooO00o.OooO0OO(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type OooO0O02 = oa0.OooO00o.OooO0O0(0, (ParameterizedType) type);
            if (oa0.OooO00o.OooO0OO(OooO0O02) != db0.class) {
                return new OooO00o(OooO0O02);
            }
            if (OooO0O02 instanceof ParameterizedType) {
                return new OooO0OO(oa0.OooO00o.OooO0O0(0, (ParameterizedType) OooO0O02));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
