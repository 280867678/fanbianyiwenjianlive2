package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList<WidgetRun> widgets = new ArrayList();

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.orientation = i;
        build();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChainRun ");
        stringBuilder.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        String stringBuilder2 = stringBuilder.toString();
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append("<");
            stringBuilder2 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(widgetRun);
            stringBuilder2 = stringBuilder3.toString();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(stringBuilder2);
            stringBuilder4.append("> ");
            stringBuilder2 = stringBuilder4.toString();
        }
        return stringBuilder2;
    }

    boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) this.widgets.get(i)).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public long getWrapDimension() {
        long j = 0;
        for (int i = 0; i < this.widgets.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.widgets.get(i);
            j = ((j + ((long) widgetRun.start.margin)) + widgetRun.getWrapDimension()) + ((long) widgetRun.end.margin);
        }
        return j;
    }

    private void build() {
        ConstraintWidget constraintWidget = this.widget;
        ConstraintWidget previousChainMember = constraintWidget.getPreviousChainMember(this.orientation);
        while (true) {
            ConstraintWidget constraintWidget2 = previousChainMember;
            previousChainMember = constraintWidget;
            constraintWidget = constraintWidget2;
            if (constraintWidget == null) {
                break;
            }
            previousChainMember = constraintWidget.getPreviousChainMember(this.orientation);
        }
        this.widget = previousChainMember;
        this.widgets.add(previousChainMember.getRun(this.orientation));
        constraintWidget = previousChainMember.getNextChainMember(this.orientation);
        while (constraintWidget != null) {
            this.widgets.add(constraintWidget.getRun(this.orientation));
            constraintWidget = constraintWidget.getNextChainMember(this.orientation);
        }
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            int i = this.orientation;
            if (i == 0) {
                widgetRun.widget.horizontalChainRun = this;
            } else if (i == 1) {
                widgetRun.widget.verticalChainRun = this;
            }
        }
        Object obj = (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl()) ? 1 : null;
        if (obj != null && this.widgets.size() > 1) {
            ArrayList arrayList = this.widgets;
            this.widget = ((WidgetRun) arrayList.get(arrayList.size() - 1)).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    void clear() {
        this.runGroup = null;
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).clear();
        }
    }

    void reset() {
        this.start.resolved = false;
        this.end.resolved = false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(androidx.constraintlayout.solver.widgets.analyzer.Dependency r23) {
        /*
        r22 = this;
        r0 = r22;
        r1 = r0.start;
        r1 = r1.resolved;
        if (r1 == 0) goto L_0x0429;
    L_0x0008:
        r1 = r0.end;
        r1 = r1.resolved;
        if (r1 != 0) goto L_0x0010;
    L_0x000e:
        goto L_0x0429;
    L_0x0010:
        r1 = r0.widget;
        r1 = r1.getParent();
        if (r1 == 0) goto L_0x0023;
    L_0x0018:
        r3 = r1 instanceof androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
        if (r3 == 0) goto L_0x0023;
    L_0x001c:
        r1 = (androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer) r1;
        r1 = r1.isRtl();
        goto L_0x0024;
    L_0x0023:
        r1 = 0;
    L_0x0024:
        r3 = r0.end;
        r3 = r3.value;
        r4 = r0.start;
        r4 = r4.value;
        r3 = r3 - r4;
        r4 = r0.widgets;
        r4 = r4.size();
        r5 = 0;
    L_0x0034:
        r6 = -1;
        r7 = 8;
        if (r5 >= r4) goto L_0x004c;
    L_0x0039:
        r8 = r0.widgets;
        r8 = r8.get(r5);
        r8 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r8;
        r8 = r8.widget;
        r8 = r8.getVisibility();
        if (r8 != r7) goto L_0x004d;
    L_0x0049:
        r5 = r5 + 1;
        goto L_0x0034;
    L_0x004c:
        r5 = -1;
    L_0x004d:
        r8 = r4 + -1;
        r9 = r8;
    L_0x0050:
        if (r9 < 0) goto L_0x0066;
    L_0x0052:
        r10 = r0.widgets;
        r10 = r10.get(r9);
        r10 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r10;
        r10 = r10.widget;
        r10 = r10.getVisibility();
        if (r10 != r7) goto L_0x0065;
    L_0x0062:
        r9 = r9 + -1;
        goto L_0x0050;
    L_0x0065:
        r6 = r9;
    L_0x0066:
        r9 = 0;
    L_0x0067:
        r11 = 2;
        r12 = 1;
        if (r9 >= r11) goto L_0x0106;
    L_0x006b:
        r13 = 0;
        r14 = 0;
        r15 = 0;
        r16 = 0;
        r17 = 0;
    L_0x0072:
        if (r13 >= r4) goto L_0x00f8;
    L_0x0074:
        r2 = r0.widgets;
        r2 = r2.get(r13);
        r2 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r2;
        r11 = r2.widget;
        r11 = r11.getVisibility();
        if (r11 != r7) goto L_0x0086;
    L_0x0084:
        goto L_0x00f1;
    L_0x0086:
        r16 = r16 + 1;
        if (r13 <= 0) goto L_0x0091;
    L_0x008a:
        if (r13 < r5) goto L_0x0091;
    L_0x008c:
        r11 = r2.start;
        r11 = r11.margin;
        r14 = r14 + r11;
    L_0x0091:
        r11 = r2.dimension;
        r11 = r11.value;
        r7 = r2.dimensionBehavior;
        r10 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r7 == r10) goto L_0x009d;
    L_0x009b:
        r7 = 1;
        goto L_0x009e;
    L_0x009d:
        r7 = 0;
    L_0x009e:
        if (r7 == 0) goto L_0x00be;
    L_0x00a0:
        r10 = r0.orientation;
        if (r10 != 0) goto L_0x00af;
    L_0x00a4:
        r10 = r2.widget;
        r10 = r10.horizontalRun;
        r10 = r10.dimension;
        r10 = r10.resolved;
        if (r10 != 0) goto L_0x00af;
    L_0x00ae:
        return;
    L_0x00af:
        r10 = r0.orientation;
        if (r10 != r12) goto L_0x00d2;
    L_0x00b3:
        r10 = r2.widget;
        r10 = r10.verticalRun;
        r10 = r10.dimension;
        r10 = r10.resolved;
        if (r10 != 0) goto L_0x00d2;
    L_0x00bd:
        return;
    L_0x00be:
        r10 = r2.matchConstraintsType;
        if (r10 != r12) goto L_0x00cb;
    L_0x00c2:
        if (r9 != 0) goto L_0x00cb;
    L_0x00c4:
        r7 = r2.dimension;
        r11 = r7.wrapValue;
        r15 = r15 + 1;
        goto L_0x00d1;
    L_0x00cb:
        r10 = r2.dimension;
        r10 = r10.resolved;
        if (r10 == 0) goto L_0x00d2;
    L_0x00d1:
        r7 = 1;
    L_0x00d2:
        if (r7 != 0) goto L_0x00e6;
    L_0x00d4:
        r15 = r15 + 1;
        r7 = r2.widget;
        r7 = r7.mWeight;
        r10 = r0.orientation;
        r7 = r7[r10];
        r10 = 0;
        r11 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1));
        if (r11 < 0) goto L_0x00e7;
    L_0x00e3:
        r17 = r17 + r7;
        goto L_0x00e7;
    L_0x00e6:
        r14 = r14 + r11;
    L_0x00e7:
        if (r13 >= r8) goto L_0x00f1;
    L_0x00e9:
        if (r13 >= r6) goto L_0x00f1;
    L_0x00eb:
        r2 = r2.end;
        r2 = r2.margin;
        r2 = -r2;
        r14 = r14 + r2;
    L_0x00f1:
        r13 = r13 + 1;
        r7 = 8;
        r11 = 2;
        goto L_0x0072;
    L_0x00f8:
        if (r14 < r3) goto L_0x0103;
    L_0x00fa:
        if (r15 != 0) goto L_0x00fd;
    L_0x00fc:
        goto L_0x0103;
    L_0x00fd:
        r9 = r9 + 1;
        r7 = 8;
        goto L_0x0067;
    L_0x0103:
        r2 = r16;
        goto L_0x010b;
    L_0x0106:
        r2 = 0;
        r14 = 0;
        r15 = 0;
        r17 = 0;
    L_0x010b:
        r7 = r0.start;
        r7 = r7.value;
        if (r1 == 0) goto L_0x0115;
    L_0x0111:
        r7 = r0.end;
        r7 = r7.value;
    L_0x0115:
        r9 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        if (r14 <= r3) goto L_0x012c;
    L_0x0119:
        r10 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        if (r1 == 0) goto L_0x0125;
    L_0x011d:
        r11 = r14 - r3;
        r11 = (float) r11;
        r11 = r11 / r10;
        r11 = r11 + r9;
        r10 = (int) r11;
        r7 = r7 + r10;
        goto L_0x012c;
    L_0x0125:
        r11 = r14 - r3;
        r11 = (float) r11;
        r11 = r11 / r10;
        r11 = r11 + r9;
        r10 = (int) r11;
        r7 = r7 - r10;
    L_0x012c:
        if (r15 <= 0) goto L_0x0231;
    L_0x012e:
        r10 = r3 - r14;
        r10 = (float) r10;
        r11 = (float) r15;
        r11 = r10 / r11;
        r11 = r11 + r9;
        r11 = (int) r11;
        r13 = 0;
        r16 = 0;
    L_0x0139:
        if (r13 >= r4) goto L_0x01e6;
    L_0x013b:
        r12 = r0.widgets;
        r12 = r12.get(r13);
        r12 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r12;
        r9 = r12.widget;
        r9 = r9.getVisibility();
        r18 = r11;
        r11 = 8;
        if (r9 != r11) goto L_0x0151;
    L_0x014f:
        goto L_0x01d1;
    L_0x0151:
        r9 = r12.dimensionBehavior;
        r11 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r9 != r11) goto L_0x01d1;
    L_0x0157:
        r9 = r12.dimension;
        r9 = r9.resolved;
        if (r9 != 0) goto L_0x01d1;
    L_0x015d:
        r9 = 0;
        r11 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1));
        if (r11 <= 0) goto L_0x0173;
    L_0x0162:
        r11 = r12.widget;
        r11 = r11.mWeight;
        r9 = r0.orientation;
        r9 = r11[r9];
        r9 = r9 * r10;
        r9 = r9 / r17;
        r11 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r9 = r9 + r11;
        r11 = (int) r9;
        goto L_0x0175;
    L_0x0173:
        r11 = r18;
    L_0x0175:
        r9 = r0.orientation;
        if (r9 != 0) goto L_0x01a1;
    L_0x0179:
        r9 = r12.widget;
        r19 = r10;
        r10 = r9.mMatchConstraintMaxWidth;
        r9 = r9.mMatchConstraintMinWidth;
        r20 = r14;
        r14 = r12.matchConstraintsType;
        r21 = r7;
        r7 = 1;
        if (r14 != r7) goto L_0x0193;
    L_0x018a:
        r7 = r12.dimension;
        r7 = r7.wrapValue;
        r7 = java.lang.Math.min(r11, r7);
        goto L_0x0194;
    L_0x0193:
        r7 = r11;
    L_0x0194:
        r7 = java.lang.Math.max(r9, r7);
        if (r10 <= 0) goto L_0x019e;
    L_0x019a:
        r7 = java.lang.Math.min(r10, r7);
    L_0x019e:
        if (r7 == r11) goto L_0x01cb;
    L_0x01a0:
        goto L_0x01c8;
    L_0x01a1:
        r21 = r7;
        r19 = r10;
        r20 = r14;
        r7 = r12.widget;
        r9 = r7.mMatchConstraintMaxHeight;
        r7 = r7.mMatchConstraintMinHeight;
        r10 = r12.matchConstraintsType;
        r14 = 1;
        if (r10 != r14) goto L_0x01bb;
    L_0x01b2:
        r10 = r12.dimension;
        r10 = r10.wrapValue;
        r10 = java.lang.Math.min(r11, r10);
        goto L_0x01bc;
    L_0x01bb:
        r10 = r11;
    L_0x01bc:
        r7 = java.lang.Math.max(r7, r10);
        if (r9 <= 0) goto L_0x01c6;
    L_0x01c2:
        r7 = java.lang.Math.min(r9, r7);
    L_0x01c6:
        if (r7 == r11) goto L_0x01cb;
    L_0x01c8:
        r16 = r16 + 1;
        r11 = r7;
    L_0x01cb:
        r7 = r12.dimension;
        r7.resolve(r11);
        goto L_0x01d7;
    L_0x01d1:
        r21 = r7;
        r19 = r10;
        r20 = r14;
    L_0x01d7:
        r13 = r13 + 1;
        r11 = r18;
        r10 = r19;
        r14 = r20;
        r7 = r21;
        r9 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r12 = 1;
        goto L_0x0139;
    L_0x01e6:
        r21 = r7;
        r20 = r14;
        if (r16 <= 0) goto L_0x0222;
    L_0x01ec:
        r15 = r15 - r16;
        r7 = 0;
        r9 = 0;
    L_0x01f0:
        if (r7 >= r4) goto L_0x0220;
    L_0x01f2:
        r10 = r0.widgets;
        r10 = r10.get(r7);
        r10 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r10;
        r11 = r10.widget;
        r11 = r11.getVisibility();
        r12 = 8;
        if (r11 != r12) goto L_0x0205;
    L_0x0204:
        goto L_0x021d;
    L_0x0205:
        if (r7 <= 0) goto L_0x020e;
    L_0x0207:
        if (r7 < r5) goto L_0x020e;
    L_0x0209:
        r11 = r10.start;
        r11 = r11.margin;
        r9 = r9 + r11;
    L_0x020e:
        r11 = r10.dimension;
        r11 = r11.value;
        r9 = r9 + r11;
        if (r7 >= r8) goto L_0x021d;
    L_0x0215:
        if (r7 >= r6) goto L_0x021d;
    L_0x0217:
        r10 = r10.end;
        r10 = r10.margin;
        r10 = -r10;
        r9 = r9 + r10;
    L_0x021d:
        r7 = r7 + 1;
        goto L_0x01f0;
    L_0x0220:
        r14 = r9;
        goto L_0x0224;
    L_0x0222:
        r14 = r20;
    L_0x0224:
        r7 = r0.chainStyle;
        r9 = 2;
        if (r7 != r9) goto L_0x022f;
    L_0x0229:
        if (r16 != 0) goto L_0x022f;
    L_0x022b:
        r7 = 0;
        r0.chainStyle = r7;
        goto L_0x0237;
    L_0x022f:
        r7 = 0;
        goto L_0x0237;
    L_0x0231:
        r21 = r7;
        r20 = r14;
        r7 = 0;
        r9 = 2;
    L_0x0237:
        if (r14 <= r3) goto L_0x023b;
    L_0x0239:
        r0.chainStyle = r9;
    L_0x023b:
        if (r2 <= 0) goto L_0x0243;
    L_0x023d:
        if (r15 != 0) goto L_0x0243;
    L_0x023f:
        if (r5 != r6) goto L_0x0243;
    L_0x0241:
        r0.chainStyle = r9;
    L_0x0243:
        r9 = r0.chainStyle;
        r10 = 1;
        if (r9 != r10) goto L_0x02e5;
    L_0x0248:
        if (r2 <= r10) goto L_0x024f;
    L_0x024a:
        r3 = r3 - r14;
        r2 = r2 - r10;
        r2 = r3 / r2;
        goto L_0x0257;
    L_0x024f:
        if (r2 != r10) goto L_0x0256;
    L_0x0251:
        r3 = r3 - r14;
        r2 = 2;
        r2 = r3 / 2;
        goto L_0x0257;
    L_0x0256:
        r2 = 0;
    L_0x0257:
        if (r15 <= 0) goto L_0x025a;
    L_0x0259:
        r2 = 0;
    L_0x025a:
        r3 = r21;
    L_0x025c:
        if (r7 >= r4) goto L_0x0429;
    L_0x025e:
        if (r1 == 0) goto L_0x0265;
    L_0x0260:
        r9 = r7 + 1;
        r9 = r4 - r9;
        goto L_0x0266;
    L_0x0265:
        r9 = r7;
    L_0x0266:
        r10 = r0.widgets;
        r9 = r10.get(r9);
        r9 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r9;
        r10 = r9.widget;
        r10 = r10.getVisibility();
        r11 = 8;
        if (r10 != r11) goto L_0x0283;
    L_0x0278:
        r10 = r9.start;
        r10.resolve(r3);
        r9 = r9.end;
        r9.resolve(r3);
        goto L_0x02e1;
    L_0x0283:
        if (r7 <= 0) goto L_0x028a;
    L_0x0285:
        if (r1 == 0) goto L_0x0289;
    L_0x0287:
        r3 = r3 - r2;
        goto L_0x028a;
    L_0x0289:
        r3 = r3 + r2;
    L_0x028a:
        if (r7 <= 0) goto L_0x029b;
    L_0x028c:
        if (r7 < r5) goto L_0x029b;
    L_0x028e:
        if (r1 == 0) goto L_0x0296;
    L_0x0290:
        r10 = r9.start;
        r10 = r10.margin;
        r3 = r3 - r10;
        goto L_0x029b;
    L_0x0296:
        r10 = r9.start;
        r10 = r10.margin;
        r3 = r3 + r10;
    L_0x029b:
        if (r1 == 0) goto L_0x02a3;
    L_0x029d:
        r10 = r9.end;
        r10.resolve(r3);
        goto L_0x02a8;
    L_0x02a3:
        r10 = r9.start;
        r10.resolve(r3);
    L_0x02a8:
        r10 = r9.dimension;
        r11 = r10.value;
        r12 = r9.dimensionBehavior;
        r13 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r12 != r13) goto L_0x02b9;
    L_0x02b2:
        r12 = r9.matchConstraintsType;
        r13 = 1;
        if (r12 != r13) goto L_0x02b9;
    L_0x02b7:
        r11 = r10.wrapValue;
    L_0x02b9:
        if (r1 == 0) goto L_0x02bd;
    L_0x02bb:
        r3 = r3 - r11;
        goto L_0x02be;
    L_0x02bd:
        r3 = r3 + r11;
    L_0x02be:
        if (r1 == 0) goto L_0x02c6;
    L_0x02c0:
        r10 = r9.start;
        r10.resolve(r3);
        goto L_0x02cb;
    L_0x02c6:
        r10 = r9.end;
        r10.resolve(r3);
    L_0x02cb:
        r10 = 1;
        r9.resolved = r10;
        if (r7 >= r8) goto L_0x02e1;
    L_0x02d0:
        if (r7 >= r6) goto L_0x02e1;
    L_0x02d2:
        if (r1 == 0) goto L_0x02db;
    L_0x02d4:
        r9 = r9.end;
        r9 = r9.margin;
        r9 = -r9;
        r3 = r3 - r9;
        goto L_0x02e1;
    L_0x02db:
        r9 = r9.end;
        r9 = r9.margin;
        r9 = -r9;
        r3 = r3 + r9;
    L_0x02e1:
        r7 = r7 + 1;
        goto L_0x025c;
    L_0x02e5:
        if (r9 != 0) goto L_0x0379;
    L_0x02e7:
        r3 = r3 - r14;
        r9 = 1;
        r2 = r2 + r9;
        r2 = r3 / r2;
        if (r15 <= 0) goto L_0x02ef;
    L_0x02ee:
        r2 = 0;
    L_0x02ef:
        r3 = r21;
    L_0x02f1:
        if (r7 >= r4) goto L_0x0429;
    L_0x02f3:
        if (r1 == 0) goto L_0x02fa;
    L_0x02f5:
        r9 = r7 + 1;
        r9 = r4 - r9;
        goto L_0x02fb;
    L_0x02fa:
        r9 = r7;
    L_0x02fb:
        r10 = r0.widgets;
        r9 = r10.get(r9);
        r9 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r9;
        r10 = r9.widget;
        r10 = r10.getVisibility();
        r11 = 8;
        if (r10 != r11) goto L_0x0318;
    L_0x030d:
        r10 = r9.start;
        r10.resolve(r3);
        r9 = r9.end;
        r9.resolve(r3);
        goto L_0x0375;
    L_0x0318:
        if (r1 == 0) goto L_0x031c;
    L_0x031a:
        r3 = r3 - r2;
        goto L_0x031d;
    L_0x031c:
        r3 = r3 + r2;
    L_0x031d:
        if (r7 <= 0) goto L_0x032e;
    L_0x031f:
        if (r7 < r5) goto L_0x032e;
    L_0x0321:
        if (r1 == 0) goto L_0x0329;
    L_0x0323:
        r10 = r9.start;
        r10 = r10.margin;
        r3 = r3 - r10;
        goto L_0x032e;
    L_0x0329:
        r10 = r9.start;
        r10 = r10.margin;
        r3 = r3 + r10;
    L_0x032e:
        if (r1 == 0) goto L_0x0336;
    L_0x0330:
        r10 = r9.end;
        r10.resolve(r3);
        goto L_0x033b;
    L_0x0336:
        r10 = r9.start;
        r10.resolve(r3);
    L_0x033b:
        r10 = r9.dimension;
        r11 = r10.value;
        r12 = r9.dimensionBehavior;
        r13 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r12 != r13) goto L_0x0350;
    L_0x0345:
        r12 = r9.matchConstraintsType;
        r13 = 1;
        if (r12 != r13) goto L_0x0350;
    L_0x034a:
        r10 = r10.wrapValue;
        r11 = java.lang.Math.min(r11, r10);
    L_0x0350:
        if (r1 == 0) goto L_0x0354;
    L_0x0352:
        r3 = r3 - r11;
        goto L_0x0355;
    L_0x0354:
        r3 = r3 + r11;
    L_0x0355:
        if (r1 == 0) goto L_0x035d;
    L_0x0357:
        r10 = r9.start;
        r10.resolve(r3);
        goto L_0x0362;
    L_0x035d:
        r10 = r9.end;
        r10.resolve(r3);
    L_0x0362:
        if (r7 >= r8) goto L_0x0375;
    L_0x0364:
        if (r7 >= r6) goto L_0x0375;
    L_0x0366:
        if (r1 == 0) goto L_0x036f;
    L_0x0368:
        r9 = r9.end;
        r9 = r9.margin;
        r9 = -r9;
        r3 = r3 - r9;
        goto L_0x0375;
    L_0x036f:
        r9 = r9.end;
        r9 = r9.margin;
        r9 = -r9;
        r3 = r3 + r9;
    L_0x0375:
        r7 = r7 + 1;
        goto L_0x02f1;
    L_0x0379:
        r2 = 2;
        if (r9 != r2) goto L_0x0429;
    L_0x037c:
        r2 = r0.orientation;
        if (r2 != 0) goto L_0x0387;
    L_0x0380:
        r2 = r0.widget;
        r2 = r2.getHorizontalBiasPercent();
        goto L_0x038d;
    L_0x0387:
        r2 = r0.widget;
        r2 = r2.getVerticalBiasPercent();
    L_0x038d:
        if (r1 == 0) goto L_0x0393;
    L_0x038f:
        r9 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r2 = r9 - r2;
    L_0x0393:
        r3 = r3 - r14;
        r3 = (float) r3;
        r3 = r3 * r2;
        r2 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r3 = r3 + r2;
        r2 = (int) r3;
        if (r2 < 0) goto L_0x039f;
    L_0x039d:
        if (r15 <= 0) goto L_0x03a0;
    L_0x039f:
        r2 = 0;
    L_0x03a0:
        if (r1 == 0) goto L_0x03a5;
    L_0x03a2:
        r2 = r21 - r2;
        goto L_0x03a7;
    L_0x03a5:
        r2 = r21 + r2;
    L_0x03a7:
        if (r7 >= r4) goto L_0x0429;
    L_0x03a9:
        if (r1 == 0) goto L_0x03b0;
    L_0x03ab:
        r3 = r7 + 1;
        r3 = r4 - r3;
        goto L_0x03b1;
    L_0x03b0:
        r3 = r7;
    L_0x03b1:
        r9 = r0.widgets;
        r3 = r9.get(r3);
        r3 = (androidx.constraintlayout.solver.widgets.analyzer.WidgetRun) r3;
        r9 = r3.widget;
        r9 = r9.getVisibility();
        r10 = 8;
        if (r9 != r10) goto L_0x03cf;
    L_0x03c3:
        r9 = r3.start;
        r9.resolve(r2);
        r3 = r3.end;
        r3.resolve(r2);
        r13 = 1;
        goto L_0x0425;
    L_0x03cf:
        if (r7 <= 0) goto L_0x03e0;
    L_0x03d1:
        if (r7 < r5) goto L_0x03e0;
    L_0x03d3:
        if (r1 == 0) goto L_0x03db;
    L_0x03d5:
        r9 = r3.start;
        r9 = r9.margin;
        r2 = r2 - r9;
        goto L_0x03e0;
    L_0x03db:
        r9 = r3.start;
        r9 = r9.margin;
        r2 = r2 + r9;
    L_0x03e0:
        if (r1 == 0) goto L_0x03e8;
    L_0x03e2:
        r9 = r3.end;
        r9.resolve(r2);
        goto L_0x03ed;
    L_0x03e8:
        r9 = r3.start;
        r9.resolve(r2);
    L_0x03ed:
        r9 = r3.dimension;
        r11 = r9.value;
        r12 = r3.dimensionBehavior;
        r13 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r12 != r13) goto L_0x03ff;
    L_0x03f7:
        r12 = r3.matchConstraintsType;
        r13 = 1;
        if (r12 != r13) goto L_0x0400;
    L_0x03fc:
        r11 = r9.wrapValue;
        goto L_0x0400;
    L_0x03ff:
        r13 = 1;
    L_0x0400:
        if (r1 == 0) goto L_0x0404;
    L_0x0402:
        r2 = r2 - r11;
        goto L_0x0405;
    L_0x0404:
        r2 = r2 + r11;
    L_0x0405:
        if (r1 == 0) goto L_0x040d;
    L_0x0407:
        r9 = r3.start;
        r9.resolve(r2);
        goto L_0x0412;
    L_0x040d:
        r9 = r3.end;
        r9.resolve(r2);
    L_0x0412:
        if (r7 >= r8) goto L_0x0425;
    L_0x0414:
        if (r7 >= r6) goto L_0x0425;
    L_0x0416:
        if (r1 == 0) goto L_0x041f;
    L_0x0418:
        r3 = r3.end;
        r3 = r3.margin;
        r3 = -r3;
        r2 = r2 - r3;
        goto L_0x0425;
    L_0x041f:
        r3 = r3.end;
        r3 = r3.margin;
        r3 = -r3;
        r2 = r2 + r3;
    L_0x0425:
        r7 = r7 + 1;
        goto L_0x03a7;
    L_0x0429:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.ChainRun.update(androidx.constraintlayout.solver.widgets.analyzer.Dependency):void");
    }

    public void applyToWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            ((WidgetRun) this.widgets.get(i)).applyToWidget();
        }
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.widgets.get(i);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    void apply() {
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).apply();
        }
        int size = this.widgets.size();
        if (size >= 1) {
            ConstraintWidget constraintWidget = ((WidgetRun) this.widgets.get(0)).widget;
            ConstraintWidget constraintWidget2 = ((WidgetRun) this.widgets.get(size - 1)).widget;
            ConstraintAnchor constraintAnchor;
            ConstraintWidget firstVisibleWidget;
            DependencyNode target;
            if (this.orientation == 0) {
                ConstraintAnchor constraintAnchor2 = constraintWidget.mLeft;
                constraintAnchor = constraintWidget2.mRight;
                DependencyNode target2 = getTarget(constraintAnchor2, 0);
                int margin = constraintAnchor2.getMargin();
                firstVisibleWidget = getFirstVisibleWidget();
                if (firstVisibleWidget != null) {
                    margin = firstVisibleWidget.mLeft.getMargin();
                }
                if (target2 != null) {
                    addTarget(this.start, target2, margin);
                }
                target = getTarget(constraintAnchor, 0);
                size = constraintAnchor.getMargin();
                constraintWidget = getLastVisibleWidget();
                if (constraintWidget != null) {
                    size = constraintWidget.mRight.getMargin();
                }
                if (target != null) {
                    addTarget(this.end, target, -size);
                }
            } else {
                ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
                constraintAnchor = constraintWidget2.mBottom;
                DependencyNode target3 = getTarget(constraintAnchor3, 1);
                int margin2 = constraintAnchor3.getMargin();
                firstVisibleWidget = getFirstVisibleWidget();
                if (firstVisibleWidget != null) {
                    margin2 = firstVisibleWidget.mTop.getMargin();
                }
                if (target3 != null) {
                    addTarget(this.start, target3, margin2);
                }
                target = getTarget(constraintAnchor, 1);
                size = constraintAnchor.getMargin();
                constraintWidget = getLastVisibleWidget();
                if (constraintWidget != null) {
                    size = constraintWidget.mBottom.getMargin();
                }
                if (target != null) {
                    addTarget(this.end, target, -size);
                }
            }
            this.start.updateDelegate = this;
            this.end.updateDelegate = this;
        }
    }
}
