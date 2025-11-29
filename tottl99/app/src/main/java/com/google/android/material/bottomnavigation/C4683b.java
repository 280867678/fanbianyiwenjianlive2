package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.view.menu.SubMenuC0140r;
import com.google.android.material.internal.C4846h;
import p063c.p118i.p119a.p166b.p169n.C2557b;

/* renamed from: com.google.android.material.bottomnavigation.b */
/* loaded from: classes.dex */
public class C4683b implements AbstractC0131m {

    /* renamed from: a */
    private C0116g f18183a;

    /* renamed from: b */
    private BottomNavigationMenuView f18184b;

    /* renamed from: c */
    private boolean f18185c = false;

    /* renamed from: d */
    private int f18186d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.b$a */
    /* loaded from: classes.dex */
    public static class C4684a implements Parcelable {
        public static final Parcelable.Creator<C4684a> CREATOR = new C4685a();

        /* renamed from: a */
        int f18187a;

        /* renamed from: b */
        C4846h f18188b;

        /* renamed from: com.google.android.material.bottomnavigation.b$a$a */
        /* loaded from: classes.dex */
        static class C4685a implements Parcelable.Creator<C4684a> {
            C4685a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4684a createFromParcel(Parcel parcel) {
                return new C4684a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4684a[] newArray(int i) {
                return new C4684a[i];
            }
        }

        C4684a() {
        }

        C4684a(Parcel parcel) {
            this.f18187a = parcel.readInt();
            this.f18188b = (C4846h) parcel.readParcelable(C4684a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18187a);
            parcel.writeParcelable(this.f18188b, 0);
        }
    }

    /* renamed from: a */
    public void mo16446a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f18184b = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        if (this.f18185c) {
            return;
        }
        if (z) {
            this.f18184b.mo16376d();
        } else {
            this.f18184b.mo16391k();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: d */
    public int mo538d() {
        return this.f18186d;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: e */
    public boolean mo560e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: f */
    public boolean mo539f(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: g */
    public boolean mo540g(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    public void mo542i(Context context, C0116g c0116g) {
        this.f18183a = c0116g;
        this.f18184b.mo463b(c0116g);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
        if (parcelable instanceof C4684a) {
            C4684a c4684a = (C4684a) parcelable;
            this.f18184b.mo16390j(c4684a.f18187a);
            this.f18184b.setBadgeDrawables(C2557b.m12732b(this.f18184b.getContext(), c4684a.f18188b));
        }
    }

    /* renamed from: k */
    public void mo16447k(int i) {
        this.f18186d = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: m */
    public Parcelable mo563m() {
        C4684a c4684a = new C4684a();
        c4684a.f18187a = this.f18184b.getSelectedItemId();
        c4684a.f18188b = C2557b.m12733c(this.f18184b.getBadgeDrawables());
        return c4684a;
    }

    /* renamed from: n */
    public void mo16448n(boolean z) {
        this.f18185c = z;
    }
}
