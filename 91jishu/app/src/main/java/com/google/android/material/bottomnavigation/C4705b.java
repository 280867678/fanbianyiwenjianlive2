package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.SubMenuC0150r;
import com.google.android.material.internal.C4870h;
import p063c.p118i.p119a.p166b.p169n.C2575b;

/* renamed from: com.google.android.material.bottomnavigation.b */
/* loaded from: classes.dex */
public class C4705b implements AbstractC0141m {

    /* renamed from: a */
    private C0126g f18196a;

    /* renamed from: b */
    private BottomNavigationMenuView f18197b;

    /* renamed from: c */
    private boolean f18198c = false;

    /* renamed from: d */
    private int f18199d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.b$a */
    /* loaded from: classes.dex */
    public static class C4706a implements Parcelable {
        public static final Parcelable.Creator<C4706a> CREATOR = new C4707a();

        /* renamed from: a */
        int f18200a;

        /* renamed from: b */
        C4870h f18201b;

        /* renamed from: com.google.android.material.bottomnavigation.b$a$a */
        /* loaded from: classes.dex */
        static class C4707a implements Parcelable.Creator<C4706a> {
            C4707a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4706a createFromParcel(Parcel parcel) {
                return new C4706a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4706a[] newArray(int i) {
                return new C4706a[i];
            }
        }

        C4706a() {
        }

        C4706a(Parcel parcel) {
            this.f18200a = parcel.readInt();
            this.f18201b = (C4870h) parcel.readParcelable(C4706a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18200a);
            parcel.writeParcelable(this.f18201b, 0);
        }
    }

    /* renamed from: a */
    public void m10270a(BottomNavigationMenuView bottomNavigationMenuView) {
        this.f18197b = bottomNavigationMenuView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo9384b(C0126g c0126g, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo9383c(boolean z) {
        if (this.f18198c) {
            return;
        }
        if (z) {
            this.f18197b.m10296d();
        } else {
            this.f18197b.m10289k();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo9382d() {
        return this.f18199d;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo9381e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo9380f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo9379g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo9378i(Context context, C0126g c0126g) {
        this.f18196a = c0126g;
        this.f18197b.mo9469b(c0126g);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo9377j(Parcelable parcelable) {
        if (parcelable instanceof C4706a) {
            C4706a c4706a = (C4706a) parcelable;
            this.f18197b.m10290j(c4706a.f18200a);
            this.f18197b.setBadgeDrawables(C2575b.m16684b(this.f18197b.getContext(), c4706a.f18201b));
        }
    }

    /* renamed from: k */
    public void m10269k(int i) {
        this.f18199d = i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo9375l(SubMenuC0150r subMenuC0150r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo9374m() {
        C4706a c4706a = new C4706a();
        c4706a.f18200a = this.f18197b.getSelectedItemId();
        c4706a.f18201b = C2575b.m16683c(this.f18197b.getBadgeDrawables());
        return c4706a;
    }

    /* renamed from: n */
    public void m10268n(boolean z) {
        this.f18198c = z;
    }
}
