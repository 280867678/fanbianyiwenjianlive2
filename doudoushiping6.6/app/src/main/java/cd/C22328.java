package cd;

import android.content.Context;
import com.cloudinject.feature.ann.Dex2C;
import java.io.File;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* renamed from: cd.̖̖̖̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22328 {

    /* renamed from: ̖̙̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private static C22328 f67908;

    /* renamed from: ̖̖̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private Context f67909;

    /* renamed from: ̙̖̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    private Map<String, C22322> f67910 = new Hashtable();

    /* renamed from: ̖̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    public static C22328 m72615() {
        if (f67908 == null) {
            synchronized (C22328.class) {
                if (f67908 == null) {
                    f67908 = new C22328();
                }
            }
        }
        return f67908;
    }

    public void init(Context context) {
        this.f67909 = context;
    }

    /* renamed from: ̙̖ */
    public C22322 m69657(File file) throws Exception {
        C22322 r0 = new C22322(this.f67909, file);
        this.f67910.put(r0.m72610(), r0);
        return r0;
    }

    /* renamed from: ̖̖̖̙  reason: not valid java name and contains not printable characters */
    public C22322 m72616(String str) {
        return this.f67910.get(str);
    }
}
