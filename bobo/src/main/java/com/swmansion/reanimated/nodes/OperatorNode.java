package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.Utils;

public class OperatorNode extends Node {
    private static final Operator ADD = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass1 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return d.doubleValue() + d2.doubleValue();
        }
    };
    private static final Operator AND = new Operator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass12 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            boolean truthy = OperatorNode.truthy(nodeArr[0].value());
            for (int i = 1; i < nodeArr.length && truthy; i++) {
                truthy = truthy && OperatorNode.truthy(nodeArr[i].value());
            }
            return truthy ? 1.0d : 0.0d;
        }
    };
    private static final Operator COS = new SingleOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass9 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.SingleOperator
        public double eval(Double d) {
            return Math.cos(d.doubleValue());
        }
    };
    private static final Operator DEFINED = new Operator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass15 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            Object value = nodeArr[0].value();
            return (value == null || ((value instanceof Double) && ((Double) value).isNaN())) ? 0.0d : 1.0d;
        }
    };
    private static final Operator DIVIDE = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass4 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return d.doubleValue() / d2.doubleValue();
        }
    };
    private static final Operator EQ = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass17 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return d.equals(d2);
        }
    };
    private static final Operator EXP = new SingleOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass10 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.SingleOperator
        public double eval(Double d) {
            return Math.exp(d.doubleValue());
        }
    };
    private static final Operator GREATER_OR_EQ = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass20 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return d.doubleValue() >= d2.doubleValue();
        }
    };
    private static final Operator GREATER_THAN = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass18 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return d.doubleValue() > d2.doubleValue();
        }
    };
    private static final Operator LESS_OR_EQ = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass19 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return d.doubleValue() <= d2.doubleValue();
        }
    };
    private static final Operator LESS_THAN = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass16 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return d.doubleValue() < d2.doubleValue();
        }
    };
    private static final Operator MODULO = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass6 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return ((d.doubleValue() % d2.doubleValue()) + d2.doubleValue()) % d2.doubleValue();
        }
    };
    private static final Operator MULTIPLY = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass3 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return d.doubleValue() * d2.doubleValue();
        }
    };
    private static final Operator NEQ = new CompOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass21 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.CompOperator
        public boolean eval(Double d, Double d2) {
            return !d.equals(d2);
        }
    };
    private static final Operator NOT = new Operator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass14 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            return OperatorNode.truthy(nodeArr[0].value()) ? 0.0d : 1.0d;
        }
    };
    private static final Operator OR = new Operator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass13 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            boolean truthy = OperatorNode.truthy(nodeArr[0].value());
            for (int i = 1; i < nodeArr.length && !truthy; i++) {
                truthy = truthy || OperatorNode.truthy(nodeArr[i].value());
            }
            return truthy ? 1.0d : 0.0d;
        }
    };
    private static final Operator POW = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass5 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return Math.pow(d.doubleValue(), d2.doubleValue());
        }
    };
    private static final Operator ROUND = new SingleOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass11 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.SingleOperator
        public double eval(Double d) {
            return (double) Math.round(d.doubleValue());
        }
    };
    private static final Operator SIN = new SingleOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass8 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.SingleOperator
        public double eval(Double d) {
            return Math.sin(d.doubleValue());
        }
    };
    private static final Operator SQRT = new SingleOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass7 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.SingleOperator
        public double eval(Double d) {
            return Math.sqrt(d.doubleValue());
        }
    };
    private static final Operator SUB = new ReduceOperator() {
        /* class com.swmansion.reanimated.nodes.OperatorNode.AnonymousClass2 */

        @Override // com.swmansion.reanimated.nodes.OperatorNode.ReduceOperator
        public double reduce(Double d, Double d2) {
            return d.doubleValue() - d2.doubleValue();
        }
    };
    private final int[] mInputIDs;
    private final Node[] mInputNodes = new Node[this.mInputIDs.length];
    private final Operator mOperator;

    private interface Operator {
        double evaluate(Node[] nodeArr);
    }

    /* access modifiers changed from: private */
    public static boolean truthy(Object obj) {
        return obj != null && !obj.equals(Double.valueOf(0.0d));
    }

    private static abstract class ReduceOperator implements Operator {
        public abstract double reduce(Double d, Double d2);

        private ReduceOperator() {
        }

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            double doubleValue = nodeArr[0].doubleValue().doubleValue();
            for (int i = 1; i < nodeArr.length; i++) {
                doubleValue = reduce(Double.valueOf(doubleValue), nodeArr[i].doubleValue());
            }
            return doubleValue;
        }
    }

    private static abstract class SingleOperator implements Operator {
        public abstract double eval(Double d);

        private SingleOperator() {
        }

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            return eval((Double) nodeArr[0].value());
        }
    }

    private static abstract class CompOperator implements Operator {
        public abstract boolean eval(Double d, Double d2);

        private CompOperator() {
        }

        @Override // com.swmansion.reanimated.nodes.OperatorNode.Operator
        public double evaluate(Node[] nodeArr) {
            return eval((Double) nodeArr[0].value(), (Double) nodeArr[1].value()) ? 1.0d : 0.0d;
        }
    }

    public OperatorNode(int i, ReadableMap readableMap, NodesManager nodesManager) {
        super(i, readableMap, nodesManager);
        this.mInputIDs = Utils.processIntArray(readableMap.getArray("input"));
        String string = readableMap.getString("op");
        if (ProductAction.ACTION_ADD.equals(string)) {
            this.mOperator = ADD;
        } else if ("sub".equals(string)) {
            this.mOperator = SUB;
        } else if ("multiply".equals(string)) {
            this.mOperator = MULTIPLY;
        } else if ("divide".equals(string)) {
            this.mOperator = DIVIDE;
        } else if ("pow".equals(string)) {
            this.mOperator = POW;
        } else if ("modulo".equals(string)) {
            this.mOperator = MODULO;
        } else if ("sqrt".equals(string)) {
            this.mOperator = SQRT;
        } else if ("sin".equals(string)) {
            this.mOperator = SIN;
        } else if ("cos".equals(string)) {
            this.mOperator = COS;
        } else if ("exp".equals(string)) {
            this.mOperator = EXP;
        } else if ("round".equals(string)) {
            this.mOperator = ROUND;
        } else if ("and".equals(string)) {
            this.mOperator = AND;
        } else if ("or".equals(string)) {
            this.mOperator = OR;
        } else if ("not".equals(string)) {
            this.mOperator = NOT;
        } else if ("defined".equals(string)) {
            this.mOperator = DEFINED;
        } else if ("lessThan".equals(string)) {
            this.mOperator = LESS_THAN;
        } else if ("eq".equals(string)) {
            this.mOperator = EQ;
        } else if ("greaterThan".equals(string)) {
            this.mOperator = GREATER_THAN;
        } else if ("lessOrEq".equals(string)) {
            this.mOperator = LESS_OR_EQ;
        } else if ("greaterOrEq".equals(string)) {
            this.mOperator = GREATER_OR_EQ;
        } else if ("neq".equals(string)) {
            this.mOperator = NEQ;
        } else {
            throw new JSApplicationIllegalArgumentException("Unrecognized operator " + string);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.Node
    public Object evaluate() {
        for (int i = 0; i < this.mInputIDs.length; i++) {
            this.mInputNodes[i] = this.mNodesManager.findNodeById(this.mInputIDs[i], Node.class);
        }
        return Double.valueOf(this.mOperator.evaluate(this.mInputNodes));
    }
}
