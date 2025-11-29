package org.xutils.view;

/* renamed from: org.xutils.view.b */
/* loaded from: classes.dex */
final class C21619b {

    /* renamed from: a */
    public int f67107a;

    /* renamed from: b */
    public int f67108b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21619b bVar = (C21619b) obj;
        return this.f67107a == bVar.f67107a && this.f67108b == bVar.f67108b;
    }

    public int hashCode() {
        return (this.f67107a * 31) + this.f67108b;
    }
}
