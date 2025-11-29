package p067e.p304t.p305a.p316h.p327e;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.p483a0.Function;

/* compiled from: lambda */
/* renamed from: e.t.a.h.e.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5209c implements Function {

    /* renamed from: b */
    public static final /* synthetic */ C5209c f18127b = new C5209c();

    private /* synthetic */ C5209c() {
    }

    @Override // p481f.p482a.p483a0.Function
    public final Object apply(Object obj) {
        ObservableSource a;
        a = Observable.m503a(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return a;
    }
}
