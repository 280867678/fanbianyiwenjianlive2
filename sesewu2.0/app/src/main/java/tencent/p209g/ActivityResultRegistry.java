package tencent.p209g;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import tencent.p240h.ActivityResultContract;
import tencent.p583s1.outline;

/* renamed from: tencent.g.d */
/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a */
    public Random f9468a = new Random();

    /* renamed from: b */
    public final Map<Integer, String> f9469b = new HashMap();

    /* renamed from: c */
    public final Map<String, Integer> f9470c = new HashMap();

    /* renamed from: d */
    public final Map<String, C2066c> f9471d = new HashMap();

    /* renamed from: e */
    public ArrayList<String> f9472e = new ArrayList<>();

    /* renamed from: f */
    public final transient Map<String, C2065b<?>> f9473f = new HashMap();

    /* renamed from: g */
    public final Map<String, Object> f9474g = new HashMap();

    /* renamed from: h */
    public final Bundle f9475h = new Bundle();

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: tencent.g.d$a */
    /* loaded from: classes.dex */
    public class C2064a extends ActivityResultLauncher<I> {

        /* renamed from: a */
        public final /* synthetic */ String f9476a;

        /* renamed from: b */
        public final /* synthetic */ int f9477b;

        /* renamed from: c */
        public final /* synthetic */ ActivityResultContract f9478c;

        public C2064a(String str, int i, ActivityResultContract aVar) {
            this.f9476a = str;
            this.f9477b = i;
            this.f9478c = aVar;
        }

        @Override // tencent.p209g.ActivityResultLauncher
        /* renamed from: a */
        public void mo8524a() {
            ActivityResultRegistry.this.m8525c(this.f9476a);
        }
    }

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: tencent.g.d$b */
    /* loaded from: classes.dex */
    public static class C2065b<O> {

        /* renamed from: a */
        public final ActivityResultCallback<O> f9479a;

        /* renamed from: b */
        public final ActivityResultContract<?, O> f9480b;

        public C2065b(ActivityResultCallback<O> bVar, ActivityResultContract<?, O> aVar) {
            this.f9479a = bVar;
            this.f9480b = aVar;
        }
    }

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: tencent.g.d$c */
    /* loaded from: classes.dex */
    public static class C2066c {
    }

    /* renamed from: a */
    public final boolean m8527a(int i, int i2, Intent intent) {
        ActivityResultCallback<?> bVar;
        String str = this.f9469b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f9472e.remove(str);
        C2065b<?> bVar2 = this.f9473f.get(str);
        if (bVar2 == null || (bVar = bVar2.f9479a) == null) {
            this.f9474g.remove(str);
            this.f9475h.putParcelable(str, new ActivityResult(i2, intent));
            return true;
        }
        bVar.mo1024a(bVar2.f9480b.mo1022c(i2, intent));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final <I, O> ActivityResultLauncher<I> m8526b(String str, ActivityResultContract<I, O> aVar, ActivityResultCallback<O> bVar) {
        int i;
        Integer num = this.f9470c.get(str);
        if (num != null) {
            i = num.intValue();
        } else {
            int nextInt = this.f9468a.nextInt(2147418112);
            while (true) {
                i = nextInt + 65536;
                if (!this.f9469b.containsKey(Integer.valueOf(i))) {
                    break;
                }
                nextInt = this.f9468a.nextInt(2147418112);
            }
            this.f9469b.put(Integer.valueOf(i), str);
            this.f9470c.put(str, Integer.valueOf(i));
        }
        this.f9473f.put(str, new C2065b<>(bVar, aVar));
        if (this.f9474g.containsKey(str)) {
            Object obj = this.f9474g.get(str);
            this.f9474g.remove(str);
            bVar.mo1024a(obj);
        }
        ActivityResult aVar2 = (ActivityResult) this.f9475h.getParcelable(str);
        if (aVar2 != null) {
            this.f9475h.remove(str);
            bVar.mo1024a(aVar.mo1022c(aVar2.f9466a, aVar2.f9467b));
        }
        return new C2064a(str, i, aVar);
    }

    /* renamed from: c */
    public final void m8525c(String str) {
        Integer remove;
        if (!this.f9472e.contains(str) && (remove = this.f9470c.remove(str)) != null) {
            this.f9469b.remove(remove);
        }
        this.f9473f.remove(str);
        if (this.f9474g.containsKey(str)) {
            StringBuilder W = outline.m3643W("Dropping pending result for request ", str, ": ");
            W.append(this.f9474g.get(str));
            Log.w("ActivityResultRegistry", W.toString());
            this.f9474g.remove(str);
        }
        if (this.f9475h.containsKey(str)) {
            StringBuilder W2 = outline.m3643W("Dropping pending result for request ", str, ": ");
            W2.append(this.f9475h.getParcelable(str));
            Log.w("ActivityResultRegistry", W2.toString());
            this.f9475h.remove(str);
        }
        if (this.f9471d.get(str) != null) {
            throw null;
        }
    }
}
