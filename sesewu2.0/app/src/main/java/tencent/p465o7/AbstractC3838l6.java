package tencent.p465o7;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import tencent.p465o7.AbstractC3823k6;
import tencent.p465o7.AbstractC3838l6;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.l6 */
/* loaded from: classes.dex */
public abstract class AbstractC3838l6<MessageType extends AbstractC3838l6<MessageType, BuilderType>, BuilderType extends AbstractC3823k6<MessageType, BuilderType>> implements AbstractC4005w8 {
    public int zzb = 0;

    /* renamed from: g */
    public static void m5992g(Iterable iterable, List list) {
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(iterable);
        if (iterable instanceof AbstractC3765g8) {
            List b = ((AbstractC3765g8) iterable).mo5450b();
            AbstractC3765g8 g8Var = (AbstractC3765g8) list;
            int size = list.size();
            for (Object obj : b) {
                if (obj == null) {
                    int size2 = g8Var.size();
                    StringBuilder T = outline.m3646T("Element at index ");
                    T.append(size2 - size);
                    T.append(" is null.");
                    String sb = T.toString();
                    int size3 = g8Var.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            break;
                        }
                        g8Var.remove(size3);
                    }
                    throw new NullPointerException(sb);
                } else if (obj instanceof AbstractC4018x6) {
                    g8Var.mo5448t((AbstractC4018x6) obj);
                } else {
                    g8Var.add((String) obj);
                }
            }
        } else if (!(iterable instanceof AbstractC3706c9)) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size4 = list.size();
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    int size5 = list.size();
                    StringBuilder T2 = outline.m3646T("Element at index ");
                    T2.append(size5 - size4);
                    T2.append(" is null.");
                    String sb2 = T2.toString();
                    int size6 = list.size();
                    while (true) {
                        size6--;
                        if (size6 < size4) {
                            break;
                        }
                        list.remove(size6);
                    }
                    throw new NullPointerException(sb2);
                }
                list.add(obj2);
            }
        } else {
            list.addAll((Collection) iterable);
        }
    }

    @Override // tencent.p465o7.AbstractC4005w8
    /* renamed from: d */
    public final AbstractC4018x6 mo5603d() {
        try {
            AbstractC3974u7 u7Var = (AbstractC3974u7) this;
            int e = u7Var.mo5602e();
            AbstractC4018x6 x6Var = AbstractC4018x6.f16140a;
            byte[] bArr = new byte[e];
            Logger logger = AbstractC3704c7.f15582b;
            C4046z6 z6Var = new C4046z6(bArr, 0, e);
            u7Var.m5661q(z6Var);
            if (z6Var.m5466x() == 0) {
                return new C3988v6(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            throw new RuntimeException(outline.m3661E("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e2);
        }
    }

    /* renamed from: f */
    public int mo5670f() {
        throw null;
    }

    /* renamed from: h */
    public void mo5669h(int i) {
        throw null;
    }

    /* renamed from: i */
    public final byte[] m5991i() {
        try {
            AbstractC3974u7 u7Var = (AbstractC3974u7) this;
            int e = u7Var.mo5602e();
            byte[] bArr = new byte[e];
            Logger logger = AbstractC3704c7.f15582b;
            C4046z6 z6Var = new C4046z6(bArr, 0, e);
            u7Var.m5661q(z6Var);
            if (z6Var.m5466x() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            throw new RuntimeException(outline.m3661E("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
        }
    }
}
