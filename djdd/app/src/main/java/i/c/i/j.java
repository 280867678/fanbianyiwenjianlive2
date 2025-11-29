package i.c.i;

import i.c.c;
import i.c.d;
import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NamedLoggerBase.java */
/* loaded from: classes.dex */
public abstract class j implements c, Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static final long f12756b = 7535258609338176893L;

    /* renamed from: a  reason: collision with root package name */
    protected String f12757a;

    protected Object f() throws ObjectStreamException {
        return d.a(getName());
    }

    @Override // i.c.c
    public String getName() {
        return this.f12757a;
    }
}
