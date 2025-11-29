package org.aspectj.runtime.reflect;

import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.Modifier;
import kotlin.text.Typography;
import okhttp3.HttpUrl;

class StringMaker {
    static StringMaker longStringMaker = new StringMaker();
    static StringMaker middleStringMaker = new StringMaker();
    static StringMaker shortStringMaker = new StringMaker();
    int cacheOffset;
    boolean includeArgs = true;
    boolean includeEnclosingPoint = true;
    boolean includeJoinPointTypeName = true;
    boolean includeModifiers = false;
    boolean includeThrows = false;
    boolean shortKindName = true;
    boolean shortPrimaryTypeNames = false;
    boolean shortTypeNames = true;

    StringMaker() {
    }

    static {
        StringMaker stringMaker = shortStringMaker;
        stringMaker.shortTypeNames = true;
        stringMaker.includeArgs = false;
        stringMaker.includeThrows = false;
        stringMaker.includeModifiers = false;
        stringMaker.shortPrimaryTypeNames = true;
        stringMaker.includeJoinPointTypeName = false;
        stringMaker.includeEnclosingPoint = false;
        stringMaker.cacheOffset = 0;
        stringMaker = middleStringMaker;
        stringMaker.shortTypeNames = true;
        stringMaker.includeArgs = true;
        stringMaker.includeThrows = false;
        stringMaker.includeModifiers = false;
        stringMaker.shortPrimaryTypeNames = false;
        shortStringMaker.cacheOffset = 1;
        stringMaker = longStringMaker;
        stringMaker.shortTypeNames = false;
        stringMaker.includeArgs = true;
        stringMaker.includeThrows = false;
        stringMaker.includeModifiers = true;
        stringMaker.shortPrimaryTypeNames = false;
        stringMaker.shortKindName = false;
        stringMaker.cacheOffset = 2;
    }

    String makeKindName(String str) {
        int lastIndexOf = str.lastIndexOf(45);
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(lastIndexOf + 1);
    }

    String makeModifiersString(int i) {
        String str = "";
        if (!this.includeModifiers) {
            return str;
        }
        i = Modifier.toString(i);
        if (i.length() == 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        return stringBuffer.toString();
    }

    String stripPackageName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(lastIndexOf + 1);
    }

    String makeTypeName(Class cls, String str, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            cls = cls.getComponentType();
            str = new StringBuffer();
            str.append(makeTypeName(cls, cls.getName(), z));
            str.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return str.toString();
        } else if (z) {
            return stripPackageName(str).replace(Typography.dollar, '.');
        } else {
            return str.replace(Typography.dollar, '.');
        }
    }

    public String makeTypeName(Class cls) {
        return makeTypeName(cls, cls.getName(), this.shortTypeNames);
    }

    public String makePrimaryTypeName(Class cls, String str) {
        return makeTypeName(cls, str, this.shortPrimaryTypeNames);
    }

    public void addTypeNames(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(makeTypeName(clsArr[i]));
        }
    }

    public void addSignature(StringBuffer stringBuffer, Class[] clsArr) {
        if (clsArr != null) {
            if (this.includeArgs) {
                stringBuffer.append("(");
                addTypeNames(stringBuffer, clsArr);
                stringBuffer.append(")");
            } else if (clsArr.length == null) {
                stringBuffer.append("()");
            } else {
                stringBuffer.append("(..)");
            }
        }
    }

    public void addThrows(StringBuffer stringBuffer, Class[] clsArr) {
        if (this.includeThrows && clsArr != null) {
            if (clsArr.length != 0) {
                stringBuffer.append(" throws ");
                addTypeNames(stringBuffer, clsArr);
            }
        }
    }
}
