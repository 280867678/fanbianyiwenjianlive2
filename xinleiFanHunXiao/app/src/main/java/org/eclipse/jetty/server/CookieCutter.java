package org.eclipse.jetty.server;

import java.util.Locale;
import javax.servlet.http.Cookie;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes10.dex */
public class CookieCutter {
    private static final Logger LOG = Log.getLogger(CookieCutter.class);
    private Cookie[] _cookies;
    int _fields;
    private Cookie[] _lastCookies;
    Object _lazyFields;

    public Cookie[] getCookies() {
        Object obj;
        Cookie[] cookieArr = this._cookies;
        if (cookieArr != null) {
            return cookieArr;
        }
        if (this._lastCookies == null || (obj = this._lazyFields) == null || this._fields != LazyList.size(obj)) {
            parseFields();
        } else {
            this._cookies = this._lastCookies;
        }
        Cookie[] cookieArr2 = this._cookies;
        this._lastCookies = cookieArr2;
        return cookieArr2;
    }

    public void setCookies(Cookie[] cookieArr) {
        this._cookies = cookieArr;
        this._lastCookies = null;
        this._lazyFields = null;
        this._fields = 0;
    }

    public void reset() {
        this._cookies = null;
        this._fields = 0;
    }

    public void addCookieField(String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() != 0) {
                int size = LazyList.size(this._lazyFields);
                int i = this._fields;
                if (size > i) {
                    if (!trim.equals(LazyList.get(this._lazyFields, i))) {
                        while (true) {
                            int size2 = LazyList.size(this._lazyFields);
                            int i2 = this._fields;
                            if (size2 <= i2) {
                                break;
                            }
                            this._lazyFields = LazyList.remove(this._lazyFields, i2);
                        }
                    } else {
                        this._fields++;
                        return;
                    }
                }
                this._cookies = null;
                this._lastCookies = null;
                Object obj = this._lazyFields;
                int i3 = this._fields;
                this._fields = i3 + 1;
                this._lazyFields = LazyList.add(obj, i3, trim);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void parseFields() {
        Exception e;
        Cookie cookie = null;
        this._lastCookies = null;
        this._cookies = null;
        while (true) {
            int size = LazyList.size(this._lazyFields);
            int i = this._fields;
            if (size <= i) {
                break;
            }
            this._lazyFields = LazyList.remove(this._lazyFields, i);
        }
        Object obj = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this._fields) {
            String str = (String) LazyList.get(this._lazyFields, i2);
            int length = str.length();
            int i4 = length - 1;
            Object obj2 = obj;
            Cookie cookie2 = cookie;
            String str2 = cookie2;
            boolean z = false;
            int i5 = 0;
            boolean z2 = false;
            boolean z3 = false;
            int i6 = -1;
            int i7 = -1;
            String str3 = cookie2;
            while (i5 < length) {
                char charAt = str.charAt(i5);
                if (z) {
                    if (z3) {
                        z3 = false;
                    } else if (charAt == '\"') {
                        if (i5 == i4) {
                            if (z2) {
                                str2 = str.substring(i6, i5 + 1);
                            } else {
                                str3 = str.substring(i6, i5 + 1);
                                i7 = i5;
                                i6 = i6;
                                str2 = "";
                                z = false;
                                if (str2 != null || str3 == null) {
                                    z = z;
                                } else {
                                    String unquoteOnly = QuotedStringTokenizer.unquoteOnly(str3);
                                    String unquoteOnly2 = QuotedStringTokenizer.unquoteOnly(str2);
                                    try {
                                        if (unquoteOnly.startsWith("$")) {
                                            String lowerCase = unquoteOnly.toLowerCase(Locale.ENGLISH);
                                            if ("$path".equals(lowerCase)) {
                                                if (cookie != null) {
                                                    cookie.setPath(unquoteOnly2);
                                                }
                                            } else if ("$domain".equals(lowerCase)) {
                                                if (cookie != null) {
                                                    cookie.setDomain(unquoteOnly2);
                                                }
                                            } else if ("$port".equals(lowerCase)) {
                                                if (cookie != null) {
                                                    cookie.setComment("$port=" + unquoteOnly2);
                                                }
                                            } else if ("$version".equals(lowerCase)) {
                                                i3 = Integer.parseInt(unquoteOnly2);
                                            }
                                            cookie = cookie;
                                        } else {
                                            cookie = new Cookie(unquoteOnly, unquoteOnly2);
                                            if (i3 > 0) {
                                                try {
                                                    cookie.setVersion(i3);
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    LOG.debug(e);
                                                    z = z;
                                                    i6 = i6;
                                                    str3 = null;
                                                    str2 = null;
                                                    i5++;
                                                    length = length;
                                                    str3 = str3;
                                                }
                                            }
                                            obj2 = LazyList.add(obj2, cookie);
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        cookie = cookie;
                                    }
                                    z = z;
                                    i6 = i6;
                                    str3 = null;
                                    str2 = null;
                                }
                            }
                        }
                        i7 = i5;
                        i6 = i6;
                        z = false;
                        if (str2 != null) {
                        }
                        z = z;
                    } else if (charAt == '\\') {
                        z3 = true;
                    }
                    i5++;
                    length = length;
                    str3 = str3;
                } else if (z2) {
                    if (!(charAt == '\t' || charAt == ' ')) {
                        if (charAt == '\"') {
                            if (i6 < 0) {
                                i6 = i5;
                                z = true;
                            } else {
                                i6 = i6;
                            }
                            if (i5 == i4) {
                                str2 = str.substring(i6, i5 + 1);
                                i7 = i5;
                                if (str2 != null) {
                                }
                                z = z;
                            }
                            i7 = i5;
                        } else if (charAt != ';') {
                            i6 = i6 < 0 ? i5 : i6;
                            if (i5 == i4) {
                                str2 = str.substring(i6, i5 + 1);
                                i7 = i5;
                                if (str2 != null) {
                                }
                                z = z;
                            }
                            i7 = i5;
                        } else {
                            str2 = i6 >= 0 ? str.substring(i6, i7 + 1) : "";
                            z = z;
                            i6 = -1;
                            z2 = false;
                            if (str2 != null) {
                            }
                            z = z;
                        }
                    }
                    i5++;
                    length = length;
                    str3 = str3;
                } else {
                    if (!(charAt == '\t' || charAt == ' ')) {
                        if (charAt == '\"') {
                            if (i6 < 0) {
                                i6 = i5;
                                z = true;
                            } else {
                                i6 = i6;
                            }
                            if (i5 == i4) {
                                str3 = str.substring(i6, i5 + 1);
                                i7 = i5;
                                str2 = "";
                                if (str2 != null) {
                                }
                                z = z;
                            }
                            i7 = i5;
                        } else if (charAt == ';') {
                            if (i6 >= 0) {
                                str3 = str.substring(i6, i7 + 1);
                                str2 = "";
                            }
                            z = z;
                            i6 = -1;
                            if (str2 != null) {
                            }
                            z = z;
                        } else if (charAt != '=') {
                            i6 = i6 < 0 ? i5 : i6;
                            if (i5 == i4) {
                                str3 = str.substring(i6, i5 + 1);
                                i7 = i5;
                                str2 = "";
                                if (str2 != null) {
                                }
                                z = z;
                            }
                            i7 = i5;
                        } else {
                            if (i6 >= 0) {
                                str3 = str.substring(i6, i7 + 1);
                            }
                            z2 = true;
                            i6 = -1;
                        }
                    }
                    i5++;
                    length = length;
                    str3 = str3;
                }
                i5++;
                length = length;
                str3 = str3;
            }
            i2++;
            i3 = i3;
            obj = obj2;
            cookie = null;
        }
        this._cookies = (Cookie[]) LazyList.toArray(obj, Cookie.class);
        this._lastCookies = this._cookies;
    }
}
