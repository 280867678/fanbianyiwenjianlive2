package tencent.p558r7;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p279i7.C2386e;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.w3 */
/* loaded from: classes.dex */
public final class RunnableC5032w3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19501a;

    /* renamed from: b */
    public final /* synthetic */ String f19502b;

    /* renamed from: c */
    public final /* synthetic */ Object f19503c;

    /* renamed from: d */
    public final /* synthetic */ Object f19504d;

    /* renamed from: e */
    public final /* synthetic */ Object f19505e;

    /* renamed from: f */
    public final /* synthetic */ C5068z3 f19506f;

    public RunnableC5032w3(C5068z3 z3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f19506f = z3Var;
        this.f19501a = i;
        this.f19502b = str;
        this.f19503c = obj;
        this.f19504d = obj2;
        this.f19505e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4925n4 t = this.f19506f.f18755a.m4158t();
        if (t.m4273n()) {
            C5068z3 z3Var = this.f19506f;
            if (z3Var.f19575c == 0) {
                C4836g gVar = z3Var.f18755a.f18955g;
                if (gVar.f18851d == null) {
                    synchronized (gVar) {
                        if (gVar.f18851d == null) {
                            ApplicationInfo applicationInfo = gVar.f18755a.f18949a.getApplicationInfo();
                            String a = C2386e.m8130a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                gVar.f18851d = Boolean.valueOf(str != null && str.equals(a));
                            }
                            if (gVar.f18851d == null) {
                                gVar.f18851d = Boolean.TRUE;
                                gVar.f18755a.mo4174d().f19578f.m3909a("My process not in the list of running processes");
                            }
                        }
                    }
                }
                if (gVar.f18851d.booleanValue()) {
                    C5068z3 z3Var2 = this.f19506f;
                    C4776b bVar = z3Var2.f18755a.f18954f;
                    z3Var2.f19575c = 'C';
                } else {
                    C5068z3 z3Var3 = this.f19506f;
                    C4776b bVar2 = z3Var3.f18755a.f18954f;
                    z3Var3.f19575c = 'c';
                }
            }
            C5068z3 z3Var4 = this.f19506f;
            if (z3Var4.f19576d < 0) {
                z3Var4.f18755a.f18955g.m4246q();
                z3Var4.f19576d = 61000L;
            }
            char charAt = "01VDIWEA?".charAt(this.f19501a);
            C5068z3 z3Var5 = this.f19506f;
            char c = z3Var5.f19575c;
            long j = z3Var5.f19576d;
            String u = C5068z3.m3889u(true, this.f19502b, this.f19503c, this.f19504d, this.f19505e);
            StringBuilder sb = new StringBuilder();
            sb.append("2");
            sb.append(charAt);
            sb.append(c);
            sb.append(j);
            String M = outline.m3653M(sb, ":", u);
            if (M.length() > 1024) {
                M = this.f19502b.substring(0, 1024);
            }
            C4901l4 l4Var = t.f19212d;
            if (l4Var != null) {
                l4Var.f19054e.mo4266h();
                if (l4Var.f19054e.m4051o().getLong(l4Var.f19050a, 0L) == 0) {
                    l4Var.m4116a();
                }
                if (M == null) {
                    M = "";
                }
                long j2 = l4Var.f19054e.m4051o().getLong(l4Var.f19051b, 0L);
                if (j2 <= 0) {
                    SharedPreferences.Editor edit = l4Var.f19054e.m4051o().edit();
                    edit.putString(l4Var.f19052c, M);
                    edit.putLong(l4Var.f19051b, 1L);
                    edit.apply();
                    return;
                }
                long nextLong = l4Var.f19054e.f18755a.m4178A().m3987t().nextLong();
                long j3 = j2 + 1;
                long j4 = RecyclerView.FOREVER_NS / j3;
                SharedPreferences.Editor edit2 = l4Var.f19054e.m4051o().edit();
                if ((RecyclerView.FOREVER_NS & nextLong) < j4) {
                    edit2.putString(l4Var.f19052c, M);
                }
                edit2.putLong(l4Var.f19051b, j3);
                edit2.apply();
                return;
            }
            return;
        }
        Log.println(6, this.f19506f.m3887w(), "Persisted config not initialized. Not logging error/warn");
    }
}
