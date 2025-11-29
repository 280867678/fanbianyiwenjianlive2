package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public interface MenuPresenter {

    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z);

        /* renamed from: a */
        boolean mo42120a(@NonNull MenuBuilder menuBuilder);
    }

    /* renamed from: a */
    Parcelable mo20439a();

    /* renamed from: a */
    void mo20437a(Context context, MenuBuilder menuBuilder);

    /* renamed from: a */
    void mo20436a(Parcelable parcelable);

    /* renamed from: a */
    void mo20434a(MenuBuilder menuBuilder, boolean z);

    /* renamed from: a */
    void mo42210a(Callback callback);

    /* renamed from: a */
    void mo20431a(boolean z);

    /* renamed from: a */
    boolean mo20435a(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl);

    /* renamed from: a */
    boolean mo20433a(SubMenuBuilder subMenuBuilder);

    /* renamed from: b */
    boolean mo20430b();

    /* renamed from: b */
    boolean mo20429b(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl);

    int getId();
}
