package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.j.c;
import com.google.android.exoplayer2.text.webvtt.b;
import com.google.android.exoplayer2.text.webvtt.f;
import com.google.android.exoplayer2.util.n;

/* compiled from: SubtitleDecoderFactory.java */
/* loaded from: classes.dex */
public interface e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f5337a = new a();

    /* compiled from: SubtitleDecoderFactory.java */
    /* loaded from: classes.dex */
    static class a implements e {
        a() {
        }

        @Override // com.google.android.exoplayer2.text.e
        public boolean a(Format format) {
            String str = format.t0;
            return n.O.equals(str) || n.P.equals(str) || n.Z.equals(str) || n.b0.equals(str) || n.Y.equals(str) || n.a0.equals(str) || n.W.equals(str) || n.c0.equals(str) || n.X.equals(str) || n.j0.equals(str) || n.f0.equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.android.exoplayer2.text.e
        public d b(Format format) {
            char c2;
            String str = format.t0;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(n.j0)) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals(n.f0)) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals(n.b0)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals(n.O)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals(n.a0)) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals(n.P)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 930165504:
                    if (str.equals(n.c0)) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1566015601:
                    if (str.equals(n.W)) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1566016562:
                    if (str.equals(n.X)) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals(n.Y)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals(n.Z)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    return new f();
                case 1:
                    return new com.google.android.exoplayer2.text.m.a(format.v0);
                case 2:
                    return new b();
                case 3:
                    return new com.google.android.exoplayer2.text.ttml.a();
                case 4:
                    return new com.google.android.exoplayer2.text.n.a();
                case 5:
                    return new com.google.android.exoplayer2.text.o.a(format.v0);
                case 6:
                case 7:
                    return new com.google.android.exoplayer2.text.j.a(format.t0, format.N0);
                case '\b':
                    return new c(format.N0);
                case '\t':
                    return new com.google.android.exoplayer2.text.k.a(format.v0);
                case '\n':
                    return new com.google.android.exoplayer2.text.l.a();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    }

    boolean a(Format format);

    d b(Format format);
}
