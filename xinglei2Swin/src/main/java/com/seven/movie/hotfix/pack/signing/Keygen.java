package com.seven.movie.hotfix.pack.signing;

import android.content.Context;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0001X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", "end", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "provider", "start", "init", "Ljava/security/KeyStore;", "Companion", "KeyStoreProvider", "TestProvider", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class Keygen implements CertKeyProvider {
    private static final String ALIAS = "goodsee";
    private static final int BASE64_FLAG = 3;
    public static final Companion Companion = new Companion();
    private static final String DNAME = "C=US,ST=California,L=Mountain View,O=Google Inc.,OU=Android,CN=Android";
    private final Calendar end;
    private final CertKeyProvider provider;
    private final Calendar start;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$Companion;", "", "()V", "ALIAS", "", "BASE64_FLAG", "", "DNAME", "PASSWORD", "", "getPASSWORD", "()[C", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        private final char[] getPASSWORD() {
            Object toCharArray = "swewWeraXsdfEchanel".toCharArray();
            Intrinsics.checkNotNullExpressionValue(toCharArray, "(this as java.lang.String).toCharArray()");
            return toCharArray;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8VX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$KeyStoreProvider;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "(Lcom/seven/movie/hotfix/pack/signing/Keygen;)V", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", "cert$delegate", "Lkotlin/Lazy;", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "key$delegate", "ks", "Ljava/security/KeyStore;", "getKs", "()Ljava/security/KeyStore;", "ks$delegate", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class KeyStoreProvider implements CertKeyProvider {
        @NotNull
        private final Lazy cert$delegate = LazyKt.lazy(new Keygen$KeyStoreProvider$cert$2(this));
        @NotNull
        private final Lazy key$delegate = LazyKt.lazy(new Keygen$KeyStoreProvider$key$2(this));
        private final Lazy ks$delegate = LazyKt.lazy(new Keygen$KeyStoreProvider$ks$2(this));

        private final KeyStore getKs() {
            return (KeyStore) this.ks$delegate.getValue();
        }

        @NotNull
        public X509Certificate getCert() {
            return (X509Certificate) this.cert$delegate.getValue();
        }

        @NotNull
        public PrivateKey getKey() {
            return (PrivateKey) this.key$delegate.getValue();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048VX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u000b0\u000b8VX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$TestProvider;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "()V", "cert", "Ljava/security/cert/X509Certificate;", "kotlin.jvm.PlatformType", "getCert", "()Ljava/security/cert/X509Certificate;", "cert$delegate", "Lkotlin/Lazy;", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "key$delegate", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class TestProvider implements CertKeyProvider {
        private final Lazy cert$delegate = LazyKt.lazy(Keygen$TestProvider$cert$2.INSTANCE);
        private final Lazy key$delegate = LazyKt.lazy(Keygen$TestProvider$key$2.INSTANCE);

        public X509Certificate getCert() {
            return (X509Certificate) this.cert$delegate.getValue();
        }

        public PrivateKey getKey() {
            return (PrivateKey) this.key$delegate.getValue();
        }
    }

    public Keygen(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar instance = Calendar.getInstance();
        instance.add(2, -3);
        Unit unit = Unit.INSTANCE;
        this.start = instance;
        instance = this.start;
        instance.add(1, 30);
        Unit unit2 = Unit.INSTANCE;
        this.end = instance;
        context = MessageDigest.getInstance("SHA1").digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
        StringBuilder stringBuilder = new StringBuilder();
        int length = context.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = new Object[]{Integer.valueOf(context[i] & 255)};
            String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(this, *args)");
            stringBuilder.append(format);
        }
        this.provider = new KeyStoreProvider();
    }

    @NotNull
    public X509Certificate getCert() {
        return this.provider.getCert();
    }

    @NotNull
    public PrivateKey getKey() {
        return this.provider.getKey();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.security.KeyStore init() {
        /*
        r13 = this;
        r0 = "PKCS12";
        r0 = java.security.KeyStore.getInstance(r0);
        r1 = 0;
        r0.load(r1);
        r2 = "goodsee";
        r3 = r0.containsAlias(r2);
        r4 = "ks";
        if (r3 == 0) goto L_0x0018;
    L_0x0014:
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4);
        return r0;
    L_0x0018:
        r3 = "RSA";
        r3 = java.security.KeyPairGenerator.getInstance(r3);
        r5 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r3.initialize(r5);
        r3 = r3.genKeyPair();
        r10 = new org.bouncycastle.asn1.x500.X500Name;
        r5 = "C=US,ST=California,L=Mountain View,O=Google Inc.,OU=Android,CN=Android";
        r10.<init>(r5);
        r12 = new org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
        r7 = new java.math.BigInteger;
        r5 = 160; // 0xa0 float:2.24E-43 double:7.9E-322;
        r6 = new java.util.Random;
        r6.<init>();
        r7.<init>(r5, r6);
        r5 = r13.start;
        r6 = "start";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6);
        r8 = r5.getTime();
        r5 = r13.end;
        r6 = "end";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6);
        r9 = r5.getTime();
        r5 = "kp";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5);
        r11 = r3.getPublic();
        r5 = r12;
        r6 = r10;
        r5.<init>(r6, r7, r8, r9, r10, r11);
        r5 = new org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
        r6 = "SHA1WithRSA";
        r5.<init>(r6);
        r6 = r3.getPrivate();
        r5 = r5.build(r6);
        r6 = new org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
        r6.<init>();
        r5 = r12.build(r5);
        r5 = r6.getCertificate(r5);
        r3 = r3.getPrivate();
        r6 = Companion;
        r6 = r6.getPASSWORD();
        r7 = 1;
        r7 = new java.security.cert.X509Certificate[r7];
        r8 = 0;
        r7[r8] = r5;
        r0.setKeyEntry(r2, r3, r6, r7);
        r2 = new java.io.ByteArrayOutputStream;
        r2.<init>();
        r3 = new java.util.zip.GZIPOutputStream;
        r5 = new android.util.Base64OutputStream;
        r6 = 3;
        r5.<init>(r2, r6);
        r3.<init>(r5);
        r2 = Companion;	 Catch:{ all -> 0x00b1 }
        r2 = r2.getPASSWORD();	 Catch:{ all -> 0x00b1 }
        r0.store(r3, r2);	 Catch:{ all -> 0x00b1 }
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00b1 }
        kotlin.io.CloseableKt.closeFinally(r3, r1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4);
        return r0;
    L_0x00b1:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x00b3 }
    L_0x00b3:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.signing.Keygen.init():java.security.KeyStore");
    }
}
