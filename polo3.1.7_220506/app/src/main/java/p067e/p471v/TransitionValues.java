package p067e.p471v;

import android.support.p001v4.util.ArrayMap;
import android.view.View;
import com.tencent.qcloud.core.util.IOUtils;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: e.v.e */
/* loaded from: classes2.dex */
public class TransitionValues {

    /* renamed from: a */
    public View f20428a;

    /* renamed from: b */
    public final Map<String, Object> f20429b = new ArrayMap();

    /* renamed from: c */
    public final ArrayList<Transition> f20430c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues eVar = (TransitionValues) obj;
        return this.f20428a == eVar.f20428a && this.f20429b.equals(eVar.f20429b);
    }

    public int hashCode() {
        return (this.f20428a.hashCode() * 31) + this.f20429b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f20428a + IOUtils.LINE_SEPARATOR_UNIX) + "    values:";
        for (String str2 : this.f20429b.keySet()) {
            str = str + "    " + str2 + ": " + this.f20429b.get(str2) + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return str;
    }
}
