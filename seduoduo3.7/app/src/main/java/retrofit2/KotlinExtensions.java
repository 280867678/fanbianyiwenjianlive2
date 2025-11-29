package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsJvm;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes3.dex */
public final class KotlinExtensions {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m244a(@org.jetbrains.annotations.NotNull final java.lang.Exception r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions$suspendAndThrow$1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions$suspendAndThrow$1) r0
            int r1 = r0.f44478e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44478e = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f44477d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            int r2 = r0.f44478e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f44479f
            java.lang.Exception r4 = (java.lang.Exception) r4
            kotlin.ResultKt.m4412a(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m4412a(r5)
            r0.f44479f = r4
            r0.f44478e = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            kotlin.coroutines.CoroutineContext r2 = r0.mo3781c()
            retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1 r3 = new retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            r3.<init>()
            r5.dispatch(r2, r3)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.m4014a()
            if (r4 != r5) goto L59
            kotlin.coroutines.jvm.internal.DebugProbes.m3997c(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            kotlin.Unit r4 = kotlin.Unit.f40224a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.m244a(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    /* renamed from: b */
    public static final <T> Object m242b(@NotNull Call<T> call, @NotNull Continuation<? super T> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsJvm.m4016a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C5376x19835f11(call));
        call.mo232a(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(response, "response");
                if (response.m170c()) {
                    Object a = response.m174a();
                    Result.Companion companion = Result.f40189a;
                    Result.m4415b(a);
                    cancellableContinuation.mo3783a(a);
                    return;
                }
                HttpException httpException = new HttpException(response);
                Result.Companion companion2 = Result.f40189a;
                Object a2 = ResultKt.m4411a((Throwable) httpException);
                Result.m4415b(a2);
                cancellableContinuation.mo3783a(a2);
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(@NotNull Call<T> call2, @NotNull Throwable t) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(t, "t");
                Result.Companion companion = Result.f40189a;
                Object a = ResultKt.m4411a(t);
                Result.m4415b(a);
                cancellableContinuation.mo3783a(a);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.m4014a()) {
            DebugProbes.m3997c(continuation);
        }
        return result;
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m241c(@NotNull Call<T> call, @NotNull Continuation<? super Response<T>> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsJvm.m4016a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C5377xc95e9eb1(call));
        call.mo232a(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(response, "response");
                Result.Companion companion = Result.f40189a;
                Result.m4415b(response);
                cancellableContinuation.mo3783a(response);
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(@NotNull Call<T> call2, @NotNull Throwable t) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(t, "t");
                Result.Companion companion = Result.f40189a;
                Object a = ResultKt.m4411a(t);
                Result.m4415b(a);
                cancellableContinuation.mo3783a(a);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.m4014a()) {
            DebugProbes.m3997c(continuation);
        }
        return result;
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m243a(@NotNull Call<T> call, @NotNull Continuation<? super T> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsJvm.m4016a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C5375x19835f10(call));
        call.mo232a(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(response, "response");
                if (response.m170c()) {
                    Object a = response.m174a();
                    if (a == null) {
                        Object a2 = call2.mo230y().m3164a(Invocation.class);
                        if (a2 != null) {
                            Intrinsics.m3932a(a2, "call.request().tag(Invocation::class.java)!!");
                            Method method = ((Invocation) a2).m245a();
                            StringBuilder sb = new StringBuilder();
                            sb.append("Response from ");
                            Intrinsics.m3932a((Object) method, "method");
                            Class<?> declaringClass = method.getDeclaringClass();
                            Intrinsics.m3932a((Object) declaringClass, "method.declaringClass");
                            sb.append(declaringClass.getName());
                            sb.append('.');
                            sb.append(method.getName());
                            sb.append(" was null but response body type was declared as non-null");
                            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
                            Result.Companion companion = Result.f40189a;
                            Object a3 = ResultKt.m4411a((Throwable) kotlinNullPointerException);
                            Result.m4415b(a3);
                            cancellableContinuation.mo3783a(a3);
                            return;
                        }
                        Intrinsics.m3927b();
                        throw null;
                    }
                    Result.Companion companion2 = Result.f40189a;
                    Result.m4415b(a);
                    cancellableContinuation.mo3783a(a);
                    return;
                }
                HttpException httpException = new HttpException(response);
                Result.Companion companion3 = Result.f40189a;
                Object a4 = ResultKt.m4411a((Throwable) httpException);
                Result.m4415b(a4);
                cancellableContinuation.mo3783a(a4);
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(@NotNull Call<T> call2, @NotNull Throwable t) {
                Intrinsics.m3921d(call2, "call");
                Intrinsics.m3921d(t, "t");
                Result.Companion companion = Result.f40189a;
                Object a = ResultKt.m4411a(t);
                Result.m4415b(a);
                cancellableContinuation.mo3783a(a);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.m4014a()) {
            DebugProbes.m3997c(continuation);
        }
        return result;
    }
}
