package tencent.p052b1;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: tencent.b1.t */
/* loaded from: classes.dex */
public class ViewModelStore {

    /* renamed from: a */
    public final HashMap<String, ViewModel> f5715a = new HashMap<>();

    /* renamed from: a */
    public final void m9795a() {
        for (ViewModel pVar : this.f5715a.values()) {
            Map<String, Object> map = pVar.f5714a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : pVar.f5714a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                }
            }
            pVar.mo1012a();
        }
        this.f5715a.clear();
    }
}
