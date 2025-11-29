package android.support.design.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.view.menu.MenuPresenter;
import android.support.p022v7.view.menu.MenuView;
import android.support.p022v7.view.menu.SubMenuBuilder;
import android.view.ViewGroup;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class BottomNavigationPresenter implements MenuPresenter {

    /* renamed from: a */
    private MenuBuilder f997a;

    /* renamed from: b */
    private BottomNavigationMenuView f998b;

    /* renamed from: c */
    private boolean f999c = false;

    /* renamed from: d */
    private int f1000d;

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
    }

    /* renamed from: a */
    public void m71673a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f998b = bottomNavigationMenuView;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f998b.initialize(this.f997a);
        this.f997a = menuBuilder;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup) {
        return this.f998b;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        if (!this.f999c) {
            if (z) {
                this.f998b.m71679a();
            } else {
                this.f998b.m71676b();
            }
        }
    }

    /* renamed from: a */
    public void m71674a(int i) {
        this.f1000d = i;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public int getId() {
        return this.f1000d;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f1001a = this.f998b.getSelectedItemId();
        return savedState;
    }

    @Override // android.support.p022v7.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f998b.m71678a(((SavedState) parcelable).f1001a);
        }
    }

    /* renamed from: a */
    public void m71672a(boolean z) {
        this.f999c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.design.internal.BottomNavigationPresenter.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f1001a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f1001a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@AbstractC0208af Parcel parcel, int i) {
            parcel.writeInt(this.f1001a);
        }
    }
}
