package defpackage;

import java.util.ArrayList;

/* compiled from: Animator.java */
/* renamed from: uh  reason: default package */
/* loaded from: classes.dex */
public abstract class uh implements Cloneable {
    ArrayList<a> a = null;

    /* compiled from: Animator.java */
    /* renamed from: uh$a */
    /* loaded from: classes.dex */
    public interface a {
        void a(uh uhVar);

        void b(uh uhVar);

        void c(uh uhVar);

        void d(uh uhVar);
    }

    public void a(a aVar) {
        if (this.a == null) {
            this.a = new ArrayList<>();
        }
        this.a.add(aVar);
    }

    public void cancel() {
    }

    public uh clone() {
        try {
            uh uhVar = (uh) super.clone();
            if (this.a != null) {
                ArrayList<a> arrayList = this.a;
                uhVar.a = new ArrayList<>();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    uhVar.a.add(arrayList.get(i));
                }
            }
            return uhVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
