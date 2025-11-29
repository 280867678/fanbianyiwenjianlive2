package com.google.zxing.datamatrix.encoder;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.b */
/* loaded from: classes.dex */
public final class Base256Encoder implements AbstractC4283g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public int mo12699a() {
        return 5;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public void mo12697a(EncoderContext hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.m12742h()) {
                break;
            }
            sb.append(hVar.m12750b());
            hVar.f24184a++;
            if (C4284j.m12730a(hVar.m12756a(), hVar.f24184a, mo12699a()) != mo12699a()) {
                hVar.m12749b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int e = hVar.m12745e() + length + 1;
        hVar.m12747c(e);
        boolean z = hVar.m12740j().m12703g() - e > 0;
        if (hVar.m12742h() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.AbstractC0891a.f6705b) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.AbstractC0891a.f6705b));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.m12755a(m12776a(sb.charAt(i), hVar.m12745e() + 1));
        }
    }

    /* renamed from: a */
    private static char m12776a(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.f4092u);
    }
}
