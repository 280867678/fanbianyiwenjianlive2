package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r50;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class z50 {
    public final s50 OooO00o;
    public final String OooO0O0;
    public final r50 OooO0OO;
    @Nullable
    public final a60 OooO0Oo;
    @Nullable
    public volatile b50 OooO0o;
    public final Map<Class<?>, Object> OooO0o0;

    public z50(OooO00o oooO00o) {
        this.OooO00o = oooO00o.OooO00o;
        this.OooO0O0 = oooO00o.OooO0O0;
        this.OooO0OO = oooO00o.OooO0OO.OooO0Oo();
        this.OooO0Oo = oooO00o.OooO0Oo;
        this.OooO0o0 = j60.OooOo0(oooO00o.OooO0o0);
    }

    @Nullable
    public <T> T OooO(Class<? extends T> cls) {
        return cls.cast(this.OooO0o0.get(cls));
    }

    @Nullable
    public a60 OooO00o() {
        return this.OooO0Oo;
    }

    public b50 OooO0O0() {
        b50 b50Var = this.OooO0o;
        if (b50Var != null) {
            return b50Var;
        }
        b50 OooOO0O = b50.OooOO0O(this.OooO0OO);
        this.OooO0o = OooOO0O;
        return OooOO0O;
    }

    @Nullable
    public String OooO0OO(String str) {
        return this.OooO0OO.OooO0OO(str);
    }

    public List<String> OooO0Oo(String str) {
        return this.OooO0OO.OooOO0(str);
    }

    public boolean OooO0o() {
        return this.OooO00o.OooOOO();
    }

    public r50 OooO0o0() {
        return this.OooO0OO;
    }

    public String OooO0oO() {
        return this.OooO0O0;
    }

    public OooO00o OooO0oo() {
        return new OooO00o(this);
    }

    public s50 OooOO0() {
        return this.OooO00o;
    }

    public String toString() {
        return "Request{method=" + this.OooO0O0 + ", url=" + this.OooO00o + ", tags=" + this.OooO0o0 + '}';
    }

    /* loaded from: classes5.dex */
    public static class OooO00o {
        @Nullable
        public s50 OooO00o;
        public String OooO0O0;
        public r50.OooO00o OooO0OO;
        @Nullable
        public a60 OooO0Oo;
        public Map<Class<?>, Object> OooO0o0;

        public OooO00o() {
            this.OooO0o0 = Collections.emptyMap();
            this.OooO0O0 = "GET";
            this.OooO0OO = new r50.OooO00o();
        }

        public OooO00o OooO(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                OooOO0(s50.OooOO0o(str));
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public OooO00o OooO00o(String str, String str2) {
            this.OooO0OO.OooO00o(str, str2);
            return this;
        }

        public z50 OooO0O0() {
            if (this.OooO00o != null) {
                return new z50(this);
            }
            throw new IllegalStateException("url == null");
        }

        public OooO00o OooO0OO(String str, String str2) {
            this.OooO0OO.OooO0oO(str, str2);
            return this;
        }

        public OooO00o OooO0Oo(r50 r50Var) {
            this.OooO0OO = r50Var.OooO0o();
            return this;
        }

        public OooO00o OooO0o(a60 a60Var) {
            OooO0o0("POST", a60Var);
            return this;
        }

        public OooO00o OooO0o0(String str, @Nullable a60 a60Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (a60Var != null && !h70.OooO0O0(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (a60Var != null || !h70.OooO0o0(str)) {
                this.OooO0O0 = str;
                this.OooO0Oo = a60Var;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        public OooO00o OooO0oO(String str) {
            this.OooO0OO.OooO0o(str);
            return this;
        }

        public <T> OooO00o OooO0oo(Class<? super T> cls, @Nullable T t) {
            if (cls != null) {
                if (t == null) {
                    this.OooO0o0.remove(cls);
                } else {
                    if (this.OooO0o0.isEmpty()) {
                        this.OooO0o0 = new LinkedHashMap();
                    }
                    this.OooO0o0.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public OooO00o OooOO0(s50 s50Var) {
            if (s50Var != null) {
                this.OooO00o = s50Var;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public OooO00o(z50 z50Var) {
            Map<Class<?>, Object> map;
            this.OooO0o0 = Collections.emptyMap();
            this.OooO00o = z50Var.OooO00o;
            this.OooO0O0 = z50Var.OooO0O0;
            this.OooO0Oo = z50Var.OooO0Oo;
            if (z50Var.OooO0o0.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(z50Var.OooO0o0);
            }
            this.OooO0o0 = map;
            this.OooO0OO = z50Var.OooO0OO.OooO0o();
        }
    }
}
