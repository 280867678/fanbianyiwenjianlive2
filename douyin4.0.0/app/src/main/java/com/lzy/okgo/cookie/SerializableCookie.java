package com.lzy.okgo.cookie;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.p286f.OkLogger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Locale;
import okhttp3.Cookie;

/* loaded from: classes2.dex */
public class SerializableCookie implements Serializable {
    public static final String COOKIE = "cookie";
    public static final String DOMAIN = "domain";
    public static final String HOST = "host";
    public static final String NAME = "name";
    private static final long serialVersionUID = 6374381323722046732L;

    /* renamed from: a */
    private transient Cookie f28312a;

    /* renamed from: b */
    private transient Cookie f28313b;
    public String domain;
    public String host;
    public String name;

    public SerializableCookie(String str, Cookie mVar) {
        this.f28312a = mVar;
        this.host = str;
        this.name = mVar.m1157a();
        this.domain = mVar.m1141f();
    }

    public Cookie getCookie() {
        Cookie mVar = this.f28312a;
        Cookie mVar2 = this.f28313b;
        return mVar2 != null ? mVar2 : mVar;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f28312a.m1157a());
        objectOutputStream.writeObject(this.f28312a.m1147b());
        objectOutputStream.writeLong(this.f28312a.m1143d());
        objectOutputStream.writeObject(this.f28312a.m1141f());
        objectOutputStream.writeObject(this.f28312a.m1140g());
        objectOutputStream.writeBoolean(this.f28312a.m1138i());
        objectOutputStream.writeBoolean(this.f28312a.m1139h());
        objectOutputStream.writeBoolean(this.f28312a.m1142e());
        objectOutputStream.writeBoolean(this.f28312a.m1144c());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        long readLong = objectInputStream.readLong();
        String str = (String) objectInputStream.readObject();
        String str2 = (String) objectInputStream.readObject();
        boolean readBoolean = objectInputStream.readBoolean();
        boolean readBoolean2 = objectInputStream.readBoolean();
        boolean readBoolean3 = objectInputStream.readBoolean();
        objectInputStream.readBoolean();
        Cookie.C7573a a = new Cookie.C7573a().m1135a((String) objectInputStream.readObject()).m1132b((String) objectInputStream.readObject()).m1136a(readLong);
        Cookie.C7573a e = (readBoolean3 ? a.m1129d(str) : a.m1130c(str)).m1128e(str2);
        if (readBoolean) {
            e = e.m1137a();
        }
        if (readBoolean2) {
            e = e.m1133b();
        }
        this.f28313b = e.m1131c();
    }

    public static SerializableCookie parseCursorToBean(Cursor cursor) {
        return new SerializableCookie(cursor.getString(cursor.getColumnIndex("host")), bytesToCookie(cursor.getBlob(cursor.getColumnIndex(COOKIE))));
    }

    public static ContentValues getContentValues(SerializableCookie serializableCookie) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("host", serializableCookie.host);
        contentValues.put("name", serializableCookie.name);
        contentValues.put(DOMAIN, serializableCookie.domain);
        contentValues.put(COOKIE, cookieToBytes(serializableCookie.host, serializableCookie.getCookie()));
        return contentValues;
    }

    public static String encodeCookie(String str, Cookie mVar) {
        if (mVar == null) {
            return null;
        }
        return m12731a(cookieToBytes(str, mVar));
    }

    public static byte[] cookieToBytes(String str, Cookie mVar) {
        SerializableCookie serializableCookie = new SerializableCookie(str, mVar);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(serializableCookie);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            OkLogger.m12547a(e);
            return null;
        }
    }

    public static Cookie decodeCookie(String str) {
        return bytesToCookie(m12732a(str));
    }

    public static Cookie bytesToCookie(byte[] bArr) {
        try {
            return ((SerializableCookie) new ObjectInputStream(new ByteArrayInputStream(bArr)).readObject()).getCookie();
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return null;
        }
    }

    /* renamed from: a */
    private static String m12731a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    /* renamed from: a */
    private static byte[] m12732a(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SerializableCookie serializableCookie = (SerializableCookie) obj;
        String str = this.host;
        if (str == null ? serializableCookie.host != null : !str.equals(serializableCookie.host)) {
            return false;
        }
        String str2 = this.name;
        if (str2 == null ? serializableCookie.name != null : !str2.equals(serializableCookie.name)) {
            return false;
        }
        String str3 = this.domain;
        return str3 != null ? str3.equals(serializableCookie.domain) : serializableCookie.domain == null;
    }

    public int hashCode() {
        String str = this.host;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.domain;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
