package com.mixpanel.android.viewcrawler;

import android.view.View;
import android.view.ViewGroup;
import com.mixpanel.android.util.C8435f;
import com.one.cucumber.constants.C8903d;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.viewcrawler.e */
/* loaded from: classes3.dex */
class C8458e {

    /* renamed from: b */
    private static final String f27319b = "MixpanelAPI.PathFinder";

    /* renamed from: a */
    private final C8460b f27320a = new C8460b();

    /* renamed from: com.mixpanel.android.viewcrawler.e$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8459a {
        /* renamed from: a */
        void mo42239a(View view);
    }

    /* renamed from: com.mixpanel.android.viewcrawler.e$c */
    /* loaded from: classes3.dex */
    public static class C8461c {

        /* renamed from: g */
        public static final int f27324g = 0;

        /* renamed from: h */
        public static final int f27325h = 1;

        /* renamed from: a */
        public final int f27326a;

        /* renamed from: b */
        public final String f27327b;

        /* renamed from: c */
        public final int f27328c;

        /* renamed from: d */
        public final int f27329d;

        /* renamed from: e */
        public final String f27330e;

        /* renamed from: f */
        public final String f27331f;

        public C8461c(int i, String str, int i2, int i3, String str2, String str3) {
            this.f27326a = i;
            this.f27327b = str;
            this.f27328c = i2;
            this.f27329d = i3;
            this.f27330e = str2;
            this.f27331f = str3;
        }

        public String toString() {
            try {
                JSONObject jSONObject = new JSONObject();
                if (this.f27326a == 1) {
                    jSONObject.put("prefix", "shortest");
                }
                if (this.f27327b != null) {
                    jSONObject.put("view_class", this.f27327b);
                }
                if (this.f27328c > -1) {
                    jSONObject.put(C8903d.f28972f, this.f27328c);
                }
                if (this.f27329d > -1) {
                    jSONObject.put("id", this.f27329d);
                }
                if (this.f27330e != null) {
                    jSONObject.put("contentDescription", this.f27330e);
                }
                if (this.f27331f != null) {
                    jSONObject.put(C16398a.f51285S, this.f27331f);
                }
                return jSONObject.toString();
            } catch (JSONException e) {
                throw new RuntimeException("Can't serialize PathElement to String", e);
            }
        }
    }

    /* renamed from: a */
    public void m42336a(View view, List<C8461c> list, AbstractC8459a aVar) {
        if (!list.isEmpty()) {
            if (this.f27320a.m42331a()) {
                C8435f.m42387d(f27319b, "There appears to be a concurrency issue in the pathfinding code. Path will not be matched.");
                return;
            }
            List<C8461c> subList = list.subList(1, list.size());
            View a = m42334a(list.get(0), view, this.f27320a.m42329b());
            this.f27320a.m42327c();
            if (a != null) {
                m42332b(a, subList, aVar);
            }
        }
    }

    /* renamed from: b */
    private void m42332b(View view, List<C8461c> list, AbstractC8459a aVar) {
        if (list.isEmpty()) {
            aVar.mo42239a(view);
        } else if (view instanceof ViewGroup) {
            if (this.f27320a.m42331a()) {
                C8435f.m42394a(f27319b, "Path is too deep, will not match");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            C8461c cVar = list.get(0);
            List<C8461c> subList = list.subList(1, list.size());
            int childCount = viewGroup.getChildCount();
            int b = this.f27320a.m42329b();
            for (int i = 0; i < childCount; i++) {
                View a = m42334a(cVar, viewGroup.getChildAt(i), b);
                if (a != null) {
                    m42332b(a, subList, aVar);
                }
                if (cVar.f27328c >= 0 && this.f27320a.m42330a(b) > cVar.f27328c) {
                    break;
                }
            }
            this.f27320a.m42327c();
        }
    }

    /* renamed from: a */
    private View m42334a(C8461c cVar, View view, int i) {
        int a = this.f27320a.m42330a(i);
        if (m42335a(cVar, view)) {
            this.f27320a.m42328b(i);
            if (cVar.f27328c == -1 || cVar.f27328c == a) {
                return view;
            }
        }
        if (cVar.f27326a != 1 || !(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View a2 = m42334a(cVar, viewGroup.getChildAt(i2), i);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m42335a(C8461c cVar, View view) {
        if (cVar.f27327b != null && !m42333a(view, cVar.f27327b)) {
            return false;
        }
        if (-1 != cVar.f27329d && view.getId() != cVar.f27329d) {
            return false;
        }
        if (cVar.f27330e != null && !cVar.f27330e.equals(view.getContentDescription())) {
            return false;
        }
        String str = cVar.f27331f;
        if (cVar.f27331f != null) {
            return view.getTag() != null && str.equals(view.getTag().toString());
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m42333a(Object obj, String str) {
        Class<?> cls = obj.getClass();
        while (true) {
            String canonicalName = cls.getCanonicalName();
            if (canonicalName != null && canonicalName.equals(str)) {
                return true;
            }
            if (cls == Object.class) {
                return false;
            }
            cls = cls.getSuperclass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.e$b */
    /* loaded from: classes3.dex */
    public static class C8460b {

        /* renamed from: c */
        private static final int f27321c = 256;

        /* renamed from: a */
        private final int[] f27322a = new int[256];

        /* renamed from: b */
        private int f27323b = 0;

        /* renamed from: a */
        public boolean m42331a() {
            return this.f27322a.length == this.f27323b;
        }

        /* renamed from: b */
        public int m42329b() {
            int i = this.f27323b;
            this.f27323b = i + 1;
            this.f27322a[i] = 0;
            return i;
        }

        /* renamed from: a */
        public int m42330a(int i) {
            return this.f27322a[i];
        }

        /* renamed from: b */
        public void m42328b(int i) {
            int[] iArr = this.f27322a;
            iArr[i] = iArr[i] + 1;
        }

        /* renamed from: c */
        public void m42327c() {
            this.f27323b--;
            int i = this.f27323b;
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(i);
            }
        }
    }
}
