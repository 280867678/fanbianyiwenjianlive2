package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TransitionValues {

    /* renamed from: b */
    public View f6136b;

    /* renamed from: a */
    public final Map<String, Object> f6135a = new HashMap();

    /* renamed from: c */
    public final ArrayList<Transition> f6137c = new ArrayList<>();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.f6136b == transitionValues.f6136b && this.f6135a.equals(transitionValues.f6135a);
    }

    public int hashCode() {
        return (this.f6136b.hashCode() * 31) + this.f6135a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6136b + "\n") + "    values:";
        for (String str2 : this.f6135a.keySet()) {
            str = str + "    " + str2 + ": " + this.f6135a.get(str2) + "\n";
        }
        return str;
    }

    public TransitionValues(@NonNull View view) {
        this.f6136b = view;
    }
}
