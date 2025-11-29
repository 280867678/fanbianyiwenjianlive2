package tencent.p086c3;

import java.security.MessageDigest;
import java.util.Objects;
import tencent.p212g2.Key;
import tencent.p583s1.outline;

/* renamed from: tencent.c3.b */
/* loaded from: classes.dex */
public final class ObjectKey implements Key {

    /* renamed from: b */
    public final Object f6496b;

    public ObjectKey(Object obj) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f6496b = obj;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
        messageDigest.update(this.f6496b.toString().getBytes(Key.f9601a));
    }

    @Override // tencent.p212g2.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f6496b.equals(((ObjectKey) obj).f6496b);
        }
        return false;
    }

    @Override // tencent.p212g2.Key
    public int hashCode() {
        return this.f6496b.hashCode();
    }

    public String toString() {
        return outline.m3655K(outline.m3646T("ObjectKey{object="), this.f6496b, '}');
    }
}
