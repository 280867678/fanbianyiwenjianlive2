package tencent.p457o;

import android.content.Context;
import android.os.Parcelable;

/* renamed from: tencent.o.m */
/* loaded from: classes.dex */
public interface MenuPresenter {

    /* compiled from: MenuPresenter.java */
    /* renamed from: tencent.o.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC3581a {
        /* renamed from: a */
        void mo5216a(MenuBuilder gVar, boolean z);

        /* renamed from: b */
        boolean mo5215b(MenuBuilder gVar);
    }

    /* renamed from: a */
    void mo5232a(MenuBuilder gVar, boolean z);

    /* renamed from: b */
    void mo5231b(Context context, MenuBuilder gVar);

    /* renamed from: c */
    void mo5230c(Parcelable parcelable);

    /* renamed from: d */
    boolean mo5229d(SubMenuBuilder rVar);

    /* renamed from: f */
    void mo5227f(boolean z);

    /* renamed from: g */
    boolean mo5226g();

    int getId();

    /* renamed from: h */
    Parcelable mo5225h();

    /* renamed from: i */
    boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar);

    /* renamed from: j */
    boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar);

    /* renamed from: k */
    void mo6623k(AbstractC3581a aVar);
}
