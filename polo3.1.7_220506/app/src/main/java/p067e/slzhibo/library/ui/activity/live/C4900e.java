package p067e.slzhibo.library.ui.activity.live;

import android.text.TextUtils;
import io1.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.a.b.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4900e implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C4900e f17724b = new C4900e();

    private /* synthetic */ C4900e() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        Boolean valueOf;
        CharSequence charSequence = (CharSequence) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        return valueOf;
    }
}
