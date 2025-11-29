package tencent.p488p;

import android.view.Menu;
import android.view.Window;
import tencent.p457o.MenuPresenter;

/* renamed from: tencent.p.r */
/* loaded from: classes.dex */
public interface DecorContentParent {
    /* renamed from: a */
    void mo5116a(Menu menu, MenuPresenter.AbstractC3581a aVar);

    /* renamed from: b */
    boolean mo5115b();

    /* renamed from: d */
    void mo5114d();

    /* renamed from: e */
    boolean mo5113e();

    /* renamed from: f */
    boolean mo5112f();

    /* renamed from: g */
    boolean mo5111g();

    /* renamed from: h */
    boolean mo5110h();

    /* renamed from: k */
    void mo5109k(int i);

    /* renamed from: l */
    void mo5108l();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
