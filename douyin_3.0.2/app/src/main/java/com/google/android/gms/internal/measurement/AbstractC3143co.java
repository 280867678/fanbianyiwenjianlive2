package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3141cm;
import com.google.android.gms.internal.measurement.AbstractC3143co;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.co */
/* loaded from: classes.dex */
public abstract class AbstractC3143co<MessageType extends AbstractC3141cm<MessageType, BuilderType>, BuilderType extends AbstractC3143co<MessageType, BuilderType>> implements AbstractC3227fk {
    /* renamed from: a */
    protected abstract BuilderType mo17983a(MessageType messagetype);

    /* renamed from: a */
    public abstract BuilderType mo17982a(AbstractC3163dh dhVar, C3172dq dqVar) throws IOException;

    /* renamed from: o */
    public abstract BuilderType clone();

    /* renamed from: a */
    public BuilderType mo17979a(byte[] bArr, int i, int i2) throws zzfo {
        try {
            AbstractC3163dh a = AbstractC3163dh.m18087a(bArr, 0, i2, false);
            mo17982a(a, C3172dq.m18039a());
            a.mo18082a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m18118a("byte array"), e2);
        }
    }

    /* renamed from: a */
    public BuilderType mo17978a(byte[] bArr, int i, int i2, C3172dq dqVar) throws zzfo {
        try {
            AbstractC3163dh a = AbstractC3163dh.m18087a(bArr, 0, i2, false);
            mo17982a(a, dqVar);
            a.mo18082a(0);
            return this;
        } catch (zzfo e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(m18118a("byte array"), e2);
        }
    }

    /* renamed from: a */
    private final String m18118a(String str) {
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
    @Override // com.google.android.gms.internal.measurement.AbstractC3227fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3227fk mo17903a(AbstractC3228fl flVar) {
        if (mo17888as().getClass().isInstance(flVar)) {
            return mo17983a((AbstractC3143co<MessageType, BuilderType>) ((AbstractC3141cm) flVar));
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3227fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3227fk mo17901a(byte[] bArr, C3172dq dqVar) throws zzfo {
        return mo17978a(bArr, 0, bArr.length, dqVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3227fk
    /* renamed from: a */
    public final /* synthetic */ AbstractC3227fk mo17902a(byte[] bArr) throws zzfo {
        return mo17979a(bArr, 0, bArr.length);
    }
}
