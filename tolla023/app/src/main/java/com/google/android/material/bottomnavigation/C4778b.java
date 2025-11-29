package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.SubMenuC0150r;
import com.google.android.material.internal.C4943h;
import p063c.p120j.p121a.p168b.p171n.C2599b;

/* renamed from: com.google.android.material.bottomnavigation.b */
/* loaded from: classes.dex */
public class C4778b implements AbstractC0141m {

    /* renamed from: a */
    private C0126g f18369a;

    /* renamed from: b */
    private BottomNavigationMenuView f18370b;

    /* renamed from: c */
    private boolean f18371c = false;

    /* renamed from: d */
    private int f18372d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.b$a */
    /* loaded from: classes.dex */
    public static class C4779a implements Parcelable {
        public static final Parcelable.Creator<C4779a> CREATOR = new C4780a();

        /* renamed from: a */
        int f18373a;

        /* renamed from: b */
        C4943h f18374b;

        /* renamed from: com.google.android.material.bottomnavigation.b$a$a */
        /* loaded from: classes.dex */
        static class C4780a implements Parcelable.Creator<C4779a> {
            C4780a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4779a createFromParcel(Parcel parcel) {
                return new C4779a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4779a[] newArray(int i) {
                return new C4779a[i];
            }
        }

        C4779a() {
        }

        C4779a(Parcel parcel) {
            this.f18373a = parcel.readInt();
            this.f18374b = (C4943h) parcel.readParcelable(C4779a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18373a);
            parcel.writeParcelable(this.f18374b, 0);
        }
    }

    /* renamed from: a */
    public void m11180a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f18370b = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        if (this.f18371c) {
            return;
        }
        if (z) {
            this.f18370b.m11206d();
        } else {
            this.f18370b.m11199k();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo10292d() {
        return this.f18372d;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo10291e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo10288i(Context context, C0126g c0126g) {
        this.f18369a = c0126g;
        this.f18370b.mo10379b(c0126g);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo10287j(Parcelable parcelable) {
        if (parcelable instanceof C4779a) {
            C4779a c4779a = (C4779a) parcelable;
            this.f18370b.m11200j(c4779a.f18373a);
            this.f18370b.setBadgeDrawables(C2599b.m17691b(this.f18370b.getContext(), c4779a.f18374b));
        }
    }

    /* renamed from: k */
    public void m11179k(int i) {
        this.f18372d = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo10284m() {
        C4779a c4779a = new C4779a();
        c4779a.f18373a = this.f18370b.getSelectedItemId();
        c4779a.f18374b = C2599b.m17690c(this.f18370b.getBadgeDrawables());
        return c4779a;
    }

    /* renamed from: n */
    public void m11178n(boolean z) {
        this.f18371c = z;
    }
}
