package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.m */
/* loaded from: classes.dex */
public interface MenuPresenter {

    /* compiled from: MenuPresenter.java */
    /* renamed from: androidx.appcompat.view.menu.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC0163a {
        /* renamed from: a */
        void mo43031a(@NonNull MenuBuilder fVar, boolean z);

        /* renamed from: a */
        boolean mo43032a(@NonNull MenuBuilder fVar);
    }

    /* renamed from: a */
    MenuView mo17272a(ViewGroup viewGroup);

    /* renamed from: a */
    void mo17277a(Context context, MenuBuilder fVar);

    /* renamed from: a */
    void mo17274a(Parcelable parcelable);

    /* renamed from: a */
    void mo17270a(MenuBuilder fVar, boolean z);

    /* renamed from: a */
    void mo17268a(AbstractC0163a aVar);

    /* renamed from: a */
    void mo17265a(boolean z);

    /* renamed from: a */
    boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar);

    /* renamed from: a */
    boolean mo17267a(SubMenuBuilder rVar);

    /* renamed from: b */
    boolean mo17264b();

    /* renamed from: b */
    boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar);

    /* renamed from: c */
    int mo17258c();

    /* renamed from: f */
    Parcelable mo17252f();
}
