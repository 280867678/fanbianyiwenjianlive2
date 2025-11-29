package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzgd<MessageType extends zzgd<MessageType, BuilderType>, BuilderType extends zzgf<MessageType, BuilderType>> implements zzjg {
    public int zza = 0;

    /* renamed from: a */
    public void mo23583a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    /* renamed from: d */
    public final zzgm mo23465d() {
        try {
            zzgu c = zzgm.m23779c(mo23464e());
            mo23466a(c.m23775b());
            return c.m23776a();
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* renamed from: h */
    public final byte[] m23811h() {
        try {
            byte[] bArr = new byte[mo23464e()];
            zzhf a = zzhf.m23704a(bArr);
            mo23466a(a);
            a.m23703b();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* renamed from: i */
    public int mo23574i() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static <T> void m23812a(Iterable<T> iterable, List<? super T> list) {
        zzhx.m23543a(iterable);
        if (iterable instanceof zzin) {
            List<?> l = ((zzin) iterable).mo23226l();
            zzin zzinVar = (zzin) list;
            int size = list.size();
            for (Object obj : l) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(zzinVar.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = zzinVar.size() - 1; size2 >= size; size2--) {
                        zzinVar.remove(size2);
                    }
                    throw new NullPointerException(sb2);
                } else if (obj instanceof zzgm) {
                    zzinVar.mo23230a((zzgm) obj);
                } else {
                    zzinVar.add((String) obj);
                }
            }
        } else if (iterable instanceof zzjs) {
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
