package org.eclipse.jetty.util.security;

import java.io.Serializable;
import java.security.MessageDigest;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public abstract class Credential implements Serializable {

    /* renamed from: a */
    private static final AbstractC20904e f65353a = C20902d.m3444a(Credential.class);
    private static final long serialVersionUID = -7760551052768181572L;

    public abstract boolean check(Object obj);

    public static Credential getCredential(String str) {
        return str.startsWith(Crypt.__TYPE) ? new Crypt(str) : str.startsWith(MD5.__TYPE) ? new MD5(str) : new Password(str);
    }

    /* loaded from: classes.dex */
    public static class Crypt extends Credential {
        public static final String __TYPE = "CRYPT:";
        private static final long serialVersionUID = -2027792997664744210L;
        private final String _cooked;

        Crypt(String str) {
            this._cooked = str.startsWith(__TYPE) ? str.substring(6) : str;
        }

        @Override // org.eclipse.jetty.util.security.Credential
        public boolean check(Object obj) {
            if (obj instanceof char[]) {
                obj = new String((char[]) obj);
            }
            if (!(obj instanceof String) && !(obj instanceof Password)) {
                AbstractC20904e eVar = Credential.f65353a;
                eVar.mo3414a("Can't check " + obj.getClass() + " against CRYPT", new Object[0]);
            }
            String obj2 = obj.toString();
            String str = this._cooked;
            return str.equals(C20971d.m2984a(obj2, str));
        }

        public static String crypt(String str, String str2) {
            return __TYPE + C20971d.m2984a(str2, str);
        }
    }

    /* loaded from: classes.dex */
    public static class MD5 extends Credential {
        public static final String __TYPE = "MD5:";
        public static final Object __md5Lock = new Object();

        /* renamed from: a */
        private static MessageDigest f65354a = null;
        private static final long serialVersionUID = 5533846540822684240L;
        private final byte[] _digest;

        MD5(String str) {
            this._digest = C20976v.m2941a(str.startsWith(__TYPE) ? str.substring(4) : str, 16);
        }

        public byte[] getDigest() {
            return this._digest;
        }

        @Override // org.eclipse.jetty.util.security.Credential
        public boolean check(Object obj) {
            byte[] digest;
            try {
                if (obj instanceof char[]) {
                    obj = new String((char[]) obj);
                }
                if (!(obj instanceof Password) && !(obj instanceof String)) {
                    if (obj instanceof MD5) {
                        MD5 md5 = (MD5) obj;
                        if (this._digest.length != md5._digest.length) {
                            return false;
                        }
                        for (int i = 0; i < this._digest.length; i++) {
                            if (this._digest[i] != md5._digest[i]) {
                                return false;
                            }
                        }
                        return true;
                    } else if (obj instanceof Credential) {
                        return ((Credential) obj).check(this);
                    } else {
                        AbstractC20904e eVar = Credential.f65353a;
                        eVar.mo3414a("Can't check " + obj.getClass() + " against MD5", new Object[0]);
                        return false;
                    }
                }
                synchronized (__md5Lock) {
                    if (f65354a == null) {
                        f65354a = MessageDigest.getInstance("MD5");
                    }
                    f65354a.reset();
                    f65354a.update(obj.toString().getBytes(C20975u.f65395d));
                    digest = f65354a.digest();
                }
                if (digest != null && digest.length == this._digest.length) {
                    for (int i2 = 0; i2 < digest.length; i2++) {
                        if (digest[i2] != this._digest[i2]) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            } catch (Exception e) {
                Credential.f65353a.mo3407a(e);
                return false;
            }
        }

        public static String digest(String str) {
            byte[] digest;
            try {
                synchronized (__md5Lock) {
                    if (f65354a == null) {
                        try {
                            f65354a = MessageDigest.getInstance("MD5");
                        } catch (Exception e) {
                            Credential.f65353a.mo3407a(e);
                            return null;
                        }
                    }
                    f65354a.reset();
                    f65354a.update(str.getBytes(C20975u.f65395d));
                    digest = f65354a.digest();
                }
                return __TYPE + C20976v.m2937a(digest, 16);
            } catch (Exception e2) {
                Credential.f65353a.mo3407a(e2);
                return null;
            }
        }
    }
}
