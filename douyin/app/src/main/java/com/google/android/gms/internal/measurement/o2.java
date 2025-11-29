package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.m2;
import com.google.android.gms.internal.measurement.o2;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class o2<MessageType extends m2<MessageType, BuilderType>, BuilderType extends o2<MessageType, BuilderType>> implements k5 {
    public abstract BuilderType a(h3 h3Var, q3 q3Var) throws IOException;

    protected abstract BuilderType a(MessageType messagetype);

    public BuilderType a(byte[] bArr, int i, int i2) throws zzfo {
        try {
            h3 a2 = h3.a(bArr, 0, i2, false);
            a(a2, q3.a());
            a2.a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(a("byte array"), e2);
        }
    }

    /* renamed from: g */
    public abstract BuilderType clone();

    public BuilderType a(byte[] bArr, int i, int i2, q3 q3Var) throws zzfo {
        try {
            h3 a2 = h3.a(bArr, 0, i2, false);
            a(a2, q3Var);
            a2.a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(a("byte array"), e2);
        }
    }

    private final String a(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 60 + String.valueOf(str).length());
        sb.append("Reading ");
        sb.append(name);
        sb.append(" from a ");
        sb.append(str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.k5
    public final /* synthetic */ k5 a(l5 l5Var) {
        if (b().getClass().isInstance(l5Var)) {
            return a((o2<MessageType, BuilderType>) ((m2) l5Var));
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.k5
    public final /* synthetic */ k5 a(byte[] bArr, q3 q3Var) throws zzfo {
        return a(bArr, 0, bArr.length, q3Var);
    }

    @Override // com.google.android.gms.internal.measurement.k5
    public final /* synthetic */ k5 a(byte[] bArr) throws zzfo {
        return a(bArr, 0, bArr.length);
    }
}
