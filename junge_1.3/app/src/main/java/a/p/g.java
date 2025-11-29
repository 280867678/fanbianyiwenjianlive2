package a.p;

import a.n.p;
import a.n.q;
import a.n.s;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes.dex */
public class g extends p {

    /* renamed from: c  reason: collision with root package name */
    public static final q f1187c = new a();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap<UUID, s> f1188b = new HashMap<>();

    /* loaded from: classes.dex */
    public static class a implements q {
    }

    @Override // a.n.p
    public void a() {
        for (UUID uuid : this.f1188b.keySet()) {
            s remove = this.f1188b.remove(uuid);
            if (remove != null) {
                remove.a();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<UUID> it = this.f1188b.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
