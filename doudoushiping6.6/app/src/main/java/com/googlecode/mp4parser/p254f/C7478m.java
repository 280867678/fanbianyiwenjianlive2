package com.googlecode.mp4parser.p254f;

import com.googlecode.mp4parser.C7315b;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.googlecode.mp4parser.f.m */
/* loaded from: classes4.dex */
public class C7478m {

    /* renamed from: b */
    static final /* synthetic */ boolean f24965b = !C7478m.class.desiredAssertionStatus();

    /* renamed from: a */
    static Pattern f24964a = Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");

    private C7478m() {
    }

    /* renamed from: a */
    public static String m45106a(AbstractC3879d dVar) {
        return m45095d(dVar, "");
    }

    /* renamed from: d */
    private static String m45095d(AbstractC3879d dVar, String str) {
        AbstractC3905j e = dVar.mo44138e();
        int i = 0;
        for (AbstractC3879d dVar2 : e.mo45220c()) {
            if (dVar2.mo44135h().equals(dVar.mo44135h())) {
                if (dVar2 == dVar) {
                    break;
                }
                i++;
            }
        }
        String str2 = String.format("/%s[%d]", dVar.mo44135h(), Integer.valueOf(i)) + str;
        return e instanceof AbstractC3879d ? m45095d((AbstractC3879d) e, str2) : str2;
    }

    /* renamed from: a */
    public static <T extends AbstractC3879d> T m45105a(AbstractC3879d dVar, String str) {
        List a = m45104a(dVar, str, true);
        if (a.isEmpty()) {
            return null;
        }
        return (T) a.get(0);
    }

    /* renamed from: a */
    public static <T extends AbstractC3879d> T m45103a(AbstractC3905j jVar, String str) {
        List a = m45102a(jVar, str, true);
        if (a.isEmpty()) {
            return null;
        }
        return (T) a.get(0);
    }

    /* renamed from: a */
    public static <T extends AbstractC3879d> T m45101a(C7315b bVar, String str) {
        List a = m45100a(bVar, str, true);
        if (a.isEmpty()) {
            return null;
        }
        return (T) a.get(0);
    }

    /* renamed from: b */
    public static <T extends AbstractC3879d> List<T> m45098b(AbstractC3879d dVar, String str) {
        return m45104a(dVar, str, false);
    }

    /* renamed from: b */
    public static <T extends AbstractC3879d> List<T> m45097b(AbstractC3905j jVar, String str) {
        return m45102a(jVar, str, false);
    }

    /* renamed from: a */
    private static <T extends AbstractC3879d> List<T> m45100a(C7315b bVar, String str, boolean z) {
        return m45099a((Object) bVar, str, z);
    }

    /* renamed from: a */
    private static <T extends AbstractC3879d> List<T> m45102a(AbstractC3905j jVar, String str, boolean z) {
        return m45099a((Object) jVar, str, z);
    }

    /* renamed from: a */
    private static <T extends AbstractC3879d> List<T> m45104a(AbstractC3879d dVar, String str, boolean z) {
        return m45099a((Object) dVar, str, z);
    }

    /* renamed from: a */
    private static <T extends AbstractC3879d> List<T> m45099a(Object obj, String str, boolean z) {
        String str2;
        if (str.startsWith("/")) {
            str = str.substring(1);
            while (obj instanceof AbstractC3879d) {
                obj = ((AbstractC3879d) obj).mo44138e();
            }
        }
        if (str.length() != 0) {
            int i = 0;
            if (str.contains("/")) {
                str2 = str.substring(str.indexOf(47) + 1);
                str = str.substring(0, str.indexOf(47));
            } else {
                str2 = "";
            }
            Matcher matcher = f24964a.matcher(str);
            if (matcher.matches()) {
                String group = matcher.group(1);
                if ("..".equals(group)) {
                    if (obj instanceof AbstractC3879d) {
                        return m45102a(((AbstractC3879d) obj).mo44138e(), str2, z);
                    }
                    return Collections.emptyList();
                } else if (!(obj instanceof AbstractC3905j)) {
                    return Collections.emptyList();
                } else {
                    int parseInt = matcher.group(2) != null ? Integer.parseInt(matcher.group(3)) : -1;
                    LinkedList linkedList = new LinkedList();
                    for (AbstractC3879d dVar : ((AbstractC3905j) obj).mo45220c()) {
                        if (dVar.mo44135h().matches(group)) {
                            if (parseInt == -1 || parseInt == i) {
                                linkedList.addAll(m45104a(dVar, str2, z));
                            }
                            i++;
                        }
                        if (z || parseInt >= 0) {
                            if (!linkedList.isEmpty()) {
                                break;
                            }
                        }
                    }
                    return linkedList;
                }
            } else {
                throw new RuntimeException(str + " is invalid path.");
            }
        } else if (obj instanceof AbstractC3879d) {
            return Collections.singletonList((AbstractC3879d) obj);
        } else {
            throw new RuntimeException("Result of path expression seems to be the root container. This is not allowed!");
        }
    }

    /* renamed from: c */
    public static boolean m45096c(AbstractC3879d dVar, String str) {
        if (f24965b || str.startsWith("/")) {
            return m45098b(dVar, str).contains(dVar);
        }
        throw new AssertionError("Absolute path required");
    }
}
