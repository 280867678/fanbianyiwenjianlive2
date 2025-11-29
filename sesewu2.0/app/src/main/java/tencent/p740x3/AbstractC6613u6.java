package tencent.p740x3;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONException;

/* renamed from: tencent.x3.u6 */
/* loaded from: classes.dex */
public abstract class AbstractC6613u6 implements AbstractC6642w6 {

    /* renamed from: c */
    public AbstractC6601t6 f24675c;

    /* renamed from: a */
    public long f24673a = System.currentTimeMillis();

    /* renamed from: b */
    public long f24674b = SystemClock.elapsedRealtime();

    /* renamed from: d */
    public boolean f24676d = true;

    public AbstractC6613u6(AbstractC6601t6 t6Var) {
        this.f24675c = t6Var;
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: b */
    public final String mo1493b() {
        try {
            return this.f24675c.mo1463a().toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: c */
    public final long mo1492c() {
        return this.f24673a;
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: d */
    public final byte mo1491d() {
        return (byte) ((!this.f24676d ? 1 : 0) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: e */
    public final boolean mo1490e() {
        return this.f24676d;
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: f */
    public final AbstractC6601t6 mo1489f() {
        return this.f24675c;
    }

    @Override // tencent.p740x3.AbstractC6642w6
    /* renamed from: g */
    public final long mo1488g() {
        return this.f24674b;
    }
}
