package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3141cm;
import com.google.android.gms.internal.measurement.AbstractC3143co;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cm */
/* loaded from: classes.dex */
public abstract class AbstractC3141cm<MessageType extends AbstractC3141cm<MessageType, BuilderType>, BuilderType extends AbstractC3143co<MessageType, BuilderType>> implements AbstractC3228fl {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.measurement.AbstractC3228fl
    /* renamed from: ag */
    public final zzdu mo17897ag() {
        try {
            C3159dd b = zzdu.m16693b(mo17896am());
            mo17898a(b.m18092b());
            return b.m18093a();
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + String.valueOf("ByteString").length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* renamed from: ah */
    public final byte[] m18119ah() {
        try {
            byte[] bArr = new byte[mo17896am()];
            zzen a = zzen.m16682a(bArr);
            mo17898a(a);
            a.m16681b();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + String.valueOf("byte array").length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ai */
    public int mo17990ai() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo17984c(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T> void m18120a(Iterable<T> iterable, List<? super T> list) {
        C3195ef.m17958a(iterable);
        if (iterable instanceof AbstractC3208es) {
            List<?> n_ = ((AbstractC3208es) iterable).mo17655n_();
            AbstractC3208es esVar = (AbstractC3208es) list;
            int size = list.size();
            for (Object obj : n_) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(esVar.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = esVar.size() - 1; size2 >= size; size2--) {
                        esVar.remove(size2);
                    }
                    throw new NullPointerException(sb2);
                } else if (obj instanceof zzdu) {
                    esVar.mo17658a((zzdu) obj);
                } else {
                    esVar.add((String) obj);
                }
            }
        } else if (iterable instanceof AbstractC3241fy) {
            list.addAll((Collection) iterable);
        } else {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size3 = list.size();
            for (T t : iterable) {
                if (t == null) {
                    StringBuilder sb3 = new StringBuilder(37);
                    sb3.append("Element at index ");
                    sb3.append(list.size() - size3);
                    sb3.append(" is null.");
                    String sb4 = sb3.toString();
                    for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                        list.remove(size4);
                    }
                    throw new NullPointerException(sb4);
                }
                list.add(t);
            }
        }
    }
}
