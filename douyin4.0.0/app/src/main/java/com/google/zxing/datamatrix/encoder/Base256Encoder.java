package com.google.zxing.datamatrix.encoder;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.b */
/* loaded from: classes2.dex */
public final class Base256Encoder implements AbstractC4646g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public int mo15284a() {
        return 5;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public void mo15282a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.m15327h()) {
                break;
            }
            sb.append(hVar.m15335b());
            hVar.f26210a++;
            if (C4647j.m15315a(hVar.m15341a(), hVar.f26210a, mo15284a()) != mo15284a()) {
                hVar.m15334b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int e = hVar.m15330e() + length + 1;
        hVar.m15332c(e);
        boolean z = hVar.m15325j().m15288g() - e > 0;
        if (hVar.m15327h() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.AbstractC1034a.f7994b) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.AbstractC1034a.f7994b));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.m15340a(m15361a(sb.charAt(i), hVar.m15330e() + 1));
        }
    }

    /* renamed from: a */
    private static char m15361a(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.f5520u);
    }
}
