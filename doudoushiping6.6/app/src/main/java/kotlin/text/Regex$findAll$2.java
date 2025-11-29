package kotlin.text;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19570al;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.reflect.AbstractC19661e;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\b\u0003"}, m10020e = {"<anonymous>", "Lkotlin/text/MatchResult;", "p1", "invoke"})
/* loaded from: classes.dex */
public final /* synthetic */ class Regex$findAll$2 extends FunctionReference implements AbstractC19518b<AbstractC19761k, AbstractC19761k> {
    public static final Regex$findAll$2 INSTANCE = new Regex$findAll$2();

    Regex$findAll$2() {
        super(1);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.AbstractC19656b
    public final String getName() {
        return "next";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final AbstractC19661e getOwner() {
        return C19570al.m10689b(AbstractC19761k.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "next()Lkotlin/text/MatchResult;";
    }

    @AbstractC21187e
    public final AbstractC19761k invoke(@AbstractC21186d AbstractC19761k p1) {
        C19563ae.m10736f(p1, "p1");
        return p1.mo9914f();
    }
}
