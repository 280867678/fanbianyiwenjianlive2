package org.eclipse.jetty.util.security;

import java.io.PrintStream;
import java.util.Arrays;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.security.Credential.Crypt;
import org.eclipse.jetty.util.security.Credential.MD5;

public class Password extends Credential {
    private static final Logger LOG = Log.getLogger(Password.class);
    public static final String __OBFUSCATE = "OBF:";
    private static final long serialVersionUID = 5062906681431569445L;
    private String _pw;

    public Password(String str) {
        this._pw = str;
        while (true) {
            str = this._pw;
            if (str != null && str.startsWith(__OBFUSCATE) != null) {
                this._pw = deobfuscate(this._pw);
            } else {
                return;
            }
        }
    }

    public String toString() {
        return this._pw;
    }

    public String toStarString() {
        return "*****************************************************".substring(0, this._pw.length());
    }

    public boolean check(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Password) {
            return obj.equals(this._pw);
        }
        if (obj instanceof String) {
            return obj.equals(this._pw);
        }
        if (obj instanceof char[]) {
            return Arrays.equals(this._pw.toCharArray(), (char[]) obj);
        }
        return obj instanceof Credential ? ((Credential) obj).check(this._pw) : null;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof Password) {
            String str = ((Password) obj)._pw;
            String str2 = this._pw;
            if (str != str2) {
                if (str2 == null || str2.equals(str) == null) {
                    z = false;
                }
            }
            return z;
        } else if (obj instanceof String) {
            return obj.equals(this._pw);
        } else {
            return false;
        }
    }

    public int hashCode() {
        String str = this._pw;
        return str == null ? super.hashCode() : str.hashCode();
    }

    public static String obfuscate(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        byte[] bytes = str.getBytes();
        stringBuilder.append(__OBFUSCATE);
        int i = 0;
        while (i < bytes.length) {
            byte b = bytes[i];
            i++;
            byte b2 = bytes[str.length() - i];
            int i2 = b + 127;
            String num = Integer.toString(((i2 + b2) * 256) + (i2 - b2), 36);
            int length = num.length();
            if (length == 1) {
                stringBuilder.append('0');
                stringBuilder.append('0');
                stringBuilder.append('0');
                stringBuilder.append(num);
            } else if (length == 2) {
                stringBuilder.append('0');
                stringBuilder.append('0');
                stringBuilder.append(num);
            } else if (length != 3) {
                stringBuilder.append(num);
            } else {
                stringBuilder.append('0');
                stringBuilder.append(num);
            }
        }
        return stringBuilder.toString();
    }

    public static String deobfuscate(String str) {
        if (str.startsWith(__OBFUSCATE)) {
            str = str.substring(4);
        }
        byte[] bArr = new byte[(str.length() / 2)];
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 4;
            i = Integer.parseInt(str.substring(i, i3), 36);
            int i4 = i2 + 1;
            bArr[i2] = (byte) ((((i / 256) + (i % 256)) - 254) / 2);
            i = i3;
            i2 = i4;
        }
        return new String(bArr, 0, i2);
    }

    public static Password getPassword(String str, String str2, String str3) {
        str2 = System.getProperty(str, str2);
        if (str2 == null || str2.length() == 0) {
            try {
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                str = (str3 == null || str3.length() <= null) ? "" : " [dft]";
                stringBuilder.append(str);
                stringBuilder.append(" : ");
                printStream.print(stringBuilder.toString());
                System.out.flush();
                str = new byte[512];
                int read = System.in.read(str);
                if (read > 0) {
                    str2 = new String(str, 0, read).trim();
                }
            } catch (Throwable e) {
                LOG.warn(Log.EXCEPTION, e);
            }
            if (str2 == null || str2.length() == null) {
                str2 = str3;
            }
        }
        return new Password(str2);
    }

    public static void main(String[] strArr) {
        int i = 1;
        if (!(strArr.length == 1 || strArr.length == 2)) {
            System.err.println("Usage - java org.eclipse.jetty.security.Password [<user>] <password>");
            System.err.println("If the password is ?, the user will be prompted for the password");
            System.exit(1);
        }
        if (strArr.length == 1) {
            i = 0;
        }
        String str = strArr[i];
        Password password = new Password(str);
        System.err.println(password.toString());
        System.err.println(obfuscate(password.toString()));
        System.err.println(MD5.digest(str));
        if (strArr.length == 2) {
            System.err.println(Crypt.crypt(strArr[0], password.toString()));
        }
    }
}
