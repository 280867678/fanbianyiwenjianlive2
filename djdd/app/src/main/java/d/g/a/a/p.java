package d.g.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;

/* compiled from: PersistentCookieStore.java */
/* loaded from: classes.dex */
public class p implements CookieStore {

    /* renamed from: d  reason: collision with root package name */
    private static final String f9483d = "PersistentCookieStore";

    /* renamed from: e  reason: collision with root package name */
    private static final String f9484e = "CookiePrefsFile";

    /* renamed from: f  reason: collision with root package name */
    private static final String f9485f = "names";

    /* renamed from: g  reason: collision with root package name */
    private static final String f9486g = "cookie_";

    /* renamed from: a  reason: collision with root package name */
    private boolean f9487a = false;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, Cookie> f9488b = new ConcurrentHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final SharedPreferences f9489c;

    public p(Context context) {
        String[] split;
        Cookie a2;
        this.f9489c = context.getSharedPreferences(f9484e, 0);
        String string = this.f9489c.getString(f9485f, null);
        if (string != null) {
            for (String str : TextUtils.split(string, ",")) {
                String string2 = this.f9489c.getString(f9486g + str, null);
                if (!(string2 == null || (a2 = a(string2)) == null)) {
                    this.f9488b.put(str, a2);
                }
            }
            clearExpired(new Date());
        }
    }

    public void a(boolean z) {
        this.f9487a = z;
    }

    public void addCookie(Cookie cookie) {
        if (!this.f9487a || cookie.isPersistent()) {
            String str = cookie.getName() + cookie.getDomain();
            if (!cookie.isExpired(new Date())) {
                this.f9488b.put(str, cookie);
            } else {
                this.f9488b.remove(str);
            }
            SharedPreferences.Editor edit = this.f9489c.edit();
            edit.putString(f9485f, TextUtils.join(",", this.f9488b.keySet()));
            edit.putString(f9486g + str, a(new x(cookie)));
            edit.commit();
        }
    }

    protected byte[] b(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i2 = 0; i2 < length; i2 += 2) {
            bArr[i2 / 2] = (byte) ((Character.digit(str.charAt(i2), 16) << 4) + Character.digit(str.charAt(i2 + 1), 16));
        }
        return bArr;
    }

    public void clear() {
        SharedPreferences.Editor edit = this.f9489c.edit();
        Iterator<String> it = this.f9488b.keySet().iterator();
        while (it.hasNext()) {
            edit.remove(f9486g + it.next());
        }
        edit.remove(f9485f);
        edit.commit();
        this.f9488b.clear();
    }

    public boolean clearExpired(Date date) {
        SharedPreferences.Editor edit = this.f9489c.edit();
        boolean z = false;
        for (Map.Entry<String, Cookie> entry : this.f9488b.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().isExpired(date)) {
                this.f9488b.remove(key);
                edit.remove(f9486g + key);
                z = true;
            }
        }
        if (z) {
            edit.putString(f9485f, TextUtils.join(",", this.f9488b.keySet()));
        }
        edit.commit();
        return z;
    }

    public List<Cookie> getCookies() {
        return new ArrayList(this.f9488b.values());
    }

    public void a(Cookie cookie) {
        String str = cookie.getName() + cookie.getDomain();
        this.f9488b.remove(str);
        SharedPreferences.Editor edit = this.f9489c.edit();
        edit.remove(f9486g + str);
        edit.commit();
    }

    protected String a(x xVar) {
        if (xVar == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(xVar);
            return a(byteArrayOutputStream.toByteArray());
        } catch (IOException e2) {
            Log.d(f9483d, "IOException in encodeCookie", e2);
            return null;
        }
    }

    protected Cookie a(String str) {
        try {
            return ((x) new ObjectInputStream(new ByteArrayInputStream(b(str))).readObject()).a();
        } catch (IOException e2) {
            Log.d(f9483d, "IOException in decodeCookie", e2);
            return null;
        } catch (ClassNotFoundException e3) {
            Log.d(f9483d, "ClassNotFoundException in decodeCookie", e3);
            return null;
        }
    }

    protected String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            int i2 = b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            if (i2 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString().toUpperCase(Locale.US);
    }
}
