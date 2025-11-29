package i.c.i;

import i.c.f;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* compiled from: BasicMarker.java */
/* loaded from: classes.dex */
public class b implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final long f12740c = 1803952589649545191L;

    /* renamed from: d  reason: collision with root package name */
    private static String f12741d = "[ ";

    /* renamed from: e  reason: collision with root package name */
    private static String f12742e = " ]";

    /* renamed from: f  reason: collision with root package name */
    private static String f12743f = ", ";

    /* renamed from: a  reason: collision with root package name */
    private final String f12744a;

    /* renamed from: b  reason: collision with root package name */
    private List<f> f12745b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str) {
        if (str != null) {
            this.f12744a = str;
            return;
        }
        throw new IllegalArgumentException("A marker name cannot be null");
    }

    @Override // i.c.f
    public synchronized boolean S() {
        boolean z;
        if (this.f12745b != null) {
            if (this.f12745b.size() > 0) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // i.c.f
    public boolean T() {
        return S();
    }

    @Override // i.c.f
    public synchronized boolean a(f fVar) {
        if (this.f12745b == null) {
            return false;
        }
        int size = this.f12745b.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (fVar.equals(this.f12745b.get(i2))) {
                this.f12745b.remove(i2);
                return true;
            }
        }
        return false;
    }

    @Override // i.c.f
    public boolean b(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("Other cannot be null");
        } else if (equals(fVar)) {
            return true;
        } else {
            if (!S()) {
                return false;
            }
            for (f fVar2 : this.f12745b) {
                if (fVar2.b(fVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // i.c.f
    public synchronized void c(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("A null value cannot be added to a Marker as reference.");
        } else if (!b(fVar)) {
            if (!fVar.b(this)) {
                if (this.f12745b == null) {
                    this.f12745b = new Vector();
                }
                this.f12745b.add(fVar);
            }
        }
    }

    @Override // i.c.f
    public boolean contains(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Other cannot be null");
        } else if (this.f12744a.equals(str)) {
            return true;
        } else {
            if (!S()) {
                return false;
            }
            for (f fVar : this.f12745b) {
                if (fVar.contains(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // i.c.f
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof f)) {
            return this.f12744a.equals(((f) obj).getName());
        }
        return false;
    }

    @Override // i.c.f
    public String getName() {
        return this.f12744a;
    }

    @Override // i.c.f
    public int hashCode() {
        return this.f12744a.hashCode();
    }

    @Override // i.c.f
    public synchronized Iterator<f> iterator() {
        if (this.f12745b != null) {
            return this.f12745b.iterator();
        }
        return Collections.emptyList().iterator();
    }

    public String toString() {
        if (!S()) {
            return getName();
        }
        Iterator<f> it = iterator();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ');
        sb.append(f12741d);
        while (it.hasNext()) {
            sb.append(it.next().getName());
            if (it.hasNext()) {
                sb.append(f12743f);
            }
        }
        sb.append(f12742e);
        return sb.toString();
    }
}
