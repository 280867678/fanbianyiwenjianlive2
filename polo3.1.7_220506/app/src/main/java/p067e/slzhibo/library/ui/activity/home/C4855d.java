package p067e.slzhibo.library.ui.activity.home;

import android.text.TextUtils;
import io1.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.a.a.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4855d implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C4855d f17668b = new C4855d();

    private /* synthetic */ C4855d() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        Boolean valueOf;
        CharSequence charSequence = (CharSequence) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        return valueOf;
    }
}
