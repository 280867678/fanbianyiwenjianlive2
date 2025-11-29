package kotlin.sequences;

import android.support.p014f.C0460a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.Iterator;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19177b;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.DeprecationLevel;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000R\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aN\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2/\b\t\u0010\u000b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aN\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\n0\u0014\"\u0004\b\u0000\u0010\n2/\b\t\u0010\u000b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001aM\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2/\b\u0001\u0010\u0017\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aM\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\n0\u0014\"\u0004\b\u0000\u0010\n2/\b\u0001\u0010\u0017\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0015\"\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0004\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0007\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000*V\b\u0007\u0010\u0019\u001a\u0004\b\u0000\u0010\n\"\b\u0012\u0004\u0012\u0002H\n0\r2\b\u0012\u0004\u0012\u0002H\n0\rB6\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u001c\b\u001d\u0012\u0018\b\u000bB\u0014\b\u001e\u0012\u0006\b\u001f\u0012\u0002\b\f\u0012\b\b \u0012\u0004\b\b(!\u0012\n\b\"\u0012\u0006\b\n0#8$*\f\b\u0002\u0010%\"\u00020\u00012\u00020\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, m10020e = {"State_Done", "", "Lkotlin/sequences/State;", "State_Failed", "State_ManyNotReady", "State_ManyReady", "State_NotReady", "State_Ready", "buildIterator", "", C0460a.f1912er, "builderAction", "Lkotlin/Function2;", "Lkotlin/sequences/SequenceScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "buildSequence", "Lkotlin/sequences/Sequence;", "(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;", "iterator", "block", "sequence", "SequenceBuilder", "Lkotlin/Deprecated;", C17720u.f56325aw, "Use SequenceScope class instead.", "replaceWith", "Lkotlin/ReplaceWith;", "imports", "expression", "SequenceScope<T>", "level", "Lkotlin/DeprecationLevel;", "ERROR", "State", "kotlin-stdlib"}, m10019f = "kotlin/sequences/SequencesKt", m10017h = 1)
/* renamed from: kotlin.sequences.q */
/* loaded from: classes3.dex */
public class C19714q {

    /* renamed from: a */
    private static final int f60278a = 0;

    /* renamed from: b */
    private static final int f60279b = 1;

    /* renamed from: c */
    private static final int f60280c = 2;

    /* renamed from: d */
    private static final int f60281d = 3;

    /* renamed from: e */
    private static final int f60282e = 4;

    /* renamed from: f */
    private static final int f60283f = 5;

    @AbstractC19199c(m14071a = "Use SequenceScope class instead.", m14070b = @AbstractC19146af(m14500a = "SequenceScope<T>", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    /* renamed from: a */
    public static /* synthetic */ void m10219a() {
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.q$a */
    /* loaded from: classes.dex */
    public static final class C19715a implements AbstractC19710m<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19529m f60284a;

        public C19715a(AbstractC19529m mVar) {
            this.f60284a = mVar;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<T> mo9448a() {
            return C19713p.m10217b(this.f60284a);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.q$b */
    /* loaded from: classes.dex */
    public static final class C19716b implements AbstractC19710m<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19529m f60285a;

        public C19716b(AbstractC19529m mVar) {
            this.f60285a = mVar;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<T> mo9448a() {
            return C19713p.m10217b(this.f60285a);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10218a(@AbstractC19177b @AbstractC21186d AbstractC19529m<? super AbstractC19712o<? super T>, ? super AbstractC19336b<? super C19193bi>, ? extends Object> block) {
        C19563ae.m10736f(block, "block");
        return new C19716b(block);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19199c(m14071a = "Use 'sequence { }' function instead.", m14070b = @AbstractC19146af(m14500a = "sequence(builderAction)", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: c */
    private static final <T> AbstractC19710m<T> m10216c(@AbstractC19177b AbstractC19529m<? super AbstractC19712o<? super T>, ? super AbstractC19336b<? super C19193bi>, ? extends Object> mVar) {
        return new C19715a(mVar);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Iterator<T> m10217b(@AbstractC19177b @AbstractC21186d AbstractC19529m<? super AbstractC19712o<? super T>, ? super AbstractC19336b<? super C19193bi>, ? extends Object> block) {
        C19563ae.m10736f(block, "block");
        C19711n nVar = new C19711n();
        nVar.m10226a(C19397a.m11388a(block, nVar, nVar));
        return nVar;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19199c(m14071a = "Use 'iterator { }' function instead.", m14070b = @AbstractC19146af(m14500a = "iterator(builderAction)", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: d */
    private static final <T> Iterator<T> m10215d(@AbstractC19177b AbstractC19529m<? super AbstractC19712o<? super T>, ? super AbstractC19336b<? super C19193bi>, ? extends Object> mVar) {
        return C19713p.m10217b(mVar);
    }
}
