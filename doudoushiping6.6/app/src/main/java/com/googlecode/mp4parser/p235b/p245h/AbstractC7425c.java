package com.googlecode.mp4parser.p235b.p245h;

import com.googlecode.mp4parser.p248c.C7435a;
import com.p117c.p118a.C3926e;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.b.h.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7425c {

    /* renamed from: a */
    protected static Map<UUID, Class<? extends AbstractC7425c>> f24743a = new HashMap();

    /* renamed from: a */
    public abstract UUID mo45236a();

    /* renamed from: a */
    public abstract void mo45235a(ByteBuffer byteBuffer);

    /* renamed from: b */
    public abstract ByteBuffer mo45233b();

    public boolean equals(Object obj) {
        throw new RuntimeException("somebody called equals on me but that's not supposed to happen.");
    }

    /* renamed from: a */
    public static AbstractC7425c m45281a(UUID uuid, ByteBuffer byteBuffer) {
        AbstractC7425c newInstance;
        Class<? extends AbstractC7425c> cls = f24743a.get(uuid);
        if (cls != null) {
            try {
                newInstance = cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(e2);
            }
        } else {
            newInstance = null;
        }
        if (newInstance == null) {
            newInstance = new C7435a();
        }
        newInstance.mo45235a(byteBuffer);
        return newInstance;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ProtectionSpecificHeader");
        sb.append("{data=");
        ByteBuffer duplicate = mo45233b().duplicate();
        duplicate.rewind();
        byte[] bArr = new byte[duplicate.limit()];
        duplicate.get(bArr);
        sb.append(C3926e.m57290a(bArr));
        sb.append('}');
        return sb.toString();
    }
}
