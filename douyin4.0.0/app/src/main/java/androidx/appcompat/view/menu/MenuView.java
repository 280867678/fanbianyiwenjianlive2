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
    public interface AbstractC0164a {
        /* renamed from: a */
        void mo17353a(MenuItemImpl iVar, int i);

        /* renamed from: a */
        void mo17352a(boolean z, char c);

        /* renamed from: a */
        boolean mo17354a();

        /* renamed from: c */
        boolean mo17350c();

        MenuItemImpl getItemData();

        void setCheckable(boolean z);

        void setChecked(boolean z);

        void setEnabled(boolean z);

        void setIcon(Drawable drawable);

        void setTitle(CharSequence charSequence);
    }

    /* renamed from: a */
    void mo17346a(MenuBuilder fVar);

    int getWindowAnimations();
}
