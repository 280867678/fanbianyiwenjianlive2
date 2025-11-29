package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.m */
/* loaded from: classes.dex */
public interface MenuPresenter {

    /* compiled from: MenuPresenter.java */
    /* renamed from: androidx.appcompat.view.menu.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC0159a {
        /* renamed from: a */
        void mo38108a(MenuBuilder fVar, boolean z);

        /* renamed from: a */
        boolean mo38109a(MenuBuilder fVar);
    }

    /* renamed from: a */
    MenuView mo14687a(ViewGroup viewGroup);

    /* renamed from: a */
    void mo14692a(Context context, MenuBuilder fVar);

    /* renamed from: a */
    void mo14689a(Parcelable parcelable);

    /* renamed from: a */
    void mo14685a(MenuBuilder fVar, boolean z);

    /* renamed from: a */
    void mo14683a(AbstractC0159a aVar);

    /* renamed from: a */
    void mo14680a(boolean z);

    /* renamed from: a */
    boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar);

    /* renamed from: a */
    boolean mo14682a(SubMenuBuilder rVar);

    /* renamed from: b */
    boolean mo14679b();

    /* renamed from: b */
    boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar);

    /* renamed from: c */
    int mo14673c();

    /* renamed from: f */
    Parcelable mo14667f();
}
