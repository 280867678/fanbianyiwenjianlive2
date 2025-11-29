package okhttp3.internal.publicsuffix;

import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "()V", "listRead", "Ljava/util/concurrent/atomic/AtomicBoolean;", "publicSuffixExceptionListBytes", "", "publicSuffixListBytes", "readCompleteLatch", "Ljava/util/concurrent/CountDownLatch;", "findMatchingRule", "", "", "domainLabels", "getEffectiveTldPlusOne", "domain", "readTheList", "", "readTheListUninterruptibly", "setListBytes", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class PublicSuffixDatabase {
    public static final Companion Companion = new Companion();
    private static final char EXCEPTION_MARKER = '!';
    private static final List<String> PREVAILING_RULE = CollectionsKt__CollectionsJVMKt.listOf("*");
    @NotNull
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private static final byte[] WILDCARD_LABEL = new byte[]{(byte) 42};
    private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", "", "()V", "EXCEPTION_MARKER", "", "PREVAILING_RULE", "", "", "PUBLIC_SUFFIX_RESOURCE", "WILDCARD_LABEL", "", "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "get", "binarySearch", "labels", "", "labelIndex", "", "([B[[BI)Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        private final String binarySearch(@NotNull byte[] bArr, byte[][] bArr2, int i) {
            byte[] bArr3 = bArr;
            byte[][] bArr4 = bArr2;
            int length = bArr3.length;
            int i2 = 0;
            while (i2 < length) {
                int i3;
                int i4;
                int i5 = (i2 + length) / 2;
                while (i5 > -1 && bArr3[i5] != ((byte) 10)) {
                    i5--;
                }
                i5++;
                int i6 = 1;
                while (true) {
                    i3 = i5 + i6;
                    if (bArr3[i3] == ((byte) 10)) {
                        break;
                    }
                    i6++;
                }
                int i7 = i3 - i5;
                int i8 = i;
                Object obj = null;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (obj != null) {
                        obj = null;
                        i4 = 46;
                    } else {
                        i4 = Util.and(bArr4[i8][i9], 255);
                    }
                    i4 -= Util.and(bArr3[i5 + i10], 255);
                    if (i4 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    } else if (bArr4[i8].length == i9) {
                        if (i8 == bArr4.length - 1) {
                            break;
                        }
                        i8++;
                        obj = 1;
                        i9 = -1;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr4[i8].length - i9;
                        for (i8++; i8 < bArr4.length; i8++) {
                            length2 += bArr4[i8].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                Intrinsics.checkExpressionValueIsNotNull(charset, "UTF_8");
                                return new String(bArr3, i5, i7, charset);
                            }
                        }
                    }
                    i2 = i3 + 1;
                }
                length = i5 - 1;
            }
            return null;
        }
    }

    public static final /* synthetic */ byte[] access$getPublicSuffixListBytes$p(PublicSuffixDatabase publicSuffixDatabase) {
        publicSuffixDatabase = publicSuffixDatabase.publicSuffixListBytes;
        if (publicSuffixDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
        }
        return publicSuffixDatabase;
    }

    @Nullable
    public final String getEffectiveTldPlusOne(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "domain");
        CharSequence toUnicode = IDN.toUnicode(str);
        Intrinsics.checkExpressionValueIsNotNull(toUnicode, "unicodeDomain");
        List split$default = StringsKt__StringsKt.split$default(toUnicode, new char[]{'.'}, false, 0, 6, null);
        List findMatchingRule = findMatchingRule(split$default);
        if (split$default.size() == findMatchingRule.size() && ((String) findMatchingRule.get(0)).charAt(0) != EXCEPTION_MARKER) {
            return null;
        }
        int size;
        int size2;
        if (((String) findMatchingRule.get(0)).charAt(0) == EXCEPTION_MARKER) {
            size = split$default.size();
            size2 = findMatchingRule.size();
        } else {
            size = split$default.size();
            size2 = findMatchingRule.size() + 1;
        }
        return SequencesKt.joinToString$default(SequencesKt.drop(CollectionsKt___CollectionsKt.asSequence(StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, null)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    private final java.util.List<java.lang.String> findMatchingRule(java.util.List<java.lang.String> r15) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r0 = r14.listRead;
        r0 = r0.get();
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x0016;
    L_0x000a:
        r0 = r14.listRead;
        r0 = r0.compareAndSet(r1, r2);
        if (r0 == 0) goto L_0x0016;
    L_0x0012:
        r14.readTheListUninterruptibly();
        goto L_0x0023;
    L_0x0016:
        r0 = r14.readCompleteLatch;	 Catch:{ InterruptedException -> 0x001c }
        r0.await();	 Catch:{ InterruptedException -> 0x001c }
        goto L_0x0023;
    L_0x001c:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x0023:
        r0 = r14.publicSuffixListBytes;
        if (r0 == 0) goto L_0x0029;
    L_0x0027:
        r0 = 1;
        goto L_0x002a;
    L_0x0029:
        r0 = 0;
    L_0x002a:
        if (r0 == 0) goto L_0x011b;
    L_0x002c:
        r0 = r15.size();
        r3 = new byte[r0][];
        r4 = 0;
    L_0x0033:
        if (r4 >= r0) goto L_0x005a;
    L_0x0035:
        r5 = r15.get(r4);
        r5 = (java.lang.String) r5;
        r6 = java.nio.charset.StandardCharsets.UTF_8;
        r7 = "UTF_8";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r7);
        if (r5 == 0) goto L_0x0052;
    L_0x0044:
        r5 = r5.getBytes(r6);
        r6 = "(this as java.lang.String).getBytes(charset)";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r6);
        r3[r4] = r5;
        r4 = r4 + 1;
        goto L_0x0033;
    L_0x0052:
        r15 = new kotlin.TypeCastException;
        r0 = "null cannot be cast to non-null type java.lang.String";
        r15.<init>(r0);
        throw r15;
    L_0x005a:
        r15 = r3.length;
        r0 = 0;
    L_0x005c:
        r4 = "publicSuffixListBytes";
        r5 = 0;
        if (r0 >= r15) goto L_0x0074;
    L_0x0061:
        r6 = Companion;
        r7 = r14.publicSuffixListBytes;
        if (r7 != 0) goto L_0x006a;
    L_0x0067:
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4);
    L_0x006a:
        r6 = r6.binarySearch(r7, r3, r0);
        if (r6 == 0) goto L_0x0071;
    L_0x0070:
        goto L_0x0075;
    L_0x0071:
        r0 = r0 + 1;
        goto L_0x005c;
    L_0x0074:
        r6 = r5;
    L_0x0075:
        r15 = r3.length;
        if (r15 <= r2) goto L_0x009b;
    L_0x0078:
        r15 = r3.clone();
        r15 = (byte[][]) r15;
        r0 = r15.length;
        r0 = r0 - r2;
        r7 = 0;
    L_0x0081:
        if (r7 >= r0) goto L_0x009b;
    L_0x0083:
        r8 = WILDCARD_LABEL;
        r15[r7] = r8;
        r8 = Companion;
        r9 = r14.publicSuffixListBytes;
        if (r9 != 0) goto L_0x0090;
    L_0x008d:
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4);
    L_0x0090:
        r8 = r8.binarySearch(r9, r15, r7);
        if (r8 == 0) goto L_0x0098;
    L_0x0096:
        r15 = r8;
        goto L_0x009c;
    L_0x0098:
        r7 = r7 + 1;
        goto L_0x0081;
    L_0x009b:
        r15 = r5;
    L_0x009c:
        if (r15 == 0) goto L_0x00b9;
    L_0x009e:
        r0 = r3.length;
        r0 = r0 - r2;
        r4 = 0;
    L_0x00a1:
        if (r4 >= r0) goto L_0x00b9;
    L_0x00a3:
        r7 = Companion;
        r8 = r14.publicSuffixExceptionListBytes;
        if (r8 != 0) goto L_0x00ae;
    L_0x00a9:
        r9 = "publicSuffixExceptionListBytes";
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9);
    L_0x00ae:
        r7 = r7.binarySearch(r8, r3, r4);
        if (r7 == 0) goto L_0x00b6;
    L_0x00b4:
        r5 = r7;
        goto L_0x00b9;
    L_0x00b6:
        r4 = r4 + 1;
        goto L_0x00a1;
    L_0x00b9:
        r0 = 46;
        if (r5 == 0) goto L_0x00db;
    L_0x00bd:
        r15 = new java.lang.StringBuilder;
        r15.<init>();
        r3 = 33;
        r15.append(r3);
        r15.append(r5);
        r6 = r15.toString();
        r7 = new char[r2];
        r7[r1] = r0;
        r8 = 0;
        r9 = 0;
        r10 = 6;
        r11 = 0;
        r15 = kotlin.text.StringsKt__StringsKt.split$default(r6, r7, r8, r9, r10, r11);
        return r15;
    L_0x00db:
        if (r6 != 0) goto L_0x00e2;
    L_0x00dd:
        if (r15 != 0) goto L_0x00e2;
    L_0x00df:
        r15 = PREVAILING_RULE;
        return r15;
    L_0x00e2:
        if (r6 == 0) goto L_0x00f5;
    L_0x00e4:
        r5 = new char[r2];
        r5[r1] = r0;
        r3 = 0;
        r7 = 0;
        r8 = 6;
        r9 = 0;
        r4 = r6;
        r6 = r3;
        r3 = kotlin.text.StringsKt__StringsKt.split$default(r4, r5, r6, r7, r8, r9);
        if (r3 == 0) goto L_0x00f5;
    L_0x00f4:
        goto L_0x00f9;
    L_0x00f5:
        r3 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
    L_0x00f9:
        if (r15 == 0) goto L_0x010b;
    L_0x00fb:
        r9 = new char[r2];
        r9[r1] = r0;
        r10 = 0;
        r11 = 0;
        r12 = 6;
        r13 = 0;
        r8 = r15;
        r15 = kotlin.text.StringsKt__StringsKt.split$default(r8, r9, r10, r11, r12, r13);
        if (r15 == 0) goto L_0x010b;
    L_0x010a:
        goto L_0x010f;
    L_0x010b:
        r15 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
    L_0x010f:
        r0 = r3.size();
        r1 = r15.size();
        if (r0 <= r1) goto L_0x011a;
    L_0x0119:
        r15 = r3;
    L_0x011a:
        return r15;
    L_0x011b:
        r15 = new java.lang.IllegalStateException;
        r0 = "Unable to load publicsuffixes.gz resource from the classpath.";
        r0 = r0.toString();
        r15.<init>(r0);
        goto L_0x0128;
    L_0x0127:
        throw r15;
    L_0x0128:
        goto L_0x0127;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.findMatchingRule(java.util.List):java.util.List<java.lang.String>");
    }

    private final void readTheListUninterruptibly() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
    L_0x0001:
        r5.readTheList();	 Catch:{  }
        if (r0 == 0) goto L_0x000d;
    L_0x0006:
        r1 = java.lang.Thread.currentThread();	 Catch:{ InterruptedIOException -> 0x0027, IOException -> 0x0010 }
        r1.interrupt();	 Catch:{ InterruptedIOException -> 0x0027, IOException -> 0x0010 }
    L_0x000d:
        return;
    L_0x000e:
        r1 = move-exception;
        goto L_0x002c;
    L_0x0010:
        r1 = move-exception;
        r2 = okhttp3.internal.platform.Platform.Companion;	 Catch:{ all -> 0x000e }
        r2 = r2.get();	 Catch:{ all -> 0x000e }
        r3 = 5;	 Catch:{ all -> 0x000e }
        r4 = "Failed to read public suffix list";	 Catch:{ all -> 0x000e }
        r2.log(r3, r4, r1);	 Catch:{ all -> 0x000e }
        if (r0 == 0) goto L_0x0026;
    L_0x001f:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x0026:
        return;
    L_0x0027:
        java.lang.Thread.interrupted();	 Catch:{ all -> 0x000e }
        r0 = 1;
        goto L_0x0001;
    L_0x002c:
        if (r0 == 0) goto L_0x0035;
    L_0x002e:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x0035:
        goto L_0x0037;
    L_0x0036:
        throw r1;
    L_0x0037:
        goto L_0x0036;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.readTheListUninterruptibly():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void readTheList() throws java.io.IOException {
        /*
        r5 = this;
        r0 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.class;
        r1 = "publicsuffixes.gz";
        r0 = r0.getResourceAsStream(r1);
        if (r0 == 0) goto L_0x0051;
    L_0x000a:
        r1 = new okio.GzipSource;
        r0 = okio.Okio.source(r0);
        r1.<init>(r0);
        r0 = okio.Okio.buffer(r1);
        r1 = 0;
        r2 = r0.readInt();	 Catch:{ all -> 0x004a }
        r2 = (long) r2;	 Catch:{ all -> 0x004a }
        r2 = r0.readByteArray(r2);	 Catch:{ all -> 0x004a }
        r3 = r0.readInt();	 Catch:{ all -> 0x004a }
        r3 = (long) r3;	 Catch:{ all -> 0x004a }
        r3 = r0.readByteArray(r3);	 Catch:{ all -> 0x004a }
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x004a }
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        monitor-enter(r5);
        if (r2 != 0) goto L_0x0035;
    L_0x0032:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0047 }
    L_0x0035:
        r5.publicSuffixListBytes = r2;	 Catch:{ all -> 0x0047 }
        if (r3 != 0) goto L_0x003c;
    L_0x0039:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0047 }
    L_0x003c:
        r5.publicSuffixExceptionListBytes = r3;	 Catch:{ all -> 0x0047 }
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0047 }
        monitor-exit(r5);
        r0 = r5.readCompleteLatch;
        r0.countDown();
        return;
    L_0x0047:
        r0 = move-exception;
        monitor-exit(r5);
        throw r0;
    L_0x004a:
        r1 = move-exception;
        throw r1;	 Catch:{ all -> 0x004c }
    L_0x004c:
        r2 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        throw r2;
    L_0x0051:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.readTheList():void");
    }

    public final void setListBytes(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        Intrinsics.checkParameterIsNotNull(bArr, "publicSuffixListBytes");
        Intrinsics.checkParameterIsNotNull(bArr2, "publicSuffixExceptionListBytes");
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(1);
        this.readCompleteLatch.countDown();
    }
}
