package androidx.appcompat.view.menu;

import android.graphics.drawable.Drawable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.n */
/* loaded from: classes.dex */
public interface MenuView {

    /* compiled from: MenuView.java */
    /* renamed from: androidx.appcompat.view.menu.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC0160a {
        /* renamed from: a */
        void mo14768a(MenuItemImpl iVar, int i);

        /* renamed from: a */
        void mo14767a(boolean z, char c);

        /* renamed from: a */
        boolean mo14769a();

        /* renamed from: c */
        boolean mo14765c();

        MenuItemImpl getItemData();

        void setCheckable(boolean z);

        void setChecked(boolean z);

        void setEnabled(boolean z);

        void setIcon(Drawable drawable);

        void setTitle(CharSequence charSequence);
    }

    /* renamed from: a */
    void mo14761a(MenuBuilder fVar);

    int getWindowAnimations();
}
