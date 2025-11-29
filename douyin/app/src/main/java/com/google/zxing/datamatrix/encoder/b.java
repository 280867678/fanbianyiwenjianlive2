package com.google.zxing.datamatrix.encoder;

import androidx.core.view.i;
import androidx.recyclerview.widget.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Base256Encoder.java */
/* loaded from: classes2.dex */
public final class b implements g {
    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 5;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.i()) {
                break;
            }
            sb.append(hVar.d());
            hVar.f++;
            if (j.a(hVar.e(), hVar.f, a()) != a()) {
                hVar.b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int a2 = hVar.a() + length + 1;
        hVar.c(a2);
        boolean z = hVar.h().b() - a2 > 0;
        if (hVar.i() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / m.f.f1745c) + 249));
                sb.insert(1, (char) (length % m.f.f1745c));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.a(a(sb.charAt(i), hVar.a() + 1));
        }
    }

    private static char a(char c2, int i) {
        int i2 = c2 + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + i.u);
    }
}
