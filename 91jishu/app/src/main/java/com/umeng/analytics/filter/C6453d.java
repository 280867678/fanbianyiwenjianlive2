package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.umeng.analytics.filter.d */
/* loaded from: classes.dex */
public class C6453d {

    /* renamed from: b */
    private static final String f26063b = "Ă";

    /* renamed from: c */
    private MessageDigest f26065c;

    /* renamed from: e */
    private boolean f26067e;

    /* renamed from: a */
    private final String f26064a = "MD5";

    /* renamed from: d */
    private Set<Object> f26066d = new HashSet();

    public C6453d(boolean z, String str) {
        int i = 0;
        this.f26067e = false;
        this.f26067e = z;
        try {
            this.f26065c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        if (str != null) {
            if (!z) {
                String[] split = str.split(f26063b);
                int length = split.length;
                while (i < length) {
                    this.f26066d.add(split[i]);
                    i++;
                }
                return;
            }
            try {
                byte[] decode = Base64.decode(str.getBytes(), 0);
                while (i < decode.length / 4) {
                    int i2 = i * 4;
                    this.f26066d.add(Integer.valueOf(((decode[i2 + 0] & 255) << 24) + ((decode[i2 + 1] & 255) << 16) + ((decode[i2 + 2] & 255) << 8) + (decode[i2 + 3] & 255)));
                    i++;
                }
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    private Integer m4025c(String str) {
        try {
            this.f26065c.update(str.getBytes());
            byte[] digest = this.f26065c.digest();
            return Integer.valueOf(((digest[0] & 255) << 24) + ((digest[1] & 255) << 16) + ((digest[2] & 255) << 8) + (digest[3] & 255));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m4028a() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.f26066d) {
            sb.append(obj);
            if (sb.length() > 0) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m4027a(String str) {
        Set<Object> set;
        Integer num;
        if (this.f26067e) {
            set = this.f26066d;
            num = m4025c(str);
        } else {
            set = this.f26066d;
            num = str;
        }
        return set.contains(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m4026b(String str) {
        Set<Object> set;
        Integer num;
        if (this.f26067e) {
            set = this.f26066d;
            num = m4025c(str);
        } else {
            set = this.f26066d;
            num = str;
        }
        set.add(num);
    }

    public String toString() {
        if (!this.f26067e) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : this.f26066d) {
                if (sb.length() > 0) {
                    sb.append(f26063b);
                }
                sb.append(obj.toString());
            }
            return sb.toString();
        }
        byte[] bArr = new byte[this.f26066d.size() * 4];
        Iterator<Object> it = this.f26066d.iterator();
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
