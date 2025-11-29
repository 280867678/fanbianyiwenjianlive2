package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class ExoFlags {

    /* renamed from: a */
    public final SparseBooleanArray f19465a;

    /* renamed from: a */
    public boolean m25641a(int i) {
        return this.f19465a.get(i);
    }

    /* renamed from: b */
    public int m25639b(int i) {
        Assertions.m25718a(i, 0, m25642a());
        return this.f19465a.keyAt(i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExoFlags)) {
            return false;
        }
        return this.f19465a.equals(((ExoFlags) obj).f19465a);
    }

    public int hashCode() {
        return this.f19465a.hashCode();
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final SparseBooleanArray f19466a = new SparseBooleanArray();

        /* renamed from: b */
        public boolean f19467b;

        /* renamed from: a */
        public Builder m25637a(int i) {
            Assertions.m25710b(!this.f19467b);
            this.f19466a.append(i, true);
            return this;
        }

        /* renamed from: a */
        public Builder m25636a(int i, boolean z) {
            return z ? m25637a(i) : this;
        }

        /* renamed from: a */
        public Builder m25634a(int... iArr) {
            for (int i : iArr) {
                m25637a(i);
            }
            return this;
        }

        /* renamed from: a */
        public Builder m25635a(ExoFlags exoFlags) {
            for (int i = 0; i < exoFlags.m25642a(); i++) {
                m25637a(exoFlags.m25639b(i));
            }
            return this;
        }

        /* renamed from: a */
        public ExoFlags m25638a() {
            Assertions.m25710b(!this.f19467b);
            this.f19467b = true;
            return new ExoFlags(this.f19466a);
        }
    }

    public ExoFlags(SparseBooleanArray sparseBooleanArray) {
        this.f19465a = sparseBooleanArray;
    }

    /* renamed from: a */
    public boolean m25640a(int... iArr) {
        for (int i : iArr) {
            if (m25641a(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public int m25642a() {
        return this.f19465a.size();
    }
}
