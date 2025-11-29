package kotlin.text;

import java.util.Collection;
import java.util.List;
import kotlin.Tuples;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class StringsKt__StringsKt$rangesDelimitedBy$4 extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

    /* renamed from: b */
    public final /* synthetic */ List f40953b;

    /* renamed from: c */
    public final /* synthetic */ boolean f40954c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$rangesDelimitedBy$4(List list, boolean z) {
        super(2);
        this.f40953b = list;
        this.f40954c = z;
    }

    @Nullable
    /* renamed from: a */
    public final Tuples<Integer, Integer> m3666a(@NotNull CharSequence receiver, int i) {
        Tuples b;
        Intrinsics.m3923c(receiver, "$receiver");
        b = StringsKt__StringsKt.m3676b(receiver, (Collection<String>) this.f40953b, i, this.f40954c, false);
        if (b != null) {
            return TuplesKt.m4405a(b.m4420d(), Integer.valueOf(((String) b.m4419e()).length()));
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo3665b(CharSequence charSequence, Integer num) {
        return m3666a(charSequence, num.intValue());
    }
}
