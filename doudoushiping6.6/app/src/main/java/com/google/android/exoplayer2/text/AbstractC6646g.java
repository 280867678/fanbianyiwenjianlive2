package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.p209a.C6597a;
import com.google.android.exoplayer2.text.p209a.C6601c;
import com.google.android.exoplayer2.text.p210b.C6614a;
import com.google.android.exoplayer2.text.p211c.C6626a;
import com.google.android.exoplayer2.text.p212d.C6630a;
import com.google.android.exoplayer2.text.p213e.C6633a;
import com.google.android.exoplayer2.text.p214f.C6636a;
import com.google.android.exoplayer2.text.p215g.C6648a;
import com.google.android.exoplayer2.text.p216h.C6652b;
import com.google.android.exoplayer2.text.p216h.C6663g;
import com.google.android.exoplayer2.util.C6828n;

/* renamed from: com.google.android.exoplayer2.text.g */
/* loaded from: classes4.dex */
public interface AbstractC6646g {

    /* renamed from: a */
    public static final AbstractC6646g f21578a = new AbstractC6646g() { // from class: com.google.android.exoplayer2.text.g.1
        @Override // com.google.android.exoplayer2.text.AbstractC6646g
        /* renamed from: a */
        public boolean mo48549a(Format format) {
            String str = format.f17199h;
            return C6828n.f22548O.equals(str) || C6828n.f22549P.equals(str) || C6828n.f22559Z.equals(str) || C6828n.f22562ab.equals(str) || C6828n.f22558Y.equals(str) || C6828n.f22561aa.equals(str) || C6828n.f22556W.equals(str) || C6828n.f22563ac.equals(str) || C6828n.f22557X.equals(str) || C6828n.f22570aj.equals(str) || C6828n.f22566af.equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.android.exoplayer2.text.AbstractC6646g
        /* renamed from: b */
        public AbstractC6635f mo48548b(Format format) {
            char c;
            String str = format.f17199h;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(C6828n.f22570aj)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1248334819:
                    if (str.equals(C6828n.f22566af)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1026075066:
                    if (str.equals(C6828n.f22562ab)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1004728940:
                    if (str.equals(C6828n.f22548O)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 691401887:
                    if (str.equals(C6828n.f22561aa)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 822864842:
                    if (str.equals(C6828n.f22549P)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 930165504:
                    if (str.equals(C6828n.f22563ac)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    if (str.equals(C6828n.f22556W)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566016562:
                    if (str.equals(C6828n.f22557X)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1668750253:
                    if (str.equals(C6828n.f22558Y)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1693976202:
                    if (str.equals(C6828n.f22559Z)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return new C6663g();
                case 1:
                    return new C6630a(format.f17201j);
                case 2:
                    return new C6652b();
                case 3:
                    return new C6636a();
                case 4:
                    return new C6633a();
                case 5:
                    return new C6648a(format.f17201j);
                case 6:
                case 7:
                    return new C6597a(format.f17199h, format.f17192B);
                case '\b':
                    return new C6601c(format.f17192B);
                case '\t':
                    return new C6614a(format.f17201j);
                case '\n':
                    return new C6626a();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    };

    /* renamed from: a */
    boolean mo48549a(Format format);

    /* renamed from: b */
    AbstractC6635f mo48548b(Format format);
}
