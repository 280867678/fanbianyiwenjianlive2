package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.apache.commons.cli.HelpFormatter;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.eclipse.jetty.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J'\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001bJ\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0007J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002J \u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\fH\u0002J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\fH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lokhttp3/Cookie$Companion;", "", "()V", "DAY_OF_MONTH_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "MONTH_PATTERN", "TIME_PATTERN", "YEAR_PATTERN", "dateCharacterOffset", "", "input", "", "pos", "limit", "invert", "", "domainMatch", "urlHost", "domain", "parse", "Lokhttp3/Cookie;", "currentTimeMillis", "", "url", "Lokhttp3/HttpUrl;", "setCookie", "parse$okhttp", "parseAll", "", "headers", "Lokhttp3/Headers;", "parseDomain", "s", "parseExpires", "parseMaxAge", "pathMatch", "path", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Cookie$Companion {
    private Cookie$Companion() {
    }

    private final boolean domainMatch(String str, String str2) {
        boolean z = true;
        if (Intrinsics.areEqual((Object) str, (Object) str2)) {
            return true;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null) || str.charAt((str.length() - str2.length()) - 1) != 46 || Util.canParseAsIpAddress(str) != null) {
            z = false;
        }
        return z;
    }

    private final boolean pathMatch(HttpUrl httpUrl, String str) {
        String encodedPath = httpUrl.encodedPath();
        if (Intrinsics.areEqual((Object) encodedPath, (Object) str)) {
            return true;
        }
        return StringsKt__StringsJVMKt.startsWith$default(encodedPath, str, false, 2, null) && (StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null) || encodedPath.charAt(str.length()) == 47);
    }

    @JvmStatic
    @Nullable
    public final Cookie parse(@NotNull HttpUrl httpUrl, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "url");
        Intrinsics.checkParameterIsNotNull(str, "setCookie");
        return parse$okhttp(System.currentTimeMillis(), httpUrl, str);
    }

    @org.jetbrains.annotations.Nullable
    public final okhttp3.Cookie parse$okhttp(long r26, @org.jetbrains.annotations.NotNull okhttp3.HttpUrl r28, @org.jetbrains.annotations.NotNull java.lang.String r29) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r25 = this;
        r0 = r25;
        r7 = r29;
        r1 = "url";
        r8 = r28;
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r1);
        r1 = "setCookie";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r1);
        r2 = 59;
        r3 = 0;
        r4 = 0;
        r5 = 6;
        r6 = 0;
        r1 = r29;
        r9 = okhttp3.internal.Util.delimiterOffset$default(r1, r2, r3, r4, r5, r6);
        r2 = 61;
        r5 = 2;
        r4 = r9;
        r1 = okhttp3.internal.Util.delimiterOffset$default(r1, r2, r3, r4, r5, r6);
        r2 = 0;
        if (r1 != r9) goto L_0x0028;
    L_0x0027:
        return r2;
    L_0x0028:
        r3 = 0;
        r4 = 1;
        r11 = okhttp3.internal.Util.trimSubstring$default(r7, r3, r1, r4, r2);
        r5 = r11.length();
        if (r5 != 0) goto L_0x0036;
    L_0x0034:
        r5 = 1;
        goto L_0x0037;
    L_0x0036:
        r5 = 0;
    L_0x0037:
        if (r5 != 0) goto L_0x017e;
    L_0x0039:
        r5 = okhttp3.internal.Util.indexOfControlOrNonAscii(r11);
        r6 = -1;
        if (r5 == r6) goto L_0x0042;
    L_0x0040:
        goto L_0x017e;
    L_0x0042:
        r1 = r1 + r4;
        r12 = okhttp3.internal.Util.trimSubstring(r7, r1, r9);
        r1 = okhttp3.internal.Util.indexOfControlOrNonAscii(r12);
        if (r1 == r6) goto L_0x004e;
    L_0x004d:
        return r2;
    L_0x004e:
        r9 = r9 + r4;
        r1 = r29.length();
        r5 = -1;
        r10 = r2;
        r22 = r10;
        r15 = r5;
        r17 = 0;
        r18 = 0;
        r19 = 0;
        r20 = 1;
        r23 = 253402300799999; // 0xe677d21fdbff float:-1.71647681E11 double:1.251973714024093E-309;
    L_0x0066:
        if (r9 >= r1) goto L_0x00da;
    L_0x0068:
        r2 = 59;
        r2 = okhttp3.internal.Util.delimiterOffset(r7, r2, r9, r1);
        r13 = 61;
        r13 = okhttp3.internal.Util.delimiterOffset(r7, r13, r9, r2);
        r9 = okhttp3.internal.Util.trimSubstring(r7, r9, r13);
        if (r13 >= r2) goto L_0x0081;
    L_0x007a:
        r13 = r13 + 1;
        r13 = okhttp3.internal.Util.trimSubstring(r7, r13, r2);
        goto L_0x0083;
    L_0x0081:
        r13 = "";
    L_0x0083:
        r14 = "expires";
        r14 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r14, r4);
        if (r14 == 0) goto L_0x0096;
    L_0x008b:
        r9 = r13.length();	 Catch:{ IllegalArgumentException -> 0x00d6 }
        r13 = r0.parseExpires(r13, r3, r9);	 Catch:{ IllegalArgumentException -> 0x00d6 }
        r23 = r13;
        goto L_0x00a3;
    L_0x0096:
        r14 = "max-age";
        r14 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r14, r4);
        if (r14 == 0) goto L_0x00a6;
    L_0x009e:
        r13 = r0.parseMaxAge(r13);	 Catch:{  }
        r15 = r13;
    L_0x00a3:
        r19 = 1;
        goto L_0x00d6;
    L_0x00a6:
        r14 = "domain";
        r14 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r14, r4);
        if (r14 == 0) goto L_0x00b6;
    L_0x00ae:
        r9 = r0.parseDomain(r13);	 Catch:{ IllegalArgumentException -> 0x00d6 }
        r10 = r9;
        r20 = 0;
        goto L_0x00d6;
    L_0x00b6:
        r14 = "path";
        r14 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r14, r4);
        if (r14 == 0) goto L_0x00c1;
    L_0x00be:
        r22 = r13;
        goto L_0x00d6;
    L_0x00c1:
        r13 = "secure";
        r13 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r13, r4);
        if (r13 == 0) goto L_0x00cc;
    L_0x00c9:
        r17 = 1;
        goto L_0x00d6;
    L_0x00cc:
        r13 = "httponly";
        r9 = kotlin.text.StringsKt__StringsJVMKt.equals(r9, r13, r4);
        if (r9 == 0) goto L_0x00d6;
    L_0x00d4:
        r18 = 1;
    L_0x00d6:
        r9 = r2 + 1;
        r2 = 0;
        goto L_0x0066;
    L_0x00da:
        r1 = -9223372036854775808;
        r4 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1));
        if (r4 != 0) goto L_0x00e2;
    L_0x00e0:
        r13 = r1;
        goto L_0x0113;
    L_0x00e2:
        r1 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1));
        if (r1 == 0) goto L_0x0111;
    L_0x00e6:
        r1 = 9223372036854775; // 0x20c49ba5e353f7 float:-3.943512E-16 double:4.663754807431093E-308;
        r4 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1));
        if (r4 > 0) goto L_0x00f5;
    L_0x00ef:
        r1 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r1 = (long) r1;
        r15 = r15 * r1;
        goto L_0x00fa;
    L_0x00f5:
        r15 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
    L_0x00fa:
        r1 = r26 + r15;
        r4 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1));
        if (r4 < 0) goto L_0x010a;
    L_0x0100:
        r4 = 253402300799999; // 0xe677d21fdbff float:-1.71647681E11 double:1.251973714024093E-309;
        r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1));
        if (r6 <= 0) goto L_0x00e0;
    L_0x0109:
        goto L_0x010f;
    L_0x010a:
        r4 = 253402300799999; // 0xe677d21fdbff float:-1.71647681E11 double:1.251973714024093E-309;
    L_0x010f:
        r13 = r4;
        goto L_0x0113;
    L_0x0111:
        r13 = r23;
    L_0x0113:
        r1 = r28.host();
        if (r10 != 0) goto L_0x011c;
    L_0x0119:
        r15 = r1;
        r2 = 0;
        goto L_0x0126;
    L_0x011c:
        r2 = r0.domainMatch(r1, r10);
        if (r2 != 0) goto L_0x0124;
    L_0x0122:
        r2 = 0;
        return r2;
    L_0x0124:
        r2 = 0;
        r15 = r10;
    L_0x0126:
        r1 = r1.length();
        r4 = r15.length();
        if (r1 == r4) goto L_0x013d;
    L_0x0130:
        r1 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.Companion;
        r1 = r1.get();
        r1 = r1.getEffectiveTldPlusOne(r15);
        if (r1 != 0) goto L_0x013d;
    L_0x013c:
        return r2;
    L_0x013d:
        r1 = "/";
        r4 = r22;
        if (r4 == 0) goto L_0x014e;
    L_0x0143:
        r5 = 2;
        r2 = kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r4, r1, r3, r5, r2);
        if (r2 != 0) goto L_0x014b;
    L_0x014a:
        goto L_0x014e;
    L_0x014b:
        r16 = r4;
        goto L_0x0175;
    L_0x014e:
        r2 = r28.encodedPath();
        r6 = 47;
        r7 = 0;
        r8 = 0;
        r9 = 6;
        r10 = 0;
        r5 = r2;
        r4 = kotlin.text.StringsKt__StringsKt.lastIndexOf$default(r5, r6, r7, r8, r9, r10);
        if (r4 == 0) goto L_0x0173;
    L_0x015f:
        if (r2 == 0) goto L_0x016b;
    L_0x0161:
        r1 = r2.substring(r3, r4);
        r2 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2);
        goto L_0x0173;
    L_0x016b:
        r1 = new kotlin.TypeCastException;
        r2 = "null cannot be cast to non-null type java.lang.String";
        r1.<init>(r2);
        throw r1;
    L_0x0173:
        r16 = r1;
    L_0x0175:
        r1 = new okhttp3.Cookie;
        r21 = 0;
        r10 = r1;
        r10.<init>(r11, r12, r13, r15, r16, r17, r18, r19, r20, r21);
        return r1;
    L_0x017e:
        r1 = r2;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cookie$Companion.parse$okhttp(long, okhttp3.HttpUrl, java.lang.String):okhttp3.Cookie");
    }

    private final long parseExpires(String str, int i, int i2) {
        String str2 = str;
        int i3 = i2;
        int dateCharacterOffset = dateCharacterOffset(str2, i, i3, false);
        Matcher matcher = Cookie.access$getTIME_PATTERN$cp().matcher(str2);
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        while (dateCharacterOffset < i3) {
            int dateCharacterOffset2 = dateCharacterOffset(str2, dateCharacterOffset + 1, i3, true);
            matcher.region(dateCharacterOffset, dateCharacterOffset2);
            if (i5 == -1 && matcher.usePattern(Cookie.access$getTIME_PATTERN$cp()).matches()) {
                dateCharacterOffset = Integer.parseInt(matcher.group(1));
                i5 = Integer.parseInt(matcher.group(2));
                i9 = Integer.parseInt(matcher.group(3));
                i8 = i5;
                i5 = dateCharacterOffset;
            } else if (i6 == -1 && matcher.usePattern(Cookie.access$getDAY_OF_MONTH_PATTERN$cp()).matches()) {
                i6 = Integer.parseInt(matcher.group(1));
            } else if (i7 == -1 && matcher.usePattern(Cookie.access$getMONTH_PATTERN$cp()).matches()) {
                String group = matcher.group(1);
                Intrinsics.checkExpressionValueIsNotNull(group, "matcher.group(1)");
                Locale locale = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                if (group != null) {
                    group = group.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(group, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = Cookie.access$getMONTH_PATTERN$cp().pattern();
                    Intrinsics.checkExpressionValueIsNotNull(pattern, "MONTH_PATTERN.pattern()");
                    i7 = StringsKt__StringsKt.indexOf$default((CharSequence) pattern, group, 0, false, 6, null) / 4;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            } else if (i4 == -1 && matcher.usePattern(Cookie.access$getYEAR_PATTERN$cp()).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
            }
            dateCharacterOffset = dateCharacterOffset(str2, dateCharacterOffset2 + 1, i3, false);
        }
        if (70 <= i4) {
            if (99 >= i4) {
                i4 += 1900;
            }
        }
        if (i4 >= 0) {
            if (69 >= i4) {
                i4 += 2000;
            }
        }
        String str3 = "Failed requirement.";
        if ((i4 >= 1601 ? 1 : null) != null) {
            if ((i7 != -1 ? 1 : null) != null) {
                Object obj;
                Object obj2;
                GregorianCalendar gregorianCalendar;
                if (1 <= i6) {
                    if (31 >= i6) {
                        obj = 1;
                        if (obj == null) {
                            if (i5 < 0) {
                                if (23 >= i5) {
                                    obj = 1;
                                    if (obj == null) {
                                        if (i8 >= 0) {
                                            if (59 >= i8) {
                                                obj2 = 1;
                                                if (obj2 == null) {
                                                    if (i9 >= 0) {
                                                        if (59 >= i9) {
                                                            obj = 1;
                                                            if (obj == null) {
                                                                gregorianCalendar = new GregorianCalendar(Util.UTC);
                                                                gregorianCalendar.setLenient(false);
                                                                gregorianCalendar.set(1, i4);
                                                                gregorianCalendar.set(2, i7 - 1);
                                                                gregorianCalendar.set(5, i6);
                                                                gregorianCalendar.set(11, i5);
                                                                gregorianCalendar.set(12, i8);
                                                                gregorianCalendar.set(13, i9);
                                                                gregorianCalendar.set(14, 0);
                                                                return gregorianCalendar.getTimeInMillis();
                                                            }
                                                            throw new IllegalArgumentException(str3.toString());
                                                        }
                                                    }
                                                    obj = null;
                                                    if (obj == null) {
                                                        throw new IllegalArgumentException(str3.toString());
                                                    }
                                                    gregorianCalendar = new GregorianCalendar(Util.UTC);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, i4);
                                                    gregorianCalendar.set(2, i7 - 1);
                                                    gregorianCalendar.set(5, i6);
                                                    gregorianCalendar.set(11, i5);
                                                    gregorianCalendar.set(12, i8);
                                                    gregorianCalendar.set(13, i9);
                                                    gregorianCalendar.set(14, 0);
                                                    return gregorianCalendar.getTimeInMillis();
                                                }
                                                throw new IllegalArgumentException(str3.toString());
                                            }
                                        }
                                        obj2 = null;
                                        if (obj2 == null) {
                                            throw new IllegalArgumentException(str3.toString());
                                        }
                                        if (i9 >= 0) {
                                            if (59 >= i9) {
                                                obj = 1;
                                                if (obj == null) {
                                                    gregorianCalendar = new GregorianCalendar(Util.UTC);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, i4);
                                                    gregorianCalendar.set(2, i7 - 1);
                                                    gregorianCalendar.set(5, i6);
                                                    gregorianCalendar.set(11, i5);
                                                    gregorianCalendar.set(12, i8);
                                                    gregorianCalendar.set(13, i9);
                                                    gregorianCalendar.set(14, 0);
                                                    return gregorianCalendar.getTimeInMillis();
                                                }
                                                throw new IllegalArgumentException(str3.toString());
                                            }
                                        }
                                        obj = null;
                                        if (obj == null) {
                                            throw new IllegalArgumentException(str3.toString());
                                        }
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj = null;
                            if (obj == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            if (i8 >= 0) {
                                if (59 >= i8) {
                                    obj2 = 1;
                                    if (obj2 == null) {
                                        if (i9 >= 0) {
                                            if (59 >= i9) {
                                                obj = 1;
                                                if (obj == null) {
                                                    gregorianCalendar = new GregorianCalendar(Util.UTC);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, i4);
                                                    gregorianCalendar.set(2, i7 - 1);
                                                    gregorianCalendar.set(5, i6);
                                                    gregorianCalendar.set(11, i5);
                                                    gregorianCalendar.set(12, i8);
                                                    gregorianCalendar.set(13, i9);
                                                    gregorianCalendar.set(14, 0);
                                                    return gregorianCalendar.getTimeInMillis();
                                                }
                                                throw new IllegalArgumentException(str3.toString());
                                            }
                                        }
                                        obj = null;
                                        if (obj == null) {
                                            throw new IllegalArgumentException(str3.toString());
                                        }
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj2 = null;
                            if (obj2 == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            if (i9 >= 0) {
                                if (59 >= i9) {
                                    obj = 1;
                                    if (obj == null) {
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj = null;
                            if (obj == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            gregorianCalendar = new GregorianCalendar(Util.UTC);
                            gregorianCalendar.setLenient(false);
                            gregorianCalendar.set(1, i4);
                            gregorianCalendar.set(2, i7 - 1);
                            gregorianCalendar.set(5, i6);
                            gregorianCalendar.set(11, i5);
                            gregorianCalendar.set(12, i8);
                            gregorianCalendar.set(13, i9);
                            gregorianCalendar.set(14, 0);
                            return gregorianCalendar.getTimeInMillis();
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                }
                obj = null;
                if (obj == null) {
                    throw new IllegalArgumentException(str3.toString());
                }
                if (i5 < 0) {
                    if (23 >= i5) {
                        obj = 1;
                        if (obj == null) {
                            if (i8 >= 0) {
                                if (59 >= i8) {
                                    obj2 = 1;
                                    if (obj2 == null) {
                                        if (i9 >= 0) {
                                            if (59 >= i9) {
                                                obj = 1;
                                                if (obj == null) {
                                                    gregorianCalendar = new GregorianCalendar(Util.UTC);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, i4);
                                                    gregorianCalendar.set(2, i7 - 1);
                                                    gregorianCalendar.set(5, i6);
                                                    gregorianCalendar.set(11, i5);
                                                    gregorianCalendar.set(12, i8);
                                                    gregorianCalendar.set(13, i9);
                                                    gregorianCalendar.set(14, 0);
                                                    return gregorianCalendar.getTimeInMillis();
                                                }
                                                throw new IllegalArgumentException(str3.toString());
                                            }
                                        }
                                        obj = null;
                                        if (obj == null) {
                                            throw new IllegalArgumentException(str3.toString());
                                        }
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj2 = null;
                            if (obj2 == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            if (i9 >= 0) {
                                if (59 >= i9) {
                                    obj = 1;
                                    if (obj == null) {
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj = null;
                            if (obj == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            gregorianCalendar = new GregorianCalendar(Util.UTC);
                            gregorianCalendar.setLenient(false);
                            gregorianCalendar.set(1, i4);
                            gregorianCalendar.set(2, i7 - 1);
                            gregorianCalendar.set(5, i6);
                            gregorianCalendar.set(11, i5);
                            gregorianCalendar.set(12, i8);
                            gregorianCalendar.set(13, i9);
                            gregorianCalendar.set(14, 0);
                            return gregorianCalendar.getTimeInMillis();
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                }
                obj = null;
                if (obj == null) {
                    throw new IllegalArgumentException(str3.toString());
                }
                if (i8 >= 0) {
                    if (59 >= i8) {
                        obj2 = 1;
                        if (obj2 == null) {
                            if (i9 >= 0) {
                                if (59 >= i9) {
                                    obj = 1;
                                    if (obj == null) {
                                        gregorianCalendar = new GregorianCalendar(Util.UTC);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i4);
                                        gregorianCalendar.set(2, i7 - 1);
                                        gregorianCalendar.set(5, i6);
                                        gregorianCalendar.set(11, i5);
                                        gregorianCalendar.set(12, i8);
                                        gregorianCalendar.set(13, i9);
                                        gregorianCalendar.set(14, 0);
                                        return gregorianCalendar.getTimeInMillis();
                                    }
                                    throw new IllegalArgumentException(str3.toString());
                                }
                            }
                            obj = null;
                            if (obj == null) {
                                throw new IllegalArgumentException(str3.toString());
                            }
                            gregorianCalendar = new GregorianCalendar(Util.UTC);
                            gregorianCalendar.setLenient(false);
                            gregorianCalendar.set(1, i4);
                            gregorianCalendar.set(2, i7 - 1);
                            gregorianCalendar.set(5, i6);
                            gregorianCalendar.set(11, i5);
                            gregorianCalendar.set(12, i8);
                            gregorianCalendar.set(13, i9);
                            gregorianCalendar.set(14, 0);
                            return gregorianCalendar.getTimeInMillis();
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                }
                obj2 = null;
                if (obj2 == null) {
                    throw new IllegalArgumentException(str3.toString());
                }
                if (i9 >= 0) {
                    if (59 >= i9) {
                        obj = 1;
                        if (obj == null) {
                            gregorianCalendar = new GregorianCalendar(Util.UTC);
                            gregorianCalendar.setLenient(false);
                            gregorianCalendar.set(1, i4);
                            gregorianCalendar.set(2, i7 - 1);
                            gregorianCalendar.set(5, i6);
                            gregorianCalendar.set(11, i5);
                            gregorianCalendar.set(12, i8);
                            gregorianCalendar.set(13, i9);
                            gregorianCalendar.set(14, 0);
                            return gregorianCalendar.getTimeInMillis();
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                }
                obj = null;
                if (obj == null) {
                    throw new IllegalArgumentException(str3.toString());
                }
                gregorianCalendar = new GregorianCalendar(Util.UTC);
                gregorianCalendar.setLenient(false);
                gregorianCalendar.set(1, i4);
                gregorianCalendar.set(2, i7 - 1);
                gregorianCalendar.set(5, i6);
                gregorianCalendar.set(11, i5);
                gregorianCalendar.set(12, i8);
                gregorianCalendar.set(13, i9);
                gregorianCalendar.set(14, 0);
                return gregorianCalendar.getTimeInMillis();
            }
            throw new IllegalArgumentException(str3.toString());
        }
        throw new IllegalArgumentException(str3.toString());
    }

    private final int dateCharacterOffset(String str, int i, int i2, boolean z) {
        while (i < i2) {
            int i3;
            char charAt = str.charAt(i);
            if ((charAt >= ' ' || charAt == '\t') && charAt < '' && (('0' > charAt || '9' < charAt) && (('a' > charAt || 'z' < charAt) && ('A' > charAt || Matrix.MATRIX_TYPE_ZERO < charAt)))) {
                if (charAt != ':') {
                    i3 = 0;
                    if (i3 == (z ^ 1)) {
                        return i;
                    }
                    i++;
                }
            }
            i3 = 1;
            if (i3 == (z ^ 1)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private final long parseMaxAge(String str) {
        long j = Long.MIN_VALUE;
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 0) {
                j = parseLong;
            }
            return j;
        } catch (NumberFormatException e) {
            if (new Regex("-?\\d+").matches(str)) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, HelpFormatter.DEFAULT_OPT_PREFIX, false, 2, null) == null) {
                    j = Long.MAX_VALUE;
                }
                return j;
            }
            throw e;
        }
    }

    private final String parseDomain(String str) {
        String str2 = ".";
        if ((StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null) ^ 1) != 0) {
            str = HostnamesKt.toCanonicalHost(StringsKt__StringsKt.removePrefix(str, (CharSequence) str2));
            if (str != null) {
                return str;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @JvmStatic
    @NotNull
    public final List<Cookie> parseAll(@NotNull HttpUrl httpUrl, @NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "url");
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        headers = headers.values(HttpHeaders.SET_COOKIE);
        int size = headers.size();
        List list = null;
        for (int i = 0; i < size; i++) {
            Cookie parse = parse(httpUrl, (String) headers.get(i));
            if (parse != null) {
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(parse);
            }
        }
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        httpUrl = Collections.unmodifiableList(list);
        Intrinsics.checkExpressionValueIsNotNull(httpUrl, "Collections.unmodifiableList(cookies)");
        return httpUrl;
    }
}
