package com.franmontiel.persistentcookiejar.persistence;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Objects;
import tencent.p332jt.Cookie;

/* loaded from: classes.dex */
public class SerializableCookie implements Serializable {

    /* renamed from: b */
    public static final String f1456b = SerializableCookie.class.getSimpleName();
    private static final long serialVersionUID = -8594045714036645534L;

    /* renamed from: a */
    public transient Cookie f1457a;

    private void readObject(ObjectInputStream objectInputStream) {
        Cookie.C2800a aVar = new Cookie.C2800a();
        String str = (String) objectInputStream.readObject();
        Objects.requireNonNull(str, "name == null");
        if (str.trim().equals(str)) {
            aVar.f12262a = str;
            String str2 = (String) objectInputStream.readObject();
            Objects.requireNonNull(str2, "value == null");
            if (str2.trim().equals(str2)) {
                aVar.f12263b = str2;
                long readLong = objectInputStream.readLong();
                if (readLong != -1) {
                    if (readLong <= 0) {
                        readLong = Long.MIN_VALUE;
                    }
                    if (readLong > 253402300799999L) {
                        readLong = 253402300799999L;
                    }
                    aVar.f12264c = readLong;
                    aVar.f12269h = true;
                }
                String str3 = (String) objectInputStream.readObject();
                aVar.m7617a(str3, false);
                String str4 = (String) objectInputStream.readObject();
                if (str4.startsWith("/")) {
                    aVar.f12266e = str4;
                    if (objectInputStream.readBoolean()) {
                        aVar.f12267f = true;
                    }
                    if (objectInputStream.readBoolean()) {
                        aVar.f12268g = true;
                    }
                    if (objectInputStream.readBoolean()) {
                        aVar.m7617a(str3, true);
                    }
                    this.f1457a = new Cookie(aVar);
                    return;
                }
                throw new IllegalArgumentException("path must start with '/'");
            }
            throw new IllegalArgumentException("value is not trimmed");
        }
        throw new IllegalArgumentException("name is not trimmed");
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(this.f1457a.f12253a);
        objectOutputStream.writeObject(this.f1457a.f12254b);
        Cookie oVar = this.f1457a;
        objectOutputStream.writeLong(oVar.f12260h ? oVar.f12255c : -1L);
        objectOutputStream.writeObject(this.f1457a.f12256d);
        objectOutputStream.writeObject(this.f1457a.f12257e);
        objectOutputStream.writeBoolean(this.f1457a.f12258f);
        objectOutputStream.writeBoolean(this.f1457a.f12259g);
        objectOutputStream.writeBoolean(this.f1457a.f12261i);
    }
}
