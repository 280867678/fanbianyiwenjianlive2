package tencent.p457o;

import android.content.Context;
import android.view.LayoutInflater;
import tencent.p457o.MenuPresenter;

/* renamed from: tencent.o.b */
/* loaded from: classes.dex */
public abstract class BaseMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    public Context f15068a;

    /* renamed from: b */
    public Context f15069b;

    /* renamed from: c */
    public MenuBuilder f15070c;

    /* renamed from: d */
    public LayoutInflater f15071d;

    /* renamed from: e */
    public MenuPresenter.AbstractC3581a f15072e;

    /* renamed from: f */
    public int f15073f;

    /* renamed from: g */
    public int f15074g;

    /* renamed from: h */
    public MenuView f15075h;

    /* renamed from: i */
    public int f15076i;

    public BaseMenuPresenter(Context context, int i, int i2) {
        this.f15068a = context;
        this.f15071d = LayoutInflater.from(context);
        this.f15073f = i;
        this.f15074g = i2;
    }

    @Override // tencent.p457o.MenuPresenter
    public int getId() {
        return this.f15076i;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: i */
    public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: j */
    public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: k */
    public void mo6623k(MenuPresenter.AbstractC3581a aVar) {
        this.f15072e = aVar;
    }
}
