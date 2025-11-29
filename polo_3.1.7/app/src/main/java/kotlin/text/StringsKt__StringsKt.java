package kotlin.text;

import g.d;
import g.f.e;
import g.f.q;
import g.j.h;
import g.j.j;
import g.j.p;
import g.l.a;
import g.l.f;
import g.m.b;
import g.m.c;
import g.m.k;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public class StringsKt__StringsKt extends k {
    public static final Pair<Integer, String> b(CharSequence charSequence, Collection<String> collection, int i2, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (z || collection.size() != 1) {
            h jVar = !z2 ? new j(p.a(i2, 0), charSequence.length()) : p.c(p.b(i2, a(charSequence)), 0);
            if (charSequence instanceof String) {
                int a2 = jVar.a();
                int b2 = jVar.b();
                int c2 = jVar.c();
                if (c2 < 0 ? a2 >= b2 : a2 <= b2) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str = (String) obj2;
                            if (k.a(str, 0, (String) charSequence, a2, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (a2 == b2) {
                                break;
                            }
                            a2 += c2;
                        } else {
                            return d.a(Integer.valueOf(a2), str2);
                        }
                    }
                }
            } else {
                int a3 = jVar.a();
                int b3 = jVar.b();
                int c3 = jVar.c();
                if (c3 < 0 ? a3 >= b3 : a3 <= b3) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            String str3 = (String) obj;
                            if (a(str3, 0, charSequence, a3, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (a3 == b3) {
                                break;
                            }
                            a3 += c3;
                        } else {
                            return d.a(Integer.valueOf(a3), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) q.a((Iterable<? extends Object>) collection);
        int a4 = !z2 ? a(charSequence, str5, i2, false, 4, (Object) null) : b(charSequence, str5, i2, false, 4, null);
        if (a4 < 0) {
            return null;
        }
        return d.a(Integer.valueOf(a4), str5);
    }

    public static final int a(CharSequence charSequence) {
        g.i.b.d.b(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final String a(CharSequence charSequence, j jVar) {
        g.i.b.d.b(charSequence, "$this$substring");
        g.i.b.d.b(jVar, "range");
        return charSequence.subSequence(jVar.e().intValue(), jVar.d().intValue() + 1).toString();
    }

    public static final boolean a(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z) {
        g.i.b.d.b(charSequence, "$this$regionMatchesImpl");
        g.i.b.d.b(charSequence2, "other");
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!b.a(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z)) {
                return false;
            }
        }
        return true;
    }

    public static final int a(CharSequence charSequence, char[] cArr, int i2, boolean z) {
        boolean z2;
        g.i.b.d.b(charSequence, "$this$indexOfAny");
        g.i.b.d.b(cArr, "chars");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            int a2 = p.a(i2, 0);
            int a3 = a(charSequence);
            if (a2 > a3) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(a2);
                int length = cArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = false;
                        break;
                    } else if (b.a(cArr[i3], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z2) {
                    return a2;
                }
                if (a2 == a3) {
                    return -1;
                }
                a2++;
            }
        } else {
            return ((String) charSequence).indexOf(e.a(cArr), i2);
        }
    }

    public static /* synthetic */ int a(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        return a(charSequence, charSequence2, i2, i3, z, (i4 & 16) != 0 ? false : z2);
    }

    public static final int a(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z, boolean z2) {
        h jVar = !z2 ? new j(p.a(i2, 0), p.b(i3, charSequence.length())) : p.c(p.b(i2, a(charSequence)), p.a(i3, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int a2 = jVar.a();
            int b2 = jVar.b();
            int c2 = jVar.c();
            if (c2 >= 0) {
                if (a2 > b2) {
                    return -1;
                }
            } else if (a2 < b2) {
                return -1;
            }
            while (!a(charSequence2, 0, charSequence, a2, charSequence2.length(), z)) {
                if (a2 == b2) {
                    return -1;
                }
                a2 += c2;
            }
            return a2;
        }
        int a3 = jVar.a();
        int b3 = jVar.b();
        int c3 = jVar.c();
        if (c3 >= 0) {
            if (a3 > b3) {
                return -1;
            }
        } else if (a3 < b3) {
            return -1;
        }
        while (!k.a((String) charSequence2, 0, (String) charSequence, a3, charSequence2.length(), z)) {
            if (a3 == b3) {
                return -1;
            }
            a3 += c3;
        }
        return a3;
    }

    public static /* synthetic */ int b(CharSequence charSequence, String str, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = a(charSequence);
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return b(charSequence, str, i2, z);
    }

    public static final int b(CharSequence charSequence, String str, int i2, boolean z) {
        g.i.b.d.b(charSequence, "$this$lastIndexOf");
        g.i.b.d.b(str, "string");
        if (z || !(charSequence instanceof String)) {
            return a(charSequence, (CharSequence) str, i2, 0, z, true);
        }
        return ((String) charSequence).lastIndexOf(str, i2);
    }

    public static /* synthetic */ int a(CharSequence charSequence, char c2, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return a(charSequence, c2, i2, z);
    }

    public static final int a(CharSequence charSequence, char c2, int i2, boolean z) {
        g.i.b.d.b(charSequence, "$this$indexOf");
        if (z || !(charSequence instanceof String)) {
            return a(charSequence, new char[]{c2}, i2, z);
        }
        return ((String) charSequence).indexOf(c2, i2);
    }

    public static /* synthetic */ int a(CharSequence charSequence, String str, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return a(charSequence, str, i2, z);
    }

    public static final int a(CharSequence charSequence, String str, int i2, boolean z) {
        g.i.b.d.b(charSequence, "$this$indexOf");
        g.i.b.d.b(str, "string");
        if (z || !(charSequence instanceof String)) {
            return a(charSequence, str, i2, charSequence.length(), z, false, 16, null);
        }
        return ((String) charSequence).indexOf(str, i2);
    }

    public static /* synthetic */ boolean a(CharSequence charSequence, CharSequence charSequence2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return a(charSequence, charSequence2, z);
    }

    public static final boolean a(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        g.i.b.d.b(charSequence, "$this$contains");
        g.i.b.d.b(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (a(charSequence, (String) charSequence2, 0, z, 2, (Object) null) >= 0) {
                return true;
            }
        } else if (a(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ a a(CharSequence charSequence, String[] strArr, int i2, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        return a(charSequence, strArr, i2, z, i3);
    }

    public static final a<j> a(CharSequence charSequence, String[] strArr, int i2, boolean z, int i3) {
        if (i3 >= 0) {
            return new c(charSequence, i2, i3, new StringsKt__StringsKt$rangesDelimitedBy$4(g.f.d.a(strArr), z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i3 + '.').toString());
    }

    public static /* synthetic */ a a(CharSequence charSequence, String[] strArr, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return a(charSequence, strArr, z, i2);
    }

    public static final a<String> a(CharSequence charSequence, String[] strArr, boolean z, int i2) {
        g.i.b.d.b(charSequence, "$this$splitToSequence");
        g.i.b.d.b(strArr, "delimiters");
        return f.a(a(charSequence, strArr, 0, z, i2, 2, null), new StringsKt__StringsKt$splitToSequence$1(charSequence));
    }
}
