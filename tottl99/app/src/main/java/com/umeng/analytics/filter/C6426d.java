package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.umeng.analytics.filter.d */
/* loaded from: classes.dex */
public class C6426d {

    /* renamed from: b */
    private static final String f23902b = "Ă";

    /* renamed from: c */
    private MessageDigest f23904c;

    /* renamed from: e */
    private boolean f23906e;

    /* renamed from: a */
    private final String f23903a = "MD5";

    /* renamed from: d */
    private Set<Object> f23905d = new HashSet();

    public C6426d(boolean z, String str) {
        int i = 0;
        this.f23906e = false;
        this.f23906e = z;
        try {
            this.f23904c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        if (str != null) {
            if (!z) {
                String[] split = str.split(f23902b);
                int length = split.length;
                while (i < length) {
                    this.f23905d.add(split[i]);
                    i++;
                }
                return;
            }
            try {
                byte[] decode = Base64.decode(str.getBytes(), 0);
                while (i < decode.length / 4) {
                    int i2 = i * 4;
                    this.f23905d.add(Integer.valueOf(((decode[i2 + 0] & 255) << 24) + ((decode[i2 + 1] & 255) << 16) + ((decode[i2 + 2] & 255) << 8) + (decode[i2 + 3] & 255)));
                    i++;
                }
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    private Integer m28078c(String str) {
        try {
            this.f23904c.update(str.getBytes());
            byte[] digest = this.f23904c.digest();
            return Integer.valueOf(((digest[0] & 255) << 24) + ((digest[1] & 255) << 16) + ((digest[2] & 255) << 8) + (digest[3] & 255));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void mo23497a() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.f23905d) {
            sb.append(obj);
            if (sb.length() > 0) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean mo23498a(String str) {
        Set<Object> set;
        Integer num;
        if (this.f23906e) {
            set = this.f23905d;
            num = m28078c(str);
        } else {
            set = this.f23905d;
            num = str;
        }
        return set.contains(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void mo23499b(String str) {
        Set<Object> set;
        Integer num;
        if (this.f23906e) {
            set = this.f23905d;
            num = m28078c(str);
        } else {
            set = this.f23905d;
            num = str;
        }
        set.add(num);
    }

    public String toString() {
        if (!this.f23906e) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : this.f23905d) {
                if (sb.length() > 0) {
                    sb.append(f23902b);
                }
                sb.append(obj.toString());
            }
            return sb.toString();
        }
        byte[] bArr = new byte[this.f23905d.size() * 4];
        Iterator<Object> it = this.f23905d.iterator();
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
}
