package com;

import arm.hg;
import arm.ig;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: ۢۖۢۢۖۖۖۢۢۖۖۖۢۖۖۖۖۖۢۖۢۢۢۢۢۢۢۢۢۖ */
/* renamed from: com.fN */
/* loaded from: classes6.dex */
public abstract class EnumC4672fN extends Enum<hg> implements ig {
    public static final EnumC4672fN LOWER_CASE_WITH_DOTS;

    /* renamed from: a */
    public static final /* synthetic */ EnumC4672fN[] f13625a;
    public static final EnumC4672fN IDENTITY = new C4673fO("IDENTITY", 0);
    public static final EnumC4672fN UPPER_CAMEL_CASE = new EnumC4672fN("UPPER_CAMEL_CASE", 1) { // from class: com.fP
        public String translateName(Field field) {
            return EnumC4672fN.upperCaseFirstLetter(field.getName());
        }
    };
    public static final EnumC4672fN UPPER_CAMEL_CASE_WITH_SPACES = new EnumC4672fN("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.fQ
        public String translateName(Field field) {
            return EnumC4672fN.upperCaseFirstLetter(EnumC4672fN.separateCamelCase(field.getName(), ConstantUtils.PLACEHOLDER_STR_ONE));
        }
    };
    public static final EnumC4672fN LOWER_CASE_WITH_UNDERSCORES = new EnumC4672fN("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: com.fR
        public String translateName(Field field) {
            return EnumC4672fN.separateCamelCase(field.getName(), AbstractC17582d.f55805a).toLowerCase(Locale.ENGLISH);
        }
    };
    public static final EnumC4672fN LOWER_CASE_WITH_DASHES = new EnumC4672fN("LOWER_CASE_WITH_DASHES", 4) { // from class: com.fS
        public String translateName(Field field) {
            return EnumC4672fN.separateCamelCase(field.getName(), C16737c.f52603s).toLowerCase(Locale.ENGLISH);
        }
    };

    static {
        EnumC4672fN fTVar = new EnumC4672fN("LOWER_CASE_WITH_DOTS", 5) { // from class: com.fT
            public String translateName(Field field) {
                return EnumC4672fN.separateCamelCase(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = fTVar;
        f13625a = new EnumC4672fN[]{IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES, fTVar};
    }

    public /* synthetic */ EnumC4672fN(String str, int i, C4673fO fOVar) {
    }

    public static String separateCamelCase(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String upperCaseFirstLetter(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char charAt = str.charAt(i);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }

    public static EnumC4672fN valueOf(String str) {
        return (EnumC4672fN) Enum.valueOf(EnumC4672fN.class, str);
    }

    public static EnumC4672fN[] values() {
        return (EnumC4672fN[]) f13625a.clone();
    }
}
