package com.p117c.p118a;

import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3858bk;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.c.a.k */
/* loaded from: classes2.dex */
public class C3932k extends AbstractC3801a {

    /* renamed from: g */
    static String[] f11586g = new String[0];

    /* renamed from: b */
    Properties f11587b;

    /* renamed from: c */
    Pattern f11588c = Pattern.compile("(.*)\\((.*?)\\)");

    /* renamed from: d */
    StringBuilder f11589d = new StringBuilder();

    /* renamed from: e */
    String f11590e;

    /* renamed from: f */
    String[] f11591f;

    public C3932k(String... strArr) {
        InputStream resourceAsStream = getClass().getResourceAsStream("/isoparser-default.properties");
        try {
            this.f11587b = new Properties();
            try {
                this.f11587b.load(resourceAsStream);
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                Enumeration<URL> resources = (contextClassLoader == null ? ClassLoader.getSystemClassLoader() : contextClassLoader).getResources("isoparser-custom.properties");
                while (resources.hasMoreElements()) {
                    resourceAsStream = resources.nextElement().openStream();
                    try {
                        this.f11587b.load(resourceAsStream);
                        resourceAsStream.close();
                    } finally {
                        resourceAsStream.close();
                    }
                }
                for (String str : strArr) {
                    this.f11587b.load(getClass().getResourceAsStream(str));
                }
                try {
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            try {
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            throw th;
        }
    }

    public C3932k(Properties properties) {
        this.f11587b = properties;
    }

    @Override // com.p117c.p118a.AbstractC3801a
    /* renamed from: a */
    public AbstractC3879d mo57250a(String str, byte[] bArr, String str2) {
        m57249b(str, bArr, str2);
        try {
            Class<?> cls = Class.forName(this.f11590e);
            if (this.f11591f.length <= 0) {
                return (AbstractC3879d) cls.newInstance();
            }
            Class<?>[] clsArr = new Class[this.f11591f.length];
            Object[] objArr = new Object[this.f11591f.length];
            for (int i = 0; i < this.f11591f.length; i++) {
                if ("userType".equals(this.f11591f[i])) {
                    objArr[i] = bArr;
                    clsArr[i] = byte[].class;
                } else if ("type".equals(this.f11591f[i])) {
                    objArr[i] = str;
                    clsArr[i] = String.class;
                } else if ("parent".equals(this.f11591f[i])) {
                    objArr[i] = str2;
                    clsArr[i] = String.class;
                } else {
                    throw new InternalError("No such param: " + this.f11591f[i]);
                }
            }
            return (AbstractC3879d) cls.getConstructor(clsArr).newInstance(objArr);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* renamed from: b */
    public void m57249b(String str, byte[] bArr, String str2) {
        String str3;
        if (bArr == null) {
            str3 = this.f11587b.getProperty(str);
            if (str3 == null) {
                StringBuilder sb = this.f11589d;
                sb.append(str2);
                sb.append('-');
                sb.append(str);
                String sb2 = sb.toString();
                this.f11589d.setLength(0);
                str3 = this.f11587b.getProperty(sb2);
            }
        } else if (C3858bk.f11338b.equals(str)) {
            Properties properties = this.f11587b;
            str3 = properties.getProperty("uuid[" + C3926e.m57290a(bArr).toUpperCase() + "]");
            if (str3 == null) {
                Properties properties2 = this.f11587b;
                str3 = properties2.getProperty(str2 + "-uuid[" + C3926e.m57290a(bArr).toUpperCase() + "]");
            }
            if (str3 == null) {
                str3 = this.f11587b.getProperty(C3858bk.f11338b);
            }
        } else {
            throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
        }
        if (str3 == null) {
            str3 = this.f11587b.getProperty("default");
        }
        if (str3 == null) {
            throw new RuntimeException("No box object found for " + str);
        } else if (!str3.endsWith(")")) {
            this.f11591f = f11586g;
            this.f11590e = str3;
        } else {
            Matcher matcher = this.f11588c.matcher(str3);
            if (matcher.matches()) {
                this.f11590e = matcher.group(1);
                if (matcher.group(2).length() == 0) {
                    this.f11591f = f11586g;
                } else {
                    this.f11591f = matcher.group(2).length() > 0 ? matcher.group(2).split(C16737c.f52602r) : new String[0];
                }
            } else {
                throw new RuntimeException("Cannot work with that constructor: " + str3);
            }
        }
    }
}
