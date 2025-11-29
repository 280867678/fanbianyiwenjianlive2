package org.apache.http.config;

import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import org.apache.http.Consts;

/* loaded from: classes3.dex */
public class ConnectionConfig implements Cloneable {

    /* renamed from: a */
    public static final ConnectionConfig f42787a = new Builder().m1882a();

    /* renamed from: b */
    public final int f42788b;

    /* renamed from: c */
    public final int f42789c;

    /* renamed from: d */
    public final Charset f42790d;

    /* renamed from: e */
    public final CodingErrorAction f42791e;

    /* renamed from: f */
    public final CodingErrorAction f42792f;

    /* renamed from: g */
    public final MessageConstraints f42793g;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public int f42794a;

        /* renamed from: b */
        public int f42795b = -1;

        /* renamed from: c */
        public Charset f42796c;

        /* renamed from: d */
        public CodingErrorAction f42797d;

        /* renamed from: e */
        public CodingErrorAction f42798e;

        /* renamed from: f */
        public MessageConstraints f42799f;

        /* renamed from: a */
        public ConnectionConfig m1882a() {
            Charset charset = this.f42796c;
            if (charset == null && !(this.f42797d == null && this.f42798e == null)) {
                charset = Consts.f42555b;
            }
            Charset charset2 = charset;
            int i = this.f42794a;
            int i2 = i > 0 ? i : 8192;
            int i3 = this.f42795b;
            return new ConnectionConfig(i2, i3 >= 0 ? i3 : i2, charset2, this.f42797d, this.f42798e, this.f42799f);
        }
    }

    public ConnectionConfig(int i, int i2, Charset charset, CodingErrorAction codingErrorAction, CodingErrorAction codingErrorAction2, MessageConstraints messageConstraints) {
        this.f42788b = i;
        this.f42789c = i2;
        this.f42790d = charset;
        this.f42791e = codingErrorAction;
        this.f42792f = codingErrorAction2;
        this.f42793g = messageConstraints;
    }

    /* renamed from: a */
    public int m1888a() {
        return this.f42788b;
    }

    /* renamed from: c */
    public Charset m1887c() {
        return this.f42790d;
    }

    /* renamed from: d */
    public int m1886d() {
        return this.f42789c;
    }

    /* renamed from: e */
    public CodingErrorAction m1885e() {
        return this.f42791e;
    }

    /* renamed from: f */
    public MessageConstraints m1884f() {
        return this.f42793g;
    }

    /* renamed from: g */
    public CodingErrorAction m1883g() {
        return this.f42792f;
    }

    public String toString() {
        return "[bufferSize=" + this.f42788b + ", fragmentSizeHint=" + this.f42789c + ", charset=" + this.f42790d + ", malformedInputAction=" + this.f42791e + ", unmappableInputAction=" + this.f42792f + ", messageConstraints=" + this.f42793g + "]";
    }

    public ConnectionConfig clone() throws CloneNotSupportedException {
        return (ConnectionConfig) super.clone();
    }
}
