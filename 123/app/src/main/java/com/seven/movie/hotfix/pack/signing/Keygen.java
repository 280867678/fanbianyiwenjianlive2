package com.seven.movie.hotfix.pack.signing;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", TtmlNode.END, "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", XEditor.NODE_PROVIDER, TtmlNode.START, "init", "Ljava/security/KeyStore;", "Companion", "KeyStoreProvider", "TestProvider", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class Keygen implements CertKeyProvider {
    private static final String ALIAS = "goodsee";
    private static final int BASE64_FLAG = 3;
    public static final Companion Companion = new Companion(null);
    private static final String DNAME = "C=US,ST=California,L=Mountain View,O=Google Inc.,OU=Android,CN=Android";
    private final Calendar end;
    private final CertKeyProvider provider;
    private final Calendar start;

    public Keygen(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar instance = Calendar.getInstance();
        instance.add(2, -3);
        Unit unit = Unit.INSTANCE;
        this.start = instance;
        Calendar calendar = this.start;
        calendar.add(1, 30);
        Unit unit2 = Unit.INSTANCE;
        this.end = calendar;
        byte[] digest = MessageDigest.getInstance("SHA1").digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
        StringBuilder sb = new StringBuilder();
        int length = digest.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = {Integer.valueOf(digest[i] & UByte.MAX_VALUE)};
            String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(this, *args)");
            sb.append(format);
        }
        this.provider = new KeyStoreProvider();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$Companion;", "", "()V", "ALIAS", "", "BASE64_FLAG", "", "DNAME", "PASSWORD", "", "getPASSWORD", "()[C", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final char[] getPASSWORD() {
            char[] charArray = "swewWeraXsdfEchanel".toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
            return charArray;
        }
    }

    @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
    @NotNull
    public X509Certificate getCert() {
        return this.provider.getCert();
    }

    @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
    @NotNull
    public PrivateKey getKey() {
        return this.provider.getKey();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$KeyStoreProvider;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "(Lcom/seven/movie/hotfix/pack/signing/Keygen;)V", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", "cert$delegate", "Lkotlin/Lazy;", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "key$delegate", "ks", "Ljava/security/KeyStore;", "getKs", "()Ljava/security/KeyStore;", "ks$delegate", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public final class KeyStoreProvider implements CertKeyProvider {
        @NotNull
        private final Lazy cert$delegate;
        @NotNull
        private final Lazy key$delegate;
        private final Lazy ks$delegate;

        /* JADX INFO: Access modifiers changed from: private */
        public final KeyStore getKs() {
            return (KeyStore) this.ks$delegate.getValue();
        }

        @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
        @NotNull
        public X509Certificate getCert() {
            return (X509Certificate) this.cert$delegate.getValue();
        }

        @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
        @NotNull
        public PrivateKey getKey() {
            return (PrivateKey) this.key$delegate.getValue();
        }

        public KeyStoreProvider() {
            Lazy lazy;
            Lazy lazy2;
            Lazy lazy3;
            lazy = LazyKt__LazyJVMKt.lazy(new Keygen$KeyStoreProvider$ks$2(this));
            this.ks$delegate = lazy;
            lazy2 = LazyKt__LazyJVMKt.lazy(new Keygen$KeyStoreProvider$cert$2(this));
            this.cert$delegate = lazy2;
            lazy3 = LazyKt__LazyJVMKt.lazy(new Keygen$KeyStoreProvider$key$2(this));
            this.key$delegate = lazy3;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u000b0\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/Keygen$TestProvider;", "Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "()V", "cert", "Ljava/security/cert/X509Certificate;", "kotlin.jvm.PlatformType", "getCert", "()Ljava/security/cert/X509Certificate;", "cert$delegate", "Lkotlin/Lazy;", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "key$delegate", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static final class TestProvider implements CertKeyProvider {
        private final Lazy cert$delegate;
        private final Lazy key$delegate;

        @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
        public X509Certificate getCert() {
            return (X509Certificate) this.cert$delegate.getValue();
        }

        @Override // com.seven.movie.hotfix.pack.signing.CertKeyProvider
        public PrivateKey getKey() {
            return (PrivateKey) this.key$delegate.getValue();
        }

        public TestProvider() {
            Lazy lazy;
            Lazy lazy2;
            lazy = LazyKt__LazyJVMKt.lazy(Keygen$TestProvider$cert$2.INSTANCE);
            this.cert$delegate = lazy;
            lazy2 = LazyKt__LazyJVMKt.lazy(Keygen$TestProvider$key$2.INSTANCE);
            this.key$delegate = lazy2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public final KeyStore init() {
        KeyStore ks = KeyStore.getInstance("PKCS12");
        ks.load(null);
        if (ks.containsAlias(ALIAS)) {
            Intrinsics.checkNotNullExpressionValue(ks, "ks");
            return ks;
        }
        KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA");
        instance.initialize(4096);
        KeyPair kp = instance.genKeyPair();
        X500Name x500Name = new X500Name(DNAME);
        BigInteger bigInteger = new BigInteger((int) TbsListener.ErrorCode.STARTDOWNLOAD_1, new Random());
        Calendar start = this.start;
        Intrinsics.checkNotNullExpressionValue(start, "start");
        Date time = start.getTime();
        Calendar end = this.end;
        Intrinsics.checkNotNullExpressionValue(end, "end");
        Date time2 = end.getTime();
        Intrinsics.checkNotNullExpressionValue(kp, "kp");
        ks.setKeyEntry(ALIAS, kp.getPrivate(), Companion.getPASSWORD(), new X509Certificate[]{new JcaX509CertificateConverter().getCertificate(new JcaX509v3CertificateBuilder(x500Name, bigInteger, time, time2, x500Name, kp.getPublic()).build(new JcaContentSignerBuilder("SHA1WithRSA").build(kp.getPrivate())))});
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new Base64OutputStream(new ByteArrayOutputStream(), 3));
        try {
            ks.store(gZIPOutputStream, Companion.getPASSWORD());
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(gZIPOutputStream, null);
            Intrinsics.checkNotNullExpressionValue(ks, "ks");
            return ks;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }
}
