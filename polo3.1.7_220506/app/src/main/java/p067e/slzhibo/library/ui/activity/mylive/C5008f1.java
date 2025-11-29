package p067e.slzhibo.library.ui.activity.mylive;

import android.text.TextUtils;
import io1.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.a.c.f1 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5008f1 implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C5008f1 f17886b = new C5008f1();

    private /* synthetic */ C5008f1() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        Boolean valueOf;
        CharSequence charSequence = (CharSequence) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        return valueOf;
    }
}
