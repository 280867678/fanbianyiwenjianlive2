package org.seamless.util;

import java.security.SecureRandom;
import java.util.Random;

/* renamed from: org.seamless.util.g */
/* loaded from: classes.dex */
public class C21488g {

    /* renamed from: a */
    protected final Random f66368a;

    public C21488g() {
        try {
            this.f66368a = SecureRandom.getInstance("SHA1PRNG", "SUN");
            this.f66368a.nextBytes(new byte[1]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public String m1260a() {
        String str = null;
        while (true) {
            if (str != null && str.length() != 0) {
                return str;
            }
            long nextLong = this.f66368a.nextLong();
            if (nextLong < 0) {
                nextLong = -nextLong;
            }
            long nextLong2 = this.f66368a.nextLong();
            if (nextLong2 < 0) {
                nextLong2 = -nextLong2;
            }
            str = Long.toString(nextLong, 36) + Long.toString(nextLong2, 36);
        }
    }
}
