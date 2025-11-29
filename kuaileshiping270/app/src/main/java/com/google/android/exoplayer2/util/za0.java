package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.v50;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public abstract class za0<T> {

    /* loaded from: classes6.dex */
    public static final class OooO<T> extends za0<Map<String, T>> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final ra0<T, String> OooO0OO;
        public final boolean OooO0Oo;

        public OooO(Method method, int i, ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = ra0Var;
            this.OooO0Oo = z;
        }

        /* renamed from: OooO0Oo */
        public void OooO00o(bb0 bb0Var, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String OooO00o = this.OooO0OO.OooO00o(value);
                            if (OooO00o != null) {
                                bb0Var.OooO00o(key, OooO00o, this.OooO0Oo);
                            } else {
                                Method method = this.OooO00o;
                                int i = this.OooO0O0;
                                throw ib0.OooOOOO(method, i, "Field map value '" + value + "' converted to null by " + this.OooO0OO.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.OooO00o;
                            int i2 = this.OooO0O0;
                            throw ib0.OooOOOO(method2, i2, "Field map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Field map was null.", new Object[0]);
        }
    }

    /* loaded from: classes6.dex */
    public class OooO00o extends za0<Iterable<T>> {
        public OooO00o() {
        }

        /* renamed from: OooO0Oo */
        public void OooO00o(bb0 bb0Var, @Nullable Iterable<T> iterable) throws IOException {
            if (iterable != null) {
                for (T t : iterable) {
                    za0.this.OooO00o(bb0Var, t);
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0O0 extends za0<Object> {
        public OooO0O0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable Object obj) throws IOException {
            if (obj != null) {
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    za0.this.OooO00o(bb0Var, Array.get(obj, i));
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO<T> extends za0<T> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final ra0<T, a60> OooO0OO;

        public OooO0OO(Method method, int i, ra0<T, a60> ra0Var) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = ra0Var;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) {
            if (t != null) {
                try {
                    bb0Var.OooOO0(this.OooO0OO.OooO00o(t));
                } catch (IOException e) {
                    Method method = this.OooO00o;
                    int i = this.OooO0O0;
                    throw ib0.OooOOOo(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            } else {
                throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0o<T> extends za0<T> {
        public final String OooO00o;
        public final ra0<T, String> OooO0O0;
        public final boolean OooO0OO;

        public OooO0o(String str, ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = (String) Objects.requireNonNull(str, "name == null");
            this.OooO0O0 = ra0Var;
            this.OooO0OO = z;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException {
            String OooO00o;
            if (t != null && (OooO00o = this.OooO0O0.OooO00o(t)) != null) {
                bb0Var.OooO00o(this.OooO00o, OooO00o, this.OooO0OO);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0<T> extends za0<T> {
        public final String OooO00o;
        public final ra0<T, String> OooO0O0;

        public OooOO0(String str, ra0<T, String> ra0Var) {
            this.OooO00o = (String) Objects.requireNonNull(str, "name == null");
            this.OooO0O0 = ra0Var;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException {
            String OooO00o;
            if (t != null && (OooO00o = this.OooO0O0.OooO00o(t)) != null) {
                bb0Var.OooO0O0(this.OooO00o, OooO00o);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0O<T> extends za0<T> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final r50 OooO0OO;
        public final ra0<T, a60> OooO0Oo;

        public OooOO0O(Method method, int i, r50 r50Var, ra0<T, a60> ra0Var) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = r50Var;
            this.OooO0Oo = ra0Var;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) {
            if (t != null) {
                try {
                    bb0Var.OooO0OO(this.OooO0OO, this.OooO0Oo.OooO00o(t));
                } catch (IOException e) {
                    Method method = this.OooO00o;
                    int i = this.OooO0O0;
                    throw ib0.OooOOOO(method, i, "Unable to convert " + t + " to RequestBody", e);
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOO<T> extends za0<T> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final String OooO0OO;
        public final ra0<T, String> OooO0Oo;
        public final boolean OooO0o0;

        public OooOOO(Method method, int i, String str, ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = (String) Objects.requireNonNull(str, "name == null");
            this.OooO0Oo = ra0Var;
            this.OooO0o0 = z;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException {
            if (t != null) {
                bb0Var.OooO0o0(this.OooO0OO, this.OooO0Oo.OooO00o(t), this.OooO0o0);
                return;
            }
            Method method = this.OooO00o;
            int i = this.OooO0O0;
            throw ib0.OooOOOO(method, i, "Path parameter \"" + this.OooO0OO + "\" value must not be null.", new Object[0]);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOO0<T> extends za0<Map<String, T>> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final ra0<T, a60> OooO0OO;
        public final String OooO0Oo;

        public OooOOO0(Method method, int i, ra0<T, a60> ra0Var, String str) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = ra0Var;
            this.OooO0Oo = str;
        }

        /* renamed from: OooO0Oo */
        public void OooO00o(bb0 bb0Var, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            bb0Var.OooO0OO(r50.OooO0oO("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.OooO0Oo), this.OooO0OO.OooO00o(value));
                        } else {
                            Method method = this.OooO00o;
                            int i = this.OooO0O0;
                            throw ib0.OooOOOO(method, i, "Part map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Part map was null.", new Object[0]);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOOOO<T> extends za0<T> {
        public final String OooO00o;
        public final ra0<T, String> OooO0O0;
        public final boolean OooO0OO;

        public OooOOOO(String str, ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = (String) Objects.requireNonNull(str, "name == null");
            this.OooO0O0 = ra0Var;
            this.OooO0OO = z;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException {
            String OooO00o;
            if (t != null && (OooO00o = this.OooO0O0.OooO00o(t)) != null) {
                bb0Var.OooO0o(this.OooO00o, OooO00o, this.OooO0OO);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOo<T> extends za0<T> {
        public final ra0<T, String> OooO00o;
        public final boolean OooO0O0;

        public OooOo(ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = ra0Var;
            this.OooO0O0 = z;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException {
            if (t != null) {
                bb0Var.OooO0o(this.OooO00o.OooO00o(t), null, this.OooO0O0);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOo00<T> extends za0<Map<String, T>> {
        public final Method OooO00o;
        public final int OooO0O0;
        public final ra0<T, String> OooO0OO;
        public final boolean OooO0Oo;

        public OooOo00(Method method, int i, ra0<T, String> ra0Var, boolean z) {
            this.OooO00o = method;
            this.OooO0O0 = i;
            this.OooO0OO = ra0Var;
            this.OooO0Oo = z;
        }

        /* renamed from: OooO0Oo */
        public void OooO00o(bb0 bb0Var, @Nullable Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String OooO00o = this.OooO0OO.OooO00o(value);
                            if (OooO00o != null) {
                                bb0Var.OooO0o(key, OooO00o, this.OooO0Oo);
                            } else {
                                Method method = this.OooO00o;
                                int i = this.OooO0O0;
                                throw ib0.OooOOOO(method, i, "Query map value '" + value + "' converted to null by " + this.OooO0OO.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.OooO00o;
                            int i2 = this.OooO0O0;
                            throw ib0.OooOOOO(method2, i2, "Query map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "Query map was null", new Object[0]);
        }
    }

    /* loaded from: classes6.dex */
    public static final class Oooo0 extends za0<Object> {
        public final Method OooO00o;
        public final int OooO0O0;

        public Oooo0(Method method, int i) {
            this.OooO00o = method;
            this.OooO0O0 = i;
        }

        @Override // com.google.android.exoplayer2.util.za0
        public void OooO00o(bb0 bb0Var, @Nullable Object obj) {
            if (obj != null) {
                bb0Var.OooOO0O(obj);
                return;
            }
            throw ib0.OooOOOO(this.OooO00o, this.OooO0O0, "@Url parameter is null.", new Object[0]);
        }
    }

    /* loaded from: classes6.dex */
    public static final class Oooo000 extends za0<v50.OooO0O0> {
        public static final Oooo000 OooO00o = new Oooo000();

        /* renamed from: OooO0Oo */
        public void OooO00o(bb0 bb0Var, @Nullable v50.OooO0O0 oooO0O0) {
            if (oooO0O0 != null) {
                bb0Var.OooO0Oo(oooO0O0);
            }
        }
    }

    public abstract void OooO00o(bb0 bb0Var, @Nullable T t) throws IOException;

    public final za0<Object> OooO0O0() {
        return new OooO0O0();
    }

    public final za0<Iterable<T>> OooO0OO() {
        return new OooO00o();
    }
}
