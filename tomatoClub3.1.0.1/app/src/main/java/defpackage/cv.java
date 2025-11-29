package defpackage;

/* compiled from: UpdateThread.java */
/* renamed from: cv  reason: default package */
/* loaded from: classes2.dex */
public class cv extends Thread {
    volatile boolean a;

    public cv(String str) {
        super(str);
    }

    public boolean a() {
        return this.a;
    }

    public void b() {
        this.a = true;
    }
}
