package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.umeng.analytics.filter.d */
/* loaded from: classes2.dex */
public class SmartDict {

    /* renamed from: b */
    public MessageDigest f34073b;

    /* renamed from: d */
    public boolean f34075d;

    /* renamed from: a */
    public final String f34072a = "MD5";

    /* renamed from: c */
    public Set<Object> f34074c = new HashSet();

    public SmartDict(boolean z, String str) {
        int i = 0;
        this.f34075d = false;
        this.f34075d = z;
        try {
            this.f34073b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        if (str == null) {
            return;
        }
        if (z) {
            try {
                byte[] decode = Base64.decode(str.getBytes(), 0);
                while (i < decode.length / 4) {
                    int i2 = i * 4;
                    this.f34074c.add(Integer.valueOf(((decode[i2 + 0] & 255) << 24) + ((decode[i2 + 1] & 255) << 16) + ((decode[i2 + 2] & 255) << 8) + (decode[i2 + 3] & 255)));
                    i++;
                }
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        } else {
            String[] split = str.split("Ă");
            int length = split.length;
            while (i < length) {
                this.f34074c.add(split[i]);
                i++;
            }
        }
    }

    public String toString() {
        if (this.f34075d) {
            byte[] bArr = new byte[this.f34074c.size() * 4];
            Iterator<Object> it = this.f34074c.iterator();
            int i = 0;
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                int i2 = i + 1;
                bArr[i] = (byte) (((-16777216) & intValue) >> 24);
                int i3 = i2 + 1;
                bArr[i2] = (byte) ((16711680 & intValue) >> 16);
                int i4 = i3 + 1;
                bArr[i3] = (byte) ((65280 & intValue) >> 8);
                i = i4 + 1;
                bArr[i4] = (byte) (intValue & 255);
            }
            return new String(Base64.encode(bArr, 0));
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.f34074c) {
            if (sb.length() > 0) {
                sb.append("Ă");
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }
}
