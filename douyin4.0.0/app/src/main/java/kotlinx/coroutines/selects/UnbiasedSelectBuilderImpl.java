package kotlinx.coroutines.selects;

import com.niming.weipa.model.WalletInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.selects.SelectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SelectUnbiased.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0001J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0001J6\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ3\u0010\u001c\u001a\u00020\t*\u00020\u001d2\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u001eJE\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0 2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\"JY\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010#\"\u0004\b\u0002\u0010\u001f*\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H\u001f0$2\u0006\u0010%\u001a\u0002H#2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010&R-\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, m3940d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl;", "R", "Lkotlinx/coroutines/selects/SelectBuilder;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "clauses", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "", "Lkotlin/collections/ArrayList;", "getClauses", "()Ljava/util/ArrayList;", "instance", "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "getInstance", "()Lkotlinx/coroutines/selects/SelectBuilderImpl;", "handleBuilderException", "e", "", "initSelectResult", "", "onTimeout", "timeMillis", "", "block", "Lkotlin/Function1;", "(JLkotlin/jvm/functions/Function1;)V", "invoke", "Lkotlinx/coroutines/selects/SelectClause0;", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", WalletInfo.SALES_TYPE_SHARE, "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
@PublishedApi
/* renamed from: kotlinx.coroutines.selects.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class UnbiasedSelectBuilderImpl<R> implements SelectBuilder<R> {
    @NotNull

    /* renamed from: a */
    private final SelectBuilderImpl<R> f36230a;
    @NotNull

    /* renamed from: b */
    private final ArrayList<Functions<Unit>> f36231b = new ArrayList<>();

    /* compiled from: SelectUnbiased.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0000H\n¢\u0006\u0002\b\u0003"}, m3940d2 = {"<anonymous>", "", "R", "invoke"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.i$a */
    /* loaded from: classes2.dex */
    static final class C7433a extends Lambda implements Functions<Unit> {
        final /* synthetic */ Function1 $block;
        final /* synthetic */ SelectClause0 $this_invoke;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7433a(SelectClause0 cVar, Function1 function1) {
            super(0);
            this.$this_invoke = cVar;
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Functions
        public /* synthetic */ Unit invoke() {
            m2055a();
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m2055a() {
            this.$this_invoke.mo2081a(UnbiasedSelectBuilderImpl.this.m2064a(), this.$block);
        }
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003 \u0000H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "Q", "R", "invoke"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.i$b */
    /* loaded from: classes2.dex */
    static final class C7434b extends Lambda implements Functions<Unit> {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ SelectClause1 $this_invoke;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7434b(SelectClause1 dVar, Function2 function2) {
            super(0);
            this.$this_invoke = dVar;
            this.$block = function2;
        }

        @Override // kotlin.jvm.functions.Functions
        public /* synthetic */ Unit invoke() {
            m2054a();
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m2054a() {
            this.$this_invoke.mo1953a(UnbiasedSelectBuilderImpl.this.m2064a(), this.$block);
        }
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0006\b\u0002\u0010\u0004 \u0000H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", WalletInfo.SALES_TYPE_SHARE, "Q", "R", "invoke"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.i$c */
    /* loaded from: classes2.dex */
    static final class C7435c extends Lambda implements Functions<Unit> {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Object $param;
        final /* synthetic */ SelectClause2 $this_invoke;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7435c(SelectClause2 eVar, Object obj, Function2 function2) {
            super(0);
            this.$this_invoke = eVar;
            this.$param = obj;
            this.$block = function2;
        }

        @Override // kotlin.jvm.functions.Functions
        public /* synthetic */ Unit invoke() {
            m2053a();
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m2053a() {
            this.$this_invoke.mo2042a(UnbiasedSelectBuilderImpl.this.m2064a(), this.$param, this.$block);
        }
    }

    /* compiled from: SelectUnbiased.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002 \u0000H\n¢\u0006\u0002\b\u0003"}, m3940d2 = {"<anonymous>", "", "R", "invoke"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.selects.i$d */
    /* loaded from: classes2.dex */
    static final class C7436d extends Lambda implements Functions<Unit> {
        final /* synthetic */ Function1 $block;
        final /* synthetic */ long $timeMillis;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7436d(long j, Function1 function1) {
            super(0);
            this.$timeMillis = j;
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Functions
        public /* synthetic */ Unit invoke() {
            m2052a();
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m2052a() {
            UnbiasedSelectBuilderImpl.this.m2064a().mo2063a(this.$timeMillis, this.$block);
        }
    }

    public UnbiasedSelectBuilderImpl(@NotNull Continuation<? super R> uCont) {
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.f36230a = new SelectBuilderImpl<>(uCont);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2058a(@NotNull SelectClause2<? super P, ? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        SelectBuilder.C7428a.m2092a(this, invoke, block);
    }

    @NotNull
    /* renamed from: a */
    public final SelectBuilderImpl<R> m2064a() {
        return this.f36230a;
    }

    @NotNull
    /* renamed from: b */
    public final ArrayList<Functions<Unit>> m2057b() {
        return this.f36231b;
    }

    @PublishedApi
    /* renamed from: a */
    public final void m2062a(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        this.f36230a.m2088b(e);
    }

    @PublishedApi
    @Nullable
    /* renamed from: c */
    public final Object m2056c() {
        if (!this.f36230a.mo2075f()) {
            try {
                Collections.shuffle(this.f36231b);
                Iterator<T> it = this.f36231b.iterator();
                while (it.hasNext()) {
                    ((Functions) it.next()).invoke();
                }
            } catch (Throwable th) {
                this.f36230a.m2088b(th);
            }
        }
        return this.f36230a.m2089b();
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2061a(@NotNull SelectClause0 invoke, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.f36231b.add(new C7433a(invoke, block));
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <Q> void mo2060a(@NotNull SelectClause1<? extends Q> invoke, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.f36231b.add(new C7434b(invoke, block));
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public <P, Q> void mo2059a(@NotNull SelectClause2<? super P, ? extends Q> invoke, P p, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.f36231b.add(new C7435c(invoke, p, block));
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    /* renamed from: a */
    public void mo2063a(long j, @NotNull Function1<? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.f36231b.add(new C7436d(j, block));
    }
}
