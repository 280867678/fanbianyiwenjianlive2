package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p216a.C2325co;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.w */
/* loaded from: classes.dex */
public class RouteSearch {

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$d */
    /* loaded from: classes.dex */
    public interface AbstractC2437d {
        /* renamed from: a */
        void m12834a(WalkRouteResult afVar, int i);

        /* renamed from: a */
        void m12833a(BusRouteResult bVar, int i);

        /* renamed from: a */
        void m12832a(DriveRouteResult jVar, int i);

        /* renamed from: a */
        void m12831a(RideRouteResult qVar, int i);
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$e */
    /* loaded from: classes.dex */
    public interface AbstractC2438e {
        /* renamed from: a */
        void m12830a(TruckRouteRestult acVar, int i);
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$c */
    /* loaded from: classes.dex */
    public static class C2435c implements Parcelable, Cloneable {
        public static final Parcelable.Creator<C2435c> CREATOR = new Parcelable.Creator<C2435c>() { // from class: com.amap.api.b.k.w.c.1
            /* renamed from: a */
            public C2435c createFromParcel(Parcel parcel) {
                return new C2435c(parcel);
            }

            /* renamed from: a */
            public C2435c[] newArray(int i) {
                return new C2435c[i];
            }
        };

        /* renamed from: a */
        private LatLonPoint f11736a;

        /* renamed from: b */
        private LatLonPoint f11737b;

        /* renamed from: c */
        private String f11738c;

        /* renamed from: d */
        private String f11739d;

        /* renamed from: e */
        private String f11740e;

        /* renamed from: f */
        private String f11741f;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C2435c(LatLonPoint bVar, LatLonPoint bVar2) {
            this.f11736a = bVar;
            this.f11737b = bVar2;
        }

        /* renamed from: a */
        public void m12840a(String str) {
            this.f11738c = str;
        }

        /* renamed from: b */
        public void m12839b(String str) {
            this.f11739d = str;
        }

        /* renamed from: c */
        public void m12838c(String str) {
            this.f11740e = str;
        }

        /* renamed from: d */
        public void m12837d(String str) {
            this.f11741f = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f11736a, i);
            parcel.writeParcelable(this.f11737b, i);
            parcel.writeString(this.f11738c);
            parcel.writeString(this.f11739d);
            parcel.writeString(this.f11740e);
            parcel.writeString(this.f11741f);
        }

        public C2435c(Parcel parcel) {
            this.f11736a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f11737b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f11738c = parcel.readString();
            this.f11739d = parcel.readString();
            this.f11740e = parcel.readString();
            this.f11741f = parcel.readString();
        }

        public C2435c() {
        }

        public int hashCode() {
            String str = this.f11739d;
            int i = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            LatLonPoint bVar = this.f11736a;
            int hashCode2 = (hashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
            String str2 = this.f11738c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LatLonPoint bVar2 = this.f11737b;
            int hashCode4 = (hashCode3 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
            String str3 = this.f11740e;
            int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f11741f;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode5 + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2435c cVar = (C2435c) obj;
            String str = this.f11739d;
            if (str == null) {
                if (cVar.f11739d != null) {
                    return false;
                }
            } else if (!str.equals(cVar.f11739d)) {
                return false;
            }
            LatLonPoint bVar = this.f11736a;
            if (bVar == null) {
                if (cVar.f11736a != null) {
                    return false;
                }
            } else if (!bVar.equals(cVar.f11736a)) {
                return false;
            }
            String str2 = this.f11738c;
            if (str2 == null) {
                if (cVar.f11738c != null) {
                    return false;
                }
            } else if (!str2.equals(cVar.f11738c)) {
                return false;
            }
            LatLonPoint bVar2 = this.f11737b;
            if (bVar2 == null) {
                if (cVar.f11737b != null) {
                    return false;
                }
            } else if (!bVar2.equals(cVar.f11737b)) {
                return false;
            }
            String str3 = this.f11740e;
            if (str3 == null) {
                if (cVar.f11740e != null) {
                    return false;
                }
            } else if (!str3.equals(cVar.f11740e)) {
                return false;
            }
            String str4 = this.f11741f;
            if (str4 == null) {
                if (cVar.f11741f != null) {
                    return false;
                }
            } else if (!str4.equals(cVar.f11741f)) {
                return false;
            }
            return true;
        }

        /* renamed from: a */
        public C2435c clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "RouteSearch", "FromAndToclone");
            }
            C2435c cVar = new C2435c(this.f11736a, this.f11737b);
            cVar.m12840a(this.f11738c);
            cVar.m12839b(this.f11739d);
            cVar.m12838c(this.f11740e);
            cVar.m12837d(this.f11741f);
            return cVar;
        }
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$a */
    /* loaded from: classes.dex */
    public static class C2431a implements Parcelable, Cloneable {
        public static final Parcelable.Creator<C2431a> CREATOR = new Parcelable.Creator<C2431a>() { // from class: com.amap.api.b.k.w.a.1
            /* renamed from: a */
            public C2431a createFromParcel(Parcel parcel) {
                return new C2431a(parcel);
            }

            /* renamed from: a */
            public C2431a[] newArray(int i) {
                return new C2431a[i];
            }
        };

        /* renamed from: a */
        private C2435c f11725a;

        /* renamed from: b */
        private int f11726b;

        /* renamed from: c */
        private String f11727c;

        /* renamed from: d */
        private String f11728d;

        /* renamed from: e */
        private int f11729e;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C2431a(C2435c cVar, int i, String str, int i2) {
            this.f11725a = cVar;
            this.f11726b = i;
            this.f11727c = str;
            this.f11729e = i2;
        }

        /* renamed from: a */
        public void m12849a(String str) {
            this.f11728d = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f11725a, i);
            parcel.writeInt(this.f11726b);
            parcel.writeString(this.f11727c);
            parcel.writeInt(this.f11729e);
            parcel.writeString(this.f11728d);
        }

        public C2431a(Parcel parcel) {
            this.f11725a = (C2435c) parcel.readParcelable(C2435c.class.getClassLoader());
            this.f11726b = parcel.readInt();
            this.f11727c = parcel.readString();
            this.f11729e = parcel.readInt();
            this.f11728d = parcel.readString();
        }

        public C2431a() {
        }

        public int hashCode() {
            String str = this.f11727c;
            int i = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            C2435c cVar = this.f11725a;
            int hashCode2 = (((((hashCode + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f11726b) * 31) + this.f11729e) * 31;
            String str2 = this.f11728d;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode2 + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2431a aVar = (C2431a) obj;
            String str = this.f11727c;
            if (str == null) {
                if (aVar.f11727c != null) {
                    return false;
                }
            } else if (!str.equals(aVar.f11727c)) {
                return false;
            }
            String str2 = this.f11728d;
            if (str2 == null) {
                if (aVar.f11728d != null) {
                    return false;
                }
            } else if (!str2.equals(aVar.f11728d)) {
                return false;
            }
            C2435c cVar = this.f11725a;
            if (cVar == null) {
                if (aVar.f11725a != null) {
                    return false;
                }
            } else if (!cVar.equals(aVar.f11725a)) {
                return false;
            }
            return this.f11726b == aVar.f11726b && this.f11729e == aVar.f11729e;
        }

        /* renamed from: a */
        public C2431a clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "RouteSearch", "BusRouteQueryclone");
            }
            C2431a aVar = new C2431a(this.f11725a, this.f11726b, this.f11727c, this.f11729e);
            aVar.m12849a(this.f11728d);
            return aVar;
        }
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$g */
    /* loaded from: classes.dex */
    public static class C2441g implements Parcelable, Cloneable {
        public static final Parcelable.Creator<C2441g> CREATOR = new Parcelable.Creator<C2441g>() { // from class: com.amap.api.b.k.w.g.1
            /* renamed from: a */
            public C2441g createFromParcel(Parcel parcel) {
                return new C2441g(parcel);
            }

            /* renamed from: a */
            public C2441g[] newArray(int i) {
                return new C2441g[i];
            }
        };

        /* renamed from: a */
        private C2435c f11744a;

        /* renamed from: b */
        private int f11745b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C2441g(C2435c cVar) {
            this.f11744a = cVar;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f11744a, i);
            parcel.writeInt(this.f11745b);
        }

        public C2441g(Parcel parcel) {
            this.f11744a = (C2435c) parcel.readParcelable(C2435c.class.getClassLoader());
            this.f11745b = parcel.readInt();
        }

        public C2441g() {
        }

        public int hashCode() {
            C2435c cVar = this.f11744a;
            return (((cVar == null ? 0 : cVar.hashCode()) + 31) * 31) + this.f11745b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2441g gVar = (C2441g) obj;
            C2435c cVar = this.f11744a;
            if (cVar == null) {
                if (gVar.f11744a != null) {
                    return false;
                }
            } else if (!cVar.equals(gVar.f11744a)) {
                return false;
            }
            return this.f11745b == gVar.f11745b;
        }

        /* renamed from: a */
        public C2441g clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "RouteSearch", "WalkRouteQueryclone");
            }
            return new C2441g(this.f11744a);
        }
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$b */
    /* loaded from: classes.dex */
    public static class C2433b implements Parcelable, Cloneable {
        public static final Parcelable.Creator<C2433b> CREATOR = new Parcelable.Creator<C2433b>() { // from class: com.amap.api.b.k.w.b.1
            /* renamed from: a */
            public C2433b createFromParcel(Parcel parcel) {
                return new C2433b(parcel);
            }

            /* renamed from: a */
            public C2433b[] newArray(int i) {
                return new C2433b[i];
            }
        };

        /* renamed from: a */
        private C2435c f11730a;

        /* renamed from: b */
        private int f11731b;

        /* renamed from: c */
        private List<LatLonPoint> f11732c;

        /* renamed from: d */
        private List<List<LatLonPoint>> f11733d;

        /* renamed from: e */
        private String f11734e;

        /* renamed from: f */
        private boolean f11735f;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C2433b(C2435c cVar, int i, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
            this.f11735f = true;
            this.f11730a = cVar;
            this.f11731b = i;
            this.f11732c = list;
            this.f11733d = list2;
            this.f11734e = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f11730a, i);
            parcel.writeInt(this.f11731b);
            parcel.writeTypedList(this.f11732c);
            List<List<LatLonPoint>> list = this.f11733d;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(list.size());
                for (List<LatLonPoint> list2 : this.f11733d) {
                    parcel.writeTypedList(list2);
                }
            }
            parcel.writeString(this.f11734e);
            parcel.writeInt(this.f11735f ? 1 : 0);
        }

        public C2433b(Parcel parcel) {
            boolean z = true;
            this.f11735f = true;
            this.f11730a = (C2435c) parcel.readParcelable(C2435c.class.getClassLoader());
            this.f11731b = parcel.readInt();
            this.f11732c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            int readInt = parcel.readInt();
            if (readInt == 0) {
                this.f11733d = null;
            } else {
                this.f11733d = new ArrayList();
            }
            for (int i = 0; i < readInt; i++) {
                this.f11733d.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
            }
            this.f11734e = parcel.readString();
            this.f11735f = parcel.readInt() != 1 ? false : z;
        }

        public C2433b() {
            this.f11735f = true;
        }

        public int hashCode() {
            String str = this.f11734e;
            int i = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            List<List<LatLonPoint>> list = this.f11733d;
            int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
            C2435c cVar = this.f11730a;
            int hashCode3 = (((hashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f11731b) * 31;
            List<LatLonPoint> list2 = this.f11732c;
            if (list2 != null) {
                i = list2.hashCode();
            }
            return hashCode3 + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2433b bVar = (C2433b) obj;
            String str = this.f11734e;
            if (str == null) {
                if (bVar.f11734e != null) {
                    return false;
                }
            } else if (!str.equals(bVar.f11734e)) {
                return false;
            }
            List<List<LatLonPoint>> list = this.f11733d;
            if (list == null) {
                if (bVar.f11733d != null) {
                    return false;
                }
            } else if (!list.equals(bVar.f11733d)) {
                return false;
            }
            C2435c cVar = this.f11730a;
            if (cVar == null) {
                if (bVar.f11730a != null) {
                    return false;
                }
            } else if (!cVar.equals(bVar.f11730a)) {
                return false;
            }
            if (this.f11731b != bVar.f11731b) {
                return false;
            }
            List<LatLonPoint> list2 = this.f11732c;
            if (list2 == null) {
                if (bVar.f11732c != null) {
                    return false;
                }
            } else if (!list2.equals(bVar.f11732c) || this.f11735f != bVar.m12844b()) {
                return false;
            }
            return true;
        }

        /* renamed from: a */
        public C2433b clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "RouteSearch", "DriveRouteQueryclone");
            }
            C2433b bVar = new C2433b(this.f11730a, this.f11731b, this.f11732c, this.f11733d, this.f11734e);
            bVar.m12845a(this.f11735f);
            return bVar;
        }

        /* renamed from: b */
        public boolean m12844b() {
            return this.f11735f;
        }

        /* renamed from: a */
        public void m12845a(boolean z) {
            this.f11735f = z;
        }
    }

    /* compiled from: RouteSearch.java */
    /* renamed from: com.amap.api.b.k.w$f */
    /* loaded from: classes.dex */
    public static class C2439f implements Parcelable, Cloneable {
        public static final Parcelable.Creator<C2439f> CREATOR = new Parcelable.Creator<C2439f>() { // from class: com.amap.api.b.k.w.f.1
            /* renamed from: a */
            public C2439f createFromParcel(Parcel parcel) {
                return new C2439f(parcel);
            }

            /* renamed from: a */
            public C2439f[] newArray(int i) {
                return new C2439f[i];
            }
        };

        /* renamed from: a */
        private C2435c f11742a;

        /* renamed from: b */
        private int f11743b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C2439f(C2435c cVar) {
            this.f11742a = cVar;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f11742a, i);
            parcel.writeInt(this.f11743b);
        }

        public C2439f(Parcel parcel) {
            this.f11742a = (C2435c) parcel.readParcelable(C2435c.class.getClassLoader());
            this.f11743b = parcel.readInt();
        }

        public C2439f() {
        }

        public int hashCode() {
            C2435c cVar = this.f11742a;
            return (((cVar == null ? 0 : cVar.hashCode()) + 31) * 31) + this.f11743b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2441g gVar = (C2441g) obj;
            C2435c cVar = this.f11742a;
            if (cVar == null) {
                if (gVar.f11744a != null) {
                    return false;
                }
            } else if (!cVar.equals(gVar.f11744a)) {
                return false;
            }
            return this.f11743b == gVar.f11745b;
        }

        /* renamed from: a */
        public C2439f clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "RouteSearch", "RideRouteQueryclone");
            }
            return new C2439f(this.f11742a);
        }
    }
}
