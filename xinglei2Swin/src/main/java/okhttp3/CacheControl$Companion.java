package okhttp3;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okhttp3.internal.Util;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001e\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/CacheControl$Companion;", "", "()V", "FORCE_CACHE", "Lokhttp3/CacheControl;", "FORCE_NETWORK", "parse", "headers", "Lokhttp3/Headers;", "indexOfElement", "", "", "characters", "startIndex", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CacheControl$Companion {
    private CacheControl$Companion() {
    }

    @JvmStatic
    @NotNull
    public final CacheControl parse(@NotNull Headers headers) {
        CacheControl$Companion cacheControl$Companion = this;
        Headers headers2 = headers;
        Intrinsics.checkParameterIsNotNull(headers2, "headers");
        int size = headers.size();
        boolean z = true;
        int i = 0;
        Object obj = 1;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = -1;
        int i3 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i < size) {
            int i6;
            int indexOfElement;
            String str2;
            CharSequence substring;
            String str3;
            int i7;
            String str4;
            Object obj2;
            String str5;
            int indexOfElement2;
            CharSequence substring2;
            String name = headers2.name(i);
            String value = headers2.value(i);
            if (StringsKt__StringsJVMKt.equals(name, "Cache-Control", z)) {
                if (str == null) {
                    str = value;
                    i6 = 0;
                    while (i6 < value.length()) {
                        indexOfElement = indexOfElement(value, "=,;", i6);
                        str2 = "null cannot be cast to non-null type java.lang.String";
                        if (value == null) {
                            substring = value.substring(i6, indexOfElement);
                            str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
                            Intrinsics.checkExpressionValueIsNotNull(substring, str3);
                            i7 = size;
                            str4 = "null cannot be cast to non-null type kotlin.CharSequence";
                            if (substring == null) {
                                name = StringsKt__StringsKt.trim(substring).toString();
                                obj2 = obj;
                                if (indexOfElement == value.length()) {
                                    str5 = str;
                                    if (value.charAt(indexOfElement) != ',') {
                                        if (value.charAt(indexOfElement) == ';') {
                                            indexOfElement = Util.indexOfNonWhitespace(value, indexOfElement + 1);
                                            if (indexOfElement < value.length() || value.charAt(indexOfElement) != Typography.quote) {
                                                indexOfElement2 = indexOfElement(value, ",;", indexOfElement);
                                                if (value == null) {
                                                    substring2 = value.substring(indexOfElement, indexOfElement2);
                                                    Intrinsics.checkExpressionValueIsNotNull(substring2, str3);
                                                    if (substring2 == null) {
                                                        str3 = StringsKt__StringsKt.trim(substring2).toString();
                                                        indexOfElement = indexOfElement2;
                                                        z = true;
                                                        if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.NO_CACHE, name, true)) {
                                                            z2 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("no-store", name, true)) {
                                                            z3 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("max-age", name, true)) {
                                                            i2 = Util.toNonNegativeInt(str3, -1);
                                                        } else if (StringsKt__StringsJVMKt.equals("s-maxage", name, true)) {
                                                            i3 = Util.toNonNegativeInt(str3, -1);
                                                        } else if (StringsKt__StringsJVMKt.equals("private", name, true)) {
                                                            z4 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("public", name, true)) {
                                                            z5 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("must-revalidate", name, true)) {
                                                            z6 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("max-stale", name, true)) {
                                                            i4 = Util.toNonNegativeInt(str3, Integer.MAX_VALUE);
                                                        } else if (StringsKt__StringsJVMKt.equals("min-fresh", name, true)) {
                                                            i5 = Util.toNonNegativeInt(str3, -1);
                                                        } else if (StringsKt__StringsJVMKt.equals("only-if-cached", name, true)) {
                                                            z7 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("no-transform", name, true)) {
                                                            z8 = true;
                                                        } else if (StringsKt__StringsJVMKt.equals("immutable", name, true)) {
                                                            z9 = true;
                                                        }
                                                        headers2 = headers;
                                                        i6 = indexOfElement;
                                                        size = i7;
                                                        obj = obj2;
                                                        str = str5;
                                                    } else {
                                                        throw new TypeCastException(str4);
                                                    }
                                                }
                                                throw new TypeCastException(str2);
                                            }
                                            size = indexOfElement + 1;
                                            indexOfElement = StringsKt__StringsKt.indexOf$default((CharSequence) value, (char) Typography.quote, size, false, 4, null);
                                            if (value != null) {
                                                str4 = value.substring(size, indexOfElement);
                                                Intrinsics.checkExpressionValueIsNotNull(str4, str3);
                                                indexOfElement++;
                                                str3 = str4;
                                                z = true;
                                                if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.NO_CACHE, name, true)) {
                                                    z2 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("no-store", name, true)) {
                                                    z3 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("max-age", name, true)) {
                                                    i2 = Util.toNonNegativeInt(str3, -1);
                                                } else if (StringsKt__StringsJVMKt.equals("s-maxage", name, true)) {
                                                    i3 = Util.toNonNegativeInt(str3, -1);
                                                } else if (StringsKt__StringsJVMKt.equals("private", name, true)) {
                                                    z4 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("public", name, true)) {
                                                    z5 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("must-revalidate", name, true)) {
                                                    z6 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("max-stale", name, true)) {
                                                    i4 = Util.toNonNegativeInt(str3, Integer.MAX_VALUE);
                                                } else if (StringsKt__StringsJVMKt.equals("min-fresh", name, true)) {
                                                    i5 = Util.toNonNegativeInt(str3, -1);
                                                } else if (StringsKt__StringsJVMKt.equals("only-if-cached", name, true)) {
                                                    z7 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("no-transform", name, true)) {
                                                    z8 = true;
                                                } else if (StringsKt__StringsJVMKt.equals("immutable", name, true)) {
                                                    z9 = true;
                                                }
                                                headers2 = headers;
                                                i6 = indexOfElement;
                                                size = i7;
                                                obj = obj2;
                                                str = str5;
                                            } else {
                                                throw new TypeCastException(str2);
                                            }
                                        }
                                    }
                                } else {
                                    str5 = str;
                                }
                                indexOfElement++;
                                str3 = null;
                                z = true;
                                if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.NO_CACHE, name, true)) {
                                    z2 = true;
                                } else if (StringsKt__StringsJVMKt.equals("no-store", name, true)) {
                                    z3 = true;
                                } else if (StringsKt__StringsJVMKt.equals("max-age", name, true)) {
                                    i2 = Util.toNonNegativeInt(str3, -1);
                                } else if (StringsKt__StringsJVMKt.equals("s-maxage", name, true)) {
                                    i3 = Util.toNonNegativeInt(str3, -1);
                                } else if (StringsKt__StringsJVMKt.equals("private", name, true)) {
                                    z4 = true;
                                } else if (StringsKt__StringsJVMKt.equals("public", name, true)) {
                                    z5 = true;
                                } else if (StringsKt__StringsJVMKt.equals("must-revalidate", name, true)) {
                                    z6 = true;
                                } else if (StringsKt__StringsJVMKt.equals("max-stale", name, true)) {
                                    i4 = Util.toNonNegativeInt(str3, Integer.MAX_VALUE);
                                } else if (StringsKt__StringsJVMKt.equals("min-fresh", name, true)) {
                                    i5 = Util.toNonNegativeInt(str3, -1);
                                } else if (StringsKt__StringsJVMKt.equals("only-if-cached", name, true)) {
                                    z7 = true;
                                } else if (StringsKt__StringsJVMKt.equals("no-transform", name, true)) {
                                    z8 = true;
                                } else if (StringsKt__StringsJVMKt.equals("immutable", name, true)) {
                                    z9 = true;
                                }
                                headers2 = headers;
                                i6 = indexOfElement;
                                size = i7;
                                obj = obj2;
                                str = str5;
                            } else {
                                throw new TypeCastException(str4);
                            }
                        }
                        throw new TypeCastException(str2);
                    }
                    i7 = size;
                    obj2 = obj;
                    str5 = str;
                    i++;
                    headers2 = headers;
                    size = i7;
                }
            } else if (!StringsKt__StringsJVMKt.equals(name, HttpHeaders.PRAGMA, z)) {
                i7 = size;
                i++;
                headers2 = headers;
                size = i7;
            }
            obj = null;
            i6 = 0;
            while (i6 < value.length()) {
                indexOfElement = indexOfElement(value, "=,;", i6);
                str2 = "null cannot be cast to non-null type java.lang.String";
                if (value == null) {
                    throw new TypeCastException(str2);
                }
                substring = value.substring(i6, indexOfElement);
                str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
                Intrinsics.checkExpressionValueIsNotNull(substring, str3);
                i7 = size;
                str4 = "null cannot be cast to non-null type kotlin.CharSequence";
                if (substring == null) {
                    throw new TypeCastException(str4);
                }
                name = StringsKt__StringsKt.trim(substring).toString();
                obj2 = obj;
                if (indexOfElement == value.length()) {
                    str5 = str;
                } else {
                    str5 = str;
                    if (value.charAt(indexOfElement) != ',') {
                        if (value.charAt(indexOfElement) == ';') {
                            indexOfElement = Util.indexOfNonWhitespace(value, indexOfElement + 1);
                            if (indexOfElement < value.length()) {
                            }
                            indexOfElement2 = indexOfElement(value, ",;", indexOfElement);
                            if (value == null) {
                                throw new TypeCastException(str2);
                            }
                            substring2 = value.substring(indexOfElement, indexOfElement2);
                            Intrinsics.checkExpressionValueIsNotNull(substring2, str3);
                            if (substring2 == null) {
                                throw new TypeCastException(str4);
                            }
                            str3 = StringsKt__StringsKt.trim(substring2).toString();
                            indexOfElement = indexOfElement2;
                            z = true;
                            if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.NO_CACHE, name, true)) {
                                z2 = true;
                            } else if (StringsKt__StringsJVMKt.equals("no-store", name, true)) {
                                z3 = true;
                            } else if (StringsKt__StringsJVMKt.equals("max-age", name, true)) {
                                i2 = Util.toNonNegativeInt(str3, -1);
                            } else if (StringsKt__StringsJVMKt.equals("s-maxage", name, true)) {
                                i3 = Util.toNonNegativeInt(str3, -1);
                            } else if (StringsKt__StringsJVMKt.equals("private", name, true)) {
                                z4 = true;
                            } else if (StringsKt__StringsJVMKt.equals("public", name, true)) {
                                z5 = true;
                            } else if (StringsKt__StringsJVMKt.equals("must-revalidate", name, true)) {
                                z6 = true;
                            } else if (StringsKt__StringsJVMKt.equals("max-stale", name, true)) {
                                i4 = Util.toNonNegativeInt(str3, Integer.MAX_VALUE);
                            } else if (StringsKt__StringsJVMKt.equals("min-fresh", name, true)) {
                                i5 = Util.toNonNegativeInt(str3, -1);
                            } else if (StringsKt__StringsJVMKt.equals("only-if-cached", name, true)) {
                                z7 = true;
                            } else if (StringsKt__StringsJVMKt.equals("no-transform", name, true)) {
                                z8 = true;
                            } else if (StringsKt__StringsJVMKt.equals("immutable", name, true)) {
                                z9 = true;
                            }
                            headers2 = headers;
                            i6 = indexOfElement;
                            size = i7;
                            obj = obj2;
                            str = str5;
                        }
                    }
                }
                indexOfElement++;
                str3 = null;
                z = true;
                if (StringsKt__StringsJVMKt.equals(HttpHeaderValues.NO_CACHE, name, true)) {
                    z2 = true;
                } else if (StringsKt__StringsJVMKt.equals("no-store", name, true)) {
                    z3 = true;
                } else if (StringsKt__StringsJVMKt.equals("max-age", name, true)) {
                    i2 = Util.toNonNegativeInt(str3, -1);
                } else if (StringsKt__StringsJVMKt.equals("s-maxage", name, true)) {
                    i3 = Util.toNonNegativeInt(str3, -1);
                } else if (StringsKt__StringsJVMKt.equals("private", name, true)) {
                    z4 = true;
                } else if (StringsKt__StringsJVMKt.equals("public", name, true)) {
                    z5 = true;
                } else if (StringsKt__StringsJVMKt.equals("must-revalidate", name, true)) {
                    z6 = true;
                } else if (StringsKt__StringsJVMKt.equals("max-stale", name, true)) {
                    i4 = Util.toNonNegativeInt(str3, Integer.MAX_VALUE);
                } else if (StringsKt__StringsJVMKt.equals("min-fresh", name, true)) {
                    i5 = Util.toNonNegativeInt(str3, -1);
                } else if (StringsKt__StringsJVMKt.equals("only-if-cached", name, true)) {
                    z7 = true;
                } else if (StringsKt__StringsJVMKt.equals("no-transform", name, true)) {
                    z8 = true;
                } else if (StringsKt__StringsJVMKt.equals("immutable", name, true)) {
                    z9 = true;
                }
                headers2 = headers;
                i6 = indexOfElement;
                size = i7;
                obj = obj2;
                str = str5;
            }
            i7 = size;
            obj2 = obj;
            str5 = str;
            i++;
            headers2 = headers;
            size = i7;
        }
        return new CacheControl(z2, z3, i2, i3, z4, z5, z6, i4, i5, z7, z8, z9, obj == null ? null : str, null);
    }

    static /* synthetic */ int indexOfElement$default(CacheControl$Companion cacheControl$Companion, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return cacheControl$Companion.indexOfElement(str, str2, i);
    }

    private final int indexOfElement(@NotNull String str, String str2, int i) {
        int length = str.length();
        while (i < length) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, str.charAt(i), false, 2, null)) {
                return i;
            }
            i++;
        }
        return str.length();
    }
}
