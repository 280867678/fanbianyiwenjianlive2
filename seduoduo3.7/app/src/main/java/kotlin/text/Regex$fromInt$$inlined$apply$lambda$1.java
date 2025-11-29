package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class Regex$fromInt$$inlined$apply$lambda$1 extends Lambda implements Function1<T, Boolean> {

    /* renamed from: b */
    public final /* synthetic */ int f40930b;

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Boolean mo238a(Object obj) {
        return Boolean.valueOf(m3722a((Enum) obj));
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)Z */
    /* renamed from: a */
    public final boolean m3722a(Enum r3) {
        FlagEnum flagEnum = (FlagEnum) r3;
        return (this.f40930b & flagEnum.mo3716c()) == flagEnum.getValue();
    }
}
