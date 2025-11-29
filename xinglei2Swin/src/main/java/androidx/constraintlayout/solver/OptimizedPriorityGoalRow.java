package androidx.constraintlayout.solver;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.Arrays;
import java.util.Comparator;

public class OptimizedPriorityGoalRow extends ArrayRow {
    private static final boolean DEBUG = false;
    static final int NOT_FOUND = -1;
    private static final float epsilon = 1.0E-4f;
    private int TABLE_SIZE = 128;
    GoalVariableAccessor accessor;
    private SolverVariable[] arrayGoals;
    Cache mCache;
    private int numGoals;
    private SolverVariable[] sortArray;

    class GoalVariableAccessor implements Comparable {
        OptimizedPriorityGoalRow row;
        SolverVariable variable;

        public GoalVariableAccessor(OptimizedPriorityGoalRow optimizedPriorityGoalRow) {
            this.row = optimizedPriorityGoalRow;
        }

        public void init(SolverVariable solverVariable) {
            this.variable = solverVariable;
        }

        private final boolean alreadyInGoal() {
            for (int i = 0; i < OptimizedPriorityGoalRow.this.numGoals; i++) {
                if (OptimizedPriorityGoalRow.this.arrayGoals[i] == this.variable) {
                    return true;
                }
            }
            return false;
        }

        public boolean addToGoal(SolverVariable solverVariable, float f) {
            boolean z = true;
            int i = 0;
            if (this.variable.inGoal) {
                for (int i2 = 0; i2 < 8; i2++) {
                    float[] fArr = this.variable.goalStrengthVector;
                    fArr[i2] = fArr[i2] + (solverVariable.goalStrengthVector[i2] * f);
                    if (Math.abs(fArr[i2]) < 1.0E-4f) {
                        this.variable.goalStrengthVector[i2] = 0.0f;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    OptimizedPriorityGoalRow.this.removeGoal(this.variable);
                }
                return false;
            }
            while (i < 8) {
                float f2 = solverVariable.goalStrengthVector[i];
                if (f2 != 0.0f) {
                    f2 *= f;
                    if (Math.abs(f2) < 1.0E-4f) {
                        f2 = 0.0f;
                    }
                    this.variable.goalStrengthVector[i] = f2;
                } else {
                    this.variable.goalStrengthVector[i] = 0.0f;
                }
                i++;
            }
            return true;
        }

        public void add(SolverVariable solverVariable) {
            for (int i = 0; i < 8; i++) {
                float[] fArr = this.variable.goalStrengthVector;
                fArr[i] = fArr[i] + solverVariable.goalStrengthVector[i];
                if (Math.abs(fArr[i]) < 1.0E-4f) {
                    this.variable.goalStrengthVector[i] = 0.0f;
                }
            }
        }

        public final boolean isNegative() {
            for (int i = 7; i >= 0; i--) {
                float f = this.variable.goalStrengthVector[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isSmallerThan(SolverVariable solverVariable) {
            int i = 7;
            while (i >= 0) {
                float f = solverVariable.goalStrengthVector[i];
                float f2 = this.variable.goalStrengthVector[i];
                if (f2 == f) {
                    i--;
                } else {
                    if (f2 < f) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }

        public final boolean isNull() {
            for (int i = 0; i < 8; i++) {
                if (this.variable.goalStrengthVector[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public int compareTo(Object obj) {
            return this.variable.id - ((SolverVariable) obj).id;
        }

        public void reset() {
            Arrays.fill(this.variable.goalStrengthVector, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.variable != null) {
                for (int i = 0; i < 8; i++) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(this.variable.goalStrengthVector[i]);
                    stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    str = stringBuilder.toString();
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append("] ");
            stringBuilder2.append(this.variable);
            return stringBuilder2.toString();
        }
    }

    public void clear() {
        this.numGoals = 0;
        this.constantValue = 0.0f;
    }

    public OptimizedPriorityGoalRow(Cache cache) {
        super(cache);
        int i = this.TABLE_SIZE;
        this.arrayGoals = new SolverVariable[i];
        this.sortArray = new SolverVariable[i];
        this.numGoals = 0;
        this.accessor = new GoalVariableAccessor(this);
        this.mCache = cache;
    }

    public SolverVariable getPivotCandidate(LinearSystem linearSystem, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.numGoals; i2++) {
            SolverVariable solverVariable = this.arrayGoals[i2];
            if (!zArr[solverVariable.id]) {
                this.accessor.init(solverVariable);
                if (i == -1) {
                    if (this.accessor.isNegative()) {
                    }
                } else if (!this.accessor.isSmallerThan(this.arrayGoals[i])) {
                }
                i = i2;
            }
        }
        if (i == -1) {
            return null;
        }
        return this.arrayGoals[i];
    }

    public void addError(SolverVariable solverVariable) {
        this.accessor.init(solverVariable);
        this.accessor.reset();
        solverVariable.goalStrengthVector[solverVariable.strength] = 1.0f;
        addToGoal(solverVariable);
    }

    private final void addToGoal(SolverVariable solverVariable) {
        SolverVariable[] solverVariableArr;
        int i = this.numGoals + 1;
        SolverVariable[] solverVariableArr2 = this.arrayGoals;
        if (i > solverVariableArr2.length) {
            this.arrayGoals = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
            solverVariableArr = this.arrayGoals;
            this.sortArray = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
        }
        solverVariableArr = this.arrayGoals;
        int i2 = this.numGoals;
        solverVariableArr[i2] = solverVariable;
        this.numGoals = i2 + 1;
        i2 = this.numGoals;
        if (i2 > 1 && solverVariableArr[i2 - 1].id > solverVariable.id) {
            int i3;
            i = 0;
            i2 = 0;
            while (true) {
                i3 = this.numGoals;
                if (i2 >= i3) {
                    break;
                }
                this.sortArray[i2] = this.arrayGoals[i2];
                i2++;
            }
            Arrays.sort(this.sortArray, 0, i3, new Comparator<SolverVariable>() {
                public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
                    return solverVariable.id - solverVariable2.id;
                }
            });
            while (i < this.numGoals) {
                this.arrayGoals[i] = this.sortArray[i];
                i++;
            }
        }
        solverVariable.inGoal = true;
        solverVariable.addToRow(this);
    }

    private final void removeGoal(SolverVariable solverVariable) {
        int i = 0;
        while (i < this.numGoals) {
            if (this.arrayGoals[i] == solverVariable) {
                while (true) {
                    int i2 = this.numGoals;
                    if (i < i2 - 1) {
                        SolverVariable[] solverVariableArr = this.arrayGoals;
                        int i3 = i + 1;
                        solverVariableArr[i] = solverVariableArr[i3];
                        i = i3;
                    } else {
                        this.numGoals = i2 - 1;
                        solverVariable.inGoal = false;
                        return;
                    }
                }
            }
            i++;
        }
    }

    public void updateFromRow(ArrayRow arrayRow, boolean z) {
        z = arrayRow.variable;
        if (z) {
            int head = arrayRow.variables.getHead();
            int currentSize = arrayRow.variables.getCurrentSize();
            while (head != -1 && currentSize > 0) {
                int id = arrayRow.variables.getId(head);
                float value = arrayRow.variables.getValue(head);
                SolverVariable solverVariable = this.mCache.mIndexedVariables[id];
                this.accessor.init(solverVariable);
                if (this.accessor.addToGoal(z, value)) {
                    addToGoal(solverVariable);
                }
                this.constantValue += arrayRow.constantValue * value;
                head = arrayRow.variables.getNextIndice(head);
            }
            removeGoal(z);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(" goal -> (");
        stringBuilder.append(this.constantValue);
        stringBuilder.append(") : ");
        String stringBuilder2 = stringBuilder.toString();
        for (int i = 0; i < this.numGoals; i++) {
            this.accessor.init(this.arrayGoals[i]);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(this.accessor);
            stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder2 = stringBuilder3.toString();
        }
        return stringBuilder2;
    }
}
