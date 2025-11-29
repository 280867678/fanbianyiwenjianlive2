package com.amap.api.p215b.p225j;

import android.content.Context;
import com.amap.api.maps.AMap;
import com.amap.api.p215b.p216a.C2245ar;
import com.amap.api.p215b.p216a.C2324cn;
import com.amap.api.p215b.p216a.C2325co;
import com.amap.api.p215b.p216a.C2343i;
import com.amap.api.p215b.p216a.PoiSearchCore;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p223h.IPoiSearch;
import java.util.List;

/* renamed from: com.amap.api.b.j.e */
/* loaded from: classes.dex */
public class PoiSearch {

    /* renamed from: a */
    private IPoiSearch f11565a;

    /* compiled from: PoiSearch.java */
    /* renamed from: com.amap.api.b.j.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2398a {
        void onPoiItemSearched(PoiItem cVar, int i);

        void onPoiSearched(PoiResult dVar, int i);
    }

    public PoiSearch(Context context, C2399b bVar) {
        this.f11565a = null;
        try {
            this.f11565a = (IPoiSearch) C2245ar.m13579a(context, C2324cn.m13322a(true), "com.amap.api.services.dynamic.PoiSearchWrapper", PoiSearchCore.class, new Class[]{Context.class, C2399b.class}, new Object[]{context, bVar});
        } catch (C2343i e) {
            e.printStackTrace();
        }
        if (this.f11565a == null) {
            try {
                this.f11565a = new PoiSearchCore(context, bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m12945a(AbstractC2398a aVar) {
        IPoiSearch bVar = this.f11565a;
        if (bVar != null) {
            bVar.mo12964a(aVar);
        }
    }

    /* renamed from: a */
    public void m12946a() {
        IPoiSearch bVar = this.f11565a;
        if (bVar != null) {
            bVar.mo12962b();
        }
    }

    /* renamed from: a */
    public void m12944a(C2400c cVar) {
        IPoiSearch bVar = this.f11565a;
        if (bVar != null) {
            bVar.mo12963a(cVar);
        }
    }

    /* compiled from: PoiSearch.java */
    /* renamed from: com.amap.api.b.j.e$b */
    /* loaded from: classes.dex */
    public static class C2399b implements Cloneable {

        /* renamed from: a */
        private String f11566a;

        /* renamed from: b */
        private String f11567b;

        /* renamed from: c */
        private String f11568c;

        /* renamed from: i */
        private String f11574i;

        /* renamed from: k */
        private LatLonPoint f11576k;

        /* renamed from: d */
        private int f11569d = 1;

        /* renamed from: e */
        private int f11570e = 20;

        /* renamed from: f */
        private String f11571f = "zh-CN";

        /* renamed from: g */
        private boolean f11572g = false;

        /* renamed from: h */
        private boolean f11573h = false;

        /* renamed from: j */
        private boolean f11575j = true;

        /* renamed from: l */
        private String m12921l() {
            return "";
        }

        public C2399b(String str, String str2, String str3) {
            this.f11566a = str;
            this.f11567b = str2;
            this.f11568c = str3;
        }

        /* renamed from: a */
        public String m12941a() {
            return this.f11574i;
        }

        /* renamed from: a */
        public void m12937a(String str) {
            this.f11574i = str;
        }

        /* renamed from: b */
        public String m12935b() {
            return this.f11566a;
        }

        /* renamed from: b */
        public void m12933b(String str) {
            if (AMap.ENGLISH.equals(str)) {
                this.f11571f = AMap.ENGLISH;
            } else {
                this.f11571f = "zh-CN";
            }
        }

        /* renamed from: c */
        public String m12931c() {
            String str = this.f11567b;
            if (str == null || str.equals("00") || this.f11567b.equals("00|")) {
                return m12921l();
            }
            return this.f11567b;
        }

        /* renamed from: d */
        public String m12929d() {
            return this.f11568c;
        }

        /* renamed from: e */
        public int m12928e() {
            return this.f11569d;
        }

        /* renamed from: a */
        public void m12940a(int i) {
            if (i < 1) {
                i = 1;
            }
            this.f11569d = i;
        }

        /* renamed from: b */
        public void m12934b(int i) {
            if (i <= 0) {
                this.f11570e = 20;
            } else if (i > 30) {
                this.f11570e = 30;
            } else {
                this.f11570e = i;
            }
        }

        /* renamed from: f */
        public int m12927f() {
            return this.f11570e;
        }

        /* renamed from: a */
        public void m12936a(boolean z) {
            this.f11572g = z;
        }

        /* renamed from: g */
        public boolean m12926g() {
            return this.f11572g;
        }

        /* renamed from: b */
        public void m12932b(boolean z) {
            this.f11573h = z;
        }

        /* renamed from: h */
        public boolean m12925h() {
            return this.f11573h;
        }

        /* renamed from: i */
        public boolean m12924i() {
            return this.f11575j;
        }

        /* renamed from: c */
        public void m12930c(boolean z) {
            this.f11575j = z;
        }

        /* renamed from: j */
        public LatLonPoint m12923j() {
            return this.f11576k;
        }

        /* renamed from: a */
        public void m12939a(LatLonPoint bVar) {
            this.f11576k = bVar;
        }

        /* renamed from: a */
        public boolean m12938a(C2399b bVar) {
            if (bVar == null) {
                return false;
            }
            if (bVar == this) {
                return true;
            }
            return PoiSearch.m12942b(bVar.f11566a, this.f11566a) && PoiSearch.m12942b(bVar.f11567b, this.f11567b) && PoiSearch.m12942b(bVar.f11571f, this.f11571f) && PoiSearch.m12942b(bVar.f11568c, this.f11568c) && bVar.f11572g == this.f11572g && bVar.f11574i == this.f11574i && bVar.f11570e == this.f11570e && bVar.f11575j == this.f11575j;
        }

        public int hashCode() {
            String str = this.f11567b;
            int i = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f11568c;
            int i2 = 1231;
            int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f11572g ? 1231 : 1237)) * 31;
            if (!this.f11573h) {
                i2 = 1237;
            }
            int i3 = (hashCode2 + i2) * 31;
            String str3 = this.f11571f;
            int hashCode3 = (((((i3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f11569d) * 31) + this.f11570e) * 31;
            String str4 = this.f11566a;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f11574i;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return hashCode4 + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2399b bVar = (C2399b) obj;
            String str = this.f11567b;
            if (str == null) {
                if (bVar.f11567b != null) {
                    return false;
                }
            } else if (!str.equals(bVar.f11567b)) {
                return false;
            }
            String str2 = this.f11568c;
            if (str2 == null) {
                if (bVar.f11568c != null) {
                    return false;
                }
            } else if (!str2.equals(bVar.f11568c)) {
                return false;
            }
            String str3 = this.f11571f;
            if (str3 == null) {
                if (bVar.f11571f != null) {
                    return false;
                }
            } else if (!str3.equals(bVar.f11571f)) {
                return false;
            }
            if (this.f11569d != bVar.f11569d || this.f11570e != bVar.f11570e) {
                return false;
            }
            String str4 = this.f11566a;
            if (str4 == null) {
                if (bVar.f11566a != null) {
                    return false;
                }
            } else if (!str4.equals(bVar.f11566a)) {
                return false;
            }
            String str5 = this.f11574i;
            if (str5 == null) {
                if (bVar.f11574i != null) {
                    return false;
                }
            } else if (!str5.equals(bVar.f11574i)) {
                return false;
            }
            return this.f11572g == bVar.f11572g && this.f11573h == bVar.f11573h;
        }

        /* renamed from: k */
        public C2399b clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "PoiSearch", "queryclone");
            }
            C2399b bVar = new C2399b(this.f11566a, this.f11567b, this.f11568c);
            bVar.m12940a(this.f11569d);
            bVar.m12934b(this.f11570e);
            bVar.m12933b(this.f11571f);
            bVar.m12936a(this.f11572g);
            bVar.m12932b(this.f11573h);
            bVar.m12937a(this.f11574i);
            bVar.m12939a(this.f11576k);
            bVar.m12930c(this.f11575j);
            return bVar;
        }
    }

    /* compiled from: PoiSearch.java */
    /* renamed from: com.amap.api.b.j.e$c */
    /* loaded from: classes.dex */
    public static class C2400c implements Cloneable {

        /* renamed from: a */
        private LatLonPoint f11577a;

        /* renamed from: b */
        private LatLonPoint f11578b;

        /* renamed from: c */
        private int f11579c;

        /* renamed from: d */
        private LatLonPoint f11580d;

        /* renamed from: e */
        private String f11581e;

        /* renamed from: f */
        private boolean f11582f;

        /* renamed from: g */
        private List<LatLonPoint> f11583g;

        public C2400c(LatLonPoint bVar, int i, boolean z) {
            this.f11579c = 3000;
            this.f11582f = true;
            this.f11581e = "Bound";
            this.f11579c = i;
            this.f11580d = bVar;
            this.f11582f = z;
        }

        private C2400c(LatLonPoint bVar, LatLonPoint bVar2, int i, LatLonPoint bVar3, String str, List<LatLonPoint> list, boolean z) {
            this.f11579c = 3000;
            this.f11582f = true;
            this.f11577a = bVar;
            this.f11578b = bVar2;
            this.f11579c = i;
            this.f11580d = bVar3;
            this.f11581e = str;
            this.f11583g = list;
            this.f11582f = z;
        }

        /* renamed from: a */
        public LatLonPoint m12920a() {
            return this.f11577a;
        }

        /* renamed from: b */
        public LatLonPoint m12919b() {
            return this.f11578b;
        }

        /* renamed from: c */
        public LatLonPoint m12918c() {
            return this.f11580d;
        }

        /* renamed from: d */
        public int m12917d() {
            return this.f11579c;
        }

        /* renamed from: e */
        public String m12916e() {
            return this.f11581e;
        }

        /* renamed from: f */
        public boolean m12915f() {
            return this.f11582f;
        }

        /* renamed from: g */
        public List<LatLonPoint> m12914g() {
            return this.f11583g;
        }

        public int hashCode() {
            LatLonPoint bVar = this.f11580d;
            int i = 0;
            int hashCode = ((((bVar == null ? 0 : bVar.hashCode()) + 31) * 31) + (this.f11582f ? 1231 : 1237)) * 31;
            LatLonPoint bVar2 = this.f11577a;
            int hashCode2 = (hashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
            LatLonPoint bVar3 = this.f11578b;
            int hashCode3 = (hashCode2 + (bVar3 == null ? 0 : bVar3.hashCode())) * 31;
            List<LatLonPoint> list = this.f11583g;
            int hashCode4 = (((hashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f11579c) * 31;
            String str = this.f11581e;
            if (str != null) {
                i = str.hashCode();
            }
            return hashCode4 + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2400c cVar = (C2400c) obj;
            LatLonPoint bVar = this.f11580d;
            if (bVar == null) {
                if (cVar.f11580d != null) {
                    return false;
                }
            } else if (!bVar.equals(cVar.f11580d)) {
                return false;
            }
            if (this.f11582f != cVar.f11582f) {
                return false;
            }
            LatLonPoint bVar2 = this.f11577a;
            if (bVar2 == null) {
                if (cVar.f11577a != null) {
                    return false;
                }
            } else if (!bVar2.equals(cVar.f11577a)) {
                return false;
            }
            LatLonPoint bVar3 = this.f11578b;
            if (bVar3 == null) {
                if (cVar.f11578b != null) {
                    return false;
                }
            } else if (!bVar3.equals(cVar.f11578b)) {
                return false;
            }
            List<LatLonPoint> list = this.f11583g;
            if (list == null) {
                if (cVar.f11583g != null) {
                    return false;
                }
            } else if (!list.equals(cVar.f11583g)) {
                return false;
            }
            if (this.f11579c != cVar.f11579c) {
                return false;
            }
            String str = this.f11581e;
            if (str == null) {
                if (cVar.f11581e != null) {
                    return false;
                }
            } else if (!str.equals(cVar.f11581e)) {
                return false;
            }
            return true;
        }

        /* renamed from: h */
        public C2400c clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                C2325co.m13318a(e, "PoiSearch", "SearchBoundClone");
            }
            return new C2400c(this.f11577a, this.f11578b, this.f11579c, this.f11580d, this.f11581e, this.f11583g, this.f11582f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m12942b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
