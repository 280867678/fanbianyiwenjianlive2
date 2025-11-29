package kotlin.coroutines.experimental;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19177b;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.coroutines.experimental.p497a.C19348a;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2/\b\u0001\u0010\u000b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aM\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\n0\u0014\"\u0004\b\u0000\u0010\n2/\b\u0001\u0010\u000b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0015\"\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0004\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0007\u001a\u00060\u0001j\u0002`\u0002X\u0082T¢\u0006\u0002\n\u0000*\f\b\u0002\u0010\u0016\"\u00020\u00012\u00020\u0001\u0082\u0002\u0004\n\u0002\b\t¨\u0006\u0017"}, m10020e = {"State_Done", "", "Lkotlin/coroutines/experimental/State;", "State_Failed", "State_ManyNotReady", "State_ManyReady", "State_NotReady", "State_Ready", "buildIterator", "", C0460a.f1912er, "builderAction", "Lkotlin/Function2;", "Lkotlin/coroutines/experimental/SequenceBuilder;", "Lkotlin/coroutines/experimental/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "buildSequence", "Lkotlin/sequences/Sequence;", "(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;", "State", "kotlin-stdlib-coroutines"}, m10019f = "kotlin/coroutines/experimental/SequenceBuilderKt", m10017h = 1)
/* renamed from: kotlin.coroutines.experimental.m */
/* loaded from: classes.dex */
class C19386m {

    /* renamed from: a */
    private static final int f59946a = 0;

    /* renamed from: b */
    private static final int f59947b = 1;

    /* renamed from: c */
    private static final int f59948c = 2;

    /* renamed from: d */
    private static final int f59949d = 3;

    /* renamed from: e */
    private static final int f59950e = 4;

    /* renamed from: f */
    private static final int f59951f = 5;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.coroutines.experimental.m$a */
    /* loaded from: classes.dex */
    public static final class C19387a implements AbstractC19710m<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19529m f59952a;

        public C19387a(AbstractC19529m mVar) {
            this.f59952a = mVar;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<T> mo9448a() {
            return C19385l.m11394b(this.f59952a);
        }
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m11395a(@AbstractC19177b @AbstractC21186d AbstractC19529m<? super AbstractC19382j<? super T>, ? super AbstractC19367c<? super C19193bi>, ? extends Object> builderAction) {
        C19563ae.m10736f(builderAction, "builderAction");
        return new C19387a(builderAction);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Iterator<T> m11394b(@AbstractC19177b @AbstractC21186d AbstractC19529m<? super AbstractC19382j<? super T>, ? super AbstractC19367c<? super C19193bi>, ? extends Object> builderAction) {
        C19563ae.m10736f(builderAction, "builderAction");
        C19384k kVar = new C19384k();
        kVar.m11398a(C19348a.m11472a(builderAction, kVar, kVar));
        return kVar;
    }
}
