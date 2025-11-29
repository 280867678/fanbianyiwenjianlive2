package tencent.p186f7;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.i */
/* loaded from: classes.dex */
public final class C1883i {

    /* renamed from: a */
    public final List<String> f9009a = new ArrayList();

    /* renamed from: b */
    public final Object f9010b;

    public C1883i(Object obj) {
        Objects.requireNonNull(obj, "null reference");
        this.f9010b = obj;
    }

    /* renamed from: a */
    public C1883i m8668a(String str, Object obj) {
        List<String> list = this.f9009a;
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(str.length() + 1 + valueOf.length());
        sb.append(str);
        sb.append("=");
        sb.append(valueOf);
        list.add(sb.toString());
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.f9010b.getClass().getSimpleName());
        sb.append('{');
        int size = this.f9009a.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.f9009a.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
