package cn.jpush.android.p146f;

import android.annotation.TargetApi;
import java.util.Objects;

/* renamed from: cn.jpush.android.f.b */
/* loaded from: classes.dex */
public final class C1361b {

    /* renamed from: a */
    public String f6752a;

    /* renamed from: b */
    public long f6753b;

    public C1361b(String str, long j) {
        this.f6752a = str;
        this.f6753b = j;
    }

    @TargetApi(19)
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C1361b bVar = (C1361b) obj;
            if (this.f6753b == bVar.f6753b && Objects.equals(this.f6752a, bVar.f6752a)) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(19)
    public final int hashCode() {
        return Objects.hash(this.f6752a, Long.valueOf(this.f6753b));
    }
}
