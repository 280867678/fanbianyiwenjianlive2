package android.support.p014d;

import android.view.View;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: android.support.d.s */
/* loaded from: classes.dex */
public class TransitionValues {

    /* renamed from: b */
    public View f807b;

    /* renamed from: a */
    public final Map<String, Object> f806a = new HashMap();

    /* renamed from: c */
    final ArrayList<Transition> f808c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues sVar = (TransitionValues) obj;
        return this.f807b == sVar.f807b && this.f806a.equals(sVar.f806a);
    }

    public int hashCode() {
        return (this.f807b.hashCode() * 31) + this.f806a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f807b + IOUtils.LINE_SEPARATOR_UNIX) + "    values:";
        for (String str2 : this.f806a.keySet()) {
            str = str + "    " + str2 + ": " + this.f806a.get(str2) + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return str;
    }
}
