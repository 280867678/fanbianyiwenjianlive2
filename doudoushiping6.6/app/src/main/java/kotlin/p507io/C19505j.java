package kotlin.p507io;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u000b\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0002\b\r\u001a\u001c\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0002H\u0000\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0002*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\u0007\u001a\u00020\b*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m10020e = {"isRooted", "", "Ljava/io/File;", "(Ljava/io/File;)Z", "root", "getRoot", "(Ljava/io/File;)Ljava/io/File;", "rootName", "", "getRootName", "(Ljava/io/File;)Ljava/lang/String;", "getRootLength", "", "getRootLength$FilesKt__FilePathComponentsKt", "subPath", "beginIndex", "endIndex", "toComponents", "Lkotlin/io/FilePathComponents;", "kotlin-stdlib"}, m10019f = "kotlin/io/FilesKt", m10017h = 1)
/* renamed from: kotlin.io.j */
/* loaded from: classes.dex */
class C19505j {
    /* renamed from: a */
    private static final int m10882a(@AbstractC21186d String str) {
        int a;
        String str2 = str;
        int a2 = C19769o.m9735a((CharSequence) str2, File.separatorChar, 0, false, 4, (Object) null);
        if (a2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != File.separatorChar || (a = C19769o.m9735a((CharSequence) str2, File.separatorChar, 2, false, 4, (Object) null)) < 0) {
                return 1;
            }
            int a3 = C19769o.m9735a((CharSequence) str2, File.separatorChar, a + 1, false, 4, (Object) null);
            return a3 >= 0 ? a3 + 1 : str.length();
        } else if (a2 > 0 && str.charAt(a2 - 1) == ':') {
            return a2 + 1;
        } else {
            if (a2 != -1 || !C19769o.m9674b((CharSequence) str2, ':', false, 2, (Object) null)) {
                return 0;
            }
            return str.length();
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m10884a(@AbstractC21186d File rootName) {
        C19563ae.m10736f(rootName, "$this$rootName");
        String path = rootName.getPath();
        C19563ae.m10749b(path, "path");
        String path2 = rootName.getPath();
        C19563ae.m10749b(path2, "path");
        int a = m10882a(path2);
        if (path != null) {
            String substring = path.substring(0, a);
            C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final File m10881b(@AbstractC21186d File root) {
        C19563ae.m10736f(root, "$this$root");
        return new File(C19504i.m10884a(root));
    }

    /* renamed from: c */
    public static final boolean m10880c(@AbstractC21186d File isRooted) {
        C19563ae.m10736f(isRooted, "$this$isRooted");
        String path = isRooted.getPath();
        C19563ae.m10749b(path, "path");
        return m10882a(path) > 0;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final C19495f m10879d(@AbstractC21186d File toComponents) {
        ArrayList arrayList;
        C19563ae.m10736f(toComponents, "$this$toComponents");
        String path = toComponents.getPath();
        C19563ae.m10749b(path, "path");
        int a = m10882a(path);
        String substring = path.substring(0, a);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String substring2 = path.substring(a);
        C19563ae.m10749b(substring2, "(this as java.lang.String).substring(startIndex)");
        String str = substring2;
        if (str.length() == 0) {
            arrayList = C19309u.m11549a();
        } else {
            List<String> b = C19769o.m9651b((CharSequence) str, new char[]{File.separatorChar}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(C19309u.m11516a((Iterable) b, 10));
            for (String str2 : b) {
                arrayList2.add(new File(str2));
            }
            arrayList = arrayList2;
        }
        return new C19495f(new File(substring), arrayList);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final File m10883a(@AbstractC21186d File subPath, int i, int i2) {
        C19563ae.m10736f(subPath, "$this$subPath");
        return C19504i.m10879d(subPath).m10907a(i, i2);
    }
}
