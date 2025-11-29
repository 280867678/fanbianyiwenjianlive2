package org.apache.http.config;

/* loaded from: classes3.dex */
public class MessageConstraints implements Cloneable {

    /* renamed from: a */
    public static final MessageConstraints f42800a = new Builder().m1878a();

    /* renamed from: b */
    public final int f42801b;

    /* renamed from: c */
    public final int f42802c;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public int f42803a = -1;

        /* renamed from: b */
        public int f42804b = -1;

        /* renamed from: a */
        public Builder m1877a(int i) {
            this.f42804b = i;
            return this;
        }

        /* renamed from: b */
        public Builder m1876b(int i) {
            this.f42803a = i;
            return this;
        }

        /* renamed from: a */
        public MessageConstraints m1878a() {
            return new MessageConstraints(this.f42803a, this.f42804b);
        }
    }

    public MessageConstraints(int i, int i2) {
        this.f42801b = i;
        this.f42802c = i2;
    }

    /* renamed from: a */
    public static Builder m1881a() {
        return new Builder();
    }

    /* renamed from: c */
    public int m1880c() {
        return this.f42802c;
    }

    /* renamed from: d */
    public int m1879d() {
        return this.f42801b;
    }

    public String toString() {
        return "[maxLineLength=" + this.f42801b + ", maxHeaderCount=" + this.f42802c + "]";
    }

    public MessageConstraints clone() throws CloneNotSupportedException {
        return (MessageConstraints) super.clone();
    }
}
