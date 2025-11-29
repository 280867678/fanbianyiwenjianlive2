package a.t;

import android.view.View;
import b.a.a.a.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    public View f1454b;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f1453a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<j> f1455c = new ArrayList<>();

    @Deprecated
    public r() {
    }

    public r(View view) {
        this.f1454b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f1454b == rVar.f1454b && this.f1453a.equals(rVar.f1453a);
    }

    public int hashCode() {
        return this.f1453a.hashCode() + (this.f1454b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder i = a.i("TransitionValues@");
        i.append(Integer.toHexString(hashCode()));
        i.append(":\n");
        String e2 = a.e(i.toString() + "    view = " + this.f1454b + "\n", "    values:");
        for (String str : this.f1453a.keySet()) {
            e2 = e2 + "    " + str + ": " + this.f1453a.get(str) + "\n";
        }
        return e2;
    }
}
