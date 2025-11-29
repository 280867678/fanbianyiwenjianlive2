package com.google.zxing.datamatrix.encoder;

import android.support.p019v4.view.InputDeviceCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.b */
/* loaded from: classes4.dex */
public final class C7088b implements AbstractC7093g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public int mo46573a() {
        return 5;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC7093g
    /* renamed from: a */
    public void mo46571a(C7094h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.m46616h()) {
                break;
            }
            sb.append(hVar.m46624b());
            hVar.f23324a++;
            if (C7096j.m46604a(hVar.m46630a(), hVar.f23324a, mo46573a()) != mo46573a()) {
                hVar.m46623b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int e = hVar.m46619e() + length + 1;
        hVar.m46621c(e);
        boolean z = hVar.m46614j().m46577g() - e > 0;
        if (hVar.m46616h() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.m46629a(m46650a(sb.charAt(i), hVar.m46619e() + 1));
        }
    }

    /* renamed from: a */
    private static char m46650a(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.SOURCE_ANY);
    }
}
