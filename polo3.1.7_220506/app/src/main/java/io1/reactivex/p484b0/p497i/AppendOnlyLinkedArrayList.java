package io1.reactivex.p484b0.p497i;

import io.reactivex.internal.util.NotificationLite;
import io1.reactivex.Observer;
import io1.reactivex.functions.AbstractC6140j;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.i.a */
/* loaded from: classes2.dex */
public class AppendOnlyLinkedArrayList<T> {

    /* renamed from: a */
    public final int f20761a;

    /* renamed from: b */
    public final Object[] f20762b;

    /* renamed from: c */
    public Object[] f20763c;

    /* renamed from: d */
    public int f20764d;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: f.a.b0.i.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6200a<T> extends AbstractC6140j<T> {
        @Override // p481f.p482a.p483a0.AbstractC6140j
        boolean test(T t);
    }

    public AppendOnlyLinkedArrayList(int i) {
        this.f20761a = i;
        this.f20762b = new Object[i + 1];
        this.f20763c = this.f20762b;
    }

    /* renamed from: a */
    public void m630a(T t) {
        int i = this.f20761a;
        int i2 = this.f20764d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f20763c[i] = objArr;
            this.f20763c = objArr;
            i2 = 0;
        }
        this.f20763c[i2] = t;
        this.f20764d = i2 + 1;
    }

    /* renamed from: b */
    public void m629b(T t) {
        this.f20762b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0018, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m633a(AbstractC6200a<? super T> aVar) {
        int i = this.f20761a;
        for (Object[] objArr = this.f20762b; objArr != null; objArr = objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else if (aVar.test(obj)) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean m631a(Subscriber<? super U> bVar) {
        Object[] objArr = this.f20762b;
        int i = this.f20761a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                } else if (NotificationLite.acceptFull(objArr2, bVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean m632a(Observer<? super U> rVar) {
        Object[] objArr = this.f20762b;
        int i = this.f20761a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                } else if (NotificationLite.acceptFull(objArr2, rVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }
}
