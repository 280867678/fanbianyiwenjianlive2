package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicHeaderValueFormatter implements HeaderValueFormatter {
    @Deprecated

    /* renamed from: a */
    public static final BasicHeaderValueFormatter f44078a = new BasicHeaderValueFormatter();

    /* renamed from: b */
    public static final BasicHeaderValueFormatter f44079b = new BasicHeaderValueFormatter();

    /* renamed from: a */
    public CharArrayBuffer m715a(CharArrayBuffer charArrayBuffer, HeaderElement headerElement, boolean z) {
        Args.m475a(headerElement, "Header element");
        int a = m718a(headerElement);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(a);
        } else {
            charArrayBuffer.m453a(a);
        }
        charArrayBuffer.m450a(headerElement.getName());
        String value = headerElement.getValue();
        if (value != null) {
            charArrayBuffer.append('=');
            m716a(charArrayBuffer, value, z);
        }
        int parameterCount = headerElement.getParameterCount();
        if (parameterCount > 0) {
            for (int i = 0; i < parameterCount; i++) {
                charArrayBuffer.m450a("; ");
                m714a(charArrayBuffer, headerElement.mo725a(i), z);
            }
        }
        return charArrayBuffer;
    }

    /* renamed from: b */
    public boolean m711b(char c) {
        return "\"\\".indexOf(c) >= 0;
    }

    /* renamed from: a */
    public int m718a(HeaderElement headerElement) {
        if (headerElement == null) {
            return 0;
        }
        int length = headerElement.getName().length();
        String value = headerElement.getValue();
        if (value != null) {
            length += value.length() + 3;
        }
        int parameterCount = headerElement.getParameterCount();
        if (parameterCount > 0) {
            for (int i = 0; i < parameterCount; i++) {
                length += m717a(headerElement.mo725a(i)) + 2;
            }
        }
        return length;
    }

    /* renamed from: a */
    public CharArrayBuffer m713a(CharArrayBuffer charArrayBuffer, NameValuePair[] nameValuePairArr, boolean z) {
        Args.m475a(nameValuePairArr, "Header parameter array");
        int a = m712a(nameValuePairArr);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(a);
        } else {
            charArrayBuffer.m453a(a);
        }
        for (int i = 0; i < nameValuePairArr.length; i++) {
            if (i > 0) {
                charArrayBuffer.m450a("; ");
            }
            m714a(charArrayBuffer, nameValuePairArr[i], z);
        }
        return charArrayBuffer;
    }

    /* renamed from: a */
    public int m712a(NameValuePair[] nameValuePairArr) {
        if (nameValuePairArr == null || nameValuePairArr.length < 1) {
            return 0;
        }
        int length = (nameValuePairArr.length - 1) * 2;
        for (NameValuePair nameValuePair : nameValuePairArr) {
            length += m717a(nameValuePair);
        }
        return length;
    }

    /* renamed from: a */
    public CharArrayBuffer m714a(CharArrayBuffer charArrayBuffer, NameValuePair nameValuePair, boolean z) {
        Args.m475a(nameValuePair, "Name / value pair");
        int a = m717a(nameValuePair);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(a);
        } else {
            charArrayBuffer.m453a(a);
        }
        charArrayBuffer.m450a(nameValuePair.getName());
        String value = nameValuePair.getValue();
        if (value != null) {
            charArrayBuffer.append('=');
            m716a(charArrayBuffer, value, z);
        }
        return charArrayBuffer;
    }

    /* renamed from: a */
    public int m717a(NameValuePair nameValuePair) {
        if (nameValuePair == null) {
            return 0;
        }
        int length = nameValuePair.getName().length();
        String value = nameValuePair.getValue();
        return value != null ? length + value.length() + 3 : length;
    }

    /* renamed from: a */
    public void m716a(CharArrayBuffer charArrayBuffer, String str, boolean z) {
        if (!z) {
            boolean z2 = z;
            for (int i = 0; i < str.length() && !z2; i++) {
                z2 = m719a(str.charAt(i));
            }
            z = z2;
        }
        if (z) {
            charArrayBuffer.append('\"');
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (m711b(charAt)) {
                charArrayBuffer.append('\\');
            }
            charArrayBuffer.append(charAt);
        }
        if (z) {
            charArrayBuffer.append('\"');
        }
    }

    /* renamed from: a */
    public boolean m719a(char c) {
        return " ;,:@()<>\\\"/[]?={}\t".indexOf(c) >= 0;
    }
}
