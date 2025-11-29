package defpackage;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: PropertyValuesHolder.java */
/* renamed from: ai  reason: default package */
/* loaded from: classes.dex */
public class ai implements Cloneable {
    private static final bi f = new xh();
    private static final bi g = new vh();
    String a;
    protected di b;
    Class c;
    zh d;
    private bi e;

    static {
        Class cls = Integer.TYPE;
        Class[] clsArr = {Float.TYPE, Float.class, Double.TYPE, cls, Double.class, Integer.class};
        Class cls2 = Double.TYPE;
        Class[] clsArr2 = {cls, Integer.class, Float.TYPE, cls2, Float.class, Double.class};
        Class[] clsArr3 = {cls2, Double.class, Float.TYPE, Integer.TYPE, Float.class, Integer.class};
        new HashMap();
        new HashMap();
    }

    public static ai a(String str, float... fArr) {
        return new b(str, fArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.e == null) {
            Class cls = this.c;
            this.e = cls == Integer.class ? f : cls == Float.class ? g : null;
        }
        bi biVar = this.e;
        if (biVar != null) {
            this.d.a(biVar);
        }
    }

    public String toString() {
        return this.a + ": " + this.d.toString();
    }

    /* compiled from: PropertyValuesHolder.java */
    /* renamed from: ai$b */
    /* loaded from: classes.dex */
    static class b extends ai {
        wh h;

        public b(String str, float... fArr) {
            super(str);
            a(fArr);
        }

        @Override // defpackage.ai
        public void a(float... fArr) {
            ai.super.a(fArr);
            this.h = (wh) this.d;
        }

        @Override // defpackage.ai
        void a(float f) {
            this.h.b(f);
        }

        @Override // defpackage.ai
        public b clone() {
            b bVar = (b) ai.super.clone();
            bVar.h = (wh) bVar.d;
            return bVar;
        }
    }

    private ai(String str) {
        this.d = null;
        new ReentrantReadWriteLock();
        this.a = str;
    }

    public void a(float... fArr) {
        this.c = Float.TYPE;
        this.d = zh.a(fArr);
    }

    public ai clone() {
        try {
            ai aiVar = (ai) super.clone();
            aiVar.a = this.a;
            aiVar.b = this.b;
            aiVar.d = this.d.clone();
            aiVar.e = this.e;
            return aiVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f2) {
        this.d.a(f2);
    }

    public String a() {
        return this.a;
    }
}
