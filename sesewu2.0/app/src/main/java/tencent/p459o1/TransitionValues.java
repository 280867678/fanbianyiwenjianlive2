package tencent.p459o1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: tencent.o1.p */
/* loaded from: classes.dex */
public class TransitionValues {

    /* renamed from: b */
    public View f15398b;

    /* renamed from: a */
    public final Map<String, Object> f15397a = new HashMap();

    /* renamed from: c */
    public final ArrayList<AbstractC3628h> f15399c = new ArrayList<>();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues pVar = (TransitionValues) obj;
        return this.f15398b == pVar.f15398b && this.f15397a.equals(pVar.f15397a);
    }

    public int hashCode() {
        return this.f15397a.hashCode() + (this.f15398b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TransitionValues@");
        T.append(Integer.toHexString(hashCode()));
        T.append(":\n");
        StringBuilder V = outline.m3644V(T.toString(), "    view = ");
        V.append(this.f15398b);
        V.append("\n");
        String D = outline.m3662D(V.toString(), "    values:");
        for (String str : this.f15397a.keySet()) {
            D = D + "    " + str + ": " + this.f15397a.get(str) + "\n";
        }
        return D;
    }

    public TransitionValues(View view) {
        this.f15398b = view;
    }
}
