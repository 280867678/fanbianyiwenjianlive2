package tencent.p373l8;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import com.google.android.material.navigation.NavigationBarMenuView;
import tencent.p342k8.ParcelableSparseArray;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPresenter;
import tencent.p457o.SubMenuBuilder;
import tencent.p459o1.TransitionManager;
import tencent.p744x7.BadgeDrawable;

/* renamed from: tencent.l8.b */
/* loaded from: classes.dex */
public class NavigationBarPresenter implements MenuPresenter {

    /* renamed from: a */
    public MenuBuilder f13240a;

    /* renamed from: b */
    public NavigationBarMenuView f13241b;

    /* renamed from: c */
    public boolean f13242c = false;

    /* renamed from: d */
    public int f13243d;

    /* compiled from: NavigationBarPresenter.java */
    /* renamed from: tencent.l8.b$a */
    /* loaded from: classes.dex */
    public static class C3063a implements Parcelable {
        public static final Parcelable.Creator<C3063a> CREATOR = new C3064a();

        /* renamed from: a */
        public int f13244a;

        /* renamed from: b */
        public ParcelableSparseArray f13245b;

        /* compiled from: NavigationBarPresenter.java */
        /* renamed from: tencent.l8.b$a$a */
        /* loaded from: classes.dex */
        public static class C3064a implements Parcelable.Creator<C3063a> {
            @Override // android.os.Parcelable.Creator
            public C3063a createFromParcel(Parcel parcel) {
                return new C3063a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C3063a[] newArray(int i) {
                return new C3063a[i];
            }
        }

        public C3063a() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f13244a);
            parcel.writeParcelable(this.f13245b, 0);
        }

        public C3063a(Parcel parcel) {
            this.f13244a = parcel.readInt();
            this.f13245b = (ParcelableSparseArray) parcel.readParcelable(C3063a.class.getClassLoader());
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: b */
    public void mo5231b(Context context, MenuBuilder gVar) {
        this.f13240a = gVar;
        this.f13241b.f2321s = gVar;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
        if (parcelable instanceof C3063a) {
            NavigationBarMenuView navigationBarMenuView = this.f13241b;
            C3063a aVar = (C3063a) parcelable;
            int i = aVar.f13244a;
            int size = navigationBarMenuView.f2321s.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                MenuItem item = navigationBarMenuView.f2321s.getItem(i2);
                if (i == item.getItemId()) {
                    navigationBarMenuView.f2309g = i;
                    navigationBarMenuView.f2310h = i2;
                    item.setChecked(true);
                    break;
                }
                i2++;
            }
            Context context = this.f13241b.getContext();
            ParcelableSparseArray fVar = aVar.f13245b;
            SparseArray<BadgeDrawable> sparseArray = new SparseArray<>(fVar.size());
            for (int i3 = 0; i3 < fVar.size(); i3++) {
                int keyAt = fVar.keyAt(i3);
                BadgeDrawable.C6746a aVar2 = (BadgeDrawable.C6746a) fVar.valueAt(i3);
                if (aVar2 != null) {
                    BadgeDrawable aVar3 = new BadgeDrawable(context);
                    aVar3.m1267j(aVar2.f25340e);
                    int i4 = aVar2.f25339d;
                    if (i4 != -1) {
                        aVar3.m1266k(i4);
                    }
                    aVar3.m1270g(aVar2.f25336a);
                    aVar3.m1268i(aVar2.f25337b);
                    aVar3.m1269h(aVar2.f25344i);
                    aVar3.f25327h.f25346k = aVar2.f25346k;
                    aVar3.m1264m();
                    aVar3.f25327h.f25347l = aVar2.f25347l;
                    aVar3.m1264m();
                    aVar3.f25327h.f25348m = aVar2.f25348m;
                    aVar3.m1264m();
                    aVar3.f25327h.f25349n = aVar2.f25349n;
                    aVar3.m1264m();
                    boolean z = aVar2.f25345j;
                    aVar3.setVisible(z, false);
                    aVar3.f25327h.f25345j = z;
                    sparseArray.put(keyAt, aVar3);
                } else {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
            }
            this.f13241b.setBadgeDrawables(sparseArray);
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    public boolean mo5229d(SubMenuBuilder rVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        if (!this.f13242c) {
            if (z) {
                this.f13241b.m11747a();
                return;
            }
            NavigationBarMenuView navigationBarMenuView = this.f13241b;
            MenuBuilder gVar = navigationBarMenuView.f2321s;
            if (!(gVar == null || navigationBarMenuView.f2308f == null)) {
                int size = gVar.size();
                if (size != navigationBarMenuView.f2308f.length) {
                    navigationBarMenuView.m11747a();
                    return;
                }
                int i = navigationBarMenuView.f2309g;
                for (int i2 = 0; i2 < size; i2++) {
                    MenuItem item = navigationBarMenuView.f2321s.getItem(i2);
                    if (item.isChecked()) {
                        navigationBarMenuView.f2309g = item.getItemId();
                        navigationBarMenuView.f2310h = i2;
                    }
                }
                if (i != navigationBarMenuView.f2309g) {
                    TransitionManager.m6475a(navigationBarMenuView, navigationBarMenuView.f2303a);
                }
                boolean e = navigationBarMenuView.m11745e(navigationBarMenuView.f2307e, navigationBarMenuView.f2321s.m6666l().size());
                for (int i3 = 0; i3 < size; i3++) {
                    navigationBarMenuView.f2320r.f13242c = true;
                    navigationBarMenuView.f2308f[i3].setLabelVisibilityMode(navigationBarMenuView.f2307e);
                    navigationBarMenuView.f2308f[i3].setShifting(e);
                    navigationBarMenuView.f2308f[i3].mo6624d((MenuItemImpl) navigationBarMenuView.f2321s.getItem(i3), 0);
                    navigationBarMenuView.f2320r.f13242c = false;
                }
            }
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: g */
    public boolean mo5226g() {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    public int getId() {
        return this.f13243d;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: h */
    public Parcelable mo5225h() {
        C3063a aVar = new C3063a();
        aVar.f13244a = this.f13241b.getSelectedItemId();
        SparseArray<BadgeDrawable> badgeDrawables = this.f13241b.getBadgeDrawables();
        ParcelableSparseArray fVar = new ParcelableSparseArray();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int keyAt = badgeDrawables.keyAt(i);
            BadgeDrawable valueAt = badgeDrawables.valueAt(i);
            if (valueAt != null) {
                fVar.put(keyAt, valueAt.f25327h);
            } else {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
        }
        aVar.f13245b = fVar;
        return aVar;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: i */
    public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: j */
    public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }
}
