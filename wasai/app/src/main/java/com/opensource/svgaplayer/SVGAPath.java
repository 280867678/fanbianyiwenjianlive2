package com.opensource.svgaplayer;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p044b.TypeCastException;
import p044b.p045a.C0805f;
import p044b.p047c.p049b.Intrinsics;
import p044b.p052f.C0818e;

/* renamed from: com.opensource.svgaplayer.j */
/* loaded from: classes.dex */
public final class SVGAPath {

    /* renamed from: a */
    private Path f17233a;

    /* renamed from: b */
    private final String f17234b;

    public SVGAPath(String str) {
        Intrinsics.m21617b(str, "strValue");
        this.f17234b = str;
    }

    /* renamed from: a */
    public final void m6851a(Path path) {
        List list;
        float f;
        float f2;
        float f3;
        boolean z;
        Intrinsics.m21617b(path, "toPath");
        Path path2 = this.f17233a;
        if (path2 != null) {
            path.addPath(path2);
            return;
        }
        Path path3 = new Path();
        String str = "";
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        String str3 = null;
        int i = 0;
        List<String> a = new C0818e("[,\\s+]").m21600a(this.f17234b, 0);
        if (!a.isEmpty()) {
            ListIterator<String> listIterator = a.listIterator(a.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() == 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                    list = C0805f.m21640b(a, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = C0805f.m21652a();
        List list2 = list;
        if (list2 != null) {
            List list3 = list2;
            Object[] array = list3.toArray(new String[list3.size()]);
            if (array != null) {
                String[] strArr = (String[]) array;
                str2 = str3;
                int i2 = 0;
                while (i2 < strArr.length) {
                    String str4 = strArr[i2];
                    if (!(str4.length() == 0)) {
                        if (str4 != null) {
                            String str5 = str4;
                            String substring = str5.substring(i, 1);
                            Intrinsics.m21621a((Object) substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            if (C3711k.m6849a().contains(substring)) {
                                if (str2 != null) {
                                    if (!(str2.length() > 0)) {
                                    }
                                    String str6 = str2;
                                    if (str6 != null) {
                                        try {
                                            f3 = Float.parseFloat(str6);
                                        } catch (Exception unused) {
                                            f3 = 0.0f;
                                        }
                                        arrayList.add(new SVGAStructs(0.0f, 0.0f, f3));
                                    }
                                }
                                m6850a(path3, str, arrayList);
                                arrayList.clear();
                                if (str4 != null) {
                                    str2 = str5.substring(1);
                                    Intrinsics.m21621a((Object) str2, "(this as java.lang.String).substring(startIndex)");
                                    str = substring;
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }
                            } else {
                                if (str2 != null) {
                                    if (str2 != null) {
                                        String str7 = str2;
                                        int length = str7.length() - 1;
                                        int i3 = 0;
                                        boolean z2 = false;
                                        while (i3 <= length) {
                                            boolean z3 = str7.charAt(!z2 ? i3 : length) <= ' ';
                                            if (!z2) {
                                                if (!z3) {
                                                    z2 = true;
                                                } else {
                                                    i3++;
                                                }
                                            } else if (!z3) {
                                                break;
                                            } else {
                                                length--;
                                            }
                                        }
                                        if (str7.subSequence(i3, length + 1).toString().length() > 0) {
                                            try {
                                                f = Float.parseFloat(str2);
                                            } catch (Exception unused2) {
                                                f = 0.0f;
                                            }
                                            try {
                                                f2 = Float.parseFloat(str4);
                                            } catch (Exception unused3) {
                                                f2 = 0.0f;
                                            }
                                            arrayList.add(new SVGAStructs(f, f2, 0.0f));
                                            str2 = null;
                                        }
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                    }
                                }
                                str2 = str4;
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    i2++;
                    str2 = null;
                    i = 0;
                }
                m6850a(path3, str, arrayList);
                this.f17233a = path3;
                path.addPath(path3);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
    }

    /* renamed from: a */
    private final void m6850a(Path path, String str, List<SVGAStructs> list) {
        SVGAStructs lVar;
        SVGAStructs lVar2 = new SVGAStructs(0.0f, 0.0f, 0.0f);
        if (Intrinsics.m21622a((Object) str, (Object) "M") && list.size() == 1) {
            path.moveTo(list.get(0).m6848a(), list.get(0).m6847b());
            lVar = new SVGAStructs(list.get(0).m6848a(), list.get(0).m6847b(), 0.0f);
        } else if (!Intrinsics.m21622a((Object) str, (Object) "m") || list.size() != 1) {
            lVar = lVar2;
        } else {
            path.rMoveTo(list.get(0).m6848a(), list.get(0).m6847b());
            lVar = new SVGAStructs(lVar2.m6848a() + list.get(0).m6848a(), lVar2.m6847b() + list.get(0).m6847b(), 0.0f);
        }
        if (Intrinsics.m21622a((Object) str, (Object) "L") && list.size() == 1) {
            path.lineTo(list.get(0).m6848a(), list.get(0).m6847b());
        } else if (Intrinsics.m21622a((Object) str, (Object) "l") && list.size() == 1) {
            path.rLineTo(list.get(0).m6848a(), list.get(0).m6847b());
        }
        if (Intrinsics.m21622a((Object) str, (Object) "C") && list.size() == 3) {
            path.cubicTo(list.get(0).m6848a(), list.get(0).m6847b(), list.get(1).m6848a(), list.get(1).m6847b(), list.get(2).m6848a(), list.get(2).m6847b());
        } else if (Intrinsics.m21622a((Object) str, (Object) "c") && list.size() == 3) {
            path.rCubicTo(list.get(0).m6848a(), list.get(0).m6847b(), list.get(1).m6848a(), list.get(1).m6847b(), list.get(2).m6848a(), list.get(2).m6847b());
        }
        if (Intrinsics.m21622a((Object) str, (Object) "Q") && list.size() == 2) {
            path.quadTo(list.get(0).m6848a(), list.get(0).m6847b(), list.get(1).m6848a(), list.get(1).m6847b());
        } else if (Intrinsics.m21622a((Object) str, (Object) "q") && list.size() == 2) {
            path.rQuadTo(list.get(0).m6848a(), list.get(0).m6847b(), list.get(1).m6848a(), list.get(1).m6847b());
        }
        if (Intrinsics.m21622a((Object) str, (Object) "H") && list.size() == 1) {
            path.lineTo(list.get(0).m6846c(), lVar.m6847b());
        } else if (Intrinsics.m21622a((Object) str, (Object) "h") && list.size() == 1) {
            path.rLineTo(list.get(0).m6846c(), 0.0f);
        }
        if (Intrinsics.m21622a((Object) str, (Object) "V") && list.size() == 1) {
            path.lineTo(lVar.m6848a(), list.get(0).m6846c());
        } else if (Intrinsics.m21622a((Object) str, (Object) "v") && list.size() == 1) {
            path.rLineTo(0.0f, list.get(0).m6846c());
        }
        if (Intrinsics.m21622a((Object) str, (Object) "Z") && list.size() == 1) {
            path.close();
        } else if (Intrinsics.m21622a((Object) str, (Object) "z") && list.size() == 1) {
            path.close();
        }
    }
}
