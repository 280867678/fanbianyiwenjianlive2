package com.niming.weipaglobal.utils;

import cc.shinichi.library.p072b.p073a.p078e.MD5Util;
import com.google.gson.Gson;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipaglobal.model.CdnModel;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C6329i;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.C6380e;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HealthCheck.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0019\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ \u0010\u001b\u001a\u00020\u00132\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m3936d2 = {"Lcom/niming/weipaglobal/utils/HealthCheck;", "", "()V", "CACHE_KEY", "", "gson", "Lcom/google/gson/Gson;", "mMissCDN", "Ljava/util/HashSet;", "Lcom/niming/weipaglobal/model/CdnModel;", "Lkotlin/collections/HashSet;", "mode", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "random", "Ljava/util/Random;", "userId", "checkCDNCache", "Lkotlinx/coroutines/Deferred;", "", "tsList", "", "getUserInfo", "Lcom/niming/weipa/model/UserInfo;", "pingCDN", "cdnModel", "(Lcom/niming/weipaglobal/model/CdnModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportMissCDN", "cdns", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.a.b.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes2.dex */
public final class HealthCheck {

    /* renamed from: a */
    public static final HealthCheck f26429a;

    /* renamed from: d */
    private static final String f26432d = "X-Cache";

    /* renamed from: g */
    private static String f26435g = null;

    /* renamed from: h */
    private static final String f26436h = "CDN_CACHE_MONITOR";

    /* renamed from: b */
    private static HashSet<CdnModel> f26430b = new HashSet<>();

    /* renamed from: c */
    private static final Mutex f26431c = C6380e.m2024a(false, 1, null);

    /* renamed from: e */
    private static Gson f26433e = new Gson();

    /* renamed from: f */
    private static Random f26434f = new Random();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HealthCheck.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082@ø\u0001\u0000"}, m3936d2 = {"pingCDN", "", "cdnModel", "Lcom/niming/weipaglobal/model/CdnModel;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, m3935k = 3, m3934mv = {1, 1, 13})
    @DebugMetadata(m3928c = "com.niming.weipaglobal.utils.HealthCheck", m3927f = "HealthCheck.kt", m3926i = {0, 0, 0, 0, 0}, m3925l = {93}, m3924m = "pingCDN", m3923n = {"this", "cdnModel", "response", "value", "$this$withLock$iv"}, m3922s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: com.niming.a.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C4716b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C4716b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthCheck.this.m9853a((CdnModel) null, this);
        }
    }

    static {
        String str;
        HealthCheck aVar = new HealthCheck();
        f26429a = aVar;
        f26435g = "";
        UserInfo a = aVar.m9854a();
        if (a == null || (str = a.getId()) == null) {
            str = "";
        }
        f26435g = str;
    }

    private HealthCheck() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HealthCheck.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, m3936d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 13})
    @DebugMetadata(m3928c = "com.niming.weipaglobal.utils.HealthCheck$checkCDNCache$1", m3927f = "HealthCheck.kt", m3926i = {0}, m3925l = {53}, m3924m = "invokeSuspend", m3923n = {"job"}, m3922s = {"L$0"})
    /* renamed from: com.niming.a.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C4713a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List $tsList;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f26437p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4713a(List list, Continuation continuation) {
            super(2, continuation);
            this.$tsList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C4713a aVar = new C4713a(this.$tsList, completion);
            aVar.f26437p$ = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C4713a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Job a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    if (!(obj instanceof Result.Failure)) {
                        CoroutineScope apVar = this.f26437p$;
                        List list = this.$tsList;
                        if (list == null || list.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        HealthCheck aVar = HealthCheck.f26429a;
                        HealthCheck.f26430b.clear();
                        a = C6329i.m2467a(apVar, null, null, new C4714a(null), 3, null);
                        this.L$0 = a;
                        this.label = 1;
                        if (a.mo2997b(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw ((Result.Failure) obj).exception;
                    }
                    break;
                case 1:
                    Job cdVar = (Job) this.L$0;
                    if (obj instanceof Result.Failure) {
                        throw ((Result.Failure) obj).exception;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HealthCheck aVar2 = HealthCheck.f26429a;
            if (HealthCheck.f26430b.size() > 0) {
                HealthCheck aVar3 = HealthCheck.f26429a;
                HealthCheck aVar4 = HealthCheck.f26429a;
                aVar3.m9849a(HealthCheck.f26430b);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HealthCheck.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, m3936d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 13})
        @DebugMetadata(m3928c = "com.niming.weipaglobal.utils.HealthCheck$checkCDNCache$1$job$1", m3927f = "HealthCheck.kt", m3926i = {}, m3925l = {}, m3924m = "invokeSuspend", m3923n = {}, m3922s = {})
        /* renamed from: com.niming.a.b.a$a$a */
        /* loaded from: classes2.dex */
        public static final class C4714a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            /* renamed from: p$ */
            private CoroutineScope f26438p$;

            C4714a(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                C4714a aVar = new C4714a(completion);
                aVar.f26438p$ = (CoroutineScope) obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
                return ((C4714a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else if (!(obj instanceof Result.Failure)) {
                    CoroutineScope apVar = this.f26438p$;
                    for (CdnModel aVar : C4713a.this.$tsList) {
                        C6329i.m2464b(apVar, null, null, new C47151(aVar, null), 3, null);
                    }
                    return Unit.INSTANCE;
                } else {
                    throw ((Result.Failure) obj).exception;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: HealthCheck.kt */
            @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, m3936d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 13})
            @DebugMetadata(m3928c = "com.niming.weipaglobal.utils.HealthCheck$checkCDNCache$1$job$1$1", m3927f = "HealthCheck.kt", m3926i = {}, m3925l = {49, 50}, m3924m = "invokeSuspend", m3923n = {}, m3922s = {})
            /* renamed from: com.niming.a.b.a$a$a$1 */
            /* loaded from: classes2.dex */
            public static final class C47151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ CdnModel $ts;
                int label;

                /* renamed from: p$ */
                private CoroutineScope f26439p$;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C47151(CdnModel aVar, Continuation continuation) {
                    super(2, continuation);
                    this.$ts = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
                    Intrinsics.checkParameterIsNotNull(completion, "completion");
                    C47151 r0 = new C47151(this.$ts, completion);
                    r0.f26439p$ = (CoroutineScope) obj;
                    return r0;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
                    return ((C47151) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x004f A[RETURN] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                    /*
                        r3 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r3.label
                        switch(r1) {
                            case 0: goto L_0x0025;
                            case 1: goto L_0x001b;
                            case 2: goto L_0x0011;
                            default: goto L_0x0009;
                        }
                    L_0x0009:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r0)
                        throw r4
                    L_0x0011:
                        boolean r0 = r4 instanceof kotlin.Result.Failure
                        if (r0 != 0) goto L_0x0016
                        goto L_0x0050
                    L_0x0016:
                        kotlin.Result$Failure r4 = (kotlin.Result.Failure) r4
                        java.lang.Throwable r4 = r4.exception
                        throw r4
                    L_0x001b:
                        boolean r1 = r4 instanceof kotlin.Result.Failure
                        if (r1 != 0) goto L_0x0020
                        goto L_0x0042
                    L_0x0020:
                        kotlin.Result$Failure r4 = (kotlin.Result.Failure) r4
                        java.lang.Throwable r4 = r4.exception
                        throw r4
                    L_0x0025:
                        boolean r1 = r4 instanceof kotlin.Result.Failure
                        if (r1 != 0) goto L_0x0053
                        kotlinx.coroutines.ap r4 = r3.f26439p$
                        com.niming.a.b.a r4 = com.niming.weipaglobal.utils.HealthCheck.f26429a
                        java.util.Random r4 = com.niming.weipaglobal.utils.HealthCheck.m9847b(r4)
                        r1 = 100
                        int r4 = r4.nextInt(r1)
                        long r1 = (long) r4
                        r4 = 1
                        r3.label = r4
                        java.lang.Object r4 = kotlinx.coroutines.C5962az.m3812a(r1, r3)
                        if (r4 != r0) goto L_0x0042
                        return r0
                    L_0x0042:
                        com.niming.a.b.a r4 = com.niming.weipaglobal.utils.HealthCheck.f26429a
                        com.niming.a.a.a r1 = r3.$ts
                        r2 = 2
                        r3.label = r2
                        java.lang.Object r4 = r4.m9853a(r1, r3)
                        if (r4 != r0) goto L_0x0050
                        return r0
                    L_0x0050:
                        kotlin.Unit r4 = kotlin.Unit.INSTANCE
                        return r4
                    L_0x0053:
                        kotlin.Result$Failure r4 = (kotlin.Result.Failure) r4
                        java.lang.Throwable r4 = r4.exception
                        throw r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.niming.weipaglobal.utils.HealthCheck.C4713a.C4714a.C47151.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public final Deferred<Unit> m9848a(@Nullable List<CdnModel> list) {
        Deferred<Unit> b;
        b = C6329i.m2464b(GlobalScope.f31979a, Dispatchers.m3746h(), null, new C4713a(list, null), 2, null);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9849a(HashSet<CdnModel> hashSet) {
        try {
            CommonExt.m6457a("--reportMissCDN result MISS CDN size:" + f26430b.size() + "- thread: " + Thread.currentThread());
            String b = f26433e.m13824b(hashSet);
            HttpHelper.m9008a().m8993a(MD5Util.m30213a(f26435g + new Date().getTime() + f26436h), b);
        } catch (Throwable th) {
            CommonExt.m6457a("--appear error-2: " + th.getMessage());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:2|(2:4|(6:6|8|37|9|33|34))|7|8|37|9|33|34) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) r2, (java.lang.CharSequence) "MISS", false, 2, (java.lang.Object) null) != false) goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
        com.niming.weipa.utils.CommonExt.m6457a("--appear throw: " + r9.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object m9853a(@org.jetbrains.annotations.NotNull com.niming.weipaglobal.model.CdnModel r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.niming.weipaglobal.utils.HealthCheck.C4716b
            if (r0 == 0) goto L_0x0014
            r0 = r10
            com.niming.a.b.a$b r0 = (com.niming.weipaglobal.utils.HealthCheck.C4716b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0014
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L_0x0019
        L_0x0014:
            com.niming.a.b.a$b r0 = new com.niming.a.b.a$b
            r0.<init>(r10)
        L_0x0019:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            switch(r2) {
                case 0: goto L_0x004f;
                case 1: goto L_0x002d;
                default: goto L_0x0025;
            }
        L_0x0025:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x002d:
            java.lang.Object r9 = r0.L$4
            kotlinx.coroutines.sync.c r9 = (kotlinx.coroutines.sync.Mutex) r9
            java.lang.Object r1 = r0.L$3
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r0.L$2
            okhttp3.ad r1 = (okhttp3.C6415ad) r1
            java.lang.Object r1 = r0.L$1
            com.niming.a.a.a r1 = (com.niming.weipaglobal.model.CdnModel) r1
            java.lang.Object r0 = r0.L$0
            com.niming.a.b.a r0 = (com.niming.weipaglobal.utils.HealthCheck) r0
            boolean r0 = r10 instanceof kotlin.Result.Failure     // Catch: Throwable -> 0x004d
            if (r0 != 0) goto L_0x0048
            r4 = r9
            r9 = r1
            goto L_0x009c
        L_0x0048:
            kotlin.Result$Failure r10 = (kotlin.Result.Failure) r10     // Catch: Throwable -> 0x004d
            java.lang.Throwable r9 = r10.exception     // Catch: Throwable -> 0x004d
            throw r9     // Catch: Throwable -> 0x004d
        L_0x004d:
            r9 = move-exception
            goto L_0x00ae
        L_0x004f:
            boolean r2 = r10 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L_0x00c9
            java.lang.String r10 = r9.m9857b()     // Catch: Throwable -> 0x004d
            com.lzy.okgo.request.HeadRequest r10 = com.lzy.okgo.OkGo.m10359d(r10)     // Catch: Throwable -> 0x004d
            okhttp3.ad r10 = r10.execute()     // Catch: Throwable -> 0x004d
            okhttp3.u r2 = r10.m1847g()     // Catch: Throwable -> 0x004d
            java.lang.String r4 = "X-Cache"
            java.lang.String r2 = r2.m1063a(r4)     // Catch: Throwable -> 0x004d
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: Throwable -> 0x004d
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: Throwable -> 0x004d
            if (r4 != 0) goto L_0x0086
            if (r2 != 0) goto L_0x0077
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: Throwable -> 0x004d
        L_0x0077:
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: Throwable -> 0x004d
            java.lang.String r5 = "MISS"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: Throwable -> 0x004d
            r6 = 0
            r7 = 2
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r6, r7, r3)     // Catch: Throwable -> 0x004d
            if (r4 == 0) goto L_0x00c6
        L_0x0086:
            kotlinx.coroutines.sync.c r4 = com.niming.weipaglobal.utils.HealthCheck.f26431c     // Catch: Throwable -> 0x004d
            r0.L$0 = r8     // Catch: Throwable -> 0x004d
            r0.L$1 = r9     // Catch: Throwable -> 0x004d
            r0.L$2 = r10     // Catch: Throwable -> 0x004d
            r0.L$3 = r2     // Catch: Throwable -> 0x004d
            r0.L$4 = r4     // Catch: Throwable -> 0x004d
            r10 = 1
            r0.label = r10     // Catch: Throwable -> 0x004d
            java.lang.Object r10 = r4.mo2044a(r3, r0)     // Catch: Throwable -> 0x004d
            if (r10 != r1) goto L_0x009c
            return r1
        L_0x009c:
            java.util.HashSet<com.niming.a.a.a> r10 = com.niming.weipaglobal.utils.HealthCheck.f26430b     // Catch: all -> 0x00a9
            boolean r9 = r10.add(r9)     // Catch: all -> 0x00a9
            kotlin.coroutines.jvm.internal.boxing.boxBoolean(r9)     // Catch: all -> 0x00a9
            r4.mo2038c(r3)     // Catch: Throwable -> 0x004d
            goto L_0x00c6
        L_0x00a9:
            r9 = move-exception
            r4.mo2038c(r3)     // Catch: Throwable -> 0x004d
            throw r9     // Catch: Throwable -> 0x004d
        L_0x00ae:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "--appear throw: "
            r10.append(r0)
            java.lang.String r9 = r9.getMessage()
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.niming.weipa.utils.CommonExt.m6457a(r9)
        L_0x00c6:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x00c9:
            kotlin.Result$Failure r10 = (kotlin.Result.Failure) r10
            java.lang.Throwable r9 = r10.exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipaglobal.utils.HealthCheck.m9853a(com.niming.a.a.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    /* renamed from: a */
    public final UserInfo m9854a() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }
}
