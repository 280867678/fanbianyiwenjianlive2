package androidx.constraintlayout.solver;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class PriorityGoalRow extends ArrayRow {
    private static final boolean DEBUG = false;
    private static final float epsilon = 1.0E-4f;
    static Cache sCache;
    static RowVariable sRowVariable = new RowVariable();
    ArrayList<GoalVariable> goals = new ArrayList();
    HashMap<Integer, GoalVariable> keyedGoals = new HashMap();
    Cache mCache;

    static class GoalVariable implements Comparable {
        float[] strengths = new float[8];
        int variableId;

        GoalVariable() {
        }

        public void reset() {
            Arrays.fill(this.strengths, 0.0f);
            this.variableId = -1;
        }

        public String toString() {
            return toString(PriorityGoalRow.sCache);
        }

        public String toString(Cache cache) {
            String str = "[ ";
            for (int i = 0; i < 8; i++) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this.strengths[i]);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                str = stringBuilder.toString();
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append("] ");
            stringBuilder2.append(cache.mIndexedVariables[this.variableId]);
            return stringBuilder2.toString();
        }

        public void add(GoalVariable goalVariable) {
            for (int i = 0; i < 8; i++) {
                float[] fArr = this.strengths;
                fArr[i] = fArr[i] + goalVariable.strengths[i];
                if (Math.abs(fArr[i]) < 1.0E-4f) {
                    this.strengths[i] = 0.0f;
                }
            }
        }

        public final boolean isNegative() {
            for (int i = 7; i >= 0; i--) {
                float[] fArr = this.strengths;
                if (fArr[i] > 0.0f) {
                    return false;
                }
                if (fArr[i] < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isSmallerThan(GoalVariable goalVariable) {
            int i = 7;
            while (i >= 0) {
                float f = goalVariable.strengths[i];
                float f2 = this.strengths[i];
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
                if (this.strengths[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public int compareTo(Object obj) {
            return this.variableId - ((GoalVariable) obj).variableId;
        }
    }

    static class RowVariable {
        float value;
        int variableId;

        RowVariable() {
        }
    }

    public void clear() {
        int size = this.goals.size();
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                this.mCache.goalVariablePool.release((GoalVariable) this.goals.get(i));
            }
        }
        this.goals.clear();
        this.keyedGoals.clear();
        this.constantValue = 0.0f;
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        this.mCache = cache;
    }

    public SolverVariable getPivotCandidate(LinearSystem linearSystem, boolean[] zArr) {
        sCache = this.mCache;
        linearSystem = this.goals.size();
        GoalVariable goalVariable = null;
        for (int i = 0; i < linearSystem; i++) {
            GoalVariable goalVariable2 = (GoalVariable) this.goals.get(i);
            if (!zArr[goalVariable2.variableId]) {
                if (goalVariable == null) {
                    if (goalVariable2.isNegative()) {
                    }
                } else if (!goalVariable2.isSmallerThan(goalVariable)) {
                }
                goalVariable = goalVariable2;
            }
        }
        if (goalVariable == null) {
            return null;
        }
        return this.mCache.mIndexedVariables[goalVariable.variableId];
    }

    public void addError(SolverVariable solverVariable) {
        GoalVariable goalVariable = (GoalVariable) this.mCache.goalVariablePool.acquire();
        if (goalVariable == null) {
            goalVariable = new GoalVariable();
        } else {
            goalVariable.reset();
        }
        goalVariable.strengths[solverVariable.strength] = 1.0f;
        goalVariable.variableId = solverVariable.id;
        this.goals.add(goalVariable);
        this.keyedGoals.put(Integer.valueOf(goalVariable.variableId), goalVariable);
        solverVariable.addToRow(this);
    }

    final GoalVariable create(GoalVariable goalVariable, SolverVariable solverVariable, float f) {
        GoalVariable goalVariable2 = new GoalVariable();
        for (int i = 0; i < 8; i++) {
            float f2 = goalVariable.strengths[i];
            if (f2 != 0.0f) {
                f2 *= f;
                if (Math.abs(f2) < 1.0E-4f) {
                    f2 = 0.0f;
                }
                goalVariable2.strengths[i] = f2;
            }
        }
        goalVariable2.variableId = solverVariable.id;
        return goalVariable2;
    }

    public void updateFromRow(ArrayRow arrayRow, boolean z) {
        GoalVariable goalVariable = (GoalVariable) this.keyedGoals.get(Integer.valueOf(arrayRow.variable.id));
        if (goalVariable != null) {
            this.goals.remove(goalVariable);
            this.keyedGoals.remove(Integer.valueOf(goalVariable.variableId));
            this.mCache.goalVariablePool.release(goalVariable);
            int head = arrayRow.variables.getHead();
            int currentSize = arrayRow.variables.getCurrentSize();
            while (head != -1 && currentSize > 0) {
                head = arrayRow.variables.getVariable(sRowVariable, head);
                RowVariable rowVariable = sRowVariable;
                GoalVariable find = find(rowVariable.variableId);
                float f = rowVariable.value;
                SolverVariable solverVariable = this.mCache.mIndexedVariables[rowVariable.variableId];
                if (find == null) {
                    find = create(goalVariable, solverVariable, f);
                    this.goals.add(find);
                    this.keyedGoals.put(Integer.valueOf(find.variableId), find);
                    solverVariable.addToRow(this);
                } else {
                    find.add(create(goalVariable, solverVariable, f));
                    if (find.isNull()) {
                        this.goals.remove(find);
                        this.keyedGoals.remove(Integer.valueOf(find.variableId));
                        this.mCache.goalVariablePool.release(find);
                        solverVariable.removeFromRow(this);
                    }
                }
                this.constantValue += arrayRow.constantValue * f;
            }
        }
    }

    final GoalVariable find(int i) {
        return (GoalVariable) this.keyedGoals.get(Integer.valueOf(i));
    }

    public String toString() {
        Collections.sort(this.goals);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(" goal -> (");
        stringBuilder.append(this.constantValue);
        stringBuilder.append(") : ");
        String stringBuilder2 = stringBuilder.toString();
        Iterator it = this.goals.iterator();
        while (it.hasNext()) {
            GoalVariable goalVariable = (GoalVariable) it.next();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(goalVariable.toString(this.mCache));
            stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder2 = stringBuilder3.toString();
        }
        return stringBuilder2;
    }
}
