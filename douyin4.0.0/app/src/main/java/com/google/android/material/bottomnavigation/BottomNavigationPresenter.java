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
    private MenuBuilder f23941a;

    /* renamed from: b */
    private BottomNavigationMenuView f23942b;

    /* renamed from: c */
    private boolean f23943c = false;

    /* renamed from: d */
    private int f23944d;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    /* renamed from: a */
    public void m17884a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f23942b = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17277a(Context context, MenuBuilder fVar) {
        this.f23941a = fVar;
        this.f23942b.mo17346a(this.f23941a);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo17272a(ViewGroup viewGroup) {
        return this.f23942b;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        if (!this.f23943c) {
            if (z) {
                this.f23942b.m17889b();
            } else {
                this.f23942b.m17886c();
            }
        }
    }

    /* renamed from: a */
    public void m17885a(int i) {
        this.f23944d = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo17258c() {
        return this.f23944d;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo17252f() {
        SavedState savedState = new SavedState();
        savedState.f23945a = this.f23942b.getSelectedItemId();
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f23942b.m17888b(((SavedState) parcelable).f23945a);
        }
    }

    /* renamed from: b */
    public void m17883b(boolean z) {
        this.f23943c = z;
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
        int f23945a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f23945a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.f23945a);
        }
    }
}
