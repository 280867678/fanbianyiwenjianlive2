package tencent.p146e;

import androidx.activity.ComponentActivity;
import tencent.p209g.ActivityResultCallback;
import tencent.p209g.ActivityResultRegistry;
import tencent.p240h.ActivityResultContract;

/* renamed from: tencent.e.b */
/* loaded from: classes.dex */
public class ComponentActivity implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f8104a;

    /* renamed from: b */
    public final /* synthetic */ ActivityResultContract.C2217a f8105b;
    public final /* synthetic */ ComponentActivity.C0015b this$1;

    public ComponentActivity(ComponentActivity.C0015b bVar, int i, ActivityResultContract.C2217a aVar) {
        this.this$1 = bVar;
        this.f8104a = i;
        this.f8105b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActivityResultCallback<?> bVar;
        ComponentActivity.C0015b bVar2 = this.this$1;
        int i = this.f8104a;
        Object obj = this.f8105b.f10027a;
        String str = bVar2.f9469b.get(Integer.valueOf(i));
        if (str != null) {
            bVar2.f9472e.remove(str);
            ActivityResultRegistry.C2065b<?> bVar3 = bVar2.f9473f.get(str);
            if (bVar3 == null || (bVar = bVar3.f9479a) == null) {
                bVar2.f9475h.remove(str);
                bVar2.f9474g.put(str, obj);
                return;
            }
            bVar.mo1024a(obj);
        }
    }
}
