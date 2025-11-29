package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.RestrictTo;
import android.support.p019v4.util.LongSparseArray;
import android.support.p019v4.util.SparseArrayCompat;
import android.util.JsonReader;
import android.util.Log;
import com.airbnb.lottie.model.C2576c;
import com.airbnb.lottie.model.C2590d;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.p052c.AsyncTaskC2491e;
import com.airbnb.lottie.p052c.C2508u;
import com.airbnb.lottie.p053d.C2520f;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.airbnb.lottie.f */
/* loaded from: classes2.dex */
public class C2535f {

    /* renamed from: a */
    private final C2554k f4832a = new C2554k();

    /* renamed from: b */
    private final HashSet<String> f4833b = new HashSet<>();

    /* renamed from: c */
    private Map<String, List<Layer>> f4834c;

    /* renamed from: d */
    private Map<String, C2551h> f4835d;

    /* renamed from: e */
    private Map<String, C2576c> f4836e;

    /* renamed from: f */
    private SparseArrayCompat<C2590d> f4837f;

    /* renamed from: g */
    private LongSparseArray<Layer> f4838g;

    /* renamed from: h */
    private List<Layer> f4839h;

    /* renamed from: i */
    private Rect f4840i;

    /* renamed from: j */
    private float f4841j;

    /* renamed from: k */
    private float f4842k;

    /* renamed from: l */
    private float f4843l;

    /* renamed from: a */
    public void m67491a(Rect rect, float f, float f2, float f3, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, C2551h> map2, SparseArrayCompat<C2590d> sparseArrayCompat, Map<String, C2576c> map3) {
        this.f4840i = rect;
        this.f4841j = f;
        this.f4842k = f2;
        this.f4843l = f3;
        this.f4839h = list;
        this.f4838g = longSparseArray;
        this.f4834c = map;
        this.f4835d = map2;
        this.f4837f = sparseArrayCompat;
        this.f4836e = map3;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m67490a(String str) {
        Log.w(C2522e.f4797a, str);
        this.f4833b.add(str);
    }

    /* renamed from: a */
    public ArrayList<String> m67493a() {
        HashSet<String> hashSet = this.f4833b;
        return new ArrayList<>(Arrays.asList(hashSet.toArray(new String[hashSet.size()])));
    }

    /* renamed from: a */
    public void m67489a(boolean z) {
        this.f4832a.m67386a(z);
    }

    /* renamed from: b */
    public C2554k m67488b() {
        return this.f4832a;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public Layer m67492a(long j) {
        return this.f4838g.get(j);
    }

    /* renamed from: c */
    public Rect m67486c() {
        return this.f4840i;
    }

    /* renamed from: d */
    public float m67485d() {
        return (m67476m() / this.f4843l) * 1000.0f;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: e */
    public float m67484e() {
        return this.f4841j;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: f */
    public float m67483f() {
        return this.f4842k;
    }

    /* renamed from: g */
    public float m67482g() {
        return this.f4843l;
    }

    /* renamed from: h */
    public List<Layer> m67481h() {
        return this.f4839h;
    }

    @AbstractC0209ag
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: b */
    public List<Layer> m67487b(String str) {
        return this.f4834c.get(str);
    }

    /* renamed from: i */
    public SparseArrayCompat<C2590d> m67480i() {
        return this.f4837f;
    }

    /* renamed from: j */
    public Map<String, C2576c> m67479j() {
        return this.f4836e;
    }

    /* renamed from: k */
    public boolean m67478k() {
        return !this.f4835d.isEmpty();
    }

    /* renamed from: l */
    public Map<String, C2551h> m67477l() {
        return this.f4835d;
    }

    /* renamed from: m */
    public float m67476m() {
        return this.f4842k - this.f4841j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (Layer layer : this.f4839h) {
            sb.append(layer.m67258a("\t"));
        }
        return sb.toString();
    }

    /* renamed from: com.airbnb.lottie.f$a */
    /* loaded from: classes2.dex */
    public static class C2536a {
        private C2536a() {
        }

        /* renamed from: a */
        public static AbstractC2470b m67473a(Context context, String str, AbstractC2553j jVar) {
            try {
                return m67468a(context.getAssets().open(str), jVar);
            } catch (IOException e) {
                throw new IllegalArgumentException("Unable to find file " + str, e);
            }
        }

        /* renamed from: a */
        public static AbstractC2470b m67475a(Context context, @AbstractC0212aj int i, AbstractC2553j jVar) {
            return m67468a(context.getResources().openRawResource(i), jVar);
        }

        /* renamed from: a */
        public static AbstractC2470b m67468a(InputStream inputStream, AbstractC2553j jVar) {
            return m67470a(new JsonReader(new InputStreamReader(inputStream)), jVar);
        }

        /* renamed from: a */
        public static AbstractC2470b m67465a(String str, AbstractC2553j jVar) {
            return m67470a(new JsonReader(new StringReader(str)), jVar);
        }

        /* renamed from: a */
        public static AbstractC2470b m67470a(JsonReader jsonReader, AbstractC2553j jVar) {
            AsyncTaskC2491e eVar = new AsyncTaskC2491e(jVar);
            eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, jsonReader);
            return eVar;
        }

        @AbstractC0209ag
        /* renamed from: a */
        public static C2535f m67474a(Context context, String str) {
            try {
                return m67469a(context.getAssets().open(str));
            } catch (IOException e) {
                throw new IllegalArgumentException("Unable to open asset " + str, e);
            }
        }

        @AbstractC0209ag
        /* renamed from: a */
        public static C2535f m67469a(InputStream inputStream) {
            return m67467a(inputStream, true);
        }

        @AbstractC0209ag
        /* renamed from: a */
        public static C2535f m67467a(InputStream inputStream, boolean z) {
            try {
                try {
                    return m67471a(new JsonReader(new InputStreamReader(inputStream)));
                } catch (IOException e) {
                    throw new IllegalArgumentException("Unable to parse composition.", e);
                }
            } finally {
                if (z) {
                    C2520f.m67526a(inputStream);
                }
            }
        }

        @Deprecated
        /* renamed from: a */
        public static C2535f m67472a(Resources resources, JSONObject jSONObject) {
            return m67466a(jSONObject.toString());
        }

        /* renamed from: a */
        public static C2535f m67466a(String str) {
            try {
                return m67471a(new JsonReader(new StringReader(str)));
            } catch (IOException e) {
                throw new IllegalArgumentException(e);
            }
        }

        /* renamed from: a */
        public static C2535f m67471a(JsonReader jsonReader) throws IOException {
            return C2508u.m67589a(jsonReader);
        }
    }
}
