package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationPresenter implements MenuPresenter {

    /* renamed from: a */
    private MenuBuilder f21915a;

    /* renamed from: b */
    private BottomNavigationMenuView f21916b;

    /* renamed from: c */
    private boolean f21917c = false;

    /* renamed from: d */
    private int f21918d;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    /* renamed from: a */
    public void m15299a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f21916b = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14692a(Context context, MenuBuilder fVar) {
        this.f21915a = fVar;
        this.f21916b.mo14761a(this.f21915a);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo14687a(ViewGroup viewGroup) {
        return this.f21916b;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        if (!this.f21917c) {
            if (z) {
                this.f21916b.m15304b();
            } else {
                this.f21916b.m15301c();
            }
        }
    }

    /* renamed from: a */
    public void m15300a(int i) {
        this.f21918d = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo14673c() {
        return this.f21918d;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        SavedState savedState = new SavedState();
        savedState.f21919a = this.f21916b.getSelectedItemId();
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f21916b.m15303b(((SavedState) parcelable).f21919a);
        }
    }

    /* renamed from: b */
    public void m15298b(boolean z) {
        this.f21917c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.bottomnavigation.BottomNavigationPresenter.SavedState.1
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
        int f21919a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f21919a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.f21919a);
        }
    }
}
