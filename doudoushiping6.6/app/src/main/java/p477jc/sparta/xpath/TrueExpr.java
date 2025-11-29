package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.TrueExpr */
/* loaded from: classes.dex */
public class TrueExpr extends BooleanExpr {
    static final TrueExpr INSTANCE = new TrueExpr();

    public String toString() {
        return "";
    }

    private TrueExpr() {
    }

    @Override // p477jc.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) {
        booleanExprVisitor.visit(this);
    }
}
