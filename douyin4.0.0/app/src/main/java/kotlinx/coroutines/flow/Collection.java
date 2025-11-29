package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010#\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0010\b\u0001\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0001H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u001a7\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m3940d2 = {"toCollection", "C", ExifInterface.f6164ex, "", "Lkotlinx/coroutines/flow/Flow;", FirebaseAnalytics.C4375b.f24961x, "(Lkotlinx/coroutines/flow/Flow;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toList", "", "", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toSet", "", "", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.k */
/* loaded from: classes2.dex */
public final /* synthetic */ class Collection {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Collection.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002\"\u0010\b\u0001\u0010\u0003*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00030\bH\u0086@"}, m3940d2 = {"toCollection", "", ExifInterface.f6164ex, "C", "", "Lkotlinx/coroutines/flow/Flow;", FirebaseAnalytics.C4375b.f24961x, "continuation", "Lkotlin/coroutines/Continuation;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", m3931f = "Collection.kt", m3930i = {0, 0, 0}, m3929l = {32}, m3928m = "toCollection", m3927n = {"$this$toCollection", FirebaseAnalytics.C4375b.f24961x, "$this$collect$iv"}, m3926s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.k$b */
    /* loaded from: classes2.dex */
    public static final class C7248b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C7248b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C7191g.m2869a((Flow) null, (java.util.Collection) null, this);
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2674a(@NotNull Flow<? extends T> eVar, @NotNull List<T> list, @NotNull Continuation<? super List<? extends T>> continuation) {
        return C7191g.m2869a((Flow) eVar, list, (Continuation<? super List<T>>) continuation);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m2673a(Flow eVar, List list, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        return C7191g.m2868a(eVar, list, continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2672a(@NotNull Flow<? extends T> eVar, @NotNull Set<T> set, @NotNull Continuation<? super Set<? extends T>> continuation) {
        return C7191g.m2869a((Flow) eVar, set, (Continuation<? super Set<T>>) continuation);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m2671a(Flow eVar, Set set, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            set = new LinkedHashSet();
        }
        return C7191g.m2866a(eVar, set, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T, C extends java.util.Collection<? super T>> java.lang.Object m2675a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.Flow<? extends T> r3, @org.jetbrains.annotations.NotNull C r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super C> r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.flow.Collection.C7248b
            if (r0 == 0) goto L_0x0014
            r0 = r5
            kotlinx.coroutines.flow.k$b r0 = (kotlinx.coroutines.flow.Collection.C7248b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0014
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L_0x0019
        L_0x0014:
            kotlinx.coroutines.flow.k$b r0 = new kotlinx.coroutines.flow.k$b
            r0.<init>(r5)
        L_0x0019:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            switch(r2) {
                case 0: goto L_0x003d;
                case 1: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L_0x002c:
            java.lang.Object r3 = r0.L$2
            kotlinx.coroutines.flow.e r3 = (kotlinx.coroutines.flow.Flow) r3
            java.lang.Object r3 = r0.L$1
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r3 = r0.L$0
            kotlinx.coroutines.flow.e r3 = (kotlinx.coroutines.flow.Flow) r3
            kotlin.ResultKt.throwOnFailure(r5)
            goto L_0x0057
        L_0x003d:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.k$a r5 = new kotlinx.coroutines.flow.k$a
            r5.<init>(r4)
            kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            r0.L$0 = r3
            r0.L$1 = r4
            r0.L$2 = r3
            r2 = 1
            r0.label = r2
            java.lang.Object r3 = r3.mo2481a(r5, r0)
            if (r3 != r1) goto L_0x0057
            return r1
        L_0x0057:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Collection.m2675a(kotlinx.coroutines.flow.e, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: Collect.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.k$a */
    /* loaded from: classes2.dex */
    public static final class C7247a implements FlowCollector<T> {

        /* renamed from: a */
        final /* synthetic */ java.util.Collection f35791a;

        public C7247a(java.util.Collection collection) {
            this.f35791a = collection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        @Nullable
        /* renamed from: a */
        public Object mo2482a(Object obj, @NotNull Continuation continuation) {
            this.f35791a.add(obj);
            return Unit.INSTANCE;
        }
    }
}
