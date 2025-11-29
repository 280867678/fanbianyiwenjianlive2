package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgf;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzgf<MessageType extends zzgd<MessageType, BuilderType>, BuilderType extends zzgf<MessageType, BuilderType>> implements zzjf {
    /* renamed from: a */
    public abstract BuilderType mo23568a(MessageType messagetype);

    /* renamed from: a */
    public abstract BuilderType mo23567a(zzgy zzgyVar, zzhi zzhiVar) throws IOException;

    /* renamed from: a */
    public BuilderType mo23564a(byte[] bArr, int i, int i2) throws zzig {
        try {
            zzgy a = zzgy.m23762a(bArr, 0, i2, false);
            mo23567a(a, zzhi.m23624a());
            a.mo23752a(0);
            return this;
        } catch (zzig e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(mo23810a("byte array"), e2);
        }
    }

    /* renamed from: h */
    public abstract BuilderType clone();

    /* renamed from: a */
    public BuilderType mo23563a(byte[] bArr, int i, int i2, zzhi zzhiVar) throws zzig {
        try {
            zzgy a = zzgy.m23762a(bArr, 0, i2, false);
            mo23567a(a, zzhiVar);
            a.mo23752a(0);
            return this;
        } catch (zzig e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(mo23810a("byte array"), e2);
        }
    }

    /* renamed from: a */
    public final String mo23810a(String str) {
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
    @Override // com.google.android.gms.internal.measurement.zzjf
    /* renamed from: a */
    public final /* synthetic */ zzjf mo23470a(zzjg zzjgVar) {
        if (mo23456c().getClass().isInstance(zzjgVar)) {
            return mo23568a((zzgf<MessageType, BuilderType>) ((zzgd) zzjgVar));
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.zzjf
    /* renamed from: a */
    public final /* synthetic */ zzjf mo23468a(byte[] bArr, zzhi zzhiVar) throws zzig {
        return mo23563a(bArr, 0, bArr.length, zzhiVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjf
    /* renamed from: a */
    public final /* synthetic */ zzjf mo23469a(byte[] bArr) throws zzig {
        return mo23564a(bArr, 0, bArr.length);
    }
}
