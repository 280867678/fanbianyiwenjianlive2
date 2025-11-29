package tencent.p212g2;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.g2.n */
/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: e */
    public static final AbstractC2095b<Object> f9602e = new C2094a();

    /* renamed from: a */
    public final T f9603a;

    /* renamed from: b */
    public final AbstractC2095b<T> f9604b;

    /* renamed from: c */
    public final String f9605c;

    /* renamed from: d */
    public volatile byte[] f9606d;

    /* compiled from: Option.java */
    /* renamed from: tencent.g2.n$a */
    /* loaded from: classes.dex */
    public class C2094a implements AbstractC2095b<Object> {
        @Override // tencent.p212g2.Option.AbstractC2095b
        /* renamed from: a */
        public void mo4777a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* compiled from: Option.java */
    /* renamed from: tencent.g2.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC2095b<T> {
        /* renamed from: a */
        void mo4777a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public Option(String str, T t, AbstractC2095b<T> bVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f9605c = str;
            this.f9603a = t;
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f9604b = bVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    /* renamed from: a */
    public static <T> Option<T> m8493a(String str, T t) {
        return new Option<>(str, t, f9602e);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f9605c.equals(((Option) obj).f9605c);
        }
        return false;
    }

    public int hashCode() {
        return this.f9605c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Option{key='");
        T.append(this.f9605c);
        T.append('\'');
        T.append('}');
        return T.toString();
    }
}
