package d.g.a.a;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;
import org.apache.http.cookie.Cookie;
import org.apache.http.impl.cookie.BasicClientCookie;

/* compiled from: SerializableCookie.java */
/* loaded from: classes.dex */
public class x implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static final long f9513c = 6374381828722046732L;

    /* renamed from: a  reason: collision with root package name */
    private final transient Cookie f9514a;

    /* renamed from: b  reason: collision with root package name */
    private transient BasicClientCookie f9515b;

    public x(Cookie cookie) {
        this.f9514a = cookie;
    }

    public Cookie a() {
        Cookie cookie = this.f9514a;
        BasicClientCookie basicClientCookie = this.f9515b;
        return basicClientCookie != null ? basicClientCookie : cookie;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.f9514a.getName());
        objectOutputStream.writeObject(this.f9514a.getValue());
        objectOutputStream.writeObject(this.f9514a.getComment());
        objectOutputStream.writeObject(this.f9514a.getDomain());
        objectOutputStream.writeObject(this.f9514a.getExpiryDate());
        objectOutputStream.writeObject(this.f9514a.getPath());
        objectOutputStream.writeInt(this.f9514a.getVersion());
        objectOutputStream.writeBoolean(this.f9514a.isSecure());
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f9515b = new BasicClientCookie((String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        this.f9515b.setComment((String) objectInputStream.readObject());
        this.f9515b.setDomain((String) objectInputStream.readObject());
        this.f9515b.setExpiryDate((Date) objectInputStream.readObject());
        this.f9515b.setPath((String) objectInputStream.readObject());
        this.f9515b.setVersion(objectInputStream.readInt());
        this.f9515b.setSecure(objectInputStream.readBoolean());
    }
}
