package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;

/* renamed from: cd.̗̖̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22726 {

    /* renamed from: ̖̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    static final int f68803 = 1;

    /* renamed from: ̖̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    public static final int f68804 = 0;

    /* renamed from: ̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68805 = 2;

    /* renamed from: ̖̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    static final int f68806 = 0;

    /* renamed from: ̙̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68807 = 7;

    /* renamed from: ̙̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68808 = 1;

    /* renamed from: ̙̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    static final int f68809 = 2;

    /* renamed from: ̙̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    static boolean[] f68810 = new boolean[3];

    /* renamed from: ̙̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    public static final int f68811 = 32;

    /* renamed from: ̙̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    public static final int f68812 = 4;

    /* renamed from: ̙̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68813 = 16;

    /* renamed from: ̙̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    public static final int f68814 = 8;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static void m69150(C22695 r5, C22873 r6, ConstraintWidget constraintWidget) {
        if (r5.̗̗̙̖̙̙[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.̗̗̙̖̙̙[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.̗̙̗̗̗̙.̗̖̙̖̗̖;
            int width = r5.getWidth() - constraintWidget.̗̙̗̙̗̙.̗̖̙̖̗̖;
            constraintWidget.̗̙̗̗̗̙.̗̖̙̗̗̙ = r6.m68847(constraintWidget.̗̙̗̗̗̙);
            constraintWidget.̗̙̗̙̗̙.̗̖̙̗̗̙ = r6.m68847(constraintWidget.̗̙̗̙̗̙);
            r6.m68852(constraintWidget.̗̙̗̗̗̙.̗̖̙̗̗̙, i);
            r6.m68852(constraintWidget.̗̙̗̙̗̙.̗̖̙̗̗̙, width);
            constraintWidget.̗̖̙̗̙̖ = 2;
            constraintWidget.̙̙̙(i, width);
        }
        if (r5.̗̗̙̖̙̙[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.̗̗̙̖̙̙[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.̗̖̗̗̖̗.̗̖̙̖̗̖;
            int height = r5.getHeight() - constraintWidget.̗̙̗̗̗̗.̗̖̙̖̗̖;
            constraintWidget.̗̖̗̗̖̗.̗̖̙̗̗̙ = r6.m68847(constraintWidget.̗̖̗̗̖̗);
            constraintWidget.̗̙̗̗̗̗.̗̖̙̗̗̙ = r6.m68847(constraintWidget.̗̙̗̗̗̗);
            r6.m68852(constraintWidget.̗̖̗̗̖̗.̗̖̙̗̗̙, i2);
            r6.m68852(constraintWidget.̗̙̗̗̗̗.̗̖̙̗̗̙, height);
            if (constraintWidget.̗̗̙̙̙̗ > 0 || constraintWidget.getVisibility() == 8) {
                constraintWidget.̗̙̗̙̗̗.̗̖̙̗̗̙ = r6.m68847(constraintWidget.̗̙̗̙̗̗);
                r6.m68852(constraintWidget.̗̙̗̙̗̗.̗̖̙̗̗̙, constraintWidget.̗̗̙̙̙̗ + i2);
            }
            constraintWidget.̗̖̗̖̙̗ = 2;
            constraintWidget.̖̙̗(i2, height);
        }
    }

    /* renamed from: ̗̖ */
    private static boolean m69149(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget.̗̗̙̖̙̙[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        char c = 1;
        if (constraintWidget.̗̗̙̖̖̙ != 0.0f) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.̗̗̙̖̙̙;
            if (i != 0) {
                c = 0;
            }
            return dimensionBehaviourArr[c] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? false : false;
        }
        if (i == 0) {
            if (constraintWidget.̗̙̗̙̖̗ != 0 || constraintWidget.̗̖̗̖̗̙ != 0 || constraintWidget.̗̖̗̙̙̙ != 0) {
                return false;
            }
        } else if (constraintWidget.̗̖̗̖̖̖ != 0 || constraintWidget.̗̖̗̖̗̖ != 0 || constraintWidget.̗̙̗̖̗̖ != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: ̗ */
    public static void m69151(int i, ConstraintWidget constraintWidget) {
        constraintWidget.̗̖̖̖̙();
        C22718 r1 = constraintWidget.̗̙̗̗̗̙.̖̖̗̗();
        C22718 r2 = constraintWidget.̗̖̗̗̖̗.̖̖̗̗();
        C22718 r3 = constraintWidget.̗̙̗̙̗̙.̖̖̗̗();
        C22718 r4 = constraintWidget.̗̙̗̗̗̗.̖̖̗̗();
        boolean z = (i & 8) == 8;
        boolean z2 = constraintWidget.̗̗̙̖̙̙[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m69149(constraintWidget, 0);
        if (!(r1.type == 4 || r3.type == 4)) {
            if (constraintWidget.̗̗̙̖̙̙[0] == ConstraintWidget.DimensionBehaviour.FIXED || (z2 && constraintWidget.getVisibility() == 8)) {
                if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) {
                    r1.setType(1);
                    r3.setType(1);
                    if (z) {
                        r3.m69162(r1, 1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r3.m69163(r1, constraintWidget.getWidth());
                    }
                } else if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) {
                    r1.setType(1);
                    r3.setType(1);
                    if (z) {
                        r3.m69162(r1, 1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r3.m69163(r1, constraintWidget.getWidth());
                    }
                } else if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ != null) {
                    r1.setType(1);
                    r3.setType(1);
                    r1.m69163(r3, -constraintWidget.getWidth());
                    if (z) {
                        r1.m69162(r3, -1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r1.m69163(r3, -constraintWidget.getWidth());
                    }
                } else if (!(constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null)) {
                    r1.setType(2);
                    r3.setType(2);
                    if (z) {
                        constraintWidget.̗̙̖̖̙().m69137(r1);
                        constraintWidget.̗̙̖̖̙().m69137(r3);
                        r1.m69166(r3, -1, constraintWidget.̗̙̖̖̙());
                        r3.m69166(r1, 1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r1.m69167(r3, -constraintWidget.getWidth());
                        r3.m69167(r1, constraintWidget.getWidth());
                    }
                }
            } else if (z2) {
                int width = constraintWidget.getWidth();
                r1.setType(1);
                r3.setType(1);
                if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) {
                    if (z) {
                        r3.m69162(r1, 1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r3.m69163(r1, width);
                    }
                } else if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ != null) {
                    if (constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ != null || constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null) {
                        if (!(constraintWidget.̗̙̗̗̗̙.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̙̗̙.̗̙̖̗̖̗ == null)) {
                            if (z) {
                                constraintWidget.̗̙̖̖̙().m69137(r1);
                                constraintWidget.̗̙̖̖̙().m69137(r3);
                            }
                            if (constraintWidget.̗̗̙̖̖̙ == 0.0f) {
                                r1.setType(3);
                                r3.setType(3);
                                r1.m69167(r3, 0.0f);
                                r3.m69167(r1, 0.0f);
                            } else {
                                r1.setType(2);
                                r3.setType(2);
                                r1.m69167(r3, -width);
                                r3.m69167(r1, width);
                                constraintWidget.setWidth(width);
                            }
                        }
                    } else if (z) {
                        r1.m69162(r3, -1, constraintWidget.̗̙̖̖̙());
                    } else {
                        r1.m69163(r3, -width);
                    }
                } else if (z) {
                    r3.m69162(r1, 1, constraintWidget.̗̙̖̖̙());
                } else {
                    r3.m69163(r1, width);
                }
            }
        }
        boolean z3 = constraintWidget.̗̗̙̖̙̙[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m69149(constraintWidget, 1);
        if (r2.type != 4 && r4.type != 4) {
            if (constraintWidget.̗̗̙̖̙̙[1] == ConstraintWidget.DimensionBehaviour.FIXED || (z3 && constraintWidget.getVisibility() == 8)) {
                if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) {
                    r2.setType(1);
                    r4.setType(1);
                    if (z) {
                        r4.m69162(r2, 1, constraintWidget.̗̙̖̙̙());
                    } else {
                        r4.m69163(r2, constraintWidget.getHeight());
                    }
                    if (constraintWidget.̗̙̗̙̗̗.̗̙̖̗̖̗ != null) {
                        constraintWidget.̗̙̗̙̗̗.̖̖̗̗().setType(1);
                        r2.m69165(1, constraintWidget.̗̙̗̙̗̗.̖̖̗̗(), -constraintWidget.̗̗̙̙̙̗);
                    }
                } else if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) {
                    r2.setType(1);
                    r4.setType(1);
                    if (z) {
                        r4.m69162(r2, 1, constraintWidget.̗̙̖̙̙());
                    } else {
                        r4.m69163(r2, constraintWidget.getHeight());
                    }
                    if (constraintWidget.̗̗̙̙̙̗ > 0) {
                        constraintWidget.̗̙̗̙̗̗.̖̖̗̗().m69165(1, r2, constraintWidget.̗̗̙̙̙̗);
                    }
                } else if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null) {
                    r2.setType(1);
                    r4.setType(1);
                    if (z) {
                        r2.m69162(r4, -1, constraintWidget.̗̙̖̙̙());
                    } else {
                        r2.m69163(r4, -constraintWidget.getHeight());
                    }
                    if (constraintWidget.̗̗̙̙̙̗ > 0) {
                        constraintWidget.̗̙̗̙̗̗.̖̖̗̗().m69165(1, r2, constraintWidget.̗̗̙̙̙̗);
                    }
                } else if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null) {
                    r2.setType(2);
                    r4.setType(2);
                    if (z) {
                        r2.m69166(r4, -1, constraintWidget.̗̙̖̙̙());
                        r4.m69166(r2, 1, constraintWidget.̗̙̖̙̙());
                        constraintWidget.̗̙̖̙̙().m69137(r2);
                        constraintWidget.̗̙̖̖̙().m69137(r4);
                    } else {
                        r2.m69167(r4, -constraintWidget.getHeight());
                        r4.m69167(r2, constraintWidget.getHeight());
                    }
                    if (constraintWidget.̗̗̙̙̙̗ > 0) {
                        constraintWidget.̗̙̗̙̗̗.̖̖̗̗().m69165(1, r2, constraintWidget.̗̗̙̙̙̗);
                    }
                }
            } else if (z3) {
                int height = constraintWidget.getHeight();
                r2.setType(1);
                r4.setType(1);
                if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) {
                    if (z) {
                        r4.m69162(r2, 1, constraintWidget.̗̙̖̙̙());
                    } else {
                        r4.m69163(r2, height);
                    }
                } else if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ == null || constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null) {
                    if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null || constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ == null) {
                        if (constraintWidget.̗̖̗̗̖̗.̗̙̖̗̖̗ != null && constraintWidget.̗̙̗̗̗̗.̗̙̖̗̖̗ != null) {
                            if (z) {
                                constraintWidget.̗̙̖̙̙().m69137(r2);
                                constraintWidget.̗̙̖̖̙().m69137(r4);
                            }
                            if (constraintWidget.̗̗̙̖̖̙ == 0.0f) {
                                r2.setType(3);
                                r4.setType(3);
                                r2.m69167(r4, 0.0f);
                                r4.m69167(r2, 0.0f);
                                return;
                            }
                            r2.setType(2);
                            r4.setType(2);
                            r2.m69167(r4, -height);
                            r4.m69167(r2, height);
                            constraintWidget.setHeight(height);
                            if (constraintWidget.̗̗̙̙̙̗ > 0) {
                                constraintWidget.̗̙̗̙̗̗.̖̖̗̗().m69165(1, r2, constraintWidget.̗̗̙̙̙̗);
                            }
                        }
                    } else if (z) {
                        r2.m69162(r4, -1, constraintWidget.̗̙̖̙̙());
                    } else {
                        r2.m69163(r4, -height);
                    }
                } else if (z) {
                    r4.m69162(r2, 1, constraintWidget.̗̙̖̙̙());
                } else {
                    r4.m69163(r2, height);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public static boolean m69152(C22695 r23, C22873 r24, int i, int i2, C22669 r27) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ConstraintWidget constraintWidget;
        boolean z4;
        ConstraintWidget constraintWidget2 = r27.f68612;
        ConstraintWidget constraintWidget3 = r27.f68604;
        ConstraintWidget constraintWidget4 = r27.f68601;
        ConstraintWidget constraintWidget5 = r27.f68609;
        ConstraintWidget constraintWidget6 = r27.f68603;
        float f4 = r27.f68615;
        ConstraintWidget constraintWidget7 = r27.f68602;
        ConstraintWidget constraintWidget8 = r27.f68610;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = r23.̗̗̙̖̙̙[i];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z2 = constraintWidget6.̗̗̖̙̙̖ == 0;
            z = constraintWidget6.̗̗̖̙̙̖ == 1;
            z3 = constraintWidget6.̗̗̖̙̙̖ == 2;
        } else {
            z2 = constraintWidget6.̗̗̙̙̗̖ == 0;
            z = constraintWidget6.̗̗̙̙̗̖ == 1;
            z3 = constraintWidget6.̗̗̙̙̗̖ == 2;
        }
        ConstraintWidget constraintWidget9 = constraintWidget2;
        int i3 = 0;
        boolean z5 = false;
        int i4 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (!z5) {
            if (constraintWidget9.getVisibility() != 8) {
                i4++;
                if (i == 0) {
                    f5 += constraintWidget9.getWidth();
                } else {
                    f5 += constraintWidget9.getHeight();
                }
                if (constraintWidget9 != constraintWidget4) {
                    f5 += constraintWidget9.̗̙̗̗̗̖[i2].̙̖̗̖();
                }
                if (constraintWidget9 != constraintWidget5) {
                    f5 += constraintWidget9.̗̙̗̗̗̖[i2 + 1].̙̖̗̖();
                }
                f6 = f6 + constraintWidget9.̗̙̗̗̗̖[i2].̙̖̗̖() + constraintWidget9.̗̙̗̗̗̖[i2 + 1].̙̖̗̖();
            }
            ConstraintAnchor constraintAnchor = constraintWidget9.̗̙̗̗̗̖[i2];
            if (constraintWidget9.getVisibility() != 8 && constraintWidget9.̗̗̙̖̙̙[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                i3++;
                if (i != 0) {
                    z4 = false;
                    if (!(constraintWidget9.̗̖̗̖̖̖ == 0 && constraintWidget9.̗̖̗̖̗̖ == 0 && constraintWidget9.̗̙̗̖̗̖ == 0)) {
                        return false;
                    }
                } else if (constraintWidget9.̗̙̗̙̖̗ != 0) {
                    return false;
                } else {
                    z4 = false;
                    if (!(constraintWidget9.̗̖̗̖̗̙ == 0 && constraintWidget9.̗̖̗̙̙̙ == 0)) {
                        return false;
                    }
                }
                if (constraintWidget9.̗̗̙̖̖̙ != 0.0f) {
                    return z4;
                }
            }
            ConstraintAnchor constraintAnchor2 = constraintWidget9.̗̙̗̗̗̖[i2 + 1].̗̙̖̗̖̗;
            if (constraintAnchor2 != null) {
                ConstraintWidget constraintWidget10 = constraintAnchor2.̗̖̙̗̖̗;
                constraintWidget = (constraintWidget10.̗̙̗̗̗̖[i2].̗̙̖̗̖̗ == null || constraintWidget10.̗̙̗̗̗̖[i2].̗̙̖̗̖̗.̗̖̙̗̖̗ != constraintWidget9) ? null : constraintWidget10;
            } else {
                constraintWidget = null;
            }
            if (constraintWidget != null) {
                constraintWidget9 = constraintWidget;
            } else {
                z5 = true;
            }
        }
        C22718 r9 = constraintWidget2.̗̙̗̗̗̖[i2].̖̖̗̗();
        int i5 = i2 + 1;
        C22718 r13 = constraintWidget3.̗̙̗̗̗̖[i5].̖̖̗̗();
        if (r9.f68771 == null || r13.f68771 == null || r9.f68771.state != 1 || r13.f68771.state != 1) {
            return false;
        }
        if (i3 > 0 && i3 != i4) {
            return false;
        }
        if (z3 || z2 || z) {
            f = constraintWidget4 != null ? constraintWidget4.̗̙̗̗̗̖[i2].̙̖̗̖() : 0.0f;
            if (constraintWidget5 != null) {
                f += constraintWidget5.̗̙̗̗̗̖[i5].̙̖̗̖();
            }
        } else {
            f = 0.0f;
        }
        float f7 = r9.f68771.f68776;
        float f8 = r13.f68771.f68776;
        float f9 = f7 < f8 ? (f8 - f7) - f5 : (f7 - f8) - f5;
        if (i3 <= 0 || i3 != i4) {
            if (f9 < 0.0f) {
                z3 = true;
                z2 = false;
                z = false;
            }
            if (z3) {
                ConstraintWidget constraintWidget11 = constraintWidget2;
                float f10 = f7 + ((f9 - f) * constraintWidget11.̙̙̗(i));
                while (constraintWidget11 != null) {
                    if (C22873.f69454 != null) {
                        C22873.f69454.f69420--;
                        C22873.f69454.f69407++;
                        C22873.f69454.f69405++;
                    }
                    ConstraintWidget constraintWidget12 = constraintWidget11.̗̗̙̗̖̗[i];
                    if (constraintWidget12 != null || constraintWidget11 == constraintWidget3) {
                        if (i == 0) {
                            f3 = constraintWidget11.getWidth();
                        } else {
                            f3 = constraintWidget11.getHeight();
                        }
                        float f11 = f10 + constraintWidget11.̗̙̗̗̗̖[i2].̙̖̗̖();
                        constraintWidget11.̗̙̗̗̗̖[i2].̖̖̗̗().m69164(r9.f68773, f11);
                        float f12 = f11 + f3;
                        constraintWidget11.̗̙̗̗̗̖[i5].̖̖̗̗().m69164(r9.f68773, f12);
                        constraintWidget11.̗̙̗̗̗̖[i2].̖̖̗̗().m69161(r24);
                        constraintWidget11.̗̙̗̗̗̖[i5].̖̖̗̗().m69161(r24);
                        f10 = f12 + constraintWidget11.̗̙̗̗̗̖[i5].̙̖̗̖();
                    }
                    constraintWidget11 = constraintWidget12;
                }
                return true;
            }
            ConstraintWidget constraintWidget13 = constraintWidget2;
            if (!z2 && !z) {
                return true;
            }
            if (z2) {
                f9 -= f;
            } else if (z) {
                f9 -= f;
            }
            float f13 = f9 / (i4 + 1);
            if (z) {
                f13 = i4 > 1 ? f9 / (i4 - 1) : f9 / 2.0f;
            }
            float f14 = constraintWidget13.getVisibility() != 8 ? f7 + f13 : f7;
            if (z && i4 > 1) {
                f14 = constraintWidget4.̗̙̗̗̗̖[i2].̙̖̗̖() + f7;
            }
            if (z2 && constraintWidget4 != null) {
                f14 += constraintWidget4.̗̙̗̗̗̖[i2].̙̖̗̖();
            }
            while (constraintWidget13 != null) {
                if (C22873.f69454 != null) {
                    C22873.f69454.f69420--;
                    C22873.f69454.f69407++;
                    C22873.f69454.f69405++;
                }
                ConstraintWidget constraintWidget14 = constraintWidget13.̗̗̙̗̖̗[i];
                if (constraintWidget14 != null || constraintWidget13 == constraintWidget3) {
                    if (i == 0) {
                        f2 = constraintWidget13.getWidth();
                    } else {
                        f2 = constraintWidget13.getHeight();
                    }
                    if (constraintWidget13 != constraintWidget4) {
                        f14 += constraintWidget13.̗̙̗̗̗̖[i2].̙̖̗̖();
                    }
                    constraintWidget13.̗̙̗̗̗̖[i2].̖̖̗̗().m69164(r9.f68773, f14);
                    constraintWidget13.̗̙̗̗̗̖[i5].̖̖̗̗().m69164(r9.f68773, f14 + f2);
                    constraintWidget13.̗̙̗̗̗̖[i2].̖̖̗̗().m69161(r24);
                    constraintWidget13.̗̙̗̗̗̖[i5].̖̖̗̗().m69161(r24);
                    f14 += f2 + constraintWidget13.̗̙̗̗̗̖[i5].̙̖̗̖();
                    if (!(constraintWidget14 == null || constraintWidget14.getVisibility() == 8)) {
                        f14 += f13;
                    }
                }
                constraintWidget13 = constraintWidget14;
            }
            return true;
        } else if (constraintWidget9.̗̙̙̙̖() != null && constraintWidget9.̗̙̙̙̖().̗̗̙̖̙̙[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            return false;
        } else {
            float f15 = (f9 + f5) - f6;
            ConstraintWidget constraintWidget15 = constraintWidget2;
            while (constraintWidget15 != null) {
                if (C22873.f69454 != null) {
                    C22873.f69454.f69420--;
                    C22873.f69454.f69407++;
                    C22873.f69454.f69405++;
                }
                ConstraintWidget constraintWidget16 = constraintWidget15.̗̗̙̗̖̗[i];
                if (constraintWidget16 != null || constraintWidget15 == constraintWidget3) {
                    float f16 = f15 / i3;
                    if (f4 > 0.0f) {
                        f16 = constraintWidget15.̗̗̖̖̗̗[i] == -1.0f ? 0.0f : (constraintWidget15.̗̗̖̖̗̗[i] * f15) / f4;
                    }
                    if (constraintWidget15.getVisibility() == 8) {
                        f16 = 0.0f;
                    }
                    float f17 = f7 + constraintWidget15.̗̙̗̗̗̖[i2].̙̖̗̖();
                    constraintWidget15.̗̙̗̗̗̖[i2].̖̖̗̗().m69164(r9.f68773, f17);
                    float f18 = f17 + f16;
                    constraintWidget15.̗̙̗̗̗̖[i5].̖̖̗̗().m69164(r9.f68773, f18);
                    constraintWidget15.̗̙̗̗̗̖[i2].̖̖̗̗().m69161(r24);
                    constraintWidget15.̗̙̗̗̗̖[i5].̖̖̗̗().m69161(r24);
                    f7 = f18 + constraintWidget15.̗̙̗̗̗̖[i5].̙̖̗̖();
                }
                constraintWidget15 = constraintWidget16;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public static void m69153(ConstraintWidget constraintWidget, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        constraintWidget.̗̙̗̗̗̖[i3].̖̖̗̗().f68773 = constraintWidget.̗̙̙̙̖().̗̙̗̗̗̙.̖̖̗̗();
        constraintWidget.̗̙̗̗̗̖[i3].̖̖̗̗().f68776 = i2;
        constraintWidget.̗̙̗̗̗̖[i3].̖̖̗̗().state = 1;
        constraintWidget.̗̙̗̗̗̖[i4].̖̖̗̗().f68773 = constraintWidget.̗̙̗̗̗̖[i3].̖̖̗̗();
        constraintWidget.̗̙̗̗̗̖[i4].̖̖̗̗().f68776 = constraintWidget.̖̙̙(i);
        constraintWidget.̗̙̗̗̗̖[i4].̖̖̗̗().state = 1;
    }
}
