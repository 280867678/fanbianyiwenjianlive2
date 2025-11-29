package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.UserBox;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.Properties;
import java.util.regex.Pattern;

public class PropertyBoxParserImpl extends AbstractBoxParser {
    static String[] EMPTY_STRING_ARRAY = new String[0];
    StringBuilder buildLookupStrings = new StringBuilder();
    String clazzName;
    Pattern constuctorPattern = Pattern.compile("(.*)\\((.*?)\\)");
    Properties mapping;
    String[] param;

    public PropertyBoxParserImpl(String... strArr) {
        InputStream resourceAsStream = PropertyBoxParserImpl.class.getResourceAsStream("/isoparser-default.properties");
        try {
            this.mapping = new Properties();
            this.mapping.load(resourceAsStream);
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                contextClassLoader = ClassLoader.getSystemClassLoader();
            }
            Enumeration resources = contextClassLoader.getResources("isoparser-custom.properties");
            while (resources.hasMoreElements()) {
                InputStream openStream = ((URL) resources.nextElement()).openStream();
                try {
                    this.mapping.load(openStream);
                    openStream.close();
                } catch (String[] strArr2) {
                    throw new RuntimeException(strArr2);
                } catch (Throwable th) {
                    openStream.close();
                }
            }
            for (String resourceAsStream2 : strArr2) {
                this.mapping.load(getClass().getResourceAsStream(resourceAsStream2));
            }
            try {
                resourceAsStream.close();
            } catch (String[] strArr22) {
                strArr22.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                resourceAsStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public PropertyBoxParserImpl(Properties properties) {
        this.mapping = properties;
    }

    public Box createBox(String str, byte[] bArr, String str2) {
        invoke(str, bArr, str2);
        try {
            Class cls = Class.forName(this.clazzName);
            if (this.param.length <= 0) {
                return (Box) cls.newInstance();
            }
            Class[] clsArr = new Class[this.param.length];
            Object[] objArr = new Object[this.param.length];
            for (int i = 0; i < this.param.length; i++) {
                if ("userType".equals(this.param[i])) {
                    objArr[i] = bArr;
                    clsArr[i] = byte[].class;
                } else if ("type".equals(this.param[i])) {
                    objArr[i] = str;
                    clsArr[i] = String.class;
                } else if ("parent".equals(this.param[i])) {
                    objArr[i] = str2;
                    clsArr[i] = String.class;
                } else {
                    bArr = new StringBuilder();
                    bArr.append("No such param: ");
                    bArr.append(this.param[i]);
                    throw new InternalError(bArr.toString());
                }
            }
            return (Box) cls.getConstructor(clsArr).newInstance(objArr);
        } catch (String str3) {
            throw new RuntimeException(str3);
        } catch (String str32) {
            throw new RuntimeException(str32);
        } catch (String str322) {
            throw new RuntimeException(str322);
        } catch (String str3222) {
            throw new RuntimeException(str3222);
        } catch (String str32222) {
            throw new RuntimeException(str32222);
        }
    }

    public void invoke(String str, byte[] bArr, String str2) {
        Object property;
        if (bArr != null) {
            String str3 = UserBox.TYPE;
            if (str3.equals(str)) {
                Properties properties = this.mapping;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("uuid[");
                stringBuilder.append(Hex.encodeHex(bArr).toUpperCase());
                String str4 = "]";
                stringBuilder.append(str4);
                property = properties.getProperty(stringBuilder.toString());
                if (property == null) {
                    properties = this.mapping;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append("-uuid[");
                    stringBuilder.append(Hex.encodeHex(bArr).toUpperCase());
                    stringBuilder.append(str4);
                    property = properties.getProperty(stringBuilder.toString());
                }
                if (property == null) {
                    property = this.mapping.getProperty(str3);
                }
            } else {
                throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
            }
        }
        property = this.mapping.getProperty(str);
        if (property == null) {
            bArr = this.buildLookupStrings;
            bArr.append(str2);
            bArr.append('-');
            bArr.append(str);
            bArr = bArr.toString();
            this.buildLookupStrings.setLength(0);
            property = this.mapping.getProperty(bArr);
        }
        if (property == null) {
            property = this.mapping.getProperty("default");
        }
        if (property == null) {
            str2 = new StringBuilder();
            str2.append("No box object found for ");
            str2.append(str);
            throw new RuntimeException(str2.toString());
        } else if (property.endsWith(")") == null) {
            this.param = EMPTY_STRING_ARRAY;
            this.clazzName = property;
        } else {
            str = this.constuctorPattern.matcher(property);
            if (str.matches() != null) {
                this.clazzName = str.group(1);
                if (str.group(2).length() == null) {
                    this.param = EMPTY_STRING_ARRAY;
                    return;
                } else {
                    this.param = str.group(2).length() > null ? str.group(2).split(",") : new String[0];
                    return;
                }
            }
            bArr = new StringBuilder();
            bArr.append("Cannot work with that constructor: ");
            bArr.append(property);
            throw new RuntimeException(bArr.toString());
        }
    }
}
