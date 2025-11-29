package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3504cm;
import com.google.android.gms.internal.measurement.AbstractC3506co;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.co */
/* loaded from: classes.dex */
public abstract class AbstractC3506co<MessageType extends AbstractC3504cm<MessageType, BuilderType>, BuilderType extends AbstractC3506co<MessageType, BuilderType>> implements AbstractC3590fk {
    /* renamed from: a */
    protected abstract BuilderType mo20568a(MessageType messagetype);

    /* renamed from: a */
    public abstract BuilderType mo20567a(AbstractC3526dh dhVar, C3535dq dqVar) throws IOException;

    /* renamed from: o */
    public abstract BuilderType clone();

    /* renamed from: a */
    public BuilderType mo20564a(byte[] bArr, int i, int i2) throws zzfo {
        try {
            AbstractC3526dh a = AbstractC3526dh.m20672a(bArr, 0, i2, false);
            mo20567a(a, C3535dq.m20624a());
            a.mo20667a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m20703a("byte array"), e2);
        }
    }

    /* renamed from: a */
    public BuilderType mo20563a(byte[] bArr, int i, int i2, C3535dq dqVar) throws zzfo {
        try {
            AbstractC3526dh a = AbstractC3526dh.m20672a(bArr, 0, i2, false);
            mo20567a(a, dqVar);
            a.mo20667a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m20703a("byte array"), e2);
        }
    }

    /* renamed from: a */
    private final String m20703a(String str) {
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
    @Override // com.google.android.gms.internal.measurement.AbstractC3590fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3590fk mo20488a(AbstractC3591fl flVar) {
        if (mo20473as().getClass().isInstance(flVar)) {
            return mo20568a((AbstractC3506co<MessageType, BuilderType>) ((AbstractC3504cm) flVar));
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3590fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3590fk mo20486a(byte[] bArr, C3535dq dqVar) throws zzfo {
        return mo20563a(bArr, 0, bArr.length, dqVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3590fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3590fk mo20487a(byte[] bArr) throws zzfo {
        return mo20564a(bArr, 0, bArr.length);
    }
}
