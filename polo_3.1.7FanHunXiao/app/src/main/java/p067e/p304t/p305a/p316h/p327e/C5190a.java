package p067e.p304t.p305a.p316h.p327e;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.p483a0.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.e.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5190a implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C5190a f18109b = new C5190a();

    private /* synthetic */ C5190a() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        ObservableSource a;
        a = Observable.m503a(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return a;
    }
}
