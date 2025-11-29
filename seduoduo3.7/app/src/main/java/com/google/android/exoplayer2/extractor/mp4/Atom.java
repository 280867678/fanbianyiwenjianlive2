package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Atom {

    /* renamed from: a */
    public final int f15390a;

    /* loaded from: classes.dex */
    static final class ContainerAtom extends Atom {

        /* renamed from: b */
        public final long f15391b;

        /* renamed from: c */
        public final List<LeafAtom> f15392c = new ArrayList();

        /* renamed from: d */
        public final List<ContainerAtom> f15393d = new ArrayList();

        public ContainerAtom(int i, long j) {
            super(i);
            this.f15391b = j;
        }

        /* renamed from: a */
        public void m29126a(LeafAtom leafAtom) {
            this.f15392c.add(leafAtom);
        }

        @Nullable
        /* renamed from: d */
        public ContainerAtom m29125d(int i) {
            int size = this.f15393d.size();
            for (int i2 = 0; i2 < size; i2++) {
                ContainerAtom containerAtom = this.f15393d.get(i2);
                if (containerAtom.f15390a == i) {
                    return containerAtom;
                }
            }
            return null;
        }

        @Nullable
        /* renamed from: e */
        public LeafAtom m29124e(int i) {
            int size = this.f15392c.size();
            for (int i2 = 0; i2 < size; i2++) {
                LeafAtom leafAtom = this.f15392c.get(i2);
                if (leafAtom.f15390a == i) {
                    return leafAtom;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.Atom
        public String toString() {
            String a = Atom.m29130a(this.f15390a);
            String arrays = Arrays.toString(this.f15392c.toArray());
            String arrays2 = Arrays.toString(this.f15393d.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 22 + String.valueOf(arrays).length() + String.valueOf(arrays2).length());
            sb.append(a);
            sb.append(" leaves: ");
            sb.append(arrays);
            sb.append(" containers: ");
            sb.append(arrays2);
            return sb.toString();
        }

        /* renamed from: a */
        public void m29127a(ContainerAtom containerAtom) {
            this.f15393d.add(containerAtom);
        }
    }

    /* loaded from: classes.dex */
    static final class LeafAtom extends Atom {

        /* renamed from: b */
        public final ParsableByteArray f15394b;

        public LeafAtom(int i, ParsableByteArray parsableByteArray) {
            super(i);
            this.f15394b = parsableByteArray;
        }
    }

    public Atom(int i) {
        this.f15390a = i;
    }

    /* renamed from: a */
    public static String m29130a(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    /* renamed from: b */
    public static int m29129b(int i) {
        return i & 16777215;
    }

    /* renamed from: c */
    public static int m29128c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return m29130a(this.f15390a);
    }
}
