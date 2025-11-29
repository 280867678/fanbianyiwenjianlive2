package e.v;

import android.support.v4.util.ArrayMap;
import android.view.View;
import com.tencent.qcloud.core.util.IOUtils;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public View f14165a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, Object> f14166b = new ArrayMap();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<Transition> f14167c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f14165a == eVar.f14165a && this.f14166b.equals(eVar.f14166b);
    }

    public int hashCode() {
        return (this.f14165a.hashCode() * 31) + this.f14166b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f14165a + IOUtils.LINE_SEPARATOR_UNIX) + "    values:";
        for (String str2 : this.f14166b.keySet()) {
            str = str + "    " + str2 + ": " + this.f14166b.get(str2) + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return str;
    }
}
