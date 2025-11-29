package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: BaseAnimatableValue.java */
/* renamed from: m1  reason: default package */
/* loaded from: classes.dex */
abstract class m1<V, O> implements l1<V, O> {
    final List<e3<V>> a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(V v) {
        this(Collections.singletonList(new e3(v)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(List<e3<V>> list) {
        this.a = list;
    }
}
