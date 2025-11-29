package org.eclipse.jetty.server;

import com.seven.movie.common.utils.IOUtils;
import java.util.Locale;
import javax.servlet.http.Cookie;
import kotlin.text.Typography;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class CookieCutter {
    private static final Logger LOG = Log.getLogger(CookieCutter.class);
    private Cookie[] _cookies;
    int _fields;
    private Cookie[] _lastCookies;
    Object _lazyFields;

    public Cookie[] getCookies() {
        Cookie[] cookieArr = this._cookies;
        if (cookieArr != null) {
            return cookieArr;
        }
        if (this._lastCookies != null) {
            Object obj = this._lazyFields;
            if (obj != null && this._fields == LazyList.size(obj)) {
                this._cookies = this._lastCookies;
                cookieArr = this._cookies;
                this._lastCookies = cookieArr;
                return cookieArr;
            }
        }
        parseFields();
        cookieArr = this._cookies;
        this._lastCookies = cookieArr;
        return cookieArr;
    }

    public void setCookies(Cookie[] cookieArr) {
        this._cookies = cookieArr;
        this._lastCookies = null;
        this._lazyFields = null;
        this._fields = null;
    }

    public void reset() {
        this._cookies = null;
        this._fields = 0;
    }

    public void addCookieField(String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() != 0) {
                int size = LazyList.size(this._lazyFields);
                int i = this._fields;
                if (size > i) {
                    if (!str.equals(LazyList.get(this._lazyFields, i))) {
                        while (true) {
                            size = LazyList.size(this._lazyFields);
                            i = this._fields;
                            if (size <= i) {
                                break;
                            }
                            this._lazyFields = LazyList.remove(this._lazyFields, i);
                        }
                    } else {
                        this._fields++;
                        return;
                    }
                }
                this._cookies = null;
                this._lastCookies = null;
                Object obj = this._lazyFields;
                i = this._fields;
                this._fields = i + 1;
                this._lazyFields = LazyList.add(obj, i, str);
            }
        }
    }

    protected void parseFields() {
        Cookie cookie;
        Throwable e;
        Cookie[] cookieArr = null;
        this._lastCookies = null;
        this._cookies = null;
        while (true) {
            int size = LazyList.size(r1._lazyFields);
            int i = r1._fields;
            if (size <= i) {
                break;
            }
            r1._lazyFields = LazyList.remove(r1._lazyFields, i);
        }
        Object obj = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < r1._fields) {
            String str = (String) LazyList.get(r1._lazyFields, i2);
            int length = str.length();
            int i4 = length - 1;
            Object obj2 = obj;
            Cookie cookie2 = cookieArr;
            String str2 = cookie2;
            String str3 = str2;
            int i5 = i3;
            obj = null;
            i3 = 0;
            Object obj3 = null;
            Object obj4 = null;
            int i6 = -1;
            int i7 = -1;
            while (i3 < length) {
                int i8;
                char charAt = str.charAt(i3);
                int i9 = length;
                String str4 = "";
                Object obj5;
                if (obj != null) {
                    if (obj4 != null) {
                        obj4 = null;
                    } else if (charAt == Typography.quote) {
                        if (i3 == i4) {
                            if (obj3 != null) {
                                str3 = str.substring(i6, i3 + 1);
                            } else {
                                str2 = str.substring(i6, i3 + 1);
                                i7 = i3;
                                i8 = i6;
                                str3 = str4;
                                obj5 = null;
                                if (str3 != null || str2 == null) {
                                    obj = obj5;
                                } else {
                                    String unquoteOnly = QuotedStringTokenizer.unquoteOnly(str2);
                                    String unquoteOnly2 = QuotedStringTokenizer.unquoteOnly(str3);
                                    try {
                                        if (unquoteOnly.startsWith("$")) {
                                            unquoteOnly = unquoteOnly.toLowerCase(Locale.ENGLISH);
                                            if ("$path".equals(unquoteOnly)) {
                                                if (cookie2 != null) {
                                                    cookie2.setPath(unquoteOnly2);
                                                }
                                            } else if ("$domain".equals(unquoteOnly)) {
                                                if (cookie2 != null) {
                                                    cookie2.setDomain(unquoteOnly2);
                                                }
                                            } else if ("$port".equals(unquoteOnly)) {
                                                if (cookie2 != null) {
                                                    StringBuilder stringBuilder = new StringBuilder();
                                                    stringBuilder.append("$port=");
                                                    stringBuilder.append(unquoteOnly2);
                                                    cookie2.setComment(stringBuilder.toString());
                                                }
                                            } else if ("$version".equals(unquoteOnly)) {
                                                i5 = Integer.parseInt(unquoteOnly2);
                                            }
                                            cookie = cookie2;
                                        } else {
                                            cookie = new Cookie(unquoteOnly, unquoteOnly2);
                                            if (i5 > 0) {
                                                try {
                                                    cookie.setVersion(i5);
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    LOG.debug(e);
                                                    obj = obj5;
                                                    i6 = i8;
                                                    cookie2 = cookie;
                                                    str2 = null;
                                                    str3 = null;
                                                    i3++;
                                                    length = i9;
                                                }
                                            }
                                            obj2 = LazyList.add(obj2, cookie);
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        cookie = cookie2;
                                        LOG.debug(e);
                                        obj = obj5;
                                        i6 = i8;
                                        cookie2 = cookie;
                                        str2 = null;
                                        str3 = null;
                                        i3++;
                                        length = i9;
                                    }
                                    obj = obj5;
                                    i6 = i8;
                                    cookie2 = cookie;
                                    str2 = null;
                                    str3 = null;
                                }
                            }
                        }
                        i7 = i3;
                        i8 = i6;
                        obj5 = null;
                        if (str3 != null) {
                        }
                        obj = obj5;
                    } else if (charAt == IOUtils.DIR_SEPARATOR_WINDOWS) {
                        obj4 = 1;
                    }
                    i3++;
                    length = i9;
                } else {
                    if (obj3 != null) {
                        if (!(charAt == '\t' || charAt == ' ')) {
                            if (charAt == Typography.quote) {
                                if (i6 < 0) {
                                    i8 = i3;
                                    obj = 1;
                                } else {
                                    i8 = i6;
                                }
                                if (i3 == i4) {
                                    str3 = str.substring(i8, i3 + 1);
                                }
                            } else if (charAt != ';') {
                                i8 = i6 < 0 ? i3 : i6;
                                if (i3 == i4) {
                                    str3 = str.substring(i8, i3 + 1);
                                }
                            } else {
                                if (i6 >= 0) {
                                    str3 = str.substring(i6, i7 + 1);
                                } else {
                                    str3 = str4;
                                }
                                obj5 = obj;
                                i8 = -1;
                                obj3 = null;
                                if (str3 != null) {
                                }
                                obj = obj5;
                            }
                            obj5 = obj;
                            i7 = i3;
                            if (str3 != null) {
                            }
                            obj = obj5;
                        }
                        i3++;
                        length = i9;
                    } else {
                        if (!(charAt == '\t' || charAt == ' ')) {
                            if (charAt == Typography.quote) {
                                if (i6 < 0) {
                                    i8 = i3;
                                    obj = 1;
                                } else {
                                    i8 = i6;
                                }
                                if (i3 == i4) {
                                    str2 = str.substring(i8, i3 + 1);
                                }
                            } else if (charAt == ';') {
                                if (i6 >= 0) {
                                    str2 = str.substring(i6, i7 + 1);
                                    str3 = str4;
                                }
                                obj5 = obj;
                                i8 = -1;
                                if (str3 != null) {
                                }
                                obj = obj5;
                            } else if (charAt != '=') {
                                i8 = i6 < 0 ? i3 : i6;
                                if (i3 == i4) {
                                    str2 = str.substring(i8, i3 + 1);
                                }
                            } else {
                                if (i6 >= 0) {
                                    str2 = str.substring(i6, i7 + 1);
                                }
                                obj3 = 1;
                                i6 = -1;
                            }
                            obj5 = obj;
                            i7 = i3;
                            str3 = str4;
                            if (str3 != null) {
                            }
                            obj = obj5;
                        }
                        i3++;
                        length = i9;
                    }
                    i7 = i3;
                }
                i6 = i8;
                i3++;
                length = i9;
            }
            i2++;
            i3 = i5;
            obj = obj2;
            cookieArr = null;
        }
        r1._cookies = (Cookie[]) LazyList.toArray(obj, Cookie.class);
        r1._lastCookies = r1._cookies;
    }
}
