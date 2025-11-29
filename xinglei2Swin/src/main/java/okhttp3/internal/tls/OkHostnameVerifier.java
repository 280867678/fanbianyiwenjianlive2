package okhttp3.internal.tls;

import com.alipay.sdk.cons.c;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CertificatePinner;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/tls/OkHostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "()V", "ALT_DNS_NAME", "", "ALT_IPA_NAME", "allSubjectAltNames", "", "", "certificate", "Ljava/security/cert/X509Certificate;", "getSubjectAltNames", "type", "verify", "", "host", "session", "Ljavax/net/ssl/SSLSession;", "verifyHostname", "hostname", "pattern", "verifyIpAddress", "ipAddress", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    public boolean verify(@org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull javax.net.ssl.SSLSession r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "host";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r0 = "session";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0);
        r0 = 0;
        r3 = r3.getPeerCertificates();	 Catch:{ SSLException -> 0x0022 }
        r3 = r3[r0];	 Catch:{ SSLException -> 0x0022 }
        if (r3 == 0) goto L_0x001a;	 Catch:{ SSLException -> 0x0022 }
    L_0x0013:
        r3 = (java.security.cert.X509Certificate) r3;	 Catch:{ SSLException -> 0x0022 }
        r0 = r1.verify(r2, r3);	 Catch:{ SSLException -> 0x0022 }
        goto L_0x0022;	 Catch:{ SSLException -> 0x0022 }
    L_0x001a:
        r2 = new kotlin.TypeCastException;	 Catch:{ SSLException -> 0x0022 }
        r3 = "null cannot be cast to non-null type java.security.cert.X509Certificate";	 Catch:{ SSLException -> 0x0022 }
        r2.<init>(r3);	 Catch:{ SSLException -> 0x0022 }
        throw r2;	 Catch:{ SSLException -> 0x0022 }
    L_0x0022:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.verify(java.lang.String, javax.net.ssl.SSLSession):boolean");
    }

    public final boolean verify(@NotNull String str, @NotNull X509Certificate x509Certificate) {
        Intrinsics.checkParameterIsNotNull(str, c.f);
        Intrinsics.checkParameterIsNotNull(x509Certificate, "certificate");
        if (Util.canParseAsIpAddress(str)) {
            return verifyIpAddress(str, x509Certificate);
        }
        return verifyHostname(str, x509Certificate);
    }

    private final boolean verifyIpAddress(String str, X509Certificate x509Certificate) {
        X509Certificate<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        for (String equals : subjectAltNames) {
            if (StringsKt__StringsJVMKt.equals(str, equals, true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean verifyHostname(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
        if (str != null) {
            str = str.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).toLowerCase(locale)");
            X509Certificate<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
            if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
                return false;
            }
            for (String verifyHostname : subjectAltNames) {
                if (INSTANCE.verifyHostname(str, verifyHostname)) {
                    return true;
                }
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    private final boolean verifyHostname(String str, String str2) {
        Object obj;
        String str3;
        String str4;
        Object obj2;
        StringBuilder stringBuilder;
        CharSequence charSequence;
        Object toLowerCase;
        Object obj3;
        if (str != null) {
            if (str.length() != 0) {
                obj = null;
                if (obj == null) {
                    str3 = ".";
                    if (!StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null)) {
                        str4 = "..";
                        if (StringsKt__StringsJVMKt.endsWith$default(str, str4, false, 2, null)) {
                            if (str2 != null) {
                                if (str2.length() == 0) {
                                    obj2 = null;
                                    if (obj2 == null && !StringsKt__StringsJVMKt.startsWith$default(str2, str3, false, 2, null)) {
                                        if (!StringsKt__StringsJVMKt.endsWith$default(str2, str4, false, 2, null)) {
                                            if (!StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null)) {
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append(str);
                                                stringBuilder.append(str3);
                                                str = stringBuilder.toString();
                                            }
                                            charSequence = str;
                                            if (StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null) == null) {
                                                str = new StringBuilder();
                                                str.append(str2);
                                                str.append(str3);
                                                str2 = str.toString();
                                            }
                                            str = Locale.US;
                                            Intrinsics.checkExpressionValueIsNotNull(str, "Locale.US");
                                            str3 = "null cannot be cast to non-null type java.lang.String";
                                            if (str2 == null) {
                                                toLowerCase = str2.toLowerCase(str);
                                                Intrinsics.checkExpressionValueIsNotNull(toLowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                                if (StringsKt__StringsKt.contains$default((CharSequence) toLowerCase, (CharSequence) "*", false, 2, null) != null) {
                                                    return Intrinsics.areEqual((Object) charSequence, toLowerCase);
                                                }
                                                obj3 = CertificatePinner.WILDCARD;
                                                if (StringsKt__StringsJVMKt.startsWith$default(toLowerCase, obj3, false, 2, null)) {
                                                    if (StringsKt__StringsKt.indexOf$default((CharSequence) toLowerCase, '*', 1, false, 4, null) == -1) {
                                                        if (charSequence.length() < toLowerCase.length() || Intrinsics.areEqual(obj3, toLowerCase) != null) {
                                                            return false;
                                                        }
                                                        if (toLowerCase == null) {
                                                            str = toLowerCase.substring(1);
                                                            Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
                                                            if (StringsKt__StringsJVMKt.endsWith$default(charSequence, str, false, 2, null) != null) {
                                                                return false;
                                                            }
                                                            str2 = charSequence.length() - str.length();
                                                            return str2 > null || StringsKt__StringsKt.lastIndexOf$default(charSequence, '.', str2 - 1, false, 4, null) == -1;
                                                        } else {
                                                            throw new TypeCastException(str3);
                                                        }
                                                    }
                                                }
                                                return false;
                                            }
                                            throw new TypeCastException(str3);
                                        }
                                    }
                                }
                            }
                            obj2 = 1;
                            if (!StringsKt__StringsJVMKt.endsWith$default(str2, str4, false, 2, null)) {
                                if (StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null)) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(str3);
                                    str = stringBuilder.toString();
                                }
                                charSequence = str;
                                if (StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null) == null) {
                                    str = new StringBuilder();
                                    str.append(str2);
                                    str.append(str3);
                                    str2 = str.toString();
                                }
                                str = Locale.US;
                                Intrinsics.checkExpressionValueIsNotNull(str, "Locale.US");
                                str3 = "null cannot be cast to non-null type java.lang.String";
                                if (str2 == null) {
                                    throw new TypeCastException(str3);
                                }
                                toLowerCase = str2.toLowerCase(str);
                                Intrinsics.checkExpressionValueIsNotNull(toLowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                if (StringsKt__StringsKt.contains$default((CharSequence) toLowerCase, (CharSequence) "*", false, 2, null) != null) {
                                    return Intrinsics.areEqual((Object) charSequence, toLowerCase);
                                }
                                obj3 = CertificatePinner.WILDCARD;
                                if (StringsKt__StringsJVMKt.startsWith$default(toLowerCase, obj3, false, 2, null)) {
                                    if (StringsKt__StringsKt.indexOf$default((CharSequence) toLowerCase, '*', 1, false, 4, null) == -1) {
                                        if (charSequence.length() < toLowerCase.length()) {
                                            return false;
                                        }
                                        if (toLowerCase == null) {
                                            throw new TypeCastException(str3);
                                        }
                                        str = toLowerCase.substring(1);
                                        Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
                                        if (StringsKt__StringsJVMKt.endsWith$default(charSequence, str, false, 2, null) != null) {
                                            return false;
                                        }
                                        str2 = charSequence.length() - str.length();
                                        if (str2 > null) {
                                        }
                                    }
                                }
                                return false;
                            }
                        }
                    }
                }
                return false;
            }
        }
        obj = 1;
        if (obj == null) {
            str3 = ".";
            if (StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null)) {
                str4 = "..";
                if (StringsKt__StringsJVMKt.endsWith$default(str, str4, false, 2, null)) {
                    if (str2 != null) {
                        if (str2.length() == 0) {
                            obj2 = null;
                            if (!StringsKt__StringsJVMKt.endsWith$default(str2, str4, false, 2, null)) {
                                if (StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null)) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(str3);
                                    str = stringBuilder.toString();
                                }
                                charSequence = str;
                                if (StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null) == null) {
                                    str = new StringBuilder();
                                    str.append(str2);
                                    str.append(str3);
                                    str2 = str.toString();
                                }
                                str = Locale.US;
                                Intrinsics.checkExpressionValueIsNotNull(str, "Locale.US");
                                str3 = "null cannot be cast to non-null type java.lang.String";
                                if (str2 == null) {
                                    toLowerCase = str2.toLowerCase(str);
                                    Intrinsics.checkExpressionValueIsNotNull(toLowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                    if (StringsKt__StringsKt.contains$default((CharSequence) toLowerCase, (CharSequence) "*", false, 2, null) != null) {
                                        return Intrinsics.areEqual((Object) charSequence, toLowerCase);
                                    }
                                    obj3 = CertificatePinner.WILDCARD;
                                    if (StringsKt__StringsJVMKt.startsWith$default(toLowerCase, obj3, false, 2, null)) {
                                        if (StringsKt__StringsKt.indexOf$default((CharSequence) toLowerCase, '*', 1, false, 4, null) == -1) {
                                            if (charSequence.length() < toLowerCase.length()) {
                                                return false;
                                            }
                                            if (toLowerCase == null) {
                                                str = toLowerCase.substring(1);
                                                Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
                                                if (StringsKt__StringsJVMKt.endsWith$default(charSequence, str, false, 2, null) != null) {
                                                    return false;
                                                }
                                                str2 = charSequence.length() - str.length();
                                                if (str2 > null) {
                                                }
                                            }
                                            throw new TypeCastException(str3);
                                        }
                                    }
                                    return false;
                                }
                                throw new TypeCastException(str3);
                            }
                        }
                    }
                    obj2 = 1;
                    if (!StringsKt__StringsJVMKt.endsWith$default(str2, str4, false, 2, null)) {
                        if (StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null)) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(str3);
                            str = stringBuilder.toString();
                        }
                        charSequence = str;
                        if (StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null) == null) {
                            str = new StringBuilder();
                            str.append(str2);
                            str.append(str3);
                            str2 = str.toString();
                        }
                        str = Locale.US;
                        Intrinsics.checkExpressionValueIsNotNull(str, "Locale.US");
                        str3 = "null cannot be cast to non-null type java.lang.String";
                        if (str2 == null) {
                            throw new TypeCastException(str3);
                        }
                        toLowerCase = str2.toLowerCase(str);
                        Intrinsics.checkExpressionValueIsNotNull(toLowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) toLowerCase, (CharSequence) "*", false, 2, null) != null) {
                            return Intrinsics.areEqual((Object) charSequence, toLowerCase);
                        }
                        obj3 = CertificatePinner.WILDCARD;
                        if (StringsKt__StringsJVMKt.startsWith$default(toLowerCase, obj3, false, 2, null)) {
                            if (StringsKt__StringsKt.indexOf$default((CharSequence) toLowerCase, '*', 1, false, 4, null) == -1) {
                                if (charSequence.length() < toLowerCase.length()) {
                                    return false;
                                }
                                if (toLowerCase == null) {
                                    throw new TypeCastException(str3);
                                }
                                str = toLowerCase.substring(1);
                                Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
                                if (StringsKt__StringsJVMKt.endsWith$default(charSequence, str, false, 2, null) != null) {
                                    return false;
                                }
                                str2 = charSequence.length() - str.length();
                                if (str2 > null) {
                                }
                            }
                        }
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public final List<String> allSubjectAltNames(@NotNull X509Certificate x509Certificate) {
        Intrinsics.checkParameterIsNotNull(x509Certificate, "certificate");
        return CollectionsKt___CollectionsKt.plus(getSubjectAltNames(x509Certificate, 7), getSubjectAltNames(x509Certificate, 2));
    }

    private final java.util.List<java.lang.String> getSubjectAltNames(java.security.cert.X509Certificate r5, int r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r5 = r5.getSubjectAlternativeNames();	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r5 == 0) goto L_0x004e;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0006:
        r0 = new java.util.ArrayList;	 Catch:{ CertificateParsingException -> 0x0053 }
        r0.<init>();	 Catch:{ CertificateParsingException -> 0x0053 }
        r5 = r5.iterator();	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x000f:
        r1 = r5.hasNext();	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r1 == 0) goto L_0x004d;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0015:
        r1 = r5.next();	 Catch:{ CertificateParsingException -> 0x0053 }
        r1 = (java.util.List) r1;	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r1 == 0) goto L_0x000f;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x001d:
        r2 = r1.size();	 Catch:{ CertificateParsingException -> 0x0053 }
        r3 = 2;	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r2 >= r3) goto L_0x0025;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0024:
        goto L_0x000f;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0025:
        r2 = 0;	 Catch:{ CertificateParsingException -> 0x0053 }
        r2 = r1.get(r2);	 Catch:{ CertificateParsingException -> 0x0053 }
        r3 = java.lang.Integer.valueOf(r6);	 Catch:{ CertificateParsingException -> 0x0053 }
        r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3);	 Catch:{ CertificateParsingException -> 0x0053 }
        r3 = 1;	 Catch:{ CertificateParsingException -> 0x0053 }
        r2 = r2 ^ r3;	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r2 == 0) goto L_0x0037;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0036:
        goto L_0x000f;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0037:
        r1 = r1.get(r3);	 Catch:{ CertificateParsingException -> 0x0053 }
        if (r1 == 0) goto L_0x000f;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x003d:
        if (r1 == 0) goto L_0x0045;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x003f:
        r1 = (java.lang.String) r1;	 Catch:{ CertificateParsingException -> 0x0053 }
        r0.add(r1);	 Catch:{ CertificateParsingException -> 0x0053 }
        goto L_0x000f;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x0045:
        r5 = new kotlin.TypeCastException;	 Catch:{ CertificateParsingException -> 0x0053 }
        r6 = "null cannot be cast to non-null type kotlin.String";	 Catch:{ CertificateParsingException -> 0x0053 }
        r5.<init>(r6);	 Catch:{ CertificateParsingException -> 0x0053 }
        throw r5;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x004d:
        return r0;	 Catch:{ CertificateParsingException -> 0x0053 }
    L_0x004e:
        r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();	 Catch:{ CertificateParsingException -> 0x0053 }
        return r5;
    L_0x0053:
        r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.OkHostnameVerifier.getSubjectAltNames(java.security.cert.X509Certificate, int):java.util.List<java.lang.String>");
    }
}
