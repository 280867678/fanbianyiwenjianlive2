package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.C6275a;
import com.google.android.exoplayer2.metadata.id3.C6287a;
import com.google.android.exoplayer2.metadata.scte35.C6299a;
import com.google.android.exoplayer2.util.C6828n;

/* renamed from: com.google.android.exoplayer2.metadata.b */
/* loaded from: classes4.dex */
public interface AbstractC6268b {

    /* renamed from: a */
    public static final AbstractC6268b f19548a = new AbstractC6268b() { // from class: com.google.android.exoplayer2.metadata.b.1
        @Override // com.google.android.exoplayer2.metadata.AbstractC6268b
        /* renamed from: a */
        public boolean mo49939a(Format format) {
            String str = format.f17199h;
            return C6828n.f22555V.equals(str) || C6828n.f22569ai.equals(str) || C6828n.f22567ag.equals(str);
        }

        @Override // com.google.android.exoplayer2.metadata.AbstractC6268b
        /* renamed from: b */
        public AbstractC6267a mo49938b(Format format) {
            char c;
            String str = format.f17199h;
            int hashCode = str.hashCode();
            if (hashCode == -1248341703) {
                if (str.equals(C6828n.f22555V)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 1154383568) {
                if (hashCode == 1652648887 && str.equals(C6828n.f22567ag)) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (str.equals(C6828n.f22569ai)) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                return new C6287a();
            }
            if (c == 1) {
                return new C6275a();
            }
            if (c == 2) {
                return new C6299a();
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
        }
    };

    /* renamed from: a */
    boolean mo49939a(Format format);

    /* renamed from: b */
    AbstractC6267a mo49938b(Format format);
}
