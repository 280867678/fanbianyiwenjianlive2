package com.umeng.analytics.filter;

import android.util.Base64;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.umeng.analytics.filter.d */
/* loaded from: classes.dex */
public class SmartDict {

    /* renamed from: b */
    private static final String f3462b = "Ă";

    /* renamed from: c */
    private MessageDigest f3464c;

    /* renamed from: e */
    private boolean f3466e;

    /* renamed from: a */
    private final String f3463a = "MD5";

    /* renamed from: d */
    private Set<Object> f3465d = new HashSet();

    public SmartDict(boolean z, String str) {
        int i = 0;
        this.f3466e = false;
        this.f3466e = z;
        try {
            this.f3464c = MessageDigest.getInstance("MD5");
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
                    this.f3465d.add(Integer.valueOf(((decode[i2 + 0] & 255) << 24) + ((decode[i2 + 1] & 255) << 16) + ((decode[i2 + 2] & 255) << 8) + (decode[i2 + 3] & 255)));
                    i++;
                }
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        } else {
            String[] split = str.split(f3462b);
            int length = split.length;
            while (i < length) {
                this.f3465d.add(split[i]);
                i++;
            }
        }
    }

    /* renamed from: c */
    private Integer m11246c(String str) {
        try {
            this.f3464c.update(str.getBytes());
            byte[] digest = this.f3464c.digest();
            return Integer.valueOf(((digest[0] & 255) << 24) + ((digest[1] & 255) << 16) + ((digest[2] & 255) << 8) + (digest[3] & 255));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public boolean m11248a(String str) {
        if (this.f3466e) {
            return this.f3465d.contains(m11246c(str));
        }
        return this.f3465d.contains(str);
    }

    /* renamed from: b */
    public void m11247b(String str) {
        if (this.f3466e) {
            this.f3465d.add(m11246c(str));
        } else {
            this.f3465d.add(str);
        }
    }

    public String toString() {
        if (this.f3466e) {
            byte[] bArr = new byte[this.f3465d.size() * 4];
            Iterator<Object> it = this.f3465d.iterator();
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
                bArr[i4] = (byte) (intValue & NeuQuant.maxnetpos);
            }
            return new String(Base64.encode(bArr, 0));
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.f3465d) {
            if (sb.length() > 0) {
                sb.append(f3462b);
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m11249a() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.f3465d) {
            sb.append(obj);
            if (sb.length() > 0) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }
}
