package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable.Type;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayLinkedVariables {
    private static final boolean DEBUG = false;
    private static final boolean FULL_NEW_CHECK = false;
    static final int NONE = -1;
    private static float epsilon = 0.001f;
    private int ROW_SIZE = 8;
    private SolverVariable candidate = null;
    int currentSize = 0;
    private int[] mArrayIndices;
    private int[] mArrayNextIndices;
    private float[] mArrayValues;
    protected final Cache mCache;
    private boolean mDidFillOnce;
    private int mHead;
    private int mLast;
    private final ArrayRow mRow;

    ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        int i = this.ROW_SIZE;
        this.mArrayIndices = new int[i];
        this.mArrayNextIndices = new int[i];
        this.mArrayValues = new float[i];
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.mRow = arrayRow;
        this.mCache = cache;
    }

    public final void put(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            remove(solverVariable, true);
            return;
        }
        int i = this.mHead;
        if (i == -1) {
            this.mHead = 0;
            float[] fArr = this.mArrayValues;
            int i2 = this.mHead;
            fArr[i2] = f;
            this.mArrayIndices[i2] = solverVariable.id;
            this.mArrayNextIndices[i2] = -1;
            solverVariable.usageInRowCount += Float.MIN_VALUE;
            solverVariable.addToRow(this.mRow);
            this.currentSize += 1;
            if (this.mDidFillOnce == null) {
                this.mLast += 1;
                solverVariable = this.mLast;
                f = this.mArrayIndices;
                if (solverVariable >= f.length) {
                    this.mDidFillOnce = true;
                    this.mLast = f.length - 1;
                }
            }
            return;
        }
        int[] iArr;
        int i3 = 0;
        int i4 = -1;
        while (i != -1 && i3 < this.currentSize) {
            int[] iArr2 = this.mArrayIndices;
            int i5 = iArr2[i];
            int i6 = solverVariable.id;
            if (i5 == i6) {
                this.mArrayValues[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i4 = i;
            }
            i = this.mArrayNextIndices[i];
            i3++;
        }
        i = this.mLast;
        i3 = i + 1;
        if (this.mDidFillOnce) {
            iArr = this.mArrayIndices;
            if (iArr[i] != -1) {
                i = iArr.length;
            }
        } else {
            i = i3;
        }
        iArr = this.mArrayIndices;
        if (i >= iArr.length && this.currentSize < iArr.length) {
            i3 = 0;
            while (true) {
                iArr2 = this.mArrayIndices;
                if (i3 >= iArr2.length) {
                    break;
                } else if (iArr2[i3] == -1) {
                    break;
                } else {
                    i3++;
                }
            }
            i = i3;
        }
        iArr = this.mArrayIndices;
        if (i >= iArr.length) {
            i = iArr.length;
            this.ROW_SIZE *= 2;
            this.mDidFillOnce = false;
            this.mLast = i - 1;
            this.mArrayValues = Arrays.copyOf(this.mArrayValues, this.ROW_SIZE);
            this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.ROW_SIZE);
            this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.ROW_SIZE);
        }
        this.mArrayIndices[i] = solverVariable.id;
        this.mArrayValues[i] = f;
        if (i4 != -1) {
            f = this.mArrayNextIndices;
            f[i] = f[i4];
            f[i4] = i;
        } else {
            this.mArrayNextIndices[i] = this.mHead;
            this.mHead = i;
        }
        solverVariable.usageInRowCount += Float.MIN_VALUE;
        solverVariable.addToRow(this.mRow);
        this.currentSize += 1;
        if (this.mDidFillOnce == null) {
            this.mLast += 1;
        }
        if (this.currentSize >= this.mArrayIndices.length) {
            this.mDidFillOnce = true;
        }
        solverVariable = this.mLast;
        f = this.mArrayIndices;
        if (solverVariable >= f.length) {
            this.mDidFillOnce = true;
            this.mLast = f.length - 1;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final void add(androidx.constraintlayout.solver.SolverVariable r10, float r11, boolean r12) {
        /*
        r9 = this;
        r0 = java.lang.Math.abs(r11);
        r1 = epsilon;
        r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1));
        if (r0 >= 0) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r0 = r9.mHead;
        r1 = 0;
        r2 = -1;
        r3 = 1;
        if (r0 != r2) goto L_0x004a;
    L_0x0012:
        r9.mHead = r1;
        r12 = r9.mArrayValues;
        r0 = r9.mHead;
        r12[r0] = r11;
        r11 = r9.mArrayIndices;
        r12 = r10.id;
        r11[r0] = r12;
        r11 = r9.mArrayNextIndices;
        r11[r0] = r2;
        r11 = r10.usageInRowCount;
        r11 = r11 + r3;
        r10.usageInRowCount = r11;
        r11 = r9.mRow;
        r10.addToRow(r11);
        r10 = r9.currentSize;
        r10 = r10 + r3;
        r9.currentSize = r10;
        r10 = r9.mDidFillOnce;
        if (r10 != 0) goto L_0x0049;
    L_0x0037:
        r10 = r9.mLast;
        r10 = r10 + r3;
        r9.mLast = r10;
        r10 = r9.mLast;
        r11 = r9.mArrayIndices;
        r12 = r11.length;
        if (r10 < r12) goto L_0x0049;
    L_0x0043:
        r9.mDidFillOnce = r3;
        r10 = r11.length;
        r10 = r10 - r3;
        r9.mLast = r10;
    L_0x0049:
        return;
    L_0x004a:
        r4 = 0;
        r5 = -1;
    L_0x004c:
        if (r0 == r2) goto L_0x00af;
    L_0x004e:
        r6 = r9.currentSize;
        if (r4 >= r6) goto L_0x00af;
    L_0x0052:
        r6 = r9.mArrayIndices;
        r7 = r6[r0];
        r8 = r10.id;
        if (r7 != r8) goto L_0x00a3;
    L_0x005a:
        r1 = r9.mArrayValues;
        r2 = r1[r0];
        r2 = r2 + r11;
        r1[r0] = r2;
        r11 = r1[r0];
        r11 = java.lang.Math.abs(r11);
        r1 = epsilon;
        r2 = 0;
        r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1));
        if (r11 >= 0) goto L_0x0072;
    L_0x006e:
        r11 = r9.mArrayValues;
        r11[r0] = r2;
    L_0x0072:
        r11 = r9.mArrayValues;
        r11 = r11[r0];
        r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1));
        if (r11 != 0) goto L_0x00a2;
    L_0x007a:
        r11 = r9.mHead;
        if (r0 != r11) goto L_0x0085;
    L_0x007e:
        r11 = r9.mArrayNextIndices;
        r11 = r11[r0];
        r9.mHead = r11;
        goto L_0x008b;
    L_0x0085:
        r11 = r9.mArrayNextIndices;
        r1 = r11[r0];
        r11[r5] = r1;
    L_0x008b:
        if (r12 == 0) goto L_0x0092;
    L_0x008d:
        r11 = r9.mRow;
        r10.removeFromRow(r11);
    L_0x0092:
        r11 = r9.mDidFillOnce;
        if (r11 == 0) goto L_0x0098;
    L_0x0096:
        r9.mLast = r0;
    L_0x0098:
        r11 = r10.usageInRowCount;
        r11 = r11 - r3;
        r10.usageInRowCount = r11;
        r10 = r9.currentSize;
        r10 = r10 - r3;
        r9.currentSize = r10;
    L_0x00a2:
        return;
    L_0x00a3:
        r6 = r6[r0];
        if (r6 >= r8) goto L_0x00a8;
    L_0x00a7:
        r5 = r0;
    L_0x00a8:
        r6 = r9.mArrayNextIndices;
        r0 = r6[r0];
        r4 = r4 + 1;
        goto L_0x004c;
    L_0x00af:
        r12 = r9.mLast;
        r0 = r12 + 1;
        r4 = r9.mDidFillOnce;
        if (r4 == 0) goto L_0x00c0;
    L_0x00b7:
        r0 = r9.mArrayIndices;
        r4 = r0[r12];
        if (r4 != r2) goto L_0x00be;
    L_0x00bd:
        goto L_0x00c1;
    L_0x00be:
        r12 = r0.length;
        goto L_0x00c1;
    L_0x00c0:
        r12 = r0;
    L_0x00c1:
        r0 = r9.mArrayIndices;
        r4 = r0.length;
        if (r12 < r4) goto L_0x00da;
    L_0x00c6:
        r4 = r9.currentSize;
        r0 = r0.length;
        if (r4 >= r0) goto L_0x00da;
    L_0x00cb:
        r0 = 0;
    L_0x00cc:
        r4 = r9.mArrayIndices;
        r6 = r4.length;
        if (r0 >= r6) goto L_0x00da;
    L_0x00d1:
        r4 = r4[r0];
        if (r4 != r2) goto L_0x00d7;
    L_0x00d5:
        r12 = r0;
        goto L_0x00da;
    L_0x00d7:
        r0 = r0 + 1;
        goto L_0x00cc;
    L_0x00da:
        r0 = r9.mArrayIndices;
        r4 = r0.length;
        if (r12 < r4) goto L_0x010a;
    L_0x00df:
        r12 = r0.length;
        r0 = r9.ROW_SIZE;
        r0 = r0 * 2;
        r9.ROW_SIZE = r0;
        r9.mDidFillOnce = r1;
        r0 = r12 + -1;
        r9.mLast = r0;
        r0 = r9.mArrayValues;
        r1 = r9.ROW_SIZE;
        r0 = java.util.Arrays.copyOf(r0, r1);
        r9.mArrayValues = r0;
        r0 = r9.mArrayIndices;
        r1 = r9.ROW_SIZE;
        r0 = java.util.Arrays.copyOf(r0, r1);
        r9.mArrayIndices = r0;
        r0 = r9.mArrayNextIndices;
        r1 = r9.ROW_SIZE;
        r0 = java.util.Arrays.copyOf(r0, r1);
        r9.mArrayNextIndices = r0;
    L_0x010a:
        r0 = r9.mArrayIndices;
        r1 = r10.id;
        r0[r12] = r1;
        r0 = r9.mArrayValues;
        r0[r12] = r11;
        if (r5 == r2) goto L_0x011f;
    L_0x0116:
        r11 = r9.mArrayNextIndices;
        r0 = r11[r5];
        r11[r12] = r0;
        r11[r5] = r12;
        goto L_0x0127;
    L_0x011f:
        r11 = r9.mArrayNextIndices;
        r0 = r9.mHead;
        r11[r12] = r0;
        r9.mHead = r12;
    L_0x0127:
        r11 = r10.usageInRowCount;
        r11 = r11 + r3;
        r10.usageInRowCount = r11;
        r11 = r9.mRow;
        r10.addToRow(r11);
        r10 = r9.currentSize;
        r10 = r10 + r3;
        r9.currentSize = r10;
        r10 = r9.mDidFillOnce;
        if (r10 != 0) goto L_0x013f;
    L_0x013a:
        r10 = r9.mLast;
        r10 = r10 + r3;
        r9.mLast = r10;
    L_0x013f:
        r10 = r9.mLast;
        r11 = r9.mArrayIndices;
        r12 = r11.length;
        if (r10 < r12) goto L_0x014c;
    L_0x0146:
        r9.mDidFillOnce = r3;
        r10 = r11.length;
        r10 = r10 - r3;
        r9.mLast = r10;
    L_0x014c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayLinkedVariables.add(androidx.constraintlayout.solver.SolverVariable, float, boolean):void");
    }

    public final float remove(SolverVariable solverVariable, boolean z) {
        if (this.candidate == solverVariable) {
            this.candidate = null;
        }
        int i = this.mHead;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.currentSize) {
            if (this.mArrayIndices[i] == solverVariable.id) {
                if (i == this.mHead) {
                    this.mHead = this.mArrayNextIndices[i];
                } else {
                    int[] iArr = this.mArrayNextIndices;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.removeFromRow(this.mRow);
                }
                solverVariable.usageInRowCount--;
                this.currentSize--;
                this.mArrayIndices[i] = -1;
                if (this.mDidFillOnce != null) {
                    this.mLast = i;
                }
                return this.mArrayValues[i];
            }
            i2++;
            i3 = i;
            i = this.mArrayNextIndices[i];
        }
        return 0.0f;
    }

    public final void clear() {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            SolverVariable solverVariable = this.mCache.mIndexedVariables[this.mArrayIndices[i]];
            if (solverVariable != null) {
                solverVariable.removeFromRow(this.mRow);
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.currentSize = 0;
    }

    final boolean containsKey(SolverVariable solverVariable) {
        int i = this.mHead;
        if (i == -1) {
            return false;
        }
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            if (this.mArrayIndices[i] == solverVariable.id) {
                return true;
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return false;
    }

    boolean hasAtLeastOnePositiveVariable() {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            if (this.mArrayValues[i] > 0.0f) {
                return true;
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return false;
    }

    void invert() {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            float[] fArr = this.mArrayValues;
            fArr[i] = fArr[i] * -1.0f;
            i = this.mArrayNextIndices[i];
            i2++;
        }
    }

    void divideByAmount(float f) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            float[] fArr = this.mArrayValues;
            fArr[i] = fArr[i] / f;
            i = this.mArrayNextIndices[i];
            i2++;
        }
    }

    private boolean isNew(SolverVariable solverVariable, LinearSystem linearSystem) {
        return solverVariable.usageInRowCount <= 1 ? true : null;
    }

    SolverVariable chooseSubject(LinearSystem linearSystem) {
        int i = this.mHead;
        SolverVariable solverVariable = null;
        int i2 = 0;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        boolean z2 = false;
        while (i != -1 && i2 < this.currentSize) {
            boolean isNew;
            boolean isNew2;
            float[] fArr = this.mArrayValues;
            float f3 = fArr[i];
            SolverVariable solverVariable3 = this.mCache.mIndexedVariables[this.mArrayIndices[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    fArr[i] = 0.0f;
                    solverVariable3.removeFromRow(this.mRow);
                }
                if (f3 != 0.0f) {
                    if (solverVariable3.mType == Type.UNRESTRICTED) {
                        if (solverVariable2 != null) {
                            isNew = isNew(solverVariable3, linearSystem);
                        } else if (f > f3) {
                            isNew = isNew(solverVariable3, linearSystem);
                        } else if (!z && isNew(solverVariable3, linearSystem)) {
                            f = f3;
                            solverVariable2 = solverVariable3;
                            z = true;
                        }
                        z = isNew;
                        f = f3;
                        solverVariable2 = solverVariable3;
                    } else if (solverVariable2 == null && f3 < 0.0f) {
                        if (solverVariable != null) {
                            isNew2 = isNew(solverVariable3, linearSystem);
                        } else if (f2 > f3) {
                            isNew2 = isNew(solverVariable3, linearSystem);
                        } else if (!z2 && isNew(solverVariable3, linearSystem)) {
                            f2 = f3;
                            solverVariable = solverVariable3;
                            z2 = true;
                        }
                        z2 = isNew2;
                        f2 = f3;
                        solverVariable = solverVariable3;
                    }
                }
                i = this.mArrayNextIndices[i];
                i2++;
            } else {
                if (f3 < 0.001f) {
                    fArr[i] = 0.0f;
                    solverVariable3.removeFromRow(this.mRow);
                }
                if (f3 != 0.0f) {
                    if (solverVariable3.mType == Type.UNRESTRICTED) {
                        if (solverVariable != null) {
                            isNew2 = isNew(solverVariable3, linearSystem);
                        } else if (f2 > f3) {
                            f2 = f3;
                            solverVariable = solverVariable3;
                            z2 = true;
                        } else {
                            isNew2 = isNew(solverVariable3, linearSystem);
                        }
                        z2 = isNew2;
                        f2 = f3;
                        solverVariable = solverVariable3;
                    } else {
                        if (solverVariable2 != null) {
                            isNew = isNew(solverVariable3, linearSystem);
                        } else if (f > f3) {
                            f = f3;
                            solverVariable2 = solverVariable3;
                            z = true;
                        } else {
                            isNew = isNew(solverVariable3, linearSystem);
                        }
                        z = isNew;
                        f = f3;
                        solverVariable2 = solverVariable3;
                    }
                }
                i = this.mArrayNextIndices[i];
                i2++;
            }
            f3 = 0.0f;
            if (f3 != 0.0f) {
                if (solverVariable3.mType == Type.UNRESTRICTED) {
                    if (solverVariable2 != null) {
                        isNew = isNew(solverVariable3, linearSystem);
                    } else if (f > f3) {
                        isNew = isNew(solverVariable3, linearSystem);
                    } else {
                        f = f3;
                        solverVariable2 = solverVariable3;
                        z = true;
                    }
                    z = isNew;
                    f = f3;
                    solverVariable2 = solverVariable3;
                } else {
                    if (solverVariable != null) {
                        isNew2 = isNew(solverVariable3, linearSystem);
                    } else if (f2 > f3) {
                        isNew2 = isNew(solverVariable3, linearSystem);
                    } else {
                        f2 = f3;
                        solverVariable = solverVariable3;
                        z2 = true;
                    }
                    z2 = isNew2;
                    f2 = f3;
                    solverVariable = solverVariable3;
                }
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return solverVariable2 != null ? solverVariable2 : solverVariable;
    }

    final void updateFromRow(ArrayRow arrayRow, ArrayRow arrayRow2, boolean z) {
        int i = this.mHead;
        while (true) {
            int i2 = 0;
            while (i != -1 && i2 < this.currentSize) {
                int i3 = this.mArrayIndices[i];
                SolverVariable solverVariable = arrayRow2.variable;
                if (i3 == solverVariable.id) {
                    float f = this.mArrayValues[i];
                    remove(solverVariable, z);
                    ArrayLinkedVariables arrayLinkedVariables = arrayRow2.variables;
                    i3 = arrayLinkedVariables.mHead;
                    int i4 = 0;
                    while (i3 != -1 && i4 < arrayLinkedVariables.currentSize) {
                        add(this.mCache.mIndexedVariables[arrayLinkedVariables.mArrayIndices[i3]], arrayLinkedVariables.mArrayValues[i3] * f, z);
                        i3 = arrayLinkedVariables.mArrayNextIndices[i3];
                        i4++;
                    }
                    arrayRow.constantValue += arrayRow2.constantValue * f;
                    if (z) {
                        arrayRow2.variable.removeFromRow(arrayRow);
                    }
                    i = this.mHead;
                } else {
                    i = this.mArrayNextIndices[i];
                    i2++;
                }
            }
            return;
        }
    }

    public int getHead() {
        return this.mHead;
    }

    public int getCurrentSize() {
        return this.currentSize;
    }

    public final int getId(int i) {
        return this.mArrayIndices[i];
    }

    public final float getValue(int i) {
        return this.mArrayValues[i];
    }

    public final int getNextIndice(int i) {
        return this.mArrayNextIndices[i];
    }

    public final int getVariable(RowVariable rowVariable, int i) {
        rowVariable.value = this.mArrayValues[i];
        rowVariable.variableId = this.mArrayIndices[i];
        return this.mArrayNextIndices[i];
    }

    public ArrayList<RowVariable> getVariables() {
        ArrayList<RowVariable> arrayList = new ArrayList();
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            RowVariable rowVariable = new RowVariable();
            rowVariable.value = this.mArrayValues[i];
            rowVariable.variableId = this.mArrayIndices[i];
            arrayList.add(rowVariable);
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return arrayList;
    }

    void updateFromSystem(ArrayRow arrayRow, ArrayRow[] arrayRowArr) {
        int i = this.mHead;
        while (true) {
            int i2 = 0;
            while (i != -1 && i2 < this.currentSize) {
                SolverVariable solverVariable = this.mCache.mIndexedVariables[this.mArrayIndices[i]];
                if (solverVariable.definitionId != -1) {
                    float f = this.mArrayValues[i];
                    remove(solverVariable, true);
                    ArrayRow arrayRow2 = arrayRowArr[solverVariable.definitionId];
                    if (!arrayRow2.isSimpleDefinition) {
                        ArrayLinkedVariables arrayLinkedVariables = arrayRow2.variables;
                        int i3 = arrayLinkedVariables.mHead;
                        int i4 = 0;
                        while (i3 != -1 && i4 < arrayLinkedVariables.currentSize) {
                            add(this.mCache.mIndexedVariables[arrayLinkedVariables.mArrayIndices[i3]], arrayLinkedVariables.mArrayValues[i3] * f, true);
                            i3 = arrayLinkedVariables.mArrayNextIndices[i3];
                            i4++;
                        }
                    }
                    arrayRow.constantValue += arrayRow2.constantValue * f;
                    if (Math.abs(arrayRow.constantValue) < epsilon) {
                        arrayRow.constantValue = 0.0f;
                    }
                    arrayRow2.variable.removeFromRow(arrayRow);
                    i = this.mHead;
                } else {
                    i = this.mArrayNextIndices[i];
                    i2++;
                }
            }
            return;
        }
    }

    SolverVariable getPivotCandidate() {
        SolverVariable solverVariable = this.candidate;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i = this.mHead;
        int i2 = 0;
        SolverVariable solverVariable2 = null;
        while (i != -1 && i2 < this.currentSize) {
            if (this.mArrayValues[i] < 0.0f) {
                SolverVariable solverVariable3 = this.mCache.mIndexedVariables[this.mArrayIndices[i]];
                if (solverVariable2 == null || solverVariable2.strength < solverVariable3.strength) {
                    solverVariable2 = solverVariable3;
                }
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return solverVariable2;
    }

    SolverVariable getPivotCandidate(boolean[] zArr, SolverVariable solverVariable) {
        int i = this.mHead;
        int i2 = 0;
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        while (i != -1 && i2 < this.currentSize) {
            float f2 = this.mArrayValues[i];
            if (f2 < 0.0f) {
                SolverVariable solverVariable3 = this.mCache.mIndexedVariables[this.mArrayIndices[i]];
                if ((zArr == null || !zArr[solverVariable3.id]) && solverVariable3 != solverVariable) {
                    Type type = solverVariable3.mType;
                    if ((type == Type.SLACK || type == Type.ERROR) && f2 < r4) {
                        f = f2;
                        solverVariable2 = solverVariable3;
                    }
                }
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return solverVariable2;
    }

    final SolverVariable getVariable(int i) {
        int i2 = this.mHead;
        int i3 = 0;
        while (i2 != -1 && i3 < this.currentSize) {
            if (i3 == i) {
                return this.mCache.mIndexedVariables[this.mArrayIndices[i2]];
            }
            i2 = this.mArrayNextIndices[i2];
            i3++;
        }
        return 0;
    }

    final float getVariableValue(int i) {
        int i2 = this.mHead;
        int i3 = 0;
        while (i2 != -1 && i3 < this.currentSize) {
            if (i3 == i) {
                return this.mArrayValues[i2];
            }
            i2 = this.mArrayNextIndices[i2];
            i3++;
        }
        return 0;
    }

    public final float get(SolverVariable solverVariable) {
        int i = this.mHead;
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            if (this.mArrayIndices[i] == solverVariable.id) {
                return this.mArrayValues[i];
            }
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return null;
    }

    int sizeInBytes() {
        return (((this.mArrayIndices.length * 4) * 3) + 0) + 36;
    }

    public void display() {
        int i = this.currentSize;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable variable = getVariable(i2);
            if (variable != null) {
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(variable);
                stringBuilder.append(" = ");
                stringBuilder.append(getVariableValue(i2));
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                printStream.print(stringBuilder.toString());
            }
        }
        System.out.println(" }");
    }

    public String toString() {
        int i = this.mHead;
        String str = "";
        int i2 = 0;
        while (i != -1 && i2 < this.currentSize) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" -> ");
            str = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.mArrayValues[i]);
            stringBuilder.append(" : ");
            str = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.mCache.mIndexedVariables[this.mArrayIndices[i]]);
            str = stringBuilder.toString();
            i = this.mArrayNextIndices[i];
            i2++;
        }
        return str;
    }
}
