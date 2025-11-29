package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cd.̗̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22895 {
    private C22895() {
    }

    /* renamed from: ̗ */
    public static void m68802(C22695 r10) {
        if ((r10.getOptimizationLevel() & 32) != 32) {
            m68811(r10);
            return;
        }
        r10.f68725 = true;
        r10.f68721 = false;
        r10.f68716 = false;
        r10.f68723 = false;
        ArrayList<ConstraintWidget> arrayList = r10.f68860;
        List<C22691> list = r10.f68710;
        boolean z = r10.̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z2 = r10.̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = z || z2;
        list.clear();
        for (ConstraintWidget constraintWidget : arrayList) {
            constraintWidget.̗̙̗̗̖̖ = null;
            constraintWidget.̗̗̙̙̗̗ = false;
            constraintWidget.̖̖̙̗();
        }
        for (ConstraintWidget constraintWidget2 : arrayList) {
            if (constraintWidget2.̗̙̗̗̖̖ == null && !m68804(constraintWidget2, list, z3)) {
                m68811(r10);
                r10.f68725 = false;
                return;
            }
        }
        int i = 0;
        int i2 = 0;
        for (C22691 r8 : list) {
            i = Math.max(i, m68803(r8, 0));
            i2 = Math.max(i2, m68803(r8, 1));
        }
        if (z) {
            r10.̗(ConstraintWidget.DimensionBehaviour.FIXED);
            r10.setWidth(i);
            r10.f68721 = true;
            r10.f68716 = true;
            r10.f68720 = i;
        }
        if (z2) {
            r10.̖(ConstraintWidget.DimensionBehaviour.FIXED);
            r10.setHeight(i2);
            r10.f68721 = true;
            r10.f68723 = true;
            r10.f68722 = i2;
        }
        m68800(list, 0, r10.getWidth());
        m68800(list, 1, r10.getHeight());
    }

    /* renamed from: ̗ */
    private static boolean m68804(ConstraintWidget constraintWidget, List<C22691> list, boolean z) {
        C22691 r0 = new C22691(new ArrayList(), true);
        list.add(r0);
        return m68805(constraintWidget, r0, list, z);
    }

    /* renamed from: ̗ */
    private static boolean m68805(ConstraintWidget constraintWidget, C22691 r9, List<C22691> list, boolean z) {
        if (constraintWidget == null) {
            return true;
        }
        constraintWidget.̗̗̖̙̗̙ = false;
        C22695 r2 = (C22695) constraintWidget.̗̙̙̙̖();
        if (constraintWidget.̗̙̗̗̖̖ == null) {
            constraintWidget.̗̗̖̖̖̖ = true;
            r9.f68676.add(constraintWidget);
            constraintWidget.̗̙̗̗̖̖ = r9;
            if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̗.̗̙̖̗̖̗ == null && constraintWidget.̗̖̗̗̖̖.̗̙̖̗̖̗ == null) {
                m68801(r2, constraintWidget, r9);
                if (z) {
                    return false;
                }
            }
            if (!(constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null)) {
                r2.̗̗̖̙̙();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z) {
                    m68801(r2, constraintWidget, r9);
                    return false;
                } else if (!(constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̙̙̙̖() && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̙̙̙̖())) {
                    m68801(r2, constraintWidget, r9);
                }
            }
            if (!(constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null)) {
                r2.̗̖̗̖̗();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z) {
                    m68801(r2, constraintWidget, r9);
                    return false;
                } else if (!(constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̙̙̙̖() && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̙̙̙̖())) {
                    m68801(r2, constraintWidget, r9);
                }
            }
            if (((constraintWidget.̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) ^ (constraintWidget.̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT)) && constraintWidget.̗̗̙̖̖̙ != 0.0f) {
                m68809(constraintWidget);
            } else if (constraintWidget.̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.̗̗̖̙̙() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m68801(r2, constraintWidget, r9);
                if (z) {
                    return false;
                }
            }
            if (((constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) || ((constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) || ((constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null) || (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗)))) && constraintWidget.̗̖̗̗̖̖.̗̙̖̗̖̗ == null && !(constraintWidget instanceof C22713) && !(constraintWidget instanceof C22705)) {
                r9.f68682.add(constraintWidget);
            }
            if (((constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) || ((constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null && constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) || ((constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null) || (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null && constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗ && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̖̗̙̗̗)))) && constraintWidget.̗̖̗̗̖̖.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̗.̗̙̖̗̖̗ == null && !(constraintWidget instanceof C22713) && !(constraintWidget instanceof C22705)) {
                r9.f68675.add(constraintWidget);
            }
            if (constraintWidget instanceof C22705) {
                m68801(r2, constraintWidget, r9);
                if (z) {
                    return false;
                }
                C22705 r3 = (C22705) constraintWidget;
                for (int i = 0; i < r3.f68737; i++) {
                    if (!m68805(r3.f68738[i], r9, list, z)) {
                        return false;
                    }
                }
            }
            int length = constraintWidget.̗̙̗̗̗̖.length;
            for (int i2 = 0; i2 < length; i2++) {
                ConstraintAnchor constraintAnchor = constraintWidget.̗̙̗̗̗̖[i2];
                if (!(constraintAnchor.̗̙̖̗̖̗ == null || constraintAnchor.̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget.̗̙̙̙̖())) {
                    if (constraintAnchor.̗̖̖̗̙̖ == ConstraintAnchor.Type.CENTER) {
                        m68801(r2, constraintWidget, r9);
                        if (z) {
                            return false;
                        }
                    } else {
                        m68810(constraintAnchor);
                    }
                    if (!m68805(constraintAnchor.̗̙̖̗̖̗.̗̖̙̗̖̗, r9, list, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (constraintWidget.̗̙̗̗̖̖ != r9) {
            r9.f68676.addAll(constraintWidget.̗̙̗̗̖̖.f68676);
            r9.f68682.addAll(constraintWidget.̗̙̗̗̖̖.f68682);
            r9.f68675.addAll(constraintWidget.̗̙̗̗̖̖.f68675);
            if (!constraintWidget.̗̙̗̗̖̖.f68684) {
                r9.f68684 = false;
            }
            list.remove(constraintWidget.̗̙̗̗̖̖);
            for (ConstraintWidget constraintWidget2 : constraintWidget.̗̙̗̗̖̖.f68676) {
                constraintWidget2.̗̙̗̗̖̖ = r9;
            }
        }
        return true;
    }

    /* renamed from: ̗ */
    private static void m68801(C22695 r1, ConstraintWidget constraintWidget, C22691 r3) {
        r3.f68684 = false;
        r1.f68725 = false;
        constraintWidget.̗̗̖̖̖̖ = false;
    }

    /* renamed from: ̗ */
    private static int m68803(C22691 r9, int i) {
        int i2 = i * 2;
        List<ConstraintWidget> list = r9.m73050(i);
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = list.get(i4);
            int i5 = i2 + 1;
            i3 = Math.max(i3, m68806(constraintWidget, i, constraintWidget.̗̙̗̗̗̖[i5].̗̙̖̗̖̗ == null || !(constraintWidget.̗̙̗̗̗̖[i2].̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̗̗̖[i5].̗̙̖̗̖̗ == null), 0));
        }
        r9.f68683[i] = i3;
        return i3;
    }

    /* renamed from: ̗ */
    private static int m68806(ConstraintWidget constraintWidget, int i, boolean z, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ConstraintWidget constraintWidget2;
        int i13;
        int i14 = 0;
        if (!constraintWidget.̗̗̖̖̖̖) {
            return 0;
        }
        boolean z2 = constraintWidget.̗̙̗̙̗̗.̗̙̖̗̖̗ != null && i == 1;
        if (z) {
            i6 = constraintWidget.̗̖̗̙̙();
            i5 = constraintWidget.getHeight() - constraintWidget.̗̖̗̙̙();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            i6 = constraintWidget.getHeight() - constraintWidget.̗̖̗̙̙();
            i5 = constraintWidget.̗̖̗̙̙();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        if (constraintWidget.̗̙̗̗̗̖[i3].̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̗̗̖[i4].̗̙̖̗̖̗ != null) {
            i7 = i3;
            i8 = 1;
        } else {
            i7 = i4;
            i4 = i3;
            i8 = -1;
        }
        int i15 = z2 ? i2 - i6 : i2;
        int i16 = (constraintWidget.̗̙̗̗̗̖[i4].̙̖̗̖() * i8) + m68808(constraintWidget, i);
        int i17 = i15 + i16;
        int width = (i == 0 ? constraintWidget.getWidth() : constraintWidget.getHeight()) * i8;
        Iterator<C22735> it2 = constraintWidget.̗̙̗̗̗̖[i4].̖̖̗̗().f68833.iterator();
        while (it2.hasNext()) {
            i14 = Math.max(i14, m68806(((C22718) it2.next()).f68767.̗̖̙̗̖̗, i, z, i17));
        }
        Iterator<C22735> it3 = constraintWidget.̗̙̗̗̗̖[i7].̖̖̗̗().f68833.iterator();
        int i18 = 0;
        while (it3.hasNext()) {
            it3 = it3;
            i18 = Math.max(i18, m68806(((C22718) it3.next()).f68767.̗̖̙̗̖̗, i, z, width + i17));
        }
        if (z2) {
            i14 -= i6;
            i9 = i18 + i5;
            i10 = 1;
        } else {
            i9 = i18 + ((i == 0 ? constraintWidget.getWidth() : constraintWidget.getHeight()) * i8);
            i10 = 1;
        }
        if (i == i10) {
            Iterator<C22735> it4 = constraintWidget.̗̙̗̙̗̗.̖̖̗̗().f68833.iterator();
            int i19 = 0;
            while (it4.hasNext()) {
                it4 = it4;
                C22718 r11 = (C22718) it4.next();
                if (i8 == i10) {
                    i19 = Math.max(i19, m68806(r11.f68767.̗̖̙̗̖̗, i, z, i6 + i17));
                    i13 = i7;
                } else {
                    i13 = i7;
                    i19 = Math.max(i19, m68806(r11.f68767.̗̖̙̗̖̗, i, z, (i5 * i8) + i17));
                }
                i7 = i13;
                i10 = 1;
            }
            i11 = i7;
            int i20 = i19;
            i12 = (constraintWidget.̗̙̗̙̗̗.̖̖̗̗().f68833.size() <= 0 || z2) ? i20 : i8 == 1 ? i20 + i6 : i20 - i5;
        } else {
            i11 = i7;
            i12 = 0;
        }
        int max = i16 + Math.max(i14, Math.max(i9, i12));
        int i21 = i17 + width;
        if (i8 == -1) {
            i17 = i21;
            i21 = i17;
        }
        if (z) {
            C22726.m69153(constraintWidget, i, i17);
            constraintWidget.̖̙(i17, i21, i);
        } else {
            constraintWidget.̗̙̗̗̖̖.m69202(constraintWidget, i);
            constraintWidget.̙̙̗(i17, i);
        }
        if (constraintWidget.̖̗̖(i) == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.̗̗̙̖̖̙ != 0.0f) {
            constraintWidget.̗̙̗̗̖̖.m69202(constraintWidget, i);
        }
        if (constraintWidget.̗̙̗̗̗̖[i4].̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̖[i11].̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̖[i4].̗̙̖̗̖̗.̗̖̙̗̖̗ == (constraintWidget2 = constraintWidget.̗̙̙̙̖()) && constraintWidget.̗̙̗̗̗̖[i11].̗̙̖̗̖̗.̗̖̙̗̖̗ == constraintWidget2) {
            constraintWidget.̗̙̗̗̖̖.m69202(constraintWidget, i);
        }
        return max;
    }

    /* renamed from: ̗ */
    private static void m68810(ConstraintAnchor constraintAnchor) {
        C22718 r0 = constraintAnchor.̖̖̗̗();
        if (constraintAnchor.̗̙̖̗̖̗ != null && constraintAnchor.̗̙̖̗̖̗.̗̙̖̗̖̗ != constraintAnchor) {
            constraintAnchor.̗̙̖̗̖̗.̖̖̗̗().m69137(r0);
        }
    }

    /* renamed from: ̖ */
    private static void m68811(C22695 r2) {
        r2.f68710.clear();
        r2.f68710.add(0, new C22691(r2.f68860));
    }

    /* renamed from: ̗ */
    public static void m68800(List<C22691> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (ConstraintWidget constraintWidget : list.get(i3).m73053(i)) {
                if (constraintWidget.̗̗̖̖̖̖) {
                    m68807(constraintWidget, i, i2);
                }
            }
        }
    }

    /* renamed from: ̗ */
    private static void m68807(ConstraintWidget constraintWidget, int i, int i2) {
        int i3 = i * 2;
        ConstraintAnchor constraintAnchor = constraintWidget.̗̙̗̗̗̖[i3];
        ConstraintAnchor constraintAnchor2 = constraintWidget.̗̙̗̗̗̖[i3 + 1];
        if ((constraintAnchor.̗̙̖̗̖̗ == null || constraintAnchor2.̗̙̖̗̖̗ == null) ? false : true) {
            C22726.m69153(constraintWidget, i, m68808(constraintWidget, i) + constraintAnchor.̙̖̗̖());
        } else if (constraintWidget.̗̗̙̖̖̙ == 0.0f || constraintWidget.̖̗̖(i) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i4 = i2 - constraintWidget.̙̗̙(i);
            int i5 = i4 - constraintWidget.̖̙̙(i);
            constraintWidget.̖̙(i5, i4, i);
            C22726.m69153(constraintWidget, i, i5);
        } else {
            int i6 = m68809(constraintWidget);
            int i7 = (int) constraintWidget.̗̙̗̗̗̖[i3].̖̖̗̗().f68776;
            constraintAnchor2.̖̖̗̗().f68773 = constraintAnchor.̖̖̗̗();
            constraintAnchor2.̖̖̗̗().f68776 = i6;
            constraintAnchor2.̖̖̗̗().state = 1;
            constraintWidget.̖̙(i7, i7 + i6, i);
        }
    }

    /* renamed from: ̗ */
    private static int m68808(ConstraintWidget constraintWidget, int i) {
        int i2 = i * 2;
        ConstraintAnchor constraintAnchor = constraintWidget.̗̙̗̗̗̖[i2];
        ConstraintAnchor constraintAnchor2 = constraintWidget.̗̙̗̗̗̖[i2 + 1];
        if (constraintAnchor.̗̙̖̗̖̗ == null || constraintAnchor.̗̙̖̗̖̗.̗̖̙̗̖̗ != constraintWidget.̗̖̗̙̗̗ || constraintAnchor2.̗̙̖̗̖̗ == null || constraintAnchor2.̗̙̖̗̖̗.̗̖̙̗̖̗ != constraintWidget.̗̖̗̙̗̗) {
            return 0;
        }
        return (int) ((((constraintWidget.̗̖̗̙̗̗.̖̙̙(i) - constraintAnchor.̙̖̗̖()) - constraintAnchor2.̙̖̗̖()) - constraintWidget.̖̙̙(i)) * (i == 0 ? constraintWidget.̗̗̙̖̖̖ : constraintWidget.̗̗̖̖̖̙));
    }

    /* renamed from: ̗ */
    private static int m68809(ConstraintWidget constraintWidget) {
        int i;
        int i2;
        if (constraintWidget.̗̖̗̖̗() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.̗̖̗̗̙̗ == 0) {
                i2 = (int) (constraintWidget.getHeight() * constraintWidget.̗̗̙̖̖̙);
            } else {
                i2 = (int) (constraintWidget.getHeight() / constraintWidget.̗̗̙̖̖̙);
            }
            constraintWidget.setWidth(i2);
            return i2;
        } else if (constraintWidget.̗̗̖̙̙() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return -1;
        } else {
            if (constraintWidget.̗̖̗̗̙̗ == 1) {
                i = (int) (constraintWidget.getWidth() * constraintWidget.̗̗̙̖̖̙);
            } else {
                i = (int) (constraintWidget.getWidth() / constraintWidget.̗̗̙̖̖̙);
            }
            constraintWidget.setHeight(i);
            return i;
        }
    }
}
